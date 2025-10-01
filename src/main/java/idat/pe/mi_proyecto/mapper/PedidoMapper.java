package idat.pe.mi_proyecto.mapper;

import idat.pe.mi_proyecto.dto.request.PedidoCreateDTO;
import idat.pe.mi_proyecto.dto.response.PedidoResponseDTO;
import idat.pe.mi_proyecto.entity.Pedido;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UsuarioMapper.class, ProductoMapper.class})
public interface PedidoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaPedido", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(source = "usuarioId", target = "usuario.id")
    @Mapping(target = "productos", ignore = true)
    Pedido toEntity(PedidoCreateDTO dto);

    @Mapping(source = "usuario.id", target = "usuarioId")
    @Mapping(source = "usuario.nombre", target = "usuarioNombre")
    @Mapping(source = "productos", target = "productos")
    PedidoResponseDTO toResponseDTO(Pedido pedido);

    List<PedidoResponseDTO> toResponseDTOList(List<Pedido> pedidos);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaPedido", ignore = true)
    @Mapping(target = "fechaActualizacion", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "productos", ignore = true)
    void updateEntityFromDTO(PedidoCreateDTO dto, @MappingTarget Pedido pedido);
}
