package hr.algebra.library.author.dto;

public record AuthorCreationDto(
        String firstName,
        String lastName,
        String isni
) { }
