package com.felipe.servicos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "prestadores")
public class Prestador extends Pessoa {

    private String servico;
    private String cidade;

    private float precoBase;

}
