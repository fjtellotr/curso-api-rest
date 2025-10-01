package idat.pe.mi_proyecto.dto.response;

import idat.pe.mi_proyecto.entity.Pedido;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoResponseDTO {
    private Long id;
    private String numeroPedido;
    private Long usuarioId;
    private String usuarioNombre;
    private List<ProductoResponseDTO> productos;
    private BigDecimal total;
    private Pedido.EstadoPedido estado;
    private LocalDateTime fechaPedido;
    private LocalDateTime fechaActualizacion;
}
