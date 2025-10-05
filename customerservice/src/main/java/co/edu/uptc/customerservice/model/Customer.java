package co.edu.uptc.customerservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Customer", uniqueConstraints={@UniqueConstraint(columnNames={"document", "email"})})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
    @Id
    @Column(name = "document", nullable = false, length = 20)   
    private String document;
    @Column(name = "firstname", nullable = false, length = 50) 
    private String firstname;
    @Column(name = "lastname", nullable = false, length = 50)   
    private String lastname;
    @Column(name = "address", nullable = false, length = 100)   
    private String address;
    @Column(name = "phone", nullable = false, length = 15)  
    private String phone;
    @Column(name = "email", nullable = false, length = 50)  
    private String email;
}
