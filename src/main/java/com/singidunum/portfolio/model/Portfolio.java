package com.singidunum.portfolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.Map;

@Entity
@Table(name = "portfolio")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "korisnik_id", unique = true)
    private Korisnik korisnik;

    @Column(name = "kes_balans", precision = 15, scale = 2)
    private BigDecimal kesBalans = java.math.BigDecimal.valueOf(100000.00);

    @ElementCollection
    @CollectionTable(
            name = "portfolio_akcije",
            joinColumns = @JoinColumn(name = "portfolio_id")
    )
    @MapKeyJoinColumn(name = "akcija_id")
    @Column(name = "kolicina")
    private Map<Akcija, Integer> akcije;
}