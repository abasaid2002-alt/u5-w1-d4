package abanobsaid.u5_w1_d4.services;

import abanobsaid.u5_w1_d4.entities.Postazione;
import abanobsaid.u5_w1_d4.entities.Prenotazione;
import abanobsaid.u5_w1_d4.entities.Utente;
import abanobsaid.u5_w1_d4.repositories.PostazioneRepository;
import abanobsaid.u5_w1_d4.repositories.PrenotazioneRepository;
import abanobsaid.u5_w1_d4.repositories.UtenteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class PrenotazioneService {

    private final PrenotazioneRepository prenotazioneRepository;
    private final UtenteRepository utenteRepository;
    private final PostazioneRepository postazioneRepository;

    public PrenotazioneService(PrenotazioneRepository prenotazioneRepository,
                               UtenteRepository utenteRepository,
                               PostazioneRepository postazioneRepository) {
        this.prenotazioneRepository = prenotazioneRepository;
        this.utenteRepository = utenteRepository;
        this.postazioneRepository = postazioneRepository;
    }

    public void prenota(String username, String codicePostazione, LocalDate dataPrenotazione) {
        Utente utente = utenteRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        Postazione postazione = postazioneRepository.findByCodice(codicePostazione)
                .orElseThrow(() -> new RuntimeException("Postazione non trovata"));

        boolean utenteGiaPrenotato = prenotazioneRepository
                .existsByUtenteAndDataPrenotazione(utente, dataPrenotazione);

        if (utenteGiaPrenotato) {
            throw new RuntimeException("L'utente ha gia una prenotazione in questa data");
        }

        boolean postazioneGiaPrenotata = prenotazioneRepository
                .existsByPostazioneAndDataPrenotazione(postazione, dataPrenotazione);

        if (postazioneGiaPrenotata) {
            throw new RuntimeException("La postazione e gia prenotata in questa data");
        }

        Prenotazione prenotazione = new Prenotazione(dataPrenotazione, utente, postazione);
        prenotazioneRepository.save(prenotazione);

        System.out.println("Prenotazione salvata con successo");
    }
}