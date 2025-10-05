package co.edu.uptc.customerservice.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.uptc.customerservice.dto.CustomerDTO;
import co.edu.uptc.customerservice.mapper.CustomerMapper;
import co.edu.uptc.customerservice.model.Customer;
import co.edu.uptc.customerservice.repository.CustomerRepository;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CustomerMapper customerMapper;

    public List<CustomerDTO> findAll() {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream().map(customerMapper::toCustomerDTO).collect(Collectors.toList());
    }

    public CustomerDTO createCustomer(CustomerDTO customerDTO) {
        String validation = validateCustomerIdAndEmail(customerDTO.getDocument(), customerDTO.getEmail());
        if (!validation.isEmpty()) {
            throw new IllegalArgumentException(validation);
        }
        Customer saveCustomer = customerRepository.save(customerMapper.toCustomer(customerDTO));
        return customerMapper.toCustomerDTO(saveCustomer);
    }
    public CustomerDTO getCustomerById(String id) {
        String message = searchCustomer(id);
        if (!message.isEmpty()) {
            throw new IllegalArgumentException(message);
        }
        Customer customer = customerRepository.findById(id).orElse(null);
        return customerMapper.toCustomerDTO(customer);
    }

    private String validateCustomerIdAndEmail(String document, String email) {
        String message = "";
        if (customerRepository.existsByDocument(document)) {
            message = "El documento ya se encuentra registrado";
        }
        if (customerRepository.existsByEmail(email)) {
            message = "El correo ya se encuentra registrado";
        }
        return message;
    }
    private String searchCustomer(String document){
        if(!customerRepository.existsByDocument(document)){
            return "Cliente no encontrado";
        }else{
            return "";
        }
    }
   
}
