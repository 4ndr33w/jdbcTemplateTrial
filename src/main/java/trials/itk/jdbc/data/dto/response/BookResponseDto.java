package trials.itk.jdbc.data.dto.response;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record BookResponseDto(
		UUID id,
		String title,
		String author,
		String publicationYear
) {
}