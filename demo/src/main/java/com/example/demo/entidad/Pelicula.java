package com.example.demo.entidad;

import jakarta.persistence.*;

@Entity
@Table(name = "pelicula")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPelicula;
    private Integer nombrePelicula;
    private Integer disponible;


    public Integer getIdPelicula() {
        return idPelicula;
    }

    public void setIdPelicula(Integer idPelicula) {
        this.idPelicula = idPelicula;
    }

    public Integer getNombrePelicula() {
        return nombrePelicula;
    }

    public void setNombrePelicula(Integer nombrePelicula) {
        this.nombrePelicula = nombrePelicula;
    }

    public Integer getDisponible() {
        return disponible;
    }

    public void setDisponible(Integer disponible) {
        this.disponible = disponible;
    }
}
