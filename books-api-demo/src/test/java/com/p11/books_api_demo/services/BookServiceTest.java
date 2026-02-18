package com.p11.books_api_demo.services;

import com.p11.books_api_demo.dto.BookDto;
import com.p11.books_api_demo.entity.Book;
import com.p11.books_api_demo.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository repo;

    @InjectMocks
    private BookService service;

    @Test
    void create_shouldSaveEntityAndReturnDto() {
        // Arrange
        BookDto input = new BookDto();
        input.title = "Clean Code";
        input.author = "Robert Martin";
        input.email = "john.doe@gmail.com";
        input.phoneNumber = "0712345678";

        Book savedEntity = new Book();
        savedEntity.setId(1L);
        savedEntity.setTitle(input.title);
        savedEntity.setAuthor(input.author);
        savedEntity.setEmail(input.email);
        savedEntity.setPhoneNumber(input.phoneNumber);

        when(repo.save(any(Book.class))).thenReturn(savedEntity);

        // Act
        BookDto result = service.create(input);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.id);
        assertEquals("Clean Code", result.title);
        assertEquals("Robert Martin", result.author);
        assertEquals("john.doe@gmail.com", result.email);
        assertEquals("0712345678", result.phoneNumber);

        // Verify the repo was called and mapping happened
        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(repo).save(captor.capture());
        Book entityPassedToSave = captor.getValue();
        assertNull(entityPassedToSave.getId(), "ID should not be set on create (JPA generates it)");
        assertEquals("Clean Code", entityPassedToSave.getTitle());
        assertEquals("Robert Martin", entityPassedToSave.getAuthor());
        assertEquals("john.doe@gmail.com", entityPassedToSave.getEmail());
        assertEquals("0712345678", entityPassedToSave.getPhoneNumber());
    }

    @Test
    void findAll_shouldReturnMappedDtos() {
        // Arrange
        Book b1 = new Book();
        b1.setId(1L);
        b1.setTitle("Book 1");
        b1.setAuthor("Author 1");
        b1.setEmail("a1@gmail.com");
        b1.setPhoneNumber("0700000001");

        Book b2 = new Book();
        b2.setId(2L);
        b2.setTitle("Book 2");
        b2.setAuthor("Author 2");
        b2.setEmail("a2@gmail.com");
        b2.setPhoneNumber("0700000002");

        when(repo.findAll()).thenReturn(List.of(b1, b2));

        // Act
        List<BookDto> result = service.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(1L, result.get(0).id);
        assertEquals("Book 1", result.get(0).title);

        assertEquals(2L, result.get(1).id);
        assertEquals("Book 2", result.get(1).title);

        verify(repo).findAll();
    }

    @Test
    void findById_shouldReturnDto_whenBookExists() {
        // Arrange
        Book b = new Book();
        b.setId(10L);
        b.setTitle("DDD");
        b.setAuthor("Evans");
        b.setEmail("evans@gmail.com");
        b.setPhoneNumber("0799999999");

        when(repo.findById(10L)).thenReturn(Optional.of(b));

        // Act
        BookDto result = service.findById(10L);

        // Assert
        assertNotNull(result);
        assertEquals(10L, result.id);
        assertEquals("DDD", result.title);
        assertEquals("Evans", result.author);
        assertEquals("evans@gmail.com", result.email);
        assertEquals("0799999999", result.phoneNumber);

        verify(repo).findById(10L);
    }

    @Test
    void findById_shouldThrow_whenBookDoesNotExist() {
        // Arrange
        when(repo.findById(99L)).thenReturn(Optional.empty());

        // Act + Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.findById(99L));
        assertEquals("Book not found", ex.getMessage());

        verify(repo).findById(99L);
        verifyNoMoreInteractions(repo);
    }

    @Test
    void update_shouldUpdateEntityAndReturnDto_whenBookExists() {
        // Arrange
        Book existing = new Book();
        existing.setId(5L);
        existing.setTitle("Old Title");
        existing.setAuthor("Old Author");
        existing.setEmail("old@gmail.com");
        existing.setPhoneNumber("0700000000");

        BookDto updateDto = new BookDto();
        updateDto.title = "New Title";
        updateDto.author = "New Author";
        updateDto.email = "new@gmail.com";
        updateDto.phoneNumber = "0711111111";

        when(repo.findById(5L)).thenReturn(Optional.of(existing));
        when(repo.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0)); // return the same updated entity

        // Act
        BookDto result = service.update(5L, updateDto);

        // Assert
        assertNotNull(result);
        assertEquals(5L, result.id);
        assertEquals("New Title", result.title);
        assertEquals("New Author", result.author);
        assertEquals("new@gmail.com", result.email);
        assertEquals("0711111111", result.phoneNumber);

        // Verify update + save happened
        verify(repo).findById(5L);

        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(repo).save(captor.capture());
        Book saved = captor.getValue();

        assertEquals(5L, saved.getId());
        assertEquals("New Title", saved.getTitle());
        assertEquals("New Author", saved.getAuthor());
        assertEquals("new@gmail.com", saved.getEmail());
        assertEquals("0711111111", saved.getPhoneNumber());
    }

    @Test
    void update_shouldThrow_whenBookDoesNotExist() {
        // Arrange
        BookDto dto = new BookDto();
        dto.title = "Doesn't matter";

        when(repo.findById(123L)).thenReturn(Optional.empty());

        // Act + Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> service.update(123L, dto));
        assertEquals("Book not found", ex.getMessage());

        verify(repo).findById(123L);
        verify(repo, never()).save(any());
    }

    @Test
    void delete_shouldCallRepositoryDeleteById() {
        // Act
        service.delete(7L);

        // Assert
        verify(repo).deleteById(7L);
        verifyNoMoreInteractions(repo);
    }
}
