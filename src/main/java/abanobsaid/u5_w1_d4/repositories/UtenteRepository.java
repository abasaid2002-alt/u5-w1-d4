package abanobsaid.u5_w1_d4.repositories;

import abanobsaid.u5_w1_d4.entities.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtenteRepository extends JpaRepository<Utente, Long> {
    Optional<Utente> findByUsername(String username);
}