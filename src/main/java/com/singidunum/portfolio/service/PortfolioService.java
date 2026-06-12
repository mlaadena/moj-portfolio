package com.singidunum.portfolio.service;

import com.singidunum.portfolio.model.Akcija;
import com.singidunum.portfolio.model.Korisnik;
import com.singidunum.portfolio.model.Portfolio;
import com.singidunum.portfolio.repository.AkcijaRepository;
import com.singidunum.portfolio.repository.PortfolioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

@Service
public class PortfolioService {

    private final PortfolioRepository portfolioRepository;
    private final AkcijaRepository akcijaRepository;

    public PortfolioService(PortfolioRepository portfolioRepository, AkcijaRepository akcijaRepository) {
        this.portfolioRepository = portfolioRepository;
        this.akcijaRepository = akcijaRepository;
    }

    @Transactional
    public Portfolio getPortfolioByKorisnik(Long korisnikId) {
        return portfolioRepository.findByKorisnikId(korisnikId)
                .orElseGet(() -> {
                    Portfolio noviPortfolio = new Portfolio();

                    Korisnik privremeniKorisnik = new Korisnik();
                    privremeniKorisnik.setId(korisnikId);

                    noviPortfolio.setKorisnik(privremeniKorisnik);
                    noviPortfolio.setKesBalans(BigDecimal.valueOf(50000.00));
                    noviPortfolio.setAkcije(new HashMap<>());

                    return portfolioRepository.save(noviPortfolio);
                });
    }

    public List<Akcija> getSveAkcije() {
        return akcijaRepository.findAll();
    }

    @Transactional
    public Portfolio kupiAkciju(Long korisnikId, Long akcijaId, Integer kolicina) {
        if (kolicina <= 0) {
            throw new IllegalArgumentException("Količina mora biti veća od 0!");
        }

        Portfolio portfolio = getPortfolioByKorisnik(korisnikId);
        Akcija akcija = akcijaRepository.findById(akcijaId)
                .orElseThrow(() -> new RuntimeException("Akcija sa ovim ID-jem ne postoji!"));

        BigDecimal ukupnaCena = akcija.getTrenutnaCena().multiply(BigDecimal.valueOf(kolicina));

        if (portfolio.getKesBalans().compareTo(ukupnaCena) < 0) {
            throw new RuntimeException("Nemate dovoljno novca na računu za ovu transakciju!");
        }

        portfolio.setKesBalans(portfolio.getKesBalans().subtract(ukupnaCena));

        if (portfolio.getAkcije() == null) {
            portfolio.setAkcije(new HashMap<>());
        }

        int trenutnaKolicina = portfolio.getAkcije().getOrDefault(akcija, 0);
        portfolio.getAkcije().put(akcija, trenutnaKolicina + kolicina);

        return portfolioRepository.save(portfolio);
    }

    @Transactional
    public Portfolio prodajAkciju(Long korisnikId, Long akcijaId, Integer kolicina) {
        if (kolicina <= 0) {
            throw new IllegalArgumentException("Količina mora biti veća od 0!");
        }

        Portfolio portfolio = getPortfolioByKorisnik(korisnikId);
        Akcija akcija = akcijaRepository.findById(akcijaId)
                .orElseThrow(() -> new RuntimeException("Akcija sa ovim ID-jem ne postoji!"));

        if (portfolio.getAkcije() == null || !portfolio.getAkcije().containsKey(akcija)) {
            throw new RuntimeException("Nemate ovu akciju u svom portfoliu!");
        }

        int trenutnaKolicina = portfolio.getAkcije().get(akcija);
        if (trenutnaKolicina < kolicina) {
            throw new RuntimeException("Nemate dovoljno akcija za prodaju!");
        }

        BigDecimal zarada = akcija.getTrenutnaCena().multiply(BigDecimal.valueOf(kolicina));
        portfolio.setKesBalans(portfolio.getKesBalans().add(zarada));

        if (trenutnaKolicina == kolicina) {
            portfolio.getAkcije().remove(akcija);
        } else {
            portfolio.getAkcije().put(akcija, trenutnaKolicina - kolicina);
        }

        return portfolioRepository.save(portfolio);
    }

    @Transactional
    public Akcija dodajAkciju(Akcija akcija) {
        return akcijaRepository.save(akcija);
    }

    @Transactional
    public Akcija izmeniAkciju(Long id, Akcija izmenjenaAkcija) {
        return akcijaRepository.findById(id)
                .map(akcija -> {
                    akcija.setTiker(izmenjenaAkcija.getTiker());
                    akcija.setPunNaziv(izmenjenaAkcija.getPunNaziv());
                    akcija.setTrenutnaCena(izmenjenaAkcija.getTrenutnaCena());
                    return akcijaRepository.save(akcija);
                })
                .orElseThrow(() -> new RuntimeException("Akcija nije pronadjena"));
    }

    @Transactional
    public void obrisiAkciju(Long id) {
        if (!akcijaRepository.existsById(id)) {
            throw new RuntimeException("Akcija nije pronadjena");
        }
        akcijaRepository.deleteById(id);
    }
}