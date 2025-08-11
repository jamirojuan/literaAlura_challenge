package com.alura.literaAlura_challenge.repository;

import com.alura.literaAlura_challenge.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    boolean existsByTituloAndAutor_Id(String titulo, Long autorId);
    List<Libro> findAll();

    @Query("select l from Libro l join fetch l.autor order by l.titulo ASC")
    List<Libro> findAllWithAutorAsc();
    @Query("select distinct l.idioma from Libro l")
    List<String> findAllByDistinctIdioma();
    @Query("Select l FROM Libro l join fetch l.autor where l.idioma = :idioma order by l.titulo ASC ")
    List<Libro> findByIdioma(String idioma);

}
