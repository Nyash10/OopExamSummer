package ie.atu.Controller;

import ie.atu.Model.Product;
import ie.atu.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

public class ProductController {
    @RestController
    public class GlobalExceptionHandler {
        private final ProductService productService;

        public GlobalExceptionHandler(ProductService productService) {this.productService = productService;}

        @PostMapping
        public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product)
        {
            Product saved = productService.addProduct() {
                return ResponseEntity.ok(productService.getAllProducts());
        }

        @PostMapping("/allProducts")
                public ResponseEntity<List<Product>> getProducts() {
                return ResponseEntity.ok(productService.getAllProducts());
        }
        }
    }

}
