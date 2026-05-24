package hr.algebra.library.author;

import hr.algebra.library.author.dto.AuthorCreationDto;
import hr.algebra.library.author.dto.AuthorReponseDto;
import hr.algebra.library.author.dto.AuthorUpdateDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AuthorReponseDto> create(
            @RequestBody AuthorCreationDto dto,
            UriComponentsBuilder uriBuilder) {

        AuthorReponseDto author = service.create(dto);

        URI location = uriBuilder
                .path("/api/authors/{id}")
                .buildAndExpand(author.id())
                .toUri();

        return ResponseEntity.created(location).body(author);
    }

    @GetMapping
    public ResponseEntity<List<AuthorReponseDto>> getAll() {
        List<AuthorReponseDto> authors = service.getAll();
        return ResponseEntity.ok(authors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorReponseDto> findById(@PathVariable Long id) {
        AuthorReponseDto author = service.getById(id);
        return ResponseEntity.ok(author);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorReponseDto> update(
            @PathVariable Long id,
            @RequestBody AuthorUpdateDto dto) {

        AuthorReponseDto author = service.updateById(id, dto);
        return ResponseEntity.ok(author);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
