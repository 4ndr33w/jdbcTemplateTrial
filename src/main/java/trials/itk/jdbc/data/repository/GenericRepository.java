package trials.itk.jdbc.data.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface GenericRepository<T> {
	
	T save(T entity);
	Optional<T> findById(UUID id);
	List<T> findAll();
	List<T> findAllByAuthor(String author);
	void deleteById(UUID id);
}