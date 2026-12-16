package kh.edu.istad.ecommerce.mapper;

import kh.edu.istad.ecommerce.dto.ProductAddDto;
import kh.edu.istad.ecommerce.dto.ProductDto;
import kh.edu.istad.ecommerce.dto.ProductUpdateDto;
import kh.edu.istad.ecommerce.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto productToProductDto(Product product);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "business", ignore = true)
    Product productAddDtoToProduct(ProductAddDto productAddDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "business", ignore = true)
    void updateProductFromDto(ProductUpdateDto productUpdateDto, @MappingTarget Product product);
}
