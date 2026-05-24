package hr.algebra.library.book;

import hr.algebra.library.book.dto.BookCreationDto;
import hr.algebra.library.book.dto.BookResponseDto;
import hr.algebra.library.book.dto.BookUpdateDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;

    public BookController(BookService bookService) {
        this.service = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponseDto> create(
            @RequestBody BookCreationDto creationDto,
            UriComponentsBuilder uriBuilder) {

        BookResponseDto book = service.create(creationDto);

        URI location = uriBuilder
                .path("api/books/{id}")
                .buildAndExpand(book.id())
                .toUri();

        return ResponseEntity.created(location).body(book);
    }

    @GetMapping
    public ResponseEntity<List<BookResponseDto>> findAll() {
        List<BookResponseDto> books = service.getAll();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> findById(@PathVariable Long id) {
        BookResponseDto book = service.getById(id);
        return ResponseEntity.ok(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> update(
            @PathVariable Long id,
            @RequestBody BookUpdateDto bookUpdateDto) {

        BookResponseDto updatedBook = service.update(id, bookUpdateDto);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("{bookId}/authors/{authorId}")
    public ResponseEntity<Void> addAuthor(
            @PathVariable Long bookId,
            @PathVariable Long authorId) {

        service.addAuthorToBook(bookId, authorId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("{bookId}/authors/{authorId}")
    public ResponseEntity<Void> removeAuthor(
            @PathVariable Long bookId,
            @PathVariable Long authorId) {

        service.removeAuthorFromBook(bookId, authorId);
        return ResponseEntity.noContent().build();
    }
}
