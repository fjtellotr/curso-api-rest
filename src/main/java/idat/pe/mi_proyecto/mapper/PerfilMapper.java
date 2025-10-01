package idat.pe.mi_proyecto.mapper;

import idat.pe.mi_proyecto.dto.request.PerfilCreateDTO;
import idat.pe.mi_proyecto.dto.response.PerfilResponseDTO;
import idat.pe.mi_proyecto.entity.Perfil;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PerfilMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    Perfil toEntity(PerfilCreateDTO dto);

    @Mapping(source = "usuario.id", target = "usuarioId")
    PerfilResponseDTO toResponseDTO(Perfil perfil);

    List<PerfilResponseDTO> toResponseDTOList(List<Perfil> perfiles);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    void updateEntityFromDTO(PerfilCreateDTO dto, @MappingTarget Perfil perfil);
}
