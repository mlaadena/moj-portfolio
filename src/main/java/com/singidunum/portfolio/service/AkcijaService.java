package com.singidunum.portfolio.service;

import com.singidunum.portfolio.model.Akcija;
import com.singidunum.portfolio.repository.AkcijaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AkcijaService {

    private final AkcijaRepository akcijaRepository;

    public AkcijaService(AkcijaRepository akcijaRepository) {
        this.akcijaRepository = akcijaRepository;
    }

    public List<Akcija> getAllAkcije() {
        return akcijaRepository.findAll();
    }

    public Akcija getAkcijaById(Long id) {
        return akcijaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Akcija nije pronađena sa ID: " + id));
    }

    public Akcija saveAkcija(Akcija akcija) {
        return akcijaRepository.save(akcija);
    }

    public void deleteAkcija(Long id) {
        Akcija akcija = getAkcijaById(id);
        akcijaRepository.delete(akcija);
    }
}