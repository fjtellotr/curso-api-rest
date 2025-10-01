package idat.pe.mi_proyecto.dto.request;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerfilCreateDTO {

    @Size(max = 500, message = "La biografía no debe superar los 500 caracteres")
    private String biografia;

    private LocalDate fechaNacimiento;

    @Size(max = 100, message = "La dirección no debe superar los 100 caracteres")
    private String direccion;

    @Size(max = 50, message = "La ciudad no debe superar los 50 caracteres")
    private String ciudad;

    @Size(max = 50, message = "El país no debe superar los 50 caracteres")
    private String pais;

    @Size(max = 255, message = "La URL de la foto no debe superar los 255 caracteres")
    private String fotoPerfil;
}
