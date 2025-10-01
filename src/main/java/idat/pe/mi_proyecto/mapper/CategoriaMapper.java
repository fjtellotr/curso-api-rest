package idat.pe.mi_proyecto.mapper;

import idat.pe.mi_proyecto.dto.request.CategoriaCreateDTO;
import idat.pe.mi_proyecto.dto.response.CategoriaResponseDTO;
import idat.pe.mi_proyecto.entity.Categoria;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "productos", ignore = true)
    Categoria toEntity(CategoriaCreateDTO dto);

    CategoriaResponseDTO toResponseDTO(Categoria categoria);

    List<CategoriaResponseDTO> toResponseDTOList(List<Categoria> categorias);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "productos", ignore = true)
    void updateEntityFromDTO(CategoriaCreateDTO dto, @MappingTarget Categoria categoria);
}
