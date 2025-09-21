import Entities.Direccion;
import Entities.Persona;
import Entities.Socio;
import Entities.Turno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.sql.Timestamp;

public class Ejercicio2 {
    public static void main(String[] args) {
        Direccion domicilio1=new Direccion("Gorriti", "tandil");
        Persona persona1=new Persona(20, "Tomas", domicilio1);
        Socio socio1=new Socio("vitalicio", persona1);
        Timestamp tim1=new Timestamp(System.currentTimeMillis());
        Turno t1 = new Turno(tim1);
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("tp2");
        EntityManager em=emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(domicilio1);
        em.persist(persona1);
        em.persist(socio1);
        em.persist(t1);
        System.out.println(t1.getJugadores());

    }
}
