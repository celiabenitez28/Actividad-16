package com.app.persistencia;

import com.app.logica.Cancion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class CancionJpaController {
	
	
	private EntityManagerFactory emf = null;

	public CancionJpaController() {
		emf = Persistence.createEntityManagerFactory("ejemplojpa");
	}

	public EntityManager getEntityManager() {
		return emf.createEntityManager();
	}

	
	public void crear(Cancion canc) {
		EntityManager em = null;
		try {
			em = getEntityManager();
			em.getTransaction().begin();
			em.persist(canc);
			em.getTransaction().commit();
		} finally {
			// Cerramos la conexión si estaba abierta
			if (em != null) {
				em.close();
			}
		}
	} 

	// Sirve para buscar solo una canción por su id
	public Cancion buscarUno(int id) {
		EntityManager em = getEntityManager();
		try {
			return em.find(Cancion.class, id);
		} finally {
			em.close(); // Siempre cerramos la conexión al terminar la lectura
		}
	}

	// Busca a todos, devuelve una lista de canciones
	public List<Cancion> buscarTodos() {
		EntityManager em = getEntityManager();
		try {
			return em.createQuery("SELECT c FROM Cancion c", Cancion.class)
					.getResultList();
		} finally {
			em.close();
		}
	}
}