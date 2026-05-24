package hr.algebra.library.book.dto;

import java.util.Set;

public record BookUpdateDto (
        String title,
        Set<Long> authorIds
) { }
