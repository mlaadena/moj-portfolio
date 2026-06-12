package com.singidunum.portfolio.controller;

import com.singidunum.portfolio.model.Akcija;
import com.singidunum.portfolio.model.Portfolio;
import com.singidunum.portfolio.service.PortfolioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio")
@CrossOrigin(origins = "*")
public class PortfolioController {

    private final PortfolioService portfolioService;

    public PortfolioController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping("/korisnik/{korisnikId}")
    public ResponseEntity<Portfolio> getPortfolio(@PathVariable Long korisnikId) {
        return ResponseEntity.ok(portfolioService.getPortfolioByKorisnik(korisnikId));
    }

    @PostMapping("/kupi")
    public ResponseEntity<?> kupiAkciju(
            @RequestParam Long korisnikId,
            @RequestParam Long akcijaId,
            @RequestParam Integer kolicina) {
        try {
            Portfolio updatovanPortfolio = portfolioService.kupiAkciju(korisnikId, akcijaId, kolicina);
            return ResponseEntity.ok(updatovanPortfolio);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/prodaj")
    public ResponseEntity<?> prodajAkciju(
            @RequestParam Long korisnikId,
            @RequestParam Long akcijaId,
            @RequestParam Integer kolicina) {
        try {
            Portfolio updatovanPortfolio = portfolioService.prodajAkciju(korisnikId, akcijaId, kolicina);
            return ResponseEntity.ok(updatovanPortfolio);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/sve-akcije")
    public ResponseEntity<?> getSveAkcije() {
        try {
            return ResponseEntity.ok(portfolioService.getSveAkcije());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Greška pri učitavanju akcija: " + e.getMessage());
        }
    }

    @PostMapping("/akcije")
    public ResponseEntity<?> dodajAkciju(@RequestBody Akcija akcija) {
        try {
            return ResponseEntity.ok(portfolioService.dodajAkciju(akcija));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/akcije/{id}")
    public ResponseEntity<?> izmeniAkciju(@PathVariable Long id, @RequestBody Akcija izmenjenaAkcija) {
        try {
            return ResponseEntity.ok(portfolioService.izmeniAkciju(id, izmenjenaAkcija));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/akcije/{id}")
    public ResponseEntity<?> obrisiAkciju(@PathVariable Long id) {
        try {
            portfolioService.obrisiAkciju(id);
            return ResponseEntity.ok().body("{\"poruka\": \"Akcija uspesno obrisana!\"}");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}