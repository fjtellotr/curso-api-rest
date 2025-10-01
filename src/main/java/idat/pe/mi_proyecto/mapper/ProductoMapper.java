package idat.pe.mi_proyecto.mapper;

import idat.pe.mi_proyecto.dto.request.ProductoCreateDTO;
import idat.pe.mi_proyecto.dto.response.ProductoResponseDTO;
import idat.pe.mi_proyecto.entity.Producto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoriaMapper.class})
public interface ProductoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    @Mapping(source = "categoriaId", target = "categoria.id")
    Producto toEntity(ProductoCreateDTO dto);

    @Mapping(source = "categoria.id", target = "categoriaId")
    @Mapping(source = "categoria.nombre", target = "categoriaNombre")
    ProductoResponseDTO toResponseDTO(Producto producto);

    List<ProductoResponseDTO> toResponseDTOList(List<Producto> productos);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "categoria", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    void updateEntityFromDTO(ProductoCreateDTO dto, @MappingTarget Producto producto);
}
