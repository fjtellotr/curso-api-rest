package idat.pe.mi_proyecto.repository;

import idat.pe.mi_proyecto.entity.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface  UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Métodos de consulta derivados del nombre
    Optional<Usuario> findByEmail(String email);

    List<Usuario> findByNombreContainingIgnoreCase(String nombre);

    List<Usuario> findByActivoTrue();

    Page<Usuario> findByActivoTrue(Pageable pageable);

    boolean existsByEmail(String email);

    long countByActivoTrue();

    // Consultas JPQL personalizadas
    @Query("SELECT u FROM Usuario u WHERE u.nombre LIKE %:nombre% AND u.activo = true")
    List<Usuario> buscarUsuariosActivosPorNombre(@Param("nombre") String nombre);

    @Query("SELECT u FROM Usuario u WHERE u.fechaCreacion BETWEEN :inicio AND :fin")
    List<Usuario> findByFechaCreacionBetween(
            @Param("inicio") LocalDateTime inicio,
            @Param("fin") LocalDateTime fin
    );

    @Query(value = "SELECT COUNT(*) FROM usuarios WHERE activo = true", nativeQuery = true)
    long contarUsuariosActivos();

    // Operaciones de modificación
    @Modifying
    @Query("UPDATE Usuario u SET u.activo = false WHERE u.id = :id")
    void desactivarUsuario(@Param("id") Long id);

    @Modifying
    @Query("UPDATE Usuario u SET u.activo = false WHERE u.fechaCreacion < :fecha")
    void desactivarUsuariosAntiguos(@Param("fecha") LocalDateTime fecha);

    // Consulta compleja con múltiples parámetros
    @Query("SELECT u FROM Usuario u WHERE " +
            "(:nombre IS NULL OR LOWER(u.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))) AND " +
            "(:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%'))) AND " +
            "(:activo IS NULL OR u.activo = :activo)")
    Page<Usuario> buscarConFiltros(
            @Param("nombre") String nombre,
            @Param("email") String email,
            @Param("activo") Boolean activo,
            Pageable pageable
    );
}
