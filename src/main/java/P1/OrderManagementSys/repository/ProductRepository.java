package P1.OrderManagementSys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import P1.OrderManagementSys.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
