package com.auth.receita.model;

import lombok.Data;

@Data
public class ContribuinteInput {
    private String cpf;
    private String nome;
    private Double renda;
}