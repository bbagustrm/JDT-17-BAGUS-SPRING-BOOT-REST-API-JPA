package org.indivaragroup.jdt17.rest.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.indivaragroup.jdt17.rest.api.dto.*;
import org.indivaragroup.jdt17.rest.api.service.CustomerService;
import org.indivaragroup.jdt17.rest.api.util.RestApiResponseUtil;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RestApiResponse<CustomerResponse> create(@Valid @RequestBody CustomerCreateRequest request ){

        CustomerResponse response = customerService.createCustomer(request);

        return RestApiResponseUtil.success(HttpStatus.CREATED, "Customer created successfully", response);
    }

    @GetMapping("/{id}")
    public RestApiResponse<CustomerResponse> findById(@PathVariable UUID id) {

        CustomerResponse response = customerService.findCustomerById(id);

        return RestApiResponseUtil.success(HttpStatus.OK, "Customer found", response);

    }

    @GetMapping
    public RestApiResponse<PageResponse<CustomerResponse>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sort
    ) {

        Page<CustomerResponse> result = customerService.findAllCustomers(page,size,sort);

        PageResponse<CustomerResponse> pageResponse =
                new PageResponse<>(
                        result.getContent(),
                        result.getNumber(),
                        result.getSize(),
                        result.getTotalElements(),
                        result.getTotalPages()
                );

        return RestApiResponseUtil.success(HttpStatus.OK, "Customers retrieved successfully", pageResponse);
    }


    @PostMapping("/{id}/update")
    public RestApiResponse<CustomerResponse> update(@PathVariable UUID id, @Valid @RequestBody CustomerUpdateRequest request){
        CustomerResponse response = customerService.updateCustomer(id, request);

        return RestApiResponseUtil.success(HttpStatus.OK, "Customer updated successfully", response);
    }

    @PostMapping("/{id}/delete")
    public RestApiResponse<Object> delete(@PathVariable UUID id) {

        boolean response = customerService.deleteCustomer(id);

        return RestApiResponseUtil.success(HttpStatus.OK, "Customer deleted successfully", response);
    }


}
