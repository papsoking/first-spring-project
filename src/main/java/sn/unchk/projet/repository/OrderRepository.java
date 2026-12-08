package sn.unchk.projet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.projet.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
