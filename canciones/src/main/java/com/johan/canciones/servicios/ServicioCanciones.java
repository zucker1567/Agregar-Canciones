package com.johan.canciones.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.johan.canciones.modelos.Cancion;
import com.johan.canciones.repositorios.RepositorioCanciones;

@Service
public class ServicioCanciones {
    @Autowired
    private final  RepositorioCanciones repositorioCanciones;

    public ServicioCanciones(RepositorioCanciones repositorioCanciones){
        this.repositorioCanciones = repositorioCanciones;
    }


    //metodos
    public List<Cancion> obtenerTodasLasCanciones(){
        return this.repositorioCanciones.findAll();
    }


    public Cancion obtenerCancionPorId(Long id){
    return repositorioCanciones.findById(id).orElse(null);
    }

    public Cancion agregarCancion(Cancion nuevCancion){
        return this.repositorioCanciones.save(nuevCancion);
    }
}
