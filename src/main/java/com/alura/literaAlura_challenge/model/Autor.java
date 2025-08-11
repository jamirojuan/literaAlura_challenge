package com.alura.literaAlura_challenge.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import jakarta.persistence.*;

import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")

public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JsonAlias("death_year")
    private Integer fechaDeFallecimiento;
    @JsonAlias("birth_year")
    private Integer fechaDeNacimiento;
    @JsonAlias("name")
    @Column(unique = true, nullable = false)
    private String nombre;
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Libro> libros;

    public Autor() {
    }

    public Autor(Integer fechaDeFallecimiento, Integer fechaDeNacimiento, String nombre) {
        this.fechaDeFallecimiento = fechaDeFallecimiento;
        this.fechaDeNacimiento = fechaDeNacimiento;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getFechaDeFallecimiento() {
        return fechaDeFallecimiento;
    }

    public void setFechaDeFallecimiento(Integer fechaDeFallecimiento) {
        this.fechaDeFallecimiento = fechaDeFallecimiento;
    }

    public Integer getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public void setFechaDeNacimiento(Integer fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }


    @Override
    public String toString() {
        String librosString = java.util.stream.IntStream.range(0,libros.size())
                .mapToObj(i->(i+1) + ". "+ String.valueOf(libros.get(i).getTitulo()))
                .collect(Collectors.joining(", \n"));
        librosString = "[" +librosString +"]";

        return "---------AUTOR-----------\n\r" +
                "Nombre = " + nombre + "\n" +
                "Fecha de Nacimiento.  = " + fechaDeNacimiento +"\n"+
                "Fecha de Fallecimiento= " + fechaDeFallecimiento +"\n"+
                "Libros = "+"\n" + librosString +"\n";
    }
}
