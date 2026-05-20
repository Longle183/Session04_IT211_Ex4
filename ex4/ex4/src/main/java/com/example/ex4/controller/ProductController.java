package com.example.ex4.controller;

import com.example.ex4.entity.Product;
import com.example.ex4.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /*
     =========================================================
     PHẦN 1 – PHÂN TÍCH LỖI CODE CỦA JUNIOR DEV
     =========================================================

     Code sai:

     @PostMapping("/products/{productId}")
     public Product updateProduct(@PathVariable String productId,
                                  @RequestBody Product p) { ... }

     Lỗi 1:
     Dùng @PostMapping là sai.
     POST dùng để tạo mới dữ liệu.
     Update dữ liệu phải dùng PUT.

     ---------------------------------------------------------

     Lỗi 2:
     productId để kiểu String chưa hợp lý.
     Nếu id là Long thì phải dùng Long.

     ---------------------------------------------------------

     Lỗi 3:
     Không kiểm tra ID tồn tại.
     Nếu sản phẩm không tồn tại vẫn update sẽ sai logic.

     =========================================================
     PHẦN 2 – TRIỂN KHAI PUT VÀ DELETE
     =========================================================
     */

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long productId,
            @RequestBody Product productRequest
    ) {

        // kiểm tra sản phẩm tồn tại chưa
        if (!productRepository.existsById(productId)) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Không tìm thấy sản phẩm có ID = " + productId);
        }

        // lấy sản phẩm cũ
        Product product = productRepository.findById(productId).get();

        // cập nhật dữ liệu
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());

        // lưu database
        Product updatedProduct = productRepository.save(product);

        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long productId) {

        // kiểm tra ID tồn tại
        if (!productRepository.existsById(productId)) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Không tìm thấy sản phẩm có ID = " + productId);
        }

        // xóa sản phẩm
        productRepository.deleteById(productId);

        return ResponseEntity.ok(
                "Xóa sản phẩm thành công với ID = " + productId
        );
    }
}