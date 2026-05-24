package hr.algebra.library.book.dto;

import hr.algebra.library.author.dto.AuthorReponseDto;

import java.util.Set;

public record BookResponseDto(
    Long id,
    String title,
    String isbn,
    Set<AuthorReponseDto> authors
) { }
