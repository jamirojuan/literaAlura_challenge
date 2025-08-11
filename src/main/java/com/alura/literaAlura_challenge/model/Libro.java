package com.alura.literaAlura_challenge.model;

import com.alura.literaAlura_challenge.dto.LibroDTO;
import jakarta.persistence.*;


@Entity
@Table(name = "libros",
uniqueConstraints = @UniqueConstraint(
        name =  "uk_libros_titulo_autor_ci",
        columnNames = {"titulo","autor_id"}
))
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String idioma;
    private Integer numeroDeDescargas;
    @Column(nullable = false)
    private String titulo;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "autor_id", nullable = false, foreignKey = @ForeignKey(name = "fk_libro_autor"))
    private Autor autor;

    //Contructor generico para usar en la query (lo necesita)
    public Libro(){}


    public void setId(Long id) {
        this.id = id;
    }

    public Integer getNumeroDeDescargas() {
        return numeroDeDescargas;
    }

    public void setNumeroDeDescargas(Integer numeroDeDescargas) {
        this.numeroDeDescargas = numeroDeDescargas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {

        return "-------LIBRO--------\n\r" +
                " Titulo = " + titulo +"\n"+
                " Autor. = " + autor.getNombre() + "\n"+
                " Idioma = " + idioma + "\n"+
                " Numero de descargas = " + numeroDeDescargas + "\n"+
                "--------------------\n\r";
    }

    public Libro(LibroDTO datosLibro) {
        this.idioma = datosLibro.idioma().getFirst();
        this.numeroDeDescargas = datosLibro.numeroDeDescargas();
        this.titulo = datosLibro.titulo();
        //this.autor = datosLibro.autores().getFirst();
    }
}
