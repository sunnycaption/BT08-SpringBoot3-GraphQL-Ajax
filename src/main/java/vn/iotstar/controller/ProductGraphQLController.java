package vn.iotstar.controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import vn.iotstar.dto.PageResponse;
import vn.iotstar.dto.ProductInput;
import vn.iotstar.entity.Product;
import vn.iotstar.service.ProductService;

/**
 * GraphQL resolver cho Product (Query + Mutation)
 */
@Controller
public class ProductGraphQLController {

	private final ProductService productService;

	public ProductGraphQLController(ProductService productService) {
		this.productService = productService;
	}

	// Hien thi tat ca product co price tu thap den cao
	@QueryMapping
	public List<Product> productsSortedByPrice() {
		return productService.findAllSortedByPrice();
	}

	// Lay tat ca product cua 01 category
	@QueryMapping
	public List<Product> productsByCategory(@Argument Long categoryId) {
		return productService.findByCategory(categoryId);
	}

	@QueryMapping
	public Product productById(@Argument Long id) {
		return productService.findById(id).orElse(null);
	}

	// Tim kiem co phan trang
	@QueryMapping
	public PageResponse<Product> products(@Argument String keyword, @Argument Integer page, @Argument Integer size) {
		return productService.search(keyword, page == null ? 0 : page, size == null ? 5 : size);
	}

	@MutationMapping
	public Product createProduct(@Argument ProductInput input) {
		return productService.create(input);
	}

	@MutationMapping
	public Product updateProduct(@Argument Long id, @Argument ProductInput input) {
		return productService.update(id, input);
	}

	@MutationMapping
	public Boolean deleteProduct(@Argument Long id) {
		return productService.delete(id);
	}
}
