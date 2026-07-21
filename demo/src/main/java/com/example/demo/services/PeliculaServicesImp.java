package com.example.demo.services;

import com.example.demo.entidad.Pelicula;
import com.example.demo.repositories.PeliculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PeliculaServicesImp implements IPeliculaServices {

    private final PeliculaRepository peliculaRepository;

    public PeliculaServicesImp(PeliculaRepository peliculaRepository) {
        this.peliculaRepository = peliculaRepository;
    }

    @Override
    public List<Pelicula> ListarPeliculas(){
        return peliculaRepository.findAll();
    }

    @Override
    public Pelicula insertarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    @Override
    public Pelicula actualizarPelicula(Integer id, Pelicula pelicula) {
        Pelicula peliculaActual = peliculaRepository.findById(id).orElse(null);

        if (peliculaActual != null){
            peliculaActual.setNombrePelicula(pelicula.getNombrePelicula());
            peliculaActual.setDisponible(pelicula.getDisponible());
            return peliculaRepository.save(peliculaActual);
        }
        return null;
    }

    @Override
    public void eliminarPelicula(Integer id) {
        peliculaRepository.deleteById(id);
    }
}