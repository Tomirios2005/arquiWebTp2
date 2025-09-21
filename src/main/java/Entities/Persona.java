package Entities;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column
    private int anios;
    @Column
    private String nombre;
    @ManyToOne
    private Direccion domicilio;
    @ManyToMany(mappedBy = "jugadores")
    private List<Turno>turnos;

    public Persona(int anios, String nombre, Direccion domicilio) {
        this.anios = anios;
        this.nombre = nombre;
        this.domicilio = domicilio;
    }

    public Persona() {
        super();
    }

    public int getId() {
        return id;
    }


    public int getAnios() {
        return anios;
    }

    public void setAnios(int anios) {
        this.anios = anios;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Direccion getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(Direccion domicilio) {
        this.domicilio = domicilio;
    }
}
