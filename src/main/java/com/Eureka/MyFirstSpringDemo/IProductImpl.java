package com.Eureka.MyFirstSpringDemo;

import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class IProductImpl implements IProductJpa{
    public ProductRepository productRepository;
    public IProductImpl(ProductRepository productRepository){
        this.productRepository=productRepository;
    }
    @Override
    public List<ProductDto> getAllProducts() {
        List<Product> products=productRepository.findAll();
        ProductDto dto=new ProductDto();
        List<ProductDto> DtoList= products.stream().
                map(x->{
                dto.setId(x.getId());
                dto.setProductName(x.getProductName());
                dto.setProductDescription(x.getProductDescription());
                dto.setQuantity(x.getQuantity());
                dto.setPrice(x.getPrice());
                return dto;
                }
                ).toList();

        return DtoList;
    }
}
