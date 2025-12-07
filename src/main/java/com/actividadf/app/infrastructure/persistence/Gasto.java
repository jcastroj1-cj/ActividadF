package com.actividadf.app.infrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Gasto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fecha;
    private double valorTotalSinIVA;
    private double ivaTotal;
    private double valorTotalConIVA;
    private String nombreUsuario;
    private String lugar;
    private String descripcion;
}
