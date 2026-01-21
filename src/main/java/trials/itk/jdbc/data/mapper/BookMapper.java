package trials.itk.jdbc.data.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import trials.itk.jdbc.data.dto.request.BookRequestDto;
import trials.itk.jdbc.data.dto.response.BookResponseDto;
import trials.itk.jdbc.data.entity.Book;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(
		componentModel = MappingConstants.ComponentModel.SPRING
)
public interface BookMapper {

	Book mapRequestToEntity(BookRequestDto request);;
	
	BookResponseDto mapToResponse(Book book);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	Book updateBook(BookRequestDto request, @MappingTarget Book book);
}