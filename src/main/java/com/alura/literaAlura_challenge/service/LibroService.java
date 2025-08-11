package com.alura.literaAlura_challenge.service;

import com.alura.literaAlura_challenge.dto.AutorDTO;
import com.alura.literaAlura_challenge.dto.LibroDTO;
import com.alura.literaAlura_challenge.model.Autor;
import com.alura.literaAlura_challenge.model.Libro;
import com.alura.literaAlura_challenge.repository.AutorRepository;
import com.alura.literaAlura_challenge.repository.LibroRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public LibroService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public Libro crearLibro(LibroDTO datosLibro){

        if (datosLibro == null) {
            System.out.println("No se encontró el libro");
            return null;
        }
        Autor autor;
        if(datosLibro.autores() == null  || datosLibro.autores().isEmpty()){
            autor = autorRepository.findByNombre("Autor desconocido");
            if(autor == null){
                autor = new Autor(
                        null,
                        1900,
                        "Autor desconocido"
                );
                autor = autorRepository.save(autor);
            }
        } else {
        // obtener el primer autor de la lista
        AutorDTO autorDTO = datosLibro.autores().getFirst();
        //busca el autor en la base de datos, hay que ver como se obtiene solo el nombre del autor y la consulta jpa like
         autor = autorRepository.findByNombre(autorDTO.nombre());

        //si no existe el autor en la DB se crea, hay que revisar cómo obtener los datos de Json si corresponde
        if(autor == null){
            autor = new Autor(autorDTO.fechaDeFallecimiento(), autorDTO.fechaDeNacimiento(),
                    autorDTO.nombre()
            );

            autor = autorRepository.save(autor);
        }
        }

        // crea el libro y le asigna el autor (hay que cambiar el autor por el id o en su defecto poner el nombre del autor
        // no creo que funcione con el nombre del autor, al registrado en la tabla libros, se deberá registrar el id creo

        String titulo = datosLibro.titulo().trim();
        if(libroRepository.existsByTituloAndAutor_Id(titulo, autor.getId())){
            System.out.println("ya se encuentra el titulo de este autor: ");
            Libro libro = new Libro(datosLibro);
            libro.setAutor(autor);
            return libro;
        } else {
            Libro libro = new Libro(datosLibro);
            libro.setAutor(autor);
            //guarda el libro en la db.
            return libroRepository.save(libro);
        }

        }

    public List<Libro> listarLibros() {
        return libroRepository.findAllWithAutorAsc();
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAllWithLibroAsc();
    }

    public List<Autor> listarAutoresVivos(int edad) {
        return autorRepository.findAllByFechaDeNacimientoLessThanEqualAndFechaDeFallecimientoGreaterThanEqual(edad,edad);
    }

    public HashMap<String, List<String>> tablaIdiomaLibro(){
        HashMap<String, List<String>> tabla = new HashMap<>();
        List<String> listadoIdiomas = listarIdiomas();
        for (String idioma : listadoIdiomas){
            tabla.put(idioma,listarLibrosPorIdioma(idioma).stream().map(Libro::getTitulo)
                    .collect(Collectors.toList()));
        }
        return tabla;
    }

    public List<String> listarIdiomas() {
        return  libroRepository.findAllByDistinctIdioma();
    }

    public List<Libro> listarLibrosPorIdioma(String idioma){
        return libroRepository.findByIdioma(idioma);
    }
}
