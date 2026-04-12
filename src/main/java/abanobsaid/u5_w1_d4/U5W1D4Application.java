package abanobsaid.u5_w1_d4;

import abanobsaid.u5_w1_d4.entities.Edificio;
import abanobsaid.u5_w1_d4.entities.Postazione;
import abanobsaid.u5_w1_d4.entities.Utente;
import abanobsaid.u5_w1_d4.enums.TipoPostazione;
import abanobsaid.u5_w1_d4.repositories.EdificioRepository;
import abanobsaid.u5_w1_d4.repositories.PostazioneRepository;
import abanobsaid.u5_w1_d4.repositories.UtenteRepository;
import abanobsaid.u5_w1_d4.services.PostazioneService;
import abanobsaid.u5_w1_d4.services.PrenotazioneService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class U5W1D4Application {

	public static void main(String[] args) {
		SpringApplication.run(U5W1D4Application.class, args);
	}

	@Bean
	CommandLineRunner run(EdificioRepository edificioRepository,
	                      UtenteRepository utenteRepository,
	                      PostazioneRepository postazioneRepository,
	                      PostazioneService postazioneService,
	                      PrenotazioneService prenotazioneService) {
		return args -> {

			System.out.println("==================================");
			System.out.println("TEST PROGETTO PRENOTAZIONI");
			System.out.println("==================================");

			// EDIFICI
			Edificio edificio1 = new Edificio("Sede Milano", "Via Roma 10", "Milano");
			Edificio edificio2 = new Edificio("Sede Roma", "Via Napoli 20", "Roma");

			edificioRepository.save(edificio1);
			edificioRepository.save(edificio2);

			// UTENTI
			Utente utente1 = new Utente("mario", "Mario Rossi", "mario@email.com");
			Utente utente2 = new Utente("anna", "Anna Bianchi", "anna@email.com");

			utenteRepository.save(utente1);
			utenteRepository.save(utente2);

			// POSTAZIONI
			Postazione postazione1 = new Postazione("P001", "Postazione privata 1", TipoPostazione.PRIVATO, 1, edificio1);
			Postazione postazione2 = new Postazione("P002", "Open space 1", TipoPostazione.OPENSPACE, 5, edificio1);
			Postazione postazione3 = new Postazione("P003", "Sala riunioni 1", TipoPostazione.SALA_RIUNIONI, 10, edificio2);

			postazioneRepository.save(postazione1);
			postazioneRepository.save(postazione2);
			postazioneRepository.save(postazione3);

			System.out.println();
			System.out.println("DATI INIZIALI SALVATI");
			System.out.println("- Edifici: 2");
			System.out.println("- Utenti: 2");
			System.out.println("- Postazioni: 3");

			// TEST RICERCA
			System.out.println();
			System.out.println("---------- TEST RICERCA ----------");
			List<Postazione> risultati = postazioneService.cercaPerTipoECitta(TipoPostazione.PRIVATO, "Milano");

			if (risultati.isEmpty()) {
				System.out.println("Nessuna postazione trovata");
			} else {
				for (Postazione p : risultati) {
					System.out.println("TROVATA -> " + p.getCodice() + " | " + p.getTipo() + " | " + p.getEdificio().getCitta());
				}
			}

			// TEST PRENOTAZIONI
			System.out.println();
			System.out.println("------- TEST PRENOTAZIONI -------");

			testPrenotazione(prenotazioneService, "mario", "P001", LocalDate.of(2026, 4, 15));
			testPrenotazione(prenotazioneService, "mario", "P002", LocalDate.of(2026, 4, 15));
			testPrenotazione(prenotazioneService, "anna", "P001", LocalDate.of(2026, 4, 15));
			testPrenotazione(prenotazioneService, "anna", "P003", LocalDate.of(2026, 4, 16));

			System.out.println();
			System.out.println("=========== FINE TEST ===========");
		};
	}

	private void testPrenotazione(PrenotazioneService prenotazioneService,
	                              String username,
	                              String codicePostazione,
	                              LocalDate data) {
		try {
			prenotazioneService.prenota(username, codicePostazione, data);
			System.out.println("OK -> " + username + " ha prenotato " + codicePostazione + " per il giorno " + data);
		} catch (RuntimeException e) {
			System.out.println("ERRORE -> " + username + " / " + codicePostazione + " / " + data);
			System.out.println("MOTIVO -> " + e.getMessage());
		}
	}
}