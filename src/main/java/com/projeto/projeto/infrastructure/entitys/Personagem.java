package com.projeto.projeto.infrastructure.entitys;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Entity
@Table(name = "personagens")
@Data
@NoArgsConstructor
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campos principais
    private String nome;
    private Integer idade;
    private String classe;

    // ESTATÍSTICAS ADICIONADAS
    private Integer vida; // Novo campo
    private Integer sanidade; // Novo campo
    private Integer nex;
    private Integer defesa;
    private Integer pontos_experiencia;

    // Atributos (FOR, AGI, INT, PRE, VIG)
    @ElementCollection
    private Map<String, Integer> atributos;
}