package kh.edu.istad.restapi.mapper;

import kh.edu.istad.restapi.dto.ProductAddDto;
import kh.edu.istad.restapi.dto.ProductDto;
import kh.edu.istad.restapi.dto.ProductUpdateDto;
import kh.edu.istad.restapi.model.Product;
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
