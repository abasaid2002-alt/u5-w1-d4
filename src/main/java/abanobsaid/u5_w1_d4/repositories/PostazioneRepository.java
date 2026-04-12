package abanobsaid.u5_w1_d4.repositories;

import abanobsaid.u5_w1_d4.entities.Postazione;
import abanobsaid.u5_w1_d4.enums.TipoPostazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PostazioneRepository extends JpaRepository<Postazione, Long> {

    Optional<Postazione> findByCodice(String codice);

    List<Postazione> findByTipoAndEdificio_Citta(TipoPostazione tipo, String citta);
}