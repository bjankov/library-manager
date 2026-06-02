package hr.algebra.library.book;

import hr.algebra.library.author.Author;
import hr.algebra.library.author.AuthorRepository;
import hr.algebra.library.author.dto.AuthorReponseDto;
import hr.algebra.library.book.dto.BookCreationDto;
import hr.algebra.library.book.dto.BookResponseDto;
import hr.algebra.library.book.dto.BookUpdateDto;
import hr.algebra.library.exception.DomainValidationException;
import hr.algebra.library.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public BookResponseDto create(BookCreationDto creationDto) {
        Book book = new Book(creationDto.title(), creationDto.isbn());

        creationDto.authorIds().forEach(authorId -> {
            Author author = authorRepository.findById(authorId).
                    orElseThrow(() -> new ResourceNotFoundException(Author.class, authorId));
            book.addAuthor(author);
        });

        bookRepository.save(book);
        return convertToDto(book);
    }

    public List<BookResponseDto> getAll() {
        return bookRepository.findAll().stream()
                .map(this::convertToDto)
                .toList();
    }

    public BookResponseDto getById(Long id) {
        return bookRepository.findById(id)
                .map(this::convertToDto)
                .orElseThrow(() -> new ResourceNotFoundException(Book.class, id));
    }

    @Transactional
    public BookResponseDto update(Long id, BookUpdateDto updateDto) {
        Book book =  bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Book.class, id));

        book.setTitle(updateDto.title());

        new HashSet<>(book.getAuthors()).forEach(book::removeAuthor);

        updateDto.authorIds().forEach(authorId -> {
            Author author = authorRepository.findById(authorId)
                    .orElseThrow(() -> new ResourceNotFoundException(Author.class, authorId));
            book.addAuthor(author);
        });

        return convertToDto(book);
    }

    public void delete(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(Book.class, id));
        bookRepository.delete(book);
    }

    @Transactional
    public void addAuthorToBook(Long bookId, Long authorId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException(Book.class, bookId));

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException(Author.class, authorId));

        if (book.getAuthors().contains(author)) {
            throw new DomainValidationException("Author with ID " + authorId + " is already in the book");
        }

        book.addAuthor(author);
    }

    @Transactional
    public void removeAuthorFromBook(Long bookId, Long authorId) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException(Book.class, bookId));

        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException(Author.class, authorId));

        if(!author.getBooks().contains(book)) {
            throw new IllegalArgumentException("The author with ID " + authorId + " does not belong to the book with ID " + bookId);
        }

        book.removeAuthor(author);
    }

    private BookResponseDto convertToDto(Book book) {
        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getAuthors().stream()
                        .map(author -> new AuthorReponseDto(
                                author.getId(),
                                author.getFirstName(),
                                author.getLastName(),
                                author.getIsni()))
                        .collect(Collectors.toSet())
        );
    }
}
