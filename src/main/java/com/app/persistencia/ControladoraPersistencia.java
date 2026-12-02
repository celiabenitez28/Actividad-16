package com.app.persistencia;

import com.app.logica.Artista;
import com.app.logica.Cancion;
import java.util.List;

public class ControladoraPersistencia {

    private ArtistaJpaController artistaJpa = new ArtistaJpaController();
    private CancionJpaController cancionJpa = new CancionJpaController();

    // ARTISTA
    public Artista buscarArtista(int id) {
        return artistaJpa.buscarUno(id);
    }

    public List<Artista> buscarTodosLosArtistas() {
        return artistaJpa.buscarTodos();
    }

    public void crearArtista(Artista art) {
        artistaJpa.crear(art);
    }

    // CANCIÓN
    public Cancion buscarCancion(int id) {
        return cancionJpa.buscarUno(id);
    }

    public List<Cancion> buscarTodasLasCanciones() {
        return cancionJpa.buscarTodos();
    }

    public void crearCancion(Cancion canc) {
        cancionJpa.crear(canc);
    }
}