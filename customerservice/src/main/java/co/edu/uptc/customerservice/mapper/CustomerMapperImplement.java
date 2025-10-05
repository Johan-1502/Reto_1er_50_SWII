package co.edu.uptc.customerservice.mapper;

import org.springframework.stereotype.Component;

import co.edu.uptc.customerservice.dto.CustomerDTO;
import co.edu.uptc.customerservice.model.Customer;

@Component
public class CustomerMapperImplement implements CustomerMapper {

    @Override
    public CustomerDTO toCustomerDTO(Customer customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerDTO(
            customer.getDocument(),
            customer.getFirstname(),
            customer.getLastname(),
            customer.getAddress(),
            customer.getPhone(),
            customer.getEmail()
        );
    }

    @Override
    public Customer toCustomer(CustomerDTO customerDTO) {
        if (customerDTO == null) {
            return null;
        }
        return new Customer(
            customerDTO.getDocument(),
            customerDTO.getFirstname(),
            customerDTO.getLastname(),
            customerDTO.getAddress(),
            customerDTO.getPhone(),
            customerDTO.getEmail()
        );
    }   
}
