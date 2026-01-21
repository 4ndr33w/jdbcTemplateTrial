package trials.itk.jdbc.data.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Getter
@RequiredArgsConstructor
public enum EntityField {
	
	ID("id"),
	TITLE("title"),
	AUTHOR("author"),
	PUBLICATION_YEAR("publication_year");
	
	private final String value;
	
}
