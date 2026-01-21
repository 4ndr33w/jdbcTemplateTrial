package trials.itk.jdbc.service;

import trials.itk.jdbc.data.dto.request.BookRequestDto;
import trials.itk.jdbc.data.dto.response.BookResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface BookService {
	
	BookResponseDto createBook(BookRequestDto request);
	BookResponseDto getBookById(UUID id);
	BookResponseDto updateBook(UUID id, BookRequestDto request);
	void deleteBook(UUID id);
	List<BookResponseDto> getAllBooks();
	List<BookResponseDto> getBooksByAuthor(String author);
}