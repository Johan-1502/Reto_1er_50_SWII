package co.edu.uptc.customerservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {
    private String document;
    private String firstname;
    private String lastname;
    private String address;
    private String phone;
    private String email;
}
