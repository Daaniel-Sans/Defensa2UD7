package dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import modelo.Gimnasio;
import modelo.Socio;

import java.util.List;

public class SocioDAO {
    private EntityManagerFactory emf;

    public SocioDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void insertarSocio(Socio s) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(s);
        em.getTransaction().commit();
        em.close();
    }

    public void actualizar(int id, Socio s) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Socio encontrado = em.find(Socio.class, id);
        if (encontrado != null) {
            encontrado.setNombreCompleto(s.getNombreCompleto());
            encontrado.setEdad(s.getEdad());
            encontrado.setVip(s.isVip());
        }
        em.getTransaction().commit();
        em.close();
    }

    public void eliminar(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Socio encontrado = em.find(Socio.class, id);
        if (encontrado != null) {
            em.remove(encontrado);
        }
        em.getTransaction().commit();
        em.close();
    }

    public void asignarSocio(int idSocio, int idGimnasio) {
        EntityManager em = emf.createEntityManager();
        Socio s = em.find(Socio.class, idSocio);
        Gimnasio g = em.find(Gimnasio.class, idGimnasio);
        if (s != null && g != null) {
            em.getTransaction().begin();
            s.getGimnasios().add(g);
            g.getSocios().add(s);
            em.getTransaction().commit();
        }
        em.close();
    }

    public void desasignar(int idSocio, int idGimnasio) {
        EntityManager em = emf.createEntityManager();
        Socio s = em.find(Socio.class, idSocio);
        Gimnasio g = em.find(Gimnasio.class, idGimnasio);
        if (s != null && g != null) {
            em.getTransaction().begin();
            s.getGimnasios().remove(g);
            g.getSocios().remove(s);
            em.getTransaction().commit();
        }
        em.close();
    }

    public List<Gimnasio> obtenerGimnasios(int id) {
        EntityManager em = emf.createEntityManager();
        Socio s = em.find(Socio.class, id);
        List<Gimnasio> g = s.getGimnasios();
        g.toString();
        em.close();
        return g;
    }

    public double obtenerMediaEdad() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Double> query = em.createQuery("select avg(s.edad) from Socio s", Double.class);
        double media = query.getSingleResult();
        em.close();
        return media;
    }

    public List<Socio> obtenerNoGimnasio() {
        EntityManager em = emf.createEntityManager();
        TypedQuery<Socio> query = em.createQuery("select s from Socio s left join s.gimnasios g group by s having count(g) = 0", Socio.class);
        List<Socio> socios = query.getResultList();
        em.close();
        return socios;
    }
}
