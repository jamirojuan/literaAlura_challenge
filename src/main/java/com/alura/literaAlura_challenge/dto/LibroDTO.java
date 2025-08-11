package com.alura.literaAlura_challenge.dto;


import java.util.List;

public record LibroDTO(
        List<String> idioma,
        Integer numeroDeDescargas,
        String titulo,
        List<AutorDTO> autores
) {
}
