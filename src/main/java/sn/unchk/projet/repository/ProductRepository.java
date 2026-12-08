package sn.unchk.projet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.projet.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByName(String name);
}
