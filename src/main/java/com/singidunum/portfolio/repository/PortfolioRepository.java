package com.singidunum.portfolio.repository;

import com.singidunum.portfolio.model.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    @Query("SELECT p FROM Portfolio p WHERE p.korisnik.id = :korisnikId")
    Optional<Portfolio> findByKorisnikId(@Param("korisnikId") Long korisnikId);
}