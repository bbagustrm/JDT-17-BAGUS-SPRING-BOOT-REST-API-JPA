package org.indivaragroup.jdt17.rest.api.service;

import org.indivaragroup.jdt17.rest.api.dto.CustomerCreateRequest;
import org.indivaragroup.jdt17.rest.api.dto.CustomerResponse;
import org.indivaragroup.jdt17.rest.api.dto.CustomerUpdateRequest;
import org.springframework.data.domain.Page;
import java.util.UUID;

public interface CustomerService {

    CustomerResponse createCustomer(CustomerCreateRequest request);

    Page<CustomerResponse> findAllCustomers(int page, int size, String sort);

    CustomerResponse findCustomerById(UUID id);

    CustomerResponse updateCustomer(UUID id, CustomerUpdateRequest request);

    boolean deleteCustomer(UUID id);
}
