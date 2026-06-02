package hr.algebra.library.author;

import hr.algebra.library.book.Book;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@NoArgsConstructor
@RequiredArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@ToString(onlyExplicitlyIncluded = true)
@Entity
@Table(name="authors")
public class Author {
    @ToString.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @NonNull
    @ToString.Include
    @Column(nullable = false)
    private String firstName;

    @Setter
    @NonNull
    @ToString.Include
    @Column(nullable = false)
    private String lastName;

    @Setter
    @NonNull
    @ToString.Include
    @EqualsAndHashCode.Include
    @Column(nullable = false)
    private String isni;

    @ManyToMany(mappedBy = "authors")
    private final Set<Book> books = new HashSet<>();
}
