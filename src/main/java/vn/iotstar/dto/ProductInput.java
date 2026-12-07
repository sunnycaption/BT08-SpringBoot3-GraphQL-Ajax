package vn.iotstar.dto;

/**
 * Tuong ung voi "input ProductInput" trong schema.graphqls
 */
public record ProductInput(String title, Integer quantity, String description, Double price, Long categoryId) {
}
