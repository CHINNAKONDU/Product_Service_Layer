package com.product_service.service;

import com.product_service.dto.ProductRequest;
import com.product_service.dto.ProductResponse;
import com.product_service.entity.Product;
import com.product_service.exceptionhandler.DuplicateProductSkuException;
import com.product_service.exceptionhandler.ProductNotFoundException;
import com.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository repository;
@Transactional
    public ProductResponse createproduct (ProductRequest request ){
        String sku = normalizeSku(request.sku());
        if(repository.existsBySku(sku)){
            throw new DuplicateProductSkuException("product with sku "+sku+"already exists");
        }
        Product product = new Product();
        product.setName(request.name().trim());
        product.setSku(sku);
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStockQuality(request.stockQuality());

        Product savedProduct = repository.save(product);
        return mapToResponse(savedProduct);

    }

    public List<ProductResponse> getAllProducts(){
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }
    public ProductResponse getById(Long id){
        Product product= repository.findById(id).orElseThrow(()->new ProductNotFoundException("Product not found with id:" +id));

        return  mapToResponse(product);
    }

    public  ProductResponse updateById(ProductRequest request, Long id){
        Product product = repository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product is not founded with id :" +id));
       product.setName(request.name().trim());
       product.setSku(request.sku());
       product.setDescription(request.description());
       product.setPrice(request.price());
       product.setStockQuality(request.stockQuality());

       Product updatedProduct  =repository.save(product);
       return mapToResponse(updatedProduct);
    }
    @Transactional
    public void deleteproduct(Long id){
        Product product = repository.findById(id).orElseThrow(()-> new ProductNotFoundException("product not founded with id :" +id));

        repository.delete(product);
    }

    private String normalizeSku (String sku){
        return sku.trim().toLowerCase(Locale.ROOT);
    }
    private ProductResponse mapToResponse (Product product){
        return new ProductResponse(
        product.getId(),
        product.getName(),
        product.getSku(),
        product.getDescription(),
        product.getPrice(),
        product.getStockQuality()

        );
    }
}
