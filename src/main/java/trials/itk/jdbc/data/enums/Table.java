package trials.itk.jdbc.data.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Getter
@RequiredArgsConstructor
public enum Table {
	
	BOOKS("books");
	
	private final String value;
}
