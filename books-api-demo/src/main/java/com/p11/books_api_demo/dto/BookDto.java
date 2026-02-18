package com.p11.books_api_demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(
        name = "BookDto",
        description = "Data Transfer Object representing a book. " +
                "Sensitive fields (email, phoneNumber) are masked in logs but stored unmasked."
)
public class BookDto {

    @Schema(
            description = "Unique identifier of the book",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    public Long id;

    @Schema(
            description = "Title of the book",
            example = "Clean Code"
    )
    public String title;

    @Schema(
            description = "Author of the book",
            example = "Robert C. Martin"
    )
    public String author;

    @Schema(
            description = "Author contact email (sensitive — masked in logs)",
            example = "john.doe@gmail.com"
    )
    public String email;

    @Schema(
            description = "Author phone number (sensitive — masked in logs)",
            example = "0712345678"
    )
    public String phoneNumber;
}
