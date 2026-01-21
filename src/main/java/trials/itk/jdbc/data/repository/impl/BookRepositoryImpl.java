package trials.itk.jdbc.data.repository.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import trials.itk.jdbc.data.entity.Book;
import trials.itk.jdbc.data.enums.EntityField;
import trials.itk.jdbc.data.enums.Table;
import trials.itk.jdbc.data.repository.GenericRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Repository
@RequiredArgsConstructor
public class BookRepositoryImpl implements GenericRepository<Book> {
	
	private final JdbcTemplate jdbcTemplate;
	private final RowMapper<Book> rowMapper = (rs, rowNum) ->
			Book.builder()
					.id(UUID.fromString(rs.getString(EntityField.ID.getValue())))
					.title(rs.getString(EntityField.TITLE.getValue()))
					.author(rs.getString(EntityField.AUTHOR.getValue()))
					.publicationYear(rs.getString(EntityField.PUBLICATION_YEAR.getValue()))
					.build();
	
	@Override
	public Book save(Book entity) {
		if(entity.getId() == null) {
			return insert(entity);
		} else {
			var result = findById(entity.getId());
			if(result.isEmpty()) {
				return insert(entity);
			}
			return update(entity);
		}
	}
	
	private Book insert(Book entity) {
		String sql = """
            INSERT INTO %s (id, title, author, publication_year)
            VALUES (?, ?, ?, ?)
            """.formatted(Table.BOOKS.getValue());
		
		UUID id = UUID.randomUUID();
		entity.setId(id);
		
		jdbcTemplate.update(sql,
				entity.getId(),
				entity.getTitle(),
				entity.getAuthor(),
				entity.getPublicationYear()
		);
		
		return entity;
	}
	
	private Book update(Book entity) {
		String sql = """
            UPDATE %s
            SET title = ?, author = ?, publication_year = ?
            WHERE id = ?
            """.formatted(Table.BOOKS.getValue());
		
		int rowsUpdated = jdbcTemplate.update(sql,
				entity.getTitle(),
				entity.getAuthor(),
				entity.getPublicationYear(),
				entity.getId()
		);
		
		if (rowsUpdated == 0) {
			throw new RuntimeException("Failed to update book with id: " + entity.getId());
		}
		
		return entity;
	}
	
	@Override
	public Optional<Book> findById(UUID id) {
		String sql = "SELECT * FROM %s WHERE %s = ?".formatted(
				Table.BOOKS.getValue(),
				EntityField.ID.getValue());
		try {
			Book book = jdbcTemplate.queryForObject(sql, rowMapper, id);
			return Optional.ofNullable(book);
		}
		catch (EmptyResultDataAccessException e) {
			return Optional.empty();
		}
	}
	
	@Override
	public List<Book> findAll() {
		String sql = "SELECT * FROM %s".formatted(Table.BOOKS.getValue());
		return jdbcTemplate.query(sql, rowMapper);
	}
	
	@Override
	public List<Book> findAllByAuthor(String author) {
		String sql = "SELECT * FROM %s WHERE %s = ?".formatted(
				Table.BOOKS.getValue(),
				EntityField.AUTHOR.getValue());

		return jdbcTemplate.query(sql, rowMapper, author);
	}
	
	@Override
	public void deleteById(UUID id) {
		String sql = "DELETE FROM %s WHERE %s = ?".formatted(
				Table.BOOKS.getValue(),
				EntityField.ID.getValue()
		);
		jdbcTemplate.update(sql, id);
	}
}