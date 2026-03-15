
package com.sena.alejo.endpoint;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sena.alejo.dto.CustomerDTO;
import com.sena.alejo.service.CustomerService;

/**
 *
 */

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerEndpoint {
    private final CustomerService customerService;

    public CustomerEndpoint(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> searchByName(@RequestParam("query") String query) {
        return ResponseEntity.ok(customerService.searchByName(query));
    }
}

