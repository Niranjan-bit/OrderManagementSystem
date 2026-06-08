package P1.OrderManagementSys.service;

import java.util.List;

import P1.OrderManagementSys.dto.ProductRequest;
import P1.OrderManagementSys.dto.ProductResponse;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(Long id);
    void deleteProduct(long id);

    
}
