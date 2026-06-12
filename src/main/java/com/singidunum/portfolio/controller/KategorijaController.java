package com.singidunum.portfolio.controller;

import com.singidunum.portfolio.model.Kategorija;
import com.singidunum.portfolio.service.KategorijaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kategorije")
@CrossOrigin(origins = "*")
public class KategorijaController {

    private final KategorijaService kategorijaService;

    public KategorijaController(KategorijaService kategorijaService) {
        this.kategorijaService = kategorijaService;
    }

    @GetMapping
    public List<Kategorija> getAll() {
        return kategorijaService.getAllKategorije();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Kategorija> getById(@PathVariable Long id) {
        return ResponseEntity.ok(kategorijaService.getKategorijaById(id));
    }

    @PostMapping
    public ResponseEntity<Kategorija> create(@RequestBody Kategorija kategorija) {
        return ResponseEntity.ok(kategorijaService.saveKategorija(kategorija));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Kategorija> update(@PathVariable Long id, @RequestBody Kategorija kategorijaDetalji) {
        Kategorija kategorija = kategorijaService.getKategorijaById(id);
        kategorija.setNaziv(kategorijaDetalji.getNaziv());
        return ResponseEntity.ok(kategorijaService.saveKategorija(kategorija));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        kategorijaService.deleteKategorija(id);
        return ResponseEntity.ok("Uspešno obrisana kategorija sa ID: " + id);
    }
}