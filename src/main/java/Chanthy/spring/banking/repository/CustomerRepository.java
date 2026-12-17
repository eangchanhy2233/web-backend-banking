package Chanthy.spring.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import Chanthy.spring.banking.repository.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
