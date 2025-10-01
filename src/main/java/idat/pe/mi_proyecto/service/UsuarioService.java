package idat.pe.mi_proyecto.service;

import idat.pe.mi_proyecto.dto.request.UsuarioCreateDTO;
import idat.pe.mi_proyecto.dto.request.UsuarioUpdateDTO;
import idat.pe.mi_proyecto.dto.response.UsuarioResponseDTO;
import idat.pe.mi_proyecto.entity.Usuario;
import idat.pe.mi_proyecto.exception.UsuarioNotFoundException;
import idat.pe.mi_proyecto.exception.EmailAlreadyExistsException;
import idat.pe.mi_proyecto.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    // Crear usuario
    @Transactional
    public UsuarioResponseDTO crearUsuario(UsuarioCreateDTO usuarioDTO) {
        // Validar que el email no exista
        if (usuarioRepository.existsByEmail(usuarioDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Ya existe un usuario con el email: " + usuarioDTO.getEmail());
        }

        // Crear entidad
        Usuario usuario = new Usuario();
        usuario.setNombre(usuarioDTO.getNombre());
        usuario.setEmail(usuarioDTO.getEmail());
        usuario.setTelefono(usuarioDTO.getTelefono());
        usuario.setActivo(true);

        // Guardar
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        return convertirAResponseDTO(usuarioGuardado);
    }

    // Obtener usuario por ID
    public UsuarioResponseDTO obtenerUsuarioPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario no encontrado con ID: " + id));

        return convertirAResponseDTO(usuario);
    }

    // Obtener todos los usuarios activos
    public List<UsuarioResponseDTO> obtenerUsuariosActivos() {
        List<Usuario> usuarios = usuarioRepository.findByActivoTrue();
        return usuarios.stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    // Obtener usuarios con paginación
    public Page<UsuarioResponseDTO> obtenerUsuarios(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Usuario> usuariosPage = usuarioRepository.findByActivoTrue(pageable);

        return usuariosPage.map(this::convertirAResponseDTO);
    }

    // Buscar usuarios por nombre
    public List<UsuarioResponseDTO> buscarUsuariosPorNombre(String nombre) {
        List<Usuario> usuarios = usuarioRepository.findByNombreContainingIgnoreCase(nombre);
        return usuarios.stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    // Buscar usuarios con filtros
    public Page<UsuarioResponseDTO> buscarUsuariosConFiltros(String nombre, String email, Boolean activo,
                                                             int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("fechaCreacion").descending());
        Page<Usuario> usuariosPage = usuarioRepository.buscarConFiltros(nombre, email, activo, pageable);

        return usuariosPage.map(this::convertirAResponseDTO);
    }

    // Actualizar usuario
    @Transactional
    public UsuarioResponseDTO actualizarUsuario(Long id, UsuarioUpdateDTO usuarioDTO) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario no encontrado con ID: " + id));

        // Validar email único si se está cambiando
        if (usuarioDTO.getEmail() != null && !usuarioDTO.getEmail().equals(usuario.getEmail())) {
            if (usuarioRepository.existsByEmail(usuarioDTO.getEmail())) {
                throw new EmailAlreadyExistsException("Ya existe un usuario con el email: " + usuarioDTO.getEmail());
            }
            usuario.setEmail(usuarioDTO.getEmail());
        }

        // Actualizar campos
        if (usuarioDTO.getNombre() != null) {
            usuario.setNombre(usuarioDTO.getNombre());
        }

        if (usuarioDTO.getTelefono() != null) {
            usuario.setTelefono(usuarioDTO.getTelefono());
        }

        if (usuarioDTO.getActivo() != null) {
            usuario.setActivo(usuarioDTO.getActivo());
        }

        // Guardar cambios
        Usuario usuarioActualizado = usuarioRepository.save(usuario);

        return convertirAResponseDTO(usuarioActualizado);
    }

    // Desactivar usuario (soft delete)
    @Transactional
    public void desactivarUsuario(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario no encontrado con ID: " + id));

        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }

    // Eliminar usuario completamente
    @Transactional
    public void eliminarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)) {
            throw new UsuarioNotFoundException("Usuario no encontrado con ID: " + id);
        }

        usuarioRepository.deleteById(id);
    }

    // Buscar usuario por email
    public UsuarioResponseDTO buscarUsuarioPorEmail(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario no encontrado con email: " + email));

        return convertirAResponseDTO(usuario);
    }

    // Contar usuarios activos
    public long contarUsuariosActivos() {
        return usuarioRepository.countByActivoTrue();
    }

    // Método privado para convertir Entity a DTO
    private UsuarioResponseDTO convertirAResponseDTO(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        dto.setTelefono(usuario.getTelefono());
        dto.setActivo(usuario.getActivo());
        dto.setFechaCreacion(usuario.getFechaCreacion());
        dto.setFechaActualizacion(usuario.getFechaActualizacion());
        return dto;
    }
}
