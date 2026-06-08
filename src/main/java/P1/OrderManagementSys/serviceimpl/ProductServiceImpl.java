package P1.OrderManagementSys.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import P1.OrderManagementSys.dto.ProductRequest;
import P1.OrderManagementSys.dto.ProductResponse;
import P1.OrderManagementSys.entity.Product;
import P1.OrderManagementSys.repository.ProductRepository;
import P1.OrderManagementSys.service.ProductService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {


    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(
        ProductRequest request){
            Product product = new Product();

        product.setPartName(request.getPartName());
        product.setDescription(request.getDescription());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());
        
        Product savedProduct = productRepository.save(product);

         return new ProductResponse(
                savedProduct.getProductId(),
                savedProduct.getPartName(),
                savedProduct.getDescription(),
                savedProduct.getQuantity(),
                savedProduct.getPrice()
        );
    }
        public List<ProductResponse> getAllProducts() {

            List<Product> products = productRepository.findAll();

            List<ProductResponse> responses = new ArrayList<>();

            for (Product product : products){
                responses.add(
                    new ProductResponse(
                        product.getProductId(),
                        product.getPartName(),
                        product.getDescription(),
                        product.getQuantity(),
                        product.getPrice()
                    )
                );
            }

            return responses;

        }

        public ProductResponse getProductById(Long id){

            Product product = productRepository
         .findById(id)
            .orElseThrow( () -> 
            new RuntimeException("Product not found"));

            return new ProductResponse(
                product.getProductId(),
                product.getPartName(),
                product.getDescription(),
                product.getQuantity(),
                product.getPrice()
                
            );
        }
        public void deleteProduct(long id){
            productRepository.deleteById(id);
        }



    
}
