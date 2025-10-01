package idat.pe.mi_proyecto.service;

import idat.pe.mi_proyecto.dto.request.UsuarioCreateDTO;
import idat.pe.mi_proyecto.dto.request.UsuarioUpdateDTO;
import idat.pe.mi_proyecto.dto.response.UsuarioResponseDTO;
import idat.pe.mi_proyecto.entity.Usuario;
import idat.pe.mi_proyecto.exception.UsuarioNotFoundException;
import idat.pe.mi_proyecto.exception.EmailAlreadyExistsException;
import idat.pe.mi_proyecto.mapper.UsuarioMapper;
import idat.pe.mi_proyecto.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private UsuarioMapper usuarioMapper;

    // Crear usuario
    @Transactional
    public UsuarioResponseDTO crearUsuario(UsuarioCreateDTO usuarioDTO) {
        // Validar que el email no exista
        if (usuarioRepository.existsByEmail(usuarioDTO.getEmail())) {
            throw new EmailAlreadyExistsException("Ya existe un usuario con el email: " + usuarioDTO.getEmail());
        }

        // Convertir DTO a Entity usando MapStruct
        Usuario usuario = usuarioMapper.toEntity(usuarioDTO);
        usuario.setActivo(true);

        // Guardar
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // Convertir Entity a ResponseDTO usando MapStruct
        return usuarioMapper.toResponseDTO(usuarioGuardado);
    }

    // Obtener usuario por ID
    public UsuarioResponseDTO obtenerUsuarioPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario no encontrado con ID: " + id));

        return usuarioMapper.toResponseDTO(usuario);
    }

    // Obtener todos los usuarios activos
    public List<UsuarioResponseDTO> obtenerUsuariosActivos() {
        List<Usuario> usuarios = usuarioRepository.findByActivoTrue();
        return usuarioMapper.toResponseDTOList(usuarios);
    }

    // Obtener usuarios con paginación
    public Page<UsuarioResponseDTO> obtenerUsuarios(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Usuario> usuariosPage = usuarioRepository.findByActivoTrue(pageable);

        return usuariosPage.map(usuarioMapper::toResponseDTO);
    }

    // Buscar usuarios por nombre
    public List<UsuarioResponseDTO> buscarUsuariosPorNombre(String nombre) {
        List<Usuario> usuarios = usuarioRepository.findByNombreContainingIgnoreCase(nombre);
        return usuarioMapper.toResponseDTOList(usuarios);
    }

    // Buscar usuarios con filtros
    public Page<UsuarioResponseDTO> buscarUsuariosConFiltros(String nombre, String email, Boolean activo,
                                                             int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("fechaCreacion").descending());
        Page<Usuario> usuariosPage = usuarioRepository.buscarConFiltros(nombre, email, activo, pageable);

        return usuariosPage.map(usuarioMapper::toResponseDTO);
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
        }

        // Actualizar campos usando MapStruct
        usuarioMapper.updateEntityFromDTO(usuarioDTO, usuario);

        // Guardar cambios
        Usuario usuarioActualizado = usuarioRepository.save(usuario);

        return usuarioMapper.toResponseDTO(usuarioActualizado);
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

        return usuarioMapper.toResponseDTO(usuario);
    }

    // Contar usuarios activos
    public long contarUsuariosActivos() {
        return usuarioRepository.countByActivoTrue();
    }
}
