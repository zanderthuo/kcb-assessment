package com.p11.books_api_demo.controllers;

import com.p11.books_api_demo.dto.BookDto;
import com.p11.books_api_demo.services.BookService;
import com.p11.masking.utils.MaskingJson;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
@Tag(name = "Books API", description = "CRUD operations for managing books")
public class BookController {

    private static final Logger log = LoggerFactory.getLogger(BookController.class);

    private final BookService bookService;
    private final MaskingJson maskingJson;

    // CREATE a Book

    @Operation(
            summary = "Create a new book",
            description = "Creates a new book record. Sensitive fields (email, phoneNumber) are masked in logs."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book created successfully",
                    content = @Content(schema = @Schema(implementation = BookDto.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request payload")
    })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDto create(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Book payload",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = BookDto.class),
                            examples = @ExampleObject(value = """
                                    {
                                      "title": "Clean Code",
                                      "author": "Robert Martin",
                                      "email": "john.doe@gmail.com",
                                      "phoneNumber": "0712345678"
                                    }
                                    """)
                    )
            )
            @RequestBody BookDto bookDto) {

        log.info("Creating book: {}", maskingJson.toJson(bookDto));
        return bookService.create(bookDto);
    }

    // List  ALL Books

    @Operation(
            summary = "Get all books",
            description = "Fetches all books from the database"
    )
    @ApiResponse(responseCode = "200", description = "List of books retrieved")
    @GetMapping
    public List<BookDto> findAll() {
        return bookService.findAll();
    }

    // Find A Book By ID

    @Operation(
            summary = "Get book by ID",
            description = "Fetch a single book using its ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book found",
                    content = @Content(schema = @Schema(implementation = BookDto.class))),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @GetMapping("/{id}")
    public BookDto findById(
            @Parameter(description = "Book ID", example = "1")
            @PathVariable Long id) {

        return bookService.findById(id);
    }

    //Update A Book

    @Operation(
            summary = "Update a book",
            description = "Updates an existing book by ID. Sensitive fields are masked in logs."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book updated successfully"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @PutMapping("/{id}")
    public BookDto update(
            @Parameter(description = "Book ID", example = "1")
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Updated book payload",
                    required = true,
                    content = @Content(
                            schema = @Schema(implementation = BookDto.class)
                    )
            )
            @RequestBody BookDto bookDto) {

        log.info("Updating book id={} payload={}", id, maskingJson.toJson(bookDto));
        return bookService.update(id, bookDto);
    }

    //Delete a Book

    @Operation(
            summary = "Delete a book",
            description = "Deletes a book by ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Book deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Book not found")
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @Parameter(description = "Book ID", example = "1")
            @PathVariable Long id) {

        log.info("Deleting book id={}", id);
        bookService.delete(id);
    }
}
