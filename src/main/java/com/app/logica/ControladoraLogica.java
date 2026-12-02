package com.app.logica;

import com.app.persistencia.ControladoraPersistencia;
import java.util.Date;
import java.util.List;

public class ControladoraLogica {

    private ControladoraPersistencia controlPersis = new ControladoraPersistencia();

    // ----- ARTISTA -----
    public void crearArtista(Artista art) throws Exception {
        if (art.getNombre() == null || art.getNombre().trim().isEmpty()) {
            throw new Exception("El artista debe tener un nombre.");
        }
        if (art.getGeneroMusical() == null || art.getGeneroMusical().trim().isEmpty()) {
            throw new Exception("El artista debe tener un género musical.");
        }
        if (art.getEdad() <= 0) {
            throw new Exception("La edad del artista debe ser mayor a 0.");
        }
        if (art.getNacionalidad() == null || art.getNacionalidad().trim().isEmpty()) {
            throw new Exception("El artista debe tener una nacionalidad.");
        }
        if (art.getFechaNacimiento() == null) {
            throw new Exception("La fecha de nacimiento no puede ser nula.");
        }
        if (art.getFechaNacimiento().after(new Date())) {
            throw new Exception("La fecha de nacimiento no puede ser futura.");
        }

        controlPersis.crearArtista(art);
    }

    public Artista buscarUnArtista(int id) {
        return controlPersis.buscarArtista(id);
    }

    public List<Artista> listarArtistas() {
        return controlPersis.buscarTodosLosArtistas();
    }

    // ----- CANCIÓN -----
    public void crearCancion(Cancion can) throws Exception {
        if (can.getTitulo() == null || can.getTitulo().trim().isEmpty()) {
            throw new Exception("La canción debe tener un título.");
        }
        if (can.getDuracion() <= 0) {
            throw new Exception("La duración debe ser mayor a 0 segundos.");
        }
        if (can.getAnio() < 1900) {
            throw new Exception("El año de la canción debe ser válido.");
        }

        controlPersis.crearCancion(can);
    }

    public Cancion buscarUnaCancion(int id) {
        return controlPersis.buscarCancion(id);
    }

    public List<Cancion> listarCanciones() {
        return controlPersis.buscarTodasLasCanciones();
    }
}