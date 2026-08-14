package com.educa.academico.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_fatura")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Fatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long responsavelId;
    private Long alunoId;

    private BigDecimal valor;
    private LocalDate dataVencimento;

    @Column(nullable = false)
    private String status; // PENDENTE, PAGO, ATRASADO
}