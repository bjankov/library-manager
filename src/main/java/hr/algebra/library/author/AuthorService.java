package hr.algebra.library.author;

import hr.algebra.library.author.dto.AuthorCreationDto;
import hr.algebra.library.author.dto.AuthorReponseDto;
import hr.algebra.library.author.dto.AuthorUpdateDto;
import hr.algebra.library.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository repository;

    public AuthorService(AuthorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public AuthorReponseDto create(AuthorCreationDto dto) {
        Author author = new Author();
        author.setFirstName(dto.firstName());
        author.setLastName(dto.lastName());
        author.setIsni(dto.isni());

        repository.save(author);
        return convertToDto(author);
    }

    public List<AuthorReponseDto> getAll() {
        return repository.findAll().stream()
                .map(this::convertToDto)
                .toList();
    }

    public AuthorReponseDto getById(Long id) {
         return repository.findById(id)
                .map(this::convertToDto)
                .orElseThrow(() -> new ResourceNotFoundException(Author.class, id));
    }

    @Transactional
    public AuthorReponseDto updateById(Long id, AuthorUpdateDto dto) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Author.class, id));

        author.setFirstName(dto.firstName());
        author.setLastName(dto.lastName());

        return convertToDto(author);
    }

    public void deleteById(Long id) {
        Author author = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Author.class, id));
        repository.delete(author);
    }

    private AuthorReponseDto convertToDto(Author author) {
        return new AuthorReponseDto(
                author.getId(),
                author.getFirstName(),
                author.getLastName(),
                author.getIsni()
        );
    }
}
