package com.singidunum.portfolio.service;

import com.singidunum.portfolio.model.Kategorija;
import com.singidunum.portfolio.repository.KategorijaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KategorijaService {

    private final KategorijaRepository kategorijaRepository;

    public KategorijaService(KategorijaRepository kategorijaRepository) {
        this.kategorijaRepository = kategorijaRepository;
    }

    public List<Kategorija> getAllKategorije() {
        return kategorijaRepository.findAll();
    }

    public Kategorija getKategorijaById(Long id) {
        return kategorijaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Kategorija nije pronađena sa ID: " + id));
    }

    public Kategorija saveKategorija(Kategorija kategorija) {
        return kategorijaRepository.save(kategorija);
    }

    public void deleteKategorija(Long id) {
        Kategorija k = getKategorijaById(id);
        kategorijaRepository.delete(k);
    }
}