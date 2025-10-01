package idat.pe.mi_proyecto.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponseDTO {
    private Long id;
    private String nombre;
    private String email;
    private String telefono;
    private Boolean activo;
    private Long perfilId;
    private List<RolResponseDTO> roles;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}
