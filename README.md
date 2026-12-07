# BT08 – Mục 5: API GraphQL + AJAX + Thymeleaf (Spring Boot 3)

Bài tập cá nhân – môn Lập trình Web (WEPR330479), Bài tập 08 – Mục 5.

Viết API bằng **GraphQL** (Spring for GraphQL), sau đó gọi bằng **AJAX (jQuery)** và hiển thị trên các trang **Thymeleaf**:

| Chức năng | Trang | GraphQL |
|-----------|-------|---------|
| Hiển thị tất cả product có price từ thấp đến cao | `/` (home) | `query { productsSortedByPrice { ... } }` |
| Lấy tất cả product của 01 category | `/` (home) | `query { productsByCategory(categoryId: 1) { ... } }` |
| CRUD, tìm kiếm có phân trang trên bảng Product | `/admin/products` | `products(keyword, page, size)`, `productById`, `createProduct`, `updateProduct`, `deleteProduct` |
| CRUD, tìm kiếm có phân trang trên bảng Category | `/admin/categories` | `categories(keyword, page, size)`, `categoryById`, `allCategories`, `createCategory`, `updateCategory`, `deleteCategory` |

## Công nghệ
- Java 17, Spring Boot 3.2.5
- spring-boot-starter-graphql, Web, Data JPA, Thymeleaf, Lombok
- H2 in-memory (mặc định, có sẵn dữ liệu mẫu trong `data.sql`); cấu hình SQL Server có sẵn (đang comment)
- jQuery AJAX + Bootstrap 5

## Chạy
```bash
mvn spring-boot:run
```
| Địa chỉ | Chức năng |
|---------|-----------|
| http://localhost:8089/ | Trang home (sắp xếp theo giá, lọc theo category) |
| http://localhost:8089/admin/products | CRUD + tìm kiếm + phân trang Product |
| http://localhost:8089/admin/categories | CRUD + tìm kiếm + phân trang Category |
| http://localhost:8089/graphiql | GraphiQL để thử query |
| http://localhost:8089/graphql | Endpoint GraphQL (POST) |

## Ví dụ query
```graphql
query {
  productsSortedByPrice { id title price category { name } }
}

query {
  products(keyword: "a", page: 0, size: 5) {
    content { id title price }
    pageNumber totalPages totalElements
  }
}

mutation {
  createProduct(input: { title: "Ipad Air", quantity: 3, price: 15990000, categoryId: 2 }) { id title }
}
```

## Cấu trúc
```
src/main/java/vn/iotstar
├── GraphqlAjaxApplication.java
├── controller   (ProductGraphQLController, CategoryGraphQLController, HomeController, GraphQLExceptionHandler)
├── dto          (ProductInput, CategoryInput, PageResponse)
├── entity       (Product, Category)
├── repository   (ProductRepository, CategoryRepository)
└── service      (ProductService, CategoryService)
src/main/resources
├── graphql/schema.graphqls
├── templates    (index.html, products.html, categories.html)
├── application.properties
└── data.sql
```
