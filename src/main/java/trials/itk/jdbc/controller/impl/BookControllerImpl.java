package trials.itk.jdbc.controller.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import trials.itk.jdbc.controller.BookController;
import trials.itk.jdbc.data.dto.request.BookRequestDto;
import trials.itk.jdbc.data.dto.response.BookResponseDto;
import trials.itk.jdbc.service.BookService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class BookControllerImpl implements BookController {
	
	private final BookService bookService;
	
	@Override
	public ResponseEntity<BookResponseDto> getBookById(UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(bookService.getBookById(id));
	}
	
	@Override
	public ResponseEntity<List<BookResponseDto>> getAllBooks() {
		return ResponseEntity.status(HttpStatus.OK).body(bookService.getAllBooks());
	}
	
	@Override
	public ResponseEntity<List<BookResponseDto>> getByAuthorName(String authorName) {
		return ResponseEntity.status(HttpStatus.OK).body(bookService.getBooksByAuthor(authorName));
	}
	
	@Override
	public ResponseEntity<BookResponseDto> createBook(BookRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(request));
	}
	
	@Override
	public ResponseEntity<BookResponseDto> updateBook(UUID id, BookRequestDto request) {
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(bookService.updateBook(id, request));
	}
	
	@Override
	public ResponseEntity<Void> deleteBook(UUID id) {
		bookService.deleteBook(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
}