package com.singidunum.portfolio.controller;

import com.singidunum.portfolio.model.Akcija;
import com.singidunum.portfolio.service.AkcijaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/akcije")
@CrossOrigin(origins = "*")
public class AkcijaController {

    private final AkcijaService akcijaService;

    public AkcijaController(AkcijaService akcijaService) {
        this.akcijaService = akcijaService;
    }

    @GetMapping
    public List<Akcija> getAll() {
        return akcijaService.getAllAkcije();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Akcija> getById(@PathVariable Long id) {
        return ResponseEntity.ok(akcijaService.getAkcijaById(id));
    }

    @PostMapping
    public ResponseEntity<Akcija> create(@RequestBody Akcija akcija) {
        // Popravljeno: saveAction promenjeno u saveAkcija
        return ResponseEntity.ok(akcijaService.saveAkcija(akcija));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Akcija> update(@PathVariable Long id, @RequestBody Akcija akcijaDetalji) {
        Akcija akcija = akcijaService.getAkcijaById(id);
        akcija.setTiker(akcijaDetalji.getTiker());
        akcija.setPunNaziv(akcijaDetalji.getPunNaziv());
        akcija.setTrenutnaCena(akcijaDetalji.getTrenutnaCena());
        akcija.setKategorija(akcijaDetalji.getKategorija());
        // Popravljeno: saveAction promenjeno u saveAkcija
        return ResponseEntity.ok(akcijaService.saveAkcija(akcija));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        akcijaService.deleteAkcija(id);
        return ResponseEntity.ok("Uspešno obrisana akcija sa ID: " + id);
    }
}