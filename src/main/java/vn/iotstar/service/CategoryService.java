package vn.iotstar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.iotstar.dto.CategoryInput;
import vn.iotstar.dto.PageResponse;
import vn.iotstar.entity.Category;
import vn.iotstar.repository.CategoryRepository;

@Service
@Transactional
public class CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	@Transactional(readOnly = true)
	public List<Category> findAll() {
		return categoryRepository.findAll(Sort.by("id"));
	}

	@Transactional(readOnly = true)
	public Optional<Category> findById(Long id) {
		return categoryRepository.findById(id);
	}

	@Transactional(readOnly = true)
	public PageResponse<Category> search(String keyword, int page, int size) {
		String kw = keyword == null ? "" : keyword.trim();
		return PageResponse.of(categoryRepository.findByNameContainingIgnoreCase(kw,
				PageRequest.of(Math.max(page, 0), Math.max(size, 1), Sort.by("id"))));
	}

	public Category create(CategoryInput input) {
		validate(input);
		if (categoryRepository.existsByNameIgnoreCase(input.name().trim())) {
			throw new IllegalArgumentException("Category '" + input.name() + "' đã tồn tại");
		}
		Category category = Category.builder().name(input.name().trim()).images(input.images()).build();
		return categoryRepository.save(category);
	}

	public Category update(Long id, CategoryInput input) {
		validate(input);
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Không tìm thấy category id = " + id));
		category.setName(input.name().trim());
		category.setImages(input.images());
		return categoryRepository.save(category);
	}

	public boolean delete(Long id) {
		if (!categoryRepository.existsById(id)) {
			return false;
		}
		categoryRepository.deleteById(id);
		return true;
	}

	private void validate(CategoryInput input) {
		if (input == null || input.name() == null || input.name().isBlank()) {
			throw new IllegalArgumentException("Tên category không được rỗng");
		}
	}
}
