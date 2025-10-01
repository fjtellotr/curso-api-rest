package idat.pe.mi_proyecto.mapper;

import idat.pe.mi_proyecto.dto.request.RolCreateDTO;
import idat.pe.mi_proyecto.dto.response.RolResponseDTO;
import idat.pe.mi_proyecto.entity.Rol;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RolMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "usuarios", ignore = true)
    Rol toEntity(RolCreateDTO dto);

    RolResponseDTO toResponseDTO(Rol rol);

    List<RolResponseDTO> toResponseDTOList(List<Rol> roles);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "usuarios", ignore = true)
    void updateEntityFromDTO(RolCreateDTO dto, @MappingTarget Rol rol);
}
