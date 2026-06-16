package com.its.prodottodberror.entity;

import jakarta.persistence.*;
import jdk.jshell.Snippet;
import lombok.*;

@Builder
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Prodotto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String prezzo;

    // CAMPI SENSIBILI DA NASCONDERE AL CLIENT
    private Double costoAcquisto;
    private String codiceFiscaleFornitore;



}
