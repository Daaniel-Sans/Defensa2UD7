package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Gimnasio;
import modelo.Socio;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GimnasioDAO {
    private EntityManagerFactory emf;

    public GimnasioDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarGimnasio(Gimnasio g) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(g);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizar(int id, String nombre, String ciudad, double cuotaMensual) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Gimnasio g = em.find(Gimnasio.class, id);
        if (g != null) {
            g.setNombre(nombre);
            g.setCiudad(ciudad);
            g.setCuotaMensual(cuotaMensual);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Gimnasio g = em.find(Gimnasio.class, id);
        if (g != null) {
            em.remove(g);
        }
        em.getTransaction().commit();
        em.close();
    }

    public List<Socio> getSocios(int id) {
        EntityManager em = emf.createEntityManager();
        // Opción A
        // TypedQuery<Socio> query = em.createQuery("select g.socios from Gimnasio g where g.id = :id", Socio.class);
        // query.setParameter("id", id);
        // List<Socio> socios = query.getResultList();
        // return socios;
        // Opción B
        Gimnasio g = em.find(Gimnasio.class, id);
        return g.getSocios();
    }

    public Map<String, Long> getNumSocios() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Object[]> query = em.createQuery("select g.nombre, count(s) from Gimnasio g left join g.socios s group by g.nombre", Object[].class);
        Map<String, Long> lista = new HashMap<>();
        for (Object[] obj : query.getResultList()) {
            String g = (String) obj[0];
            Long c = (Long) obj[1];
            lista.put(g, c);
        }
        em.close();
        return lista;
    }

    public List<Gimnasio> obtenerMenos10() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gimnasio> query = em.createQuery("select g from Gimnasio g where size(g.socios) < 10", Gimnasio.class);
        List<Gimnasio> lista = query.getResultList();
        em.close();
        return lista;
    }

    public List<Gimnasio> obtenerCaros() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gimnasio> query = em.createQuery("select g from Gimnasio g order by g.cuotaMensual desc", Gimnasio.class);
        query.setMaxResults(5);
        List<Gimnasio> lista = query.getResultList();
        em.close();
        return lista;
    }

    public Gimnasio obtenerBaratoCiudad(String ciudad) {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Gimnasio> query = em.createQuery("select g from Gimnasio g where g.ciudad = :ciudad order by g.cuotaMensual asc", Gimnasio.class);
        query.setParameter("ciudad", ciudad);
        query.setMaxResults(1);
        Gimnasio g = query.getSingleResult();
        em.close();
        return g;
    }
}
