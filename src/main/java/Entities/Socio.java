package Entities;

import jakarta.persistence.*;

@Entity
public class Socio {
    @Id
    private int id;
    @Column
    private String tipo;
    @OneToOne(cascade = CascadeType.ALL)
    @MapsId
    private Persona persona;

    public Socio(String tipo, Persona persona) {
        this.tipo = tipo;
        this.persona = persona;
    }
    public Socio() {
        super();
    }

    public int getId() {
        return id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Persona getPersona() {
        return persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
}
