package hr.algebra.library.book.dto;

import java.util.Set;

public record BookCreationDto(
        String title,
        String isbn,
        Set<Long> authorIds
) { }
