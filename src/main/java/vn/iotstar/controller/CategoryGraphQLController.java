package vn.iotstar.controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import vn.iotstar.dto.CategoryInput;
import vn.iotstar.dto.PageResponse;
import vn.iotstar.entity.Category;
import vn.iotstar.service.CategoryService;

/**
 * GraphQL resolver cho Category (Query + Mutation)
 */
@Controller
public class CategoryGraphQLController {

	private final CategoryService categoryService;

	public CategoryGraphQLController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@QueryMapping
	public List<Category> allCategories() {
		return categoryService.findAll();
	}

	@QueryMapping
	public Category categoryById(@Argument Long id) {
		return categoryService.findById(id).orElse(null);
	}

	// Tim kiem co phan trang
	@QueryMapping
	public PageResponse<Category> categories(@Argument String keyword, @Argument Integer page, @Argument Integer size) {
		return categoryService.search(keyword, page == null ? 0 : page, size == null ? 5 : size);
	}

	@MutationMapping
	public Category createCategory(@Argument CategoryInput input) {
		return categoryService.create(input);
	}

	@MutationMapping
	public Category updateCategory(@Argument Long id, @Argument CategoryInput input) {
		return categoryService.update(id, input);
	}

	@MutationMapping
	public Boolean deleteCategory(@Argument Long id) {
		return categoryService.delete(id);
	}
}
