package sn.unchk.projet.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import sn.unchk.projet.DTO.CreateProductDTO;
import sn.unchk.projet.entity.Product;
import sn.unchk.projet.services.ProductService;

import java.util.List;

@RestController
@RequestMapping("/api/v1.0/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product createProduct(@RequestBody @Valid CreateProductDTO dto) {
        return productService.addProduct(dto);
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable long id) {
        return productService.getProduct(id);
    }

    @GetMapping
    public List<Product> findAll() {
        return productService.listProducts();
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable long id, @RequestBody @Valid CreateProductDTO dto) {
        return productService.updateProduct(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable long id) {
        productService.deleteProduct(id);
    }
}
