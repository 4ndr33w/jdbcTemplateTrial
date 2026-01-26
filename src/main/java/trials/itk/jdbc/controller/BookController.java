package trials.itk.jdbc.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import trials.itk.jdbc.data.dto.request.BookRequestDto;
import trials.itk.jdbc.data.dto.response.BookResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/books")
public interface BookController {
	
	@GetMapping("/{id}")
	ResponseEntity<BookResponseDto> getBookById(@PathVariable UUID id);
	
	@GetMapping
	ResponseEntity<List<BookResponseDto>> getAllBooks();
	
	@GetMapping("/author/{authorName}")
	ResponseEntity<List<BookResponseDto>> getByAuthorName(@PathVariable String authorName);
	
	@PostMapping
	ResponseEntity<BookResponseDto> createBook(@RequestBody BookRequestDto request);
	
	@PatchMapping("/{id}")
	ResponseEntity<BookResponseDto> updateBook(@PathVariable UUID id, @RequestBody BookRequestDto request);
	
	@DeleteMapping("/{id}")
	ResponseEntity<Void> deleteBook(@PathVariable UUID id);
}