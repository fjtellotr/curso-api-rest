package idat.pe.mi_proyecto.mapper;

import idat.pe.mi_proyecto.dto.request.UsuarioCreateDTO;
import idat.pe.mi_proyecto.dto.request.UsuarioUpdateDTO;
import idat.pe.mi_proyecto.dto.response.UsuarioResponseDTO;
import idat.pe.mi_proyecto.entity.Usuario;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PerfilMapper.class, RolMapper.class})
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "perfil", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    @Mapping(target = "roles", ignore = true)
    Usuario toEntity(UsuarioCreateDTO dto);

    @Mapping(source = "perfil.id", target = "perfilId")
    @Mapping(source = "roles", target = "roles")
    UsuarioResponseDTO toResponseDTO(Usuario usuario);

    List<UsuarioResponseDTO> toResponseDTOList(List<Usuario> usuarios);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "perfil", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    @Mapping(target = "roles", ignore = true)
    void updateEntityFromDTO(UsuarioUpdateDTO dto, @MappingTarget Usuario usuario);
}
