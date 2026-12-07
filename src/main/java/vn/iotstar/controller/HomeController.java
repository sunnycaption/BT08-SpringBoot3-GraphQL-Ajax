package vn.iotstar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Tra ve cac trang Thymeleaf; du lieu duoc lay bang AJAX goi toi endpoint /graphql
 */
@Controller
public class HomeController {

	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/admin/products")
	public String products() {
		return "products";
	}

	@GetMapping("/admin/categories")
	public String categories() {
		return "categories";
	}
}
