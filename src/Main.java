import dao.GimnasioDAO;
import dao.SocioDAO;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import modelo.Gimnasio;
import modelo.Socio;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("pruebas.odb");
        GimnasioDAO gDao = new GimnasioDAO(emf);
        SocioDAO sDao = new SocioDAO(emf);
        // Gimnasio g = new Gimnasio("Pepito Mazao", "Sevilla", 30.99);
        // gDao.insertarGimnasio(g);
        // gDao.actualizar(21, "Pepito Fitness", "Alicante", 49.99);
        // gDao.eliminar(21);
        // System.out.println(gDao.getSocios(6));
        // System.out.println(gDao.getNumSocios());
        // System.out.println(gDao.obtenerMenos10());
        // System.out.println(gDao.obtenerCaros());
        // System.out.println(gDao.obtenerBaratoCiudad("Sevilla"));
        // sDao.insertarSocio(new Socio("Pepito Fuertes", 62, true));
        // sDao.actualizar(22, new Socio("Ricardio Pérex", 18, true));
        // sDao.eliminar(22);
        // sDao.asignarSocio(11, 1);
        // sDao.desasignar(11, 1);
        // System.out.println(sDao.obtenerGimnasios(15));
        // System.out.println(sDao.obtenerMediaEdad());
        System.out.println(sDao.obtenerNoGimnasio());
        emf.close();
    }
}