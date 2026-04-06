package com.gym.gimnasio.models;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Tbl_clases_membresia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClaseMembresia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "Id_clase")
    private Clase clase;

    @ManyToOne
    @JoinColumn(name = "Id_membresia")
    private Membresia membresia;

    private Boolean habilitado;
    private LocalDateTime fechaAlta;
    private LocalDateTime fechaBaja;
}
