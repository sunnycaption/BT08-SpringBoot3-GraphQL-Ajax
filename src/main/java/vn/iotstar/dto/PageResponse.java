package vn.iotstar.dto;

import java.util.List;

import org.springframework.data.domain.Page;

/**
 * Ket qua phan trang tra ve cho GraphQL (type ProductPage / CategoryPage)
 */
public record PageResponse<T>(List<T> content, int pageNumber, int pageSize, long totalElements, int totalPages) {

	public static <T> PageResponse<T> of(Page<T> page) {
		return new PageResponse<>(page.getContent(), page.getNumber(), page.getSize(), page.getTotalElements(),
				page.getTotalPages());
	}
}
