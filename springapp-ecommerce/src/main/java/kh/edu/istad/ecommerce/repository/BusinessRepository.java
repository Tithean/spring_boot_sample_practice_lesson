package kh.edu.istad.ecommerce.repository;

import kh.edu.istad.ecommerce.model.Business;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BusinessRepository extends JpaRepository<Business, UUID> {
}
