package com.gym.gimnasio.models;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Tbl_Personas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPersona;

    private String nombre;
    private String primerApellido;
    private String segundoApellido;

    private LocalDate fechaNacimiento;
    private String telefono;

    @Column(unique = true)
    private String correo;

    private Boolean habilitado;
    private LocalDateTime fechaAlta;
    private LocalDateTime fechaBaja;

    
}
