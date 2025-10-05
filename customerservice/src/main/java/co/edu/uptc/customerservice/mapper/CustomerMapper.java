package co.edu.uptc.customerservice.mapper;
import org.mapstruct.Mapper;

import co.edu.uptc.customerservice.dto.CustomerDTO;
import co.edu.uptc.customerservice.model.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDTO toCustomerDTO(Customer customer);
    Customer toCustomer(CustomerDTO customerDTO);
    
}
