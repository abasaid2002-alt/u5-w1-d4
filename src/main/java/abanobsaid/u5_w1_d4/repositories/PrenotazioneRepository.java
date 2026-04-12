package abanobsaid.u5_w1_d4.repositories;

import abanobsaid.u5_w1_d4.entities.Postazione;
import abanobsaid.u5_w1_d4.entities.Prenotazione;
import abanobsaid.u5_w1_d4.entities.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {

    boolean existsByUtenteAndDataPrenotazione(Utente utente, LocalDate dataPrenotazione);

    boolean existsByPostazioneAndDataPrenotazione(Postazione postazione, LocalDate dataPrenotazione);
}