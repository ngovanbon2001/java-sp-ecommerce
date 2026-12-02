package chinese_learning_app.mapper;

import chinese_learning_app.dto.product.ProductDetail;
import chinese_learning_app.entity.Product;
import chinese_learning_app.request.product.CreateRequest;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProductMapper extends BaseMapper<Product, ProductDetail>{
    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    void updateEntityFromDto(CreateRequest dto, @MappingTarget Product entity);

    Product toEntity(CreateRequest request);
}
