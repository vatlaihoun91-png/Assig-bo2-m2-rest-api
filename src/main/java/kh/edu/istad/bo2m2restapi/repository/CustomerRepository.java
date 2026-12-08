package kh.edu.istad.bo2m2restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import kh.edu.istad.b02m2restapi.model.Customer;
public interface CustomerRepository extends JpaRepository <Customer ,Integer>{
}