package trials.itk.jdbc.data.dto.request;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record BookRequestDto(
		String title,
		String author,
		String publicationYear
) {
}