package trials.itk.jdbc.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import trials.itk.jdbc.data.dto.request.BookRequestDto;
import trials.itk.jdbc.data.dto.response.BookResponseDto;
import trials.itk.jdbc.data.entity.Book;
import trials.itk.jdbc.data.mapper.BookMapper;
import trials.itk.jdbc.data.repository.impl.BookRepositoryImpl;
import trials.itk.jdbc.exception.BookNotFoundException;
import trials.itk.jdbc.service.BookService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
	
	private final BookRepositoryImpl bookRepository;
	private final BookMapper bookMapper;
	
	@Override
	public BookResponseDto createBook(BookRequestDto request) {
		Book book = bookMapper.mapRequestToEntity(request);
		Book savedBook = bookRepository.save(book);
		
		return bookMapper.mapToResponse(savedBook);
	}
	
	@Override
	public BookResponseDto getBookById(UUID id) {
		Book existingBook = bookRepository.findById(id)
				.orElseThrow(() -> new BookNotFoundException("Book not found"));
		
		return bookMapper.mapToResponse(existingBook);
	}
	
	@Override
	public BookResponseDto updateBook(UUID id, BookRequestDto request) {
		Book existingBook = bookRepository.findById(id)
				.orElseThrow(() -> new BookNotFoundException("Book not found"));
		Book updatedBook = bookMapper.updateBook(request, existingBook);
		Book savedBook = bookRepository.save(updatedBook);
		
		return bookMapper.mapToResponse(savedBook);
	}
	
	@Override
	public void deleteBook(UUID id) {
		Book existingBook = bookRepository.findById(id)
				.orElseThrow(() -> new BookNotFoundException("Book not found"));
		bookRepository.deleteById(id);
	}
	
	@Override
	public List<BookResponseDto> getAllBooks() {
		List<Book> books = bookRepository.findAll();
		
		return books.stream()
				.map(bookMapper::mapToResponse)
				.toList();
	}
	
	@Override
	public List<BookResponseDto> getBooksByAuthor(String author) {
		List<Book> books = bookRepository.findAllByAuthor(author);
		
		return books.stream()
				.map(bookMapper::mapToResponse)
				.toList();
	}
}