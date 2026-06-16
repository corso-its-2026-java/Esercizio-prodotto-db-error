package com.its.prodottodberror.dto;


import jdk.jshell.Snippet;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProdottoDTO {
    private Long id;
    private String nome;
    private String prezzo;


    public static Snippet builder() {
        return null;
    }
}