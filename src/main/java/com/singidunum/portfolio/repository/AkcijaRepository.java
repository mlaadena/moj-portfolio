package com.singidunum.portfolio.repository;

import com.singidunum.portfolio.model.Akcija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AkcijaRepository extends JpaRepository<Akcija, Long> {

}