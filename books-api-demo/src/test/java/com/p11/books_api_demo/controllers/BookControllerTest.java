package com.p11.books_api_demo.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.p11.books_api_demo.dto.BookDto;
import com.p11.books_api_demo.services.BookService;
import com.p11.masking.utils.MaskingJson;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper; // from Spring Boot test context

    @MockBean
    private BookService bookService;

    @MockBean
    private MaskingJson maskingJson;

    @Test
    void create_shouldReturn201_andDelegateToService_andUseMaskingJson() throws Exception {
        // Arrange
        BookDto req = new BookDto();
        req.title = "Clean Code";
        req.author = "Robert Martin";
        req.email = "john.doe@gmail.com";
        req.phoneNumber = "0712345678";

        BookDto resp = new BookDto();
        resp.id = 1L;
        resp.title = req.title;
        resp.author = req.author;
        resp.email = req.email;
        resp.phoneNumber = req.phoneNumber;

        when(maskingJson.toJson(any())).thenReturn("{\"masked\":true}");
        when(bookService.create(any(BookDto.class))).thenReturn(resp);

        // Act + Assert
        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Clean Code"))
                .andExpect(jsonPath("$.author").value("Robert Martin"));

        // Verify service called with correct DTO values
        ArgumentCaptor<BookDto> captor = ArgumentCaptor.forClass(BookDto.class);
        verify(bookService).create(captor.capture());
        assertEquals("Clean Code", captor.getValue().title);
        assertEquals("john.doe@gmail.com", captor.getValue().email);

        // Verify maskingJson used for logging
        verify(maskingJson, atLeastOnce()).toJson(any(BookDto.class));
    }

    @Test
    void findAll_shouldReturn200_withList() throws Exception {
        // Arrange
        BookDto b1 = new BookDto();
        b1.id = 1L;
        b1.title = "Book 1";

        BookDto b2 = new BookDto();
        b2.id = 2L;
        b2.title = "Book 2";

        when(bookService.findAll()).thenReturn(List.of(b1, b2));

        // Act + Assert
        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("Book 1"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].title").value("Book 2"));

        verify(bookService).findAll();
        verifyNoInteractions(maskingJson);
    }

    @Test
    void findById_shouldReturn200_withBook() throws Exception {
        // Arrange
        BookDto resp = new BookDto();
        resp.id = 10L;
        resp.title = "DDD";
        resp.author = "Evans";

        when(bookService.findById(10L)).thenReturn(resp);

        // Act + Assert
        mockMvc.perform(get("/books/{id}", 10))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.title").value("DDD"))
                .andExpect(jsonPath("$.author").value("Evans"));

        verify(bookService).findById(10L);
        verifyNoInteractions(maskingJson);
    }

    @Test
    void update_shouldReturn200_andDelegateToService_andUseMaskingJson() throws Exception {
        // Arrange
        BookDto req = new BookDto();
        req.title = "New Title";
        req.author = "New Author";
        req.email = "new@gmail.com";
        req.phoneNumber = "0799999999";

        BookDto resp = new BookDto();
        resp.id = 5L;
        resp.title = req.title;
        resp.author = req.author;
        resp.email = req.email;
        resp.phoneNumber = req.phoneNumber;

        when(maskingJson.toJson(any())).thenReturn("{\"masked\":true}");
        when(bookService.update(eq(5L), any(BookDto.class))).thenReturn(resp);

        // Act + Assert
        mockMvc.perform(put("/books/{id}", 5)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(5))
                .andExpect(jsonPath("$.title").value("New Title"));

        // Verify delegation
        ArgumentCaptor<BookDto> captor = ArgumentCaptor.forClass(BookDto.class);
        verify(bookService).update(eq(5L), captor.capture());
        assertEquals("New Title", captor.getValue().title);

        // Verify maskingJson used
        verify(maskingJson, atLeastOnce()).toJson(any(BookDto.class));
    }

    @Test
    void delete_shouldReturn204_andDelegateToService() throws Exception {
        // Arrange
        doNothing().when(bookService).delete(7L);

        // Act + Assert
        mockMvc.perform(delete("/books/{id}", 7))
                .andExpect(status().isNoContent());

        verify(bookService).delete(7L);
        verifyNoInteractions(maskingJson);
    }
}
