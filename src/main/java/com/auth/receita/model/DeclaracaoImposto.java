package com.auth.receita.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class DeclaracaoImposto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cpf;
    private Double impostoDevido;
    private String status;

    public DeclaracaoImposto(String cpf, Double impostoDevido, String status) {
        this.cpf = cpf;
        this.impostoDevido = impostoDevido;
        this.status = status;
    }
}