package com.p11.books_api_demo.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(
        name = "Book",
        description = "JPA Entity representing the books table in the database. " +
                "Stores sensitive data in unmasked form."
)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Primary key of the book",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @Schema(
            description = "Title of the book",
            example = "Clean Architecture"
    )
    private String title;

    @Schema(
            description = "Author name",
            example = "Alexander T. Great"
    )
    private String author;

    @Schema(
            description = "Email address associated with the book author (stored unmasked)",
            example = "author@example.com"
    )
    private String email;

    @Schema(
            description = "Phone number associated with the book author (stored unmasked)",
            example = "0700000000"
    )
    private String phoneNumber;
}
