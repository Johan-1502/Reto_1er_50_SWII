package co.edu.uptc.customerservice.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import co.edu.uptc.customerservice.dto.CustomerDTO;
import co.edu.uptc.customerservice.services.CustomerService;


@RestController
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @PostMapping("/createcustomer")
    public ResponseEntity<Map<String, Object>> createCustomer(@RequestBody CustomerDTO customerDTO) {
        try {
            CustomerDTO customer = customerService.createCustomer(customerDTO);

            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Cliente creado exitosamente"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()));
        }
    }
    @GetMapping("/findcustomerbyid/{id}")
    public ResponseEntity<Map<String, Object>> findCustomerById(@PathVariable("id") String id) {
        try {
            CustomerDTO customer = customerService.getCustomerById(id);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Cliente encontrado",
                    "data", customer));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()));
        }
    }
    

}
