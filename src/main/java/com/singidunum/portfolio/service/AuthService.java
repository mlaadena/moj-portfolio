package com.singidunum.portfolio.service;

import com.singidunum.portfolio.dto.AuthRequest;
import com.singidunum.portfolio.model.Korisnik;
import com.singidunum.portfolio.model.Portfolio;
import com.singidunum.portfolio.repository.KorisnikRepository;
import com.singidunum.portfolio.repository.PortfolioRepository;
import com.singidunum.portfolio.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final KorisnikRepository korisnikRepository;
    private final PortfolioRepository portfolioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(KorisnikRepository korisnikRepository, PortfolioRepository portfolioRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.korisnikRepository = korisnikRepository;
        this.portfolioRepository = portfolioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public Map<String, String> registracija(AuthRequest request) {
        if (korisnikRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Korisnik sa ovim email-om već postoji!");
        }

        Korisnik noviKorisnik = new Korisnik();
        noviKorisnik.setIme(request.getIme());
        noviKorisnik.setEmail(request.getEmail());
        noviKorisnik.setLozinka(passwordEncoder.encode(request.getLozinka()));
        noviKorisnik.setRola("ROLE_USER");

        Korisnik sacuvaniKorisnik = korisnikRepository.save(noviKorisnik);

        Portfolio noviPortfolio = new Portfolio();
        noviPortfolio.setKorisnik(sacuvaniKorisnik);
        noviPortfolio.setKesBalans(BigDecimal.valueOf(50000));
        noviPortfolio.setAkcije(new HashMap<>());

        portfolioRepository.save(noviPortfolio);

        String token = jwtUtil.generisiToken(sacuvaniKorisnik.getId(), sacuvaniKorisnik.getEmail(), sacuvaniKorisnik.getRola());
        String refreshToken = jwtUtil.generisiRefreshToken(sacuvaniKorisnik.getId(), sacuvaniKorisnik.getEmail());

        Map<String, String> odgovor = new HashMap<>();
        odgovor.put("token", token);
        odgovor.put("refreshToken", refreshToken);
        return odgovor;
    }

    public Map<String, String> login(AuthRequest request) {
        Korisnik korisnik = korisnikRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen!"));

        if (!passwordEncoder.matches(request.getLozinka(), korisnik.getLozinka())) {
            throw new RuntimeException("Pogrešna lozinka!");
        }

        String token = jwtUtil.generisiToken(korisnik.getId(), korisnik.getEmail(), korisnik.getRola());
        String refreshToken = jwtUtil.generisiRefreshToken(korisnik.getId(), korisnik.getEmail());

        Map<String, String> odgovor = new HashMap<>();
        odgovor.put("token", token);
        odgovor.put("refreshToken", refreshToken);
        return odgovor;
    }

    public Map<String, String> osveziToken(String refreshToken) {
        if (jwtUtil.daLiJeTokenIstekao(refreshToken)) {
            throw new RuntimeException("Refresh token je istekao, ulogujte se ponovo!");
        }

        String email = jwtUtil.izvuciEmail(refreshToken);
        Korisnik korisnik = korisnikRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Korisnik nije pronađen!"));

        String noviToken = jwtUtil.generisiToken(korisnik.getId(), korisnik.getEmail(), korisnik.getRola());
        String noviRefreshToken = jwtUtil.generisiRefreshToken(korisnik.getId(), korisnik.getEmail());

        Map<String, String> odgovor = new HashMap<>();
        odgovor.put("token", noviToken);
        odgovor.put("refreshToken", noviRefreshToken);
        return odgovor;
    }
}