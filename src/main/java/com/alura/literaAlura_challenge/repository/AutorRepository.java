package com.alura.literaAlura_challenge.repository;

import com.alura.literaAlura_challenge.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    //métodos para buscar autores pueden ir aquí


    Autor findByNombre(String nombre);

    @Query("select a from Autor a join fetch a.libros order by a.nombre ASC")
    List<Autor> findAllWithLibroAsc();

    List<Autor> findAllByFechaDeNacimientoLessThanEqualAndFechaDeFallecimientoGreaterThanEqual(int edad,int edad1);

}
