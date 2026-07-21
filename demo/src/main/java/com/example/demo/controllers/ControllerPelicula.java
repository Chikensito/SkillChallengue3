package com.example.demo.controllers;

import com.example.demo.entidad.Pelicula;
import com.example.demo.services.IPeliculaServices;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/shop")
public class ControllerPelicula {
    private final IPeliculaServices peliculaServices;

    public ControllerPelicula(IPeliculaServices peliculaServices) {
        this.peliculaServices = peliculaServices;
    }

@GetMapping("/pelicula")
    public List<Pelicula> obtenerListaPeliculas() {
        return peliculaServices.ListarPeliculas();
    }

@PostMapping("/pelicula")
    public Pelicula insertarPelicula(@RequestBody Pelicula pelicula) {
        return peliculaServices.insertarPelicula(pelicula);
    }

@PutMapping("/pelicula/{id}")
    public Pelicula actualizarCliente(Integer id, @RequestBody Pelicula pelicula) {
        return peliculaServices.actualizarPelicula(id, pelicula);
    }

@DeleteMapping("/pelicula/{id}")
    public void eliminarPelicula(@PathVariable Integer id) {
        peliculaServices.eliminarPelicula(id);
    }
}