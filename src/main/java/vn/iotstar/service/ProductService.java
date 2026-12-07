package vn.iotstar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.iotstar.dto.PageResponse;
import vn.iotstar.dto.ProductInput;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.CategoryRepository;
import vn.iotstar.repository.ProductRepository;

@Service
@Transactional
public class ProductService {

	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;

	public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

	@Transactional(readOnly = true)
	public List<Product> findAllSortedByPrice() {
		return productRepository.findAllByOrderByPriceAsc();
	}

	@Transactional(readOnly = true)
	public List<Product> findByCategory(Long categoryId) {
		return productRepository.findByCategoryIdOrderByPriceAsc(categoryId);
	}

	@Transactional(readOnly = true)
	public Optional<Product> findById(Long id) {
		return productRepository.findById(id);
	}

	@Transactional(readOnly = true)
	public PageResponse<Product> search(String keyword, int page, int size) {
		String kw = keyword == null ? "" : keyword.trim();
		return PageResponse.of(productRepository.findByTitleContainingIgnoreCase(kw,
				PageRequest.of(Math.max(page, 0), Math.max(size, 1), Sort.by("id"))));
	}

	public Product create(ProductInput input) {
		Product product = new Product();
		apply(product, input);
		return productRepository.save(product);
	}

	public Product update(Long id, ProductInput input) {
		Product product = productRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Không tìm thấy product id = " + id));
		apply(product, input);
		return productRepository.save(product);
	}

	public boolean delete(Long id) {
		Optional<Product> product = productRepository.findById(id);
		if (product.isEmpty()) {
			return false;
		}
		Category category = product.get().getCategory();
		if (category != null) {
			category.getProducts().remove(product.get());
		}
		productRepository.delete(product.get());
		return true;
	}

	private void apply(Product product, ProductInput input) {
		if (input == null || input.title() == null || input.title().isBlank()) {
			throw new IllegalArgumentException("Tên sản phẩm không được rỗng");
		}
		if (input.price() == null || input.price() < 0) {
			throw new IllegalArgumentException("Giá sản phẩm không hợp lệ");
		}
		product.setTitle(input.title().trim());
		product.setQuantity(input.quantity() == null ? 0 : input.quantity());
		product.setDescription(input.description());
		product.setPrice(input.price());
		if (input.categoryId() != null) {
			Category category = categoryRepository.findById(input.categoryId())
					.orElseThrow(() -> new IllegalArgumentException("Không tìm thấy category id = " + input.categoryId()));
			product.setCategory(category);
		} else {
			product.setCategory(null);
		}
	}
}
