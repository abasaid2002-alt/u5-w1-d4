package abanobsaid.u5_w1_d4.services;

import abanobsaid.u5_w1_d4.entities.Postazione;
import abanobsaid.u5_w1_d4.enums.TipoPostazione;
import abanobsaid.u5_w1_d4.repositories.PostazioneRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostazioneService {

    private final PostazioneRepository postazioneRepository;

    public PostazioneService(PostazioneRepository postazioneRepository) {
        this.postazioneRepository = postazioneRepository;
    }

    public List<Postazione> cercaPerTipoECitta(TipoPostazione tipo, String citta) {
        return postazioneRepository.findByTipoAndEdificio_Citta(tipo, citta);
    }
}