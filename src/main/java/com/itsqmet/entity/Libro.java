package com.itsqmet.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data //crea los getter y setters
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Libro {

    /*PK*/
    @Id
    /*AUTOINCREMENT*/
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Size(min = 5, max = 30)
    private String titulo;

    @NotNull
    @Pattern(regexp = "^(?=(?:[^0-9]*[0-9]){10}(?:(?:[^0-9]*[0-9]){3})?$)[\\d-]+$")
    private String isbn;

    @Size(min = 10, max = 20)
    private String descripcion;

    @Min(value = 1)
    @Max(value = 400)
    private int stock;

    /*@AssertTrue
    private boolean condiciones;

    @DateTimeFormat(pattern = "yyyy-mm-dd")
    private Date fechaPublicacion;*/

    //CONSTRUCTOR CON Y SIN ARGUMENTOS
    //GETTERS Y SETTERS

}
