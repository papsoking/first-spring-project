package sn.unchk.projet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.projet.entity.OrderDetails;

public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {
}
