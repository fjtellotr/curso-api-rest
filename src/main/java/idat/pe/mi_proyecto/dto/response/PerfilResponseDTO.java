package idat.pe.mi_proyecto.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerfilResponseDTO {
    private Long id;
    private String biografia;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String ciudad;
    private String pais;
    private String fotoPerfil;
    private Long usuarioId;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
}
