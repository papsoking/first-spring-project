package sn.unchk.projet.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.projet.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByEmail(String email);
}
