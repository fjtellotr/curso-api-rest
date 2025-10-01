package idat.pe.mi_proyecto.dto.request;

import idat.pe.mi_proyecto.entity.Pedido;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PedidoCreateDTO {

    private String numeroPedido;

    @NotNull(message = "El usuario es obligatorio")
    private Long usuarioId;

    @NotEmpty(message = "Debe incluir al menos un producto")
    private List<Long> productosIds;

    private BigDecimal total;

    private Pedido.EstadoPedido estado;
}
