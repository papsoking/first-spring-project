package sn.unchk.projet.services;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import sn.unchk.projet.DTO.CreateProductDTO;
import sn.unchk.projet.entity.Product;
import sn.unchk.projet.repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product addProduct(CreateProductDTO productDTO) {
        if (productRepository.existsByName(productDTO.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce produit existe déjà");
        }
        Product product = new Product();
        product.setName(productDTO.name());
        product.setPrice(productDTO.price());
        return productRepository.save(product);
    }

    public List<Product> listProducts() {
        return productRepository.findAll();
    }

    public Product getProduct(long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable"));
    }

    public Product updateProduct(long id, CreateProductDTO productDTO) {
        Product product = getProduct(id);
        if (!product.getName().equals(productDTO.name()) && productRepository.existsByName(productDTO.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce produit existe déjà");
        }
        product.setName(productDTO.name());
        product.setPrice(productDTO.price());
        return productRepository.save(product);
    }

    public void deleteProduct(long id) {
        Product product = getProduct(id);
        try {
            productRepository.delete(product);
        } catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce produit est utilisé dans des commandes");
        }
    }
}
