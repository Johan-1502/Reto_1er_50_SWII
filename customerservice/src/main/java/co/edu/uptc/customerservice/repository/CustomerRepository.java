package co.edu.uptc.customerservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import co.edu.uptc.customerservice.model.Customer;

@Repository
public interface  CustomerRepository extends JpaRepository<Customer, String>{
    boolean existsByDocument(String document);
    boolean existsByEmail(String email);
}
