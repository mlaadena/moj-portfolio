package com.singidunum.portfolio.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "akcije")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Akcija {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 10)
    private String tiker; // npr. AAPL, NVDA

    @Column(name = "pun_naziv", nullable = false, length = 100)
    private String punNaziv;

    @Column(name = "trenutna_cena", nullable = false, precision = 10, scale = 2)
    private BigDecimal trenutnaCena;

    // @ManyToOne relacija: Mnogo akcija može pripadati jednoj kategoriji
    // JoinColumn spaja ovo polje sa id-jem iz tabele kategorije
    @ManyToOne
    @JoinColumn(name = "kategorija_id")
    private Kategorija kategorija;
}