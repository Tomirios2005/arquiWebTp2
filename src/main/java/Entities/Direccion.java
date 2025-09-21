package Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column
    private String calle;
    @Column
    private String Ciudad;
    @OneToMany(mappedBy = "domicilio", fetch = FetchType.LAZY)
    private List<Persona> personas;

    public Direccion(String calle, String ciudad) {
        this.calle = calle;
        Ciudad = ciudad;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCiudad() {
        return Ciudad;
    }

    public void setCiudad(String ciudad) {
        Ciudad = ciudad;
    }

    public int getId() {
        return id;
    }

    public List<Persona> getPersonas() {
        return personas;
    }

}
