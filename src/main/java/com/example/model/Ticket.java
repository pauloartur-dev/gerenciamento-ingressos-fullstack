package com.example.model;

import jakarta.persistence.Entity; // IMPORTANTE: Verifique se esse import existe
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity // <-- ESSA LINHA É A QUE ESTÁ FALTANDO OU COM ERRO
@Table(name = "ticket")
@Data
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String evento;
    private Double preco;
    private String local;
}