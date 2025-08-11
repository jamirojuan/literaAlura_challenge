package com.alura.literaAlura_challenge.principal;

import com.alura.literaAlura_challenge.dto.AutorDTO;
import com.alura.literaAlura_challenge.dto.LibroDTO;
import com.alura.literaAlura_challenge.model.*;
import com.alura.literaAlura_challenge.service.ConsumoAPI;
import com.alura.literaAlura_challenge.service.ConvierteDatos;
import com.alura.literaAlura_challenge.service.LibroService;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

@Component
public class Principal {
    private final Scanner teclado = new Scanner(System.in);
    private final ConsumoAPI consumoApi = new ConsumoAPI();
    private final String URL_BASE = "https://gutendex.com/books?search=";
    private final ConvierteDatos conversor = new ConvierteDatos();

    private final LibroService servicio;

    public Principal(LibroService servicio){this.servicio = servicio;}

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    
                    1 - Buscar libro por titulo
                    2 - listar libros registrados
                    3 - listar autores registrados
                    4 - listar autores vivos en un determinado año
                    5 - listar libros por idioma

                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = leerOpcionSeguro(teclado, "Ingresa una opción");

            switch (opcion) {
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    autoresVivoEnUnAnioDeterminado();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación, gracias por la visita =]...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }

    }

    private void listarLibrosPorIdioma() {
        System.out.println("Listado de Idiomas para buscar");
        List<String> listarIdiomas= servicio.listarIdiomas();
        IntStream.range(0,listarIdiomas.size()).forEach(i -> System.out.println((i+1) + "-" + listarIdiomas.get(i)));
        System.out.println("Ingrese el idioma");
        String idioma = teclado.nextLine();
        List<Libro> listadoPorIdiomaSeleccionado = servicio.listarLibrosPorIdioma(idioma);
        System.out.println("\nHay "+ listadoPorIdiomaSeleccionado.size() +" títulos en "+ idioma+"\n");
        listadoPorIdiomaSeleccionado.forEach(System.out::println);
        HashMap<String,List<String>> listado = servicio.tablaIdiomaLibro();
        System.out.println("\nAdemás aquí está la lista de los libros por idioma");
        listado.forEach((idio, tit) -> System.out.println("Idioma: "+idio+ " [" + tit.size() +
                "] Titulos: "+tit));

    }

    private void autoresVivoEnUnAnioDeterminado() {
        int anioIngresado = leerOpcionSeguro(teclado,"ingrese año como número entero");
        List<Autor> autoresVivos = servicio.listarAutoresVivos(anioIngresado);
        if (autoresVivos.isEmpty()){
            System.out.println("no se encuentran resultados en ese intervalo");
        } else {
            System.out.println(autoresVivos);
        }
    }

    private void listarAutoresRegistrados() {
        List<Autor> autoresRegistrados = servicio.listarAutores();
        if (autoresRegistrados.isEmpty()){
            System.out.println("no hay autores registrado aún en la base de datos");
        } else {
            System.out.println(autoresRegistrados);
        }
    }

    private void listarLibrosRegistrados() {
        List<Libro> listadoLibrosBD = servicio.listarLibros();
        if (listadoLibrosBD.isEmpty()){
            System.out.println("no hay libros registrado aún en la base de datos");
        } else {
        System.out.println(listadoLibrosBD);
        }
    }

    private void buscarLibroPorTitulo() {
        //primero necesito obtener el primer registro de los datos api
        RespuestaAPI datosAPI = getDatosLibro();
        if (datosAPI == null || datosAPI.getLibros() == null || datosAPI.getLibros().isEmpty()){
            System.out.println("\nno se encontraron resultados\n");
            return;
        }
        DatosLibro primerLibro = datosAPI.getLibros().getFirst();
        List<AutorDTO> autorPrimerLibroDTO =  primerLibro.autores().stream().map(autor -> new AutorDTO(
                autor.getFechaDeFallecimiento(),autor.getFechaDeNacimiento(),autor.getNombre()))
                .collect(Collectors.toList());
        LibroDTO libroDTO = new LibroDTO(primerLibro.idioma(),primerLibro.numeroDeDescargas(),primerLibro.titulo(),
                autorPrimerLibroDTO);
        Libro libroCreado = servicio.crearLibro(libroDTO);
        System.out.println("Guardado\n"+libroCreado.toString());
    }

    private RespuestaAPI getDatosLibro() {
        System.out.println("Escribe el título del libro que deseas buscar");
        var nombreLibro = teclado.nextLine();
        nombreLibro = encoderUrl(nombreLibro);
        System.out.println(URL_BASE + nombreLibro);
        var json = consumoApi.obtenerDatos(URL_BASE + nombreLibro);

        if(json != null){
        System.out.println(json);
            return conversor.obtenerDatos(json, RespuestaAPI.class);
        }
        return null;
    }

    public static int leerOpcionSeguro(Scanner sc, String mensaje){
        while (true){
            System.out.println(mensaje);
            if (sc.hasNextInt()){
                int v = sc.nextInt();
                sc.nextLine();
                return v;
            } else {
                String invalido = sc.next();
                System.out.println(invalido + " No es una opción válida o número valido," +
                        " debes ingresar un número entero");
            }
        }
    }


    public String encoderUrl(String datosIngresados) {
        return URLEncoder.encode(datosIngresados, StandardCharsets.UTF_8);
    }


}
