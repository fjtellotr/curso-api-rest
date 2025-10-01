package idat.pe.mi_proyecto.controller;



import idat.pe.mi_proyecto.dto.request.UsuarioCreateDTO;
import idat.pe.mi_proyecto.dto.request.UsuarioUpdateDTO;
import idat.pe.mi_proyecto.dto.response.ApiResponse;
import idat.pe.mi_proyecto.dto.response.UsuarioResponseDTO;
import idat.pe.mi_proyecto.service.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/usuarios")
@CrossOrigin(origins = "*")
@Tag(name = "Usuarios", description = "API para gestión de usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    @Operation(summary = "Crear un nuevo usuario")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Usuario creado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Email ya existe")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> crearUsuario(
            @RequestBody @Valid UsuarioCreateDTO usuarioDTO) {

        UsuarioResponseDTO usuario = usuarioService.crearUsuario(usuarioDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Usuario creado exitosamente", usuario));
    }

    @Operation(summary = "Obtener usuario por ID")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Usuario encontrado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> obtenerUsuario(
            @Parameter(description = "ID del usuario") @PathVariable Long id) {

        UsuarioResponseDTO usuario = usuarioService.obtenerUsuarioPorId(id);
        return ResponseEntity.ok(ApiResponse.success("Usuario encontrado", usuario));
    }

    @Operation(summary = "Obtener todos los usuarios activos")
    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Lista de usuarios obtenida exitosamente")
    @GetMapping
    public ResponseEntity<ApiResponse<List<UsuarioResponseDTO>>> obtenerUsuariosActivos() {
        List<UsuarioResponseDTO> usuarios = usuarioService.obtenerUsuariosActivos();
        return ResponseEntity.ok(ApiResponse.success("Lista de usuarios obtenida exitosamente", usuarios));
    }

    @Operation(summary = "Obtener usuarios con paginación")
    @GetMapping("/paginated")
    public ResponseEntity<ApiResponse<Page<UsuarioResponseDTO>>> obtenerUsuariosPaginados(
            @Parameter(description = "Número de página (0-indexado)")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Tamaño de página")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Campo de ordenamiento")
            @RequestParam(defaultValue = "id") String sortBy) {

        Page<UsuarioResponseDTO> usuarios = usuarioService.obtenerUsuarios(page, size, sortBy);
        return ResponseEntity.ok(ApiResponse.success("Usuarios paginados obtenidos exitosamente", usuarios));
    }

    @Operation(summary = "Buscar usuarios por nombre")
    @GetMapping("/buscar")
    public ResponseEntity<ApiResponse<List<UsuarioResponseDTO>>> buscarUsuariosPorNombre(
            @Parameter(description = "Nombre a buscar") @RequestParam String nombre) {

        List<UsuarioResponseDTO> usuarios = usuarioService.buscarUsuariosPorNombre(nombre);
        return ResponseEntity.ok(ApiResponse.success("Búsqueda completada", usuarios));
    }

    @Operation(summary = "Buscar usuarios con filtros múltiples")
    @GetMapping("/buscar-con-filtros")
    public ResponseEntity<ApiResponse<Page<UsuarioResponseDTO>>> buscarUsuariosConFiltros(
            @Parameter(description = "Filtro por nombre (opcional)")
            @RequestParam(required = false) String nombre,

            @Parameter(description = "Filtro por email (opcional)")
            @RequestParam(required = false) String email,

            @Parameter(description = "Filtro por estado activo (opcional)")
            @RequestParam(required = false) Boolean activo,

            @Parameter(description = "Número de página")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Tamaño de página")
            @RequestParam(defaultValue = "10") int size) {

        Page<UsuarioResponseDTO> usuarios = usuarioService.buscarUsuariosConFiltros(
                nombre, email, activo, page, size);
        return ResponseEntity.ok(ApiResponse.success("Filtrado completado", usuarios));
    }

    @Operation(summary = "Actualizar usuario")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Usuario actualizado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Usuario no encontrado"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Email ya existe")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> actualizarUsuario(
            @Parameter(description = "ID del usuario") @PathVariable Long id,
            @RequestBody @Valid UsuarioUpdateDTO usuarioDTO) {

        UsuarioResponseDTO usuario = usuarioService.actualizarUsuario(id, usuarioDTO);
        return ResponseEntity.ok(ApiResponse.success("Usuario actualizado exitosamente", usuario));
    }

    @Operation(summary = "Desactivar usuario")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Usuario desactivado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<ApiResponse<Void>> desactivarUsuario(
            @Parameter(description = "ID del usuario") @PathVariable Long id) {

        usuarioService.desactivarUsuario(id);
        return ResponseEntity.ok(ApiResponse.success("Usuario desactivado exitosamente"));
    }

    @Operation(summary = "Eliminar usuario permanentemente")
    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Usuario eliminado exitosamente"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminarUsuario(
            @Parameter(description = "ID del usuario") @PathVariable Long id) {

        usuarioService.eliminarUsuario(id);
        return ResponseEntity.ok(ApiResponse.success("Usuario eliminado exitosamente"));
    }

    @Operation(summary = "Buscar usuario por email")
    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<UsuarioResponseDTO>> buscarUsuarioPorEmail(
            @Parameter(description = "Email del usuario") @PathVariable String email) {

        UsuarioResponseDTO usuario = usuarioService.buscarUsuarioPorEmail(email);
        return ResponseEntity.ok(ApiResponse.success("Usuario encontrado", usuario));
    }

    @Operation(summary = "Contar usuarios activos")
    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> contarUsuariosActivos() {
        long count = usuarioService.contarUsuariosActivos();
        return ResponseEntity.ok(ApiResponse.success("Conteo completado", count));
    }
}
