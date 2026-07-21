package com.example.demo.services;

import com.example.demo.entidad.Pelicula;

import java.util.List;

public interface IPeliculaServices {

    List<Pelicula>ListarPeliculas();

    Pelicula insertarPelicula(Pelicula pelicula);

    Pelicula actualizarPelicula(Integer id,Pelicula pelicula);

    void eliminarPelicula(Integer id);
}
