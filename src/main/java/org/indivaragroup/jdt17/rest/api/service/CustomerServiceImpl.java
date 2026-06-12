package org.indivaragroup.jdt17.rest.api.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.indivaragroup.jdt17.rest.api.dto.CustomerCreateRequest;
import org.indivaragroup.jdt17.rest.api.dto.CustomerResponse;
import org.indivaragroup.jdt17.rest.api.dto.CustomerUpdateRequest;
import org.indivaragroup.jdt17.rest.api.entity.Customer;
import org.indivaragroup.jdt17.rest.api.exception.CustomerInactiveException;
import org.indivaragroup.jdt17.rest.api.exception.CustomerNotFoundException;
import org.indivaragroup.jdt17.rest.api.exception.DuplicateEmailException;
import org.indivaragroup.jdt17.rest.api.exception.DuplicatePhoneException;
import org.indivaragroup.jdt17.rest.api.repository.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;


    @Override
    @Transactional
    public CustomerResponse createCustomer(CustomerCreateRequest request) {

        log.info("Create Customer email={}", request.email());

        if(customerRepository.existsByEmail(request.email().toLowerCase())) {
            throw new DuplicateEmailException(request.email());
        }

        if(customerRepository.existsByPhone(request.phone())) {
            throw new DuplicatePhoneException(request.phone());
        }

        Customer customer = Customer.builder()
                .name(request.name())
                .email(request.email().toLowerCase())
                .phone(request.phone())
                .address(request.address())
                .isActive(true)
                .updatedAt(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();

        Customer savedCustomer =  customerRepository.save(customer);

        log.info("Saved Customer id={}", savedCustomer.getId());
        log.info("Saved Customer email={}", savedCustomer.getEmail());

        return mapToCustomerResponse(savedCustomer);
    }

    @Override
    public Page<CustomerResponse> findAllCustomers(int page, int size, String sort) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));

        return customerRepository.findAllByIsActiveTrue(pageable).map(this::mapToCustomerResponse);
    }

    @Override
    public CustomerResponse findCustomerById(UUID id) {
        Customer foundCustomer = getActiveCustomer(id);

        log.info("Finding customer id={}", id);

        return mapToCustomerResponse(foundCustomer);
    }

    @Override
    @Transactional()
    public CustomerResponse updateCustomer(UUID id, CustomerUpdateRequest request) {

        Customer customer = getActiveCustomer(id);

        customer.setName(request.name());
        customer.setPhone(request.phone());
        customer.setAddress(request.address());
        customer.setUpdatedAt(LocalDateTime.now());

        log.info("Updating customer id={}", id);

        Customer updatedCustomer = customerRepository.save(customer);

        log.info("Customer updated id={}", id);

        return mapToCustomerResponse(updatedCustomer);
    }


    @Override
    @Transactional()
    public boolean deleteCustomer(UUID id) {
        Customer customer = getActiveCustomer(id);

        customer.setIsActive(false);

        customerRepository.save(customer);

        log.info("Customer soft deleted id={}", id);

        return true;
    }


    // PRIVATE METHOD

    private CustomerResponse mapToCustomerResponse(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress(),
                customer.getIsActive(),
                customer.getUpdatedAt(),
                customer.getCreatedAt()
        );
    }

    private Customer getActiveCustomer(UUID id) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));

        if(!customer.getIsActive()) {
            throw new CustomerInactiveException(id);
        }

        return customer;
    }
}
