package org.codewithanis.ecommerce.service.product;

import org.codewithanis.ecommerce.dto.ProductDto;
import org.codewithanis.ecommerce.model.Product;
import org.codewithanis.ecommerce.request.AddProductRequest;
import org.codewithanis.ecommerce.request.ProductUpdateRequest;

import java.util.List;

public interface IProductService {
    Product addProduct(AddProductRequest product);
    Product getProductById(Long id);
    Product updateProduct(ProductUpdateRequest product , Long id);
    void deleteProduct(Long id);
    List<Product> getAllProducts();
    List<Product> getProductsByCategory(String category);
    List<Product> getProductsByBrand(String brandName);
    List<Product> getProductsByCategoryAndBrand(String category, String brandName);
    List<Product> getProductsByName(String name);
    List<Product> getProductsByBrandAndName(String brandName , String name);
    Long countProductsByBrandAndName(String brandName , String name);

    List<ProductDto> getConvertedProducts(List<Product> products);

    ProductDto convertToDto(Product product);
}
