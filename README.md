# 🚀 API RESTful con Spring Boot

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen)
![Java](https://img.shields.io/badge/Java-17-orange)
![MapStruct](https://img.shields.io/badge/MapStruct-1.5.5-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![License](https://img.shields.io/badge/License-MIT-yellow)

API RESTful desarrollada con Spring Boot que implementa un sistema de gestión de usuarios, productos, pedidos y categorías con relaciones JPA y mappers automáticos.

---

## 📋 Tabla de Contenidos

- [Características](#-características)
- [Tecnologías](#-tecnologías)
- [Arquitectura](#-arquitectura)
- [Requisitos Previos](#-requisitos-previos)
- [Instalación](#-instalación)
- [Configuración](#-configuración)
- [Ejecutar la Aplicación](#-ejecutar-la-aplicación)
- [Estructura del Proyecto](#-estructura-del-proyecto)
- [Endpoints de la API](#-endpoints-de-la-api)
- [Relaciones JPA](#-relaciones-jpa)
- [Mappers con MapStruct](#-mappers-con-mapstruct)
- [Formato de Respuestas](#-formato-de-respuestas)
- [Documentación de la API](#-documentación-de-la-api)
- [Testing](#-testing)
- [Contribuir](#-contribuir)

---

## ✨ Características

### Funcionalidades Principales
- ✅ **CRUD completo** para Usuarios, Productos, Pedidos y Categorías
- ✅ **Relaciones JPA** (OneToOne, OneToMany, ManyToOne, ManyToMany)
- ✅ **Mappers automáticos** con MapStruct
- ✅ **Validaciones** con Bean Validation
- ✅ **Respuestas estandarizadas** con estructura `status`, `mensaje`, `data`
- ✅ **Manejo global de excepciones**
- ✅ **Paginación y ordenamiento**
- ✅ **Búsqueda con filtros múltiples**
- ✅ **Soft delete** (eliminación lógica)
- ✅ **Documentación interactiva** con Swagger/OpenAPI
- ✅ **Seguridad básica** con Spring Security
- ✅ **CORS habilitado**

### Características Técnicas
- 🏗️ Arquitectura en capas (Controller → Service → Repository)
- 🔄 Conversión automática DTO ↔ Entity con MapStruct
- 📊 Auditoría automática con timestamps
- 🔍 Índices de base de datos optimizados
- 🛡️ Manejo centralizado de errores
- 📝 Logging integrado
- 🔧 DevTools para desarrollo en caliente

---

## 🛠️ Tecnologías

### Backend
- **Spring Boot** 3.5.6
- **Spring Data JPA** - Persistencia de datos
- **Spring Security** - Seguridad
- **Spring Validation** - Validaciones
- **MapStruct** 1.5.5 - Mapeo automático DTO/Entity
- **Lombok** - Reducción de código boilerplate

### Base de Datos
- **MySQL** 8.0+ (Producción)
- **H2** (Testing)

### Documentación
- **SpringDoc OpenAPI** 2.8.0 - Swagger UI

### Build & Gestión
- **Maven** 3.8+
- **Java** 17

---

## 🏛️ Arquitectura

```
┌─────────────────────────────────────────────────────┐
│                   Cliente (HTTP)                     │
└──────────────────────┬──────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────┐
│              Controllers (REST API)                  │
│  - UsuarioController                                 │
│  - ProductoController                                │
│  - PedidoController                                  │
│  - MapperTestController                              │
└──────────────────────┬──────────────────────────────┘
                       │
┌──────────────────────▼──────────────────────────────┐
│            Services (Lógica de Negocio)              │
│  - UsuarioService                                    │
│  - Validaciones                                      │
│  - Transacciones                                     │
└──────────────────────┬──────────────────────────────┘
                       │
        ┌──────────────┼──────────────┐
        │              │              │
┌───────▼──────┐ ┌────▼─────┐ ┌──────▼────────┐
│   Mappers    │ │Repository│ │  Exceptions   │
│  (MapStruct) │ │   (JPA)  │ │   Handlers    │
└──────────────┘ └────┬─────┘ └───────────────┘
                      │
              ┌───────▼────────┐
              │  MySQL Database│
              └────────────────┘
```

---

## 📦 Requisitos Previos

Antes de comenzar, asegúrate de tener instalado:

- ☑️ **Java 17** o superior
- ☑️ **Maven 3.8+**
- ☑️ **MySQL 8.0+**
- ☑️ **Git**
- ☑️ IDE recomendado: IntelliJ IDEA / Eclipse / VS Code

---

## 🔧 Instalación

### 1. Clonar el repositorio
```bash
git clone <url-del-repositorio>
cd mi-proyecto
```

### 2. Crear base de datos en MySQL
```sql
CREATE DATABASE mi_proyecto;
CREATE USER 'mi_usuario'@'localhost' IDENTIFIED BY 'mi_password';
GRANT ALL PRIVILEGES ON mi_proyecto.* TO 'mi_usuario'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Configurar application.properties
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Edita el archivo y configura tu base de datos:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mi_proyecto
spring.datasource.username=mi_usuario
spring.datasource.password=mi_password
```

### 4. Compilar el proyecto
```bash
mvn clean install
```

---

## ⚙️ Configuración

### application.properties

```properties
# Configuración del servidor
server.port=8080

# Configuración de MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/mi_proyecto
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Logging
logging.level.idat.pe.mi_proyecto=DEBUG
logging.level.org.hibernate.SQL=DEBUG

# Swagger/OpenAPI
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

---

## 🚀 Ejecutar la Aplicación

### Modo Desarrollo (con DevTools)
```bash
mvn spring-boot:run
```

### Ejecutar con Maven Wrapper
```bash
./mvnw spring-boot:run
```

### Generar JAR y ejecutar
```bash
mvn clean package
java -jar target/mi-proyecto-0.0.1-SNAPSHOT.jar
```

La aplicación estará disponible en: **http://localhost:8080**

---

## 📁 Estructura del Proyecto

```
mi-proyecto/
│
├── src/
│   ├── main/
│   │   ├── java/idat/pe/mi_proyecto/
│   │   │   ├── config/              # Configuraciones
│   │   │   │   ├── CorsConfig.java
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   ├── SwaggerConfig.java
│   │   │   │   └── ValidationConfig.java
│   │   │   │
│   │   │   ├── controller/          # Controladores REST
│   │   │   │   ├── UsuarioController.java
│   │   │   │   ├── ProductoController.java
│   │   │   │   ├── PedidoController.java
│   │   │   │   └── MapperTestController.java
│   │   │   │
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── request/
│   │   │   │   │   ├── UsuarioCreateDTO.java
│   │   │   │   │   ├── UsuarioUpdateDTO.java
│   │   │   │   │   ├── ProductoCreateDTO.java
│   │   │   │   │   ├── PedidoCreateDTO.java
│   │   │   │   │   └── ...
│   │   │   │   └── response/
│   │   │   │       ├── ApiResponse.java
│   │   │   │       ├── UsuarioResponseDTO.java
│   │   │   │       ├── ProductoResponseDTO.java
│   │   │   │       ├── ErrorResponse.java
│   │   │   │       └── ...
│   │   │   │
│   │   │   ├── entity/              # Entidades JPA
│   │   │   │   ├── Usuario.java
│   │   │   │   ├── Producto.java
│   │   │   │   ├── Pedido.java
│   │   │   │   ├── Categoria.java
│   │   │   │   ├── Perfil.java
│   │   │   │   └── Rol.java
│   │   │   │
│   │   │   ├── exception/           # Excepciones personalizadas
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── UsuarioNotFoundException.java
│   │   │   │   ├── ProductoNotFoundException.java
│   │   │   │   └── EmailAlreadyExistsException.java
│   │   │   │
│   │   │   ├── mapper/              # Mappers de MapStruct
│   │   │   │   ├── UsuarioMapper.java
│   │   │   │   ├── ProductoMapper.java
│   │   │   │   ├── PedidoMapper.java
│   │   │   │   ├── CategoriaMapper.java
│   │   │   │   ├── PerfilMapper.java
│   │   │   │   └── RolMapper.java
│   │   │   │
│   │   │   ├── repository/          # Repositorios JPA
│   │   │   │   ├── UsuarioRepository.java
│   │   │   │   ├── ProductoRepository.java
│   │   │   │   └── ...
│   │   │   │
│   │   │   ├── service/             # Servicios de negocio
│   │   │   │   ├── UsuarioService.java
│   │   │   │   └── ...
│   │   │   │
│   │   │   └── MiProyectoApplication.java
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── ...
│   │
│   └── test/                        # Tests unitarios
│       └── java/idat/pe/mi_proyecto/
│           └── mapper/
│               ├── UsuarioMapperTest.java
│               └── ProductoMapperTest.java
│
├── target/
│   └── generated-sources/
│       └── annotations/             # Mappers generados por MapStruct
│           └── idat/pe/mi_proyecto/mapper/
│               ├── UsuarioMapperImpl.java
│               └── ...
│
├── pom.xml
├── README.md
├── MAPPER_EXPLICACION.md           # Documentación de mappers
└── .gitignore
```

---

## 🌐 Endpoints de la API

### Usuarios

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/v1/usuarios` | Obtener todos los usuarios activos |
| GET | `/api/v1/usuarios/{id}` | Obtener usuario por ID |
| GET | `/api/v1/usuarios/paginated` | Obtener usuarios paginados |
| GET | `/api/v1/usuarios/buscar?nombre={nombre}` | Buscar usuarios por nombre |
| GET | `/api/v1/usuarios/email/{email}` | Buscar usuario por email |
| GET | `/api/v1/usuarios/count` | Contar usuarios activos |
| POST | `/api/v1/usuarios` | Crear nuevo usuario |
| PUT | `/api/v1/usuarios/{id}` | Actualizar usuario |
| PATCH | `/api/v1/usuarios/{id}/desactivar` | Desactivar usuario |
| DELETE | `/api/v1/usuarios/{id}` | Eliminar usuario |

### Productos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/productos` | Listar productos |

### Pedidos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/pedidos` | Listar pedidos |

### Test Mappers
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/test/mappers/usuario/to-entity` | Probar conversión DTO → Entity |
| GET | `/api/test/mappers/usuario/to-dto` | Probar conversión Entity → DTO |
| POST | `/api/test/mappers/producto/to-entity` | Probar conversión Producto DTO → Entity |
| GET | `/api/test/mappers/producto/to-dto` | Probar conversión Producto Entity → DTO |

---

## 🔗 Relaciones JPA

### OneToOne
```java
Usuario ↔ Perfil
```
- Un usuario tiene un perfil
- Usuario es el lado propietario (@JoinColumn)

### ManyToOne
```java
Producto → Categoria
Pedido → Usuario
```
- Muchos productos pertenecen a una categoría
- Muchos pedidos pertenecen a un usuario

### ManyToMany
```java
Usuario ↔ Rol (Tabla: usuario_rol)
Pedido ↔ Producto (Tabla: pedido_producto)
```
- Un usuario puede tener varios roles
- Un pedido puede contener varios productos

### OneToMany (Inverso de ManyToOne)
```java
Usuario → Pedidos
Categoria → Productos
```

---

## 🗺️ Mappers con MapStruct

MapStruct genera automáticamente código para convertir entre DTOs y Entities.

### Ejemplo de uso:

```java
// DTO → Entity
Usuario usuario = usuarioMapper.toEntity(usuarioCreateDTO);

// Entity → ResponseDTO
UsuarioResponseDTO responseDTO = usuarioMapper.toResponseDTO(usuario);

// Lista Entity → Lista ResponseDTO
List<UsuarioResponseDTO> lista = usuarioMapper.toResponseDTOList(usuarios);

// Actualización parcial (ignora nulls)
usuarioMapper.updateEntityFromDTO(usuarioUpdateDTO, usuario);
```

### Configuración de mappers:

```java
@Mapper(componentModel = "spring", uses = {RolMapper.class})
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    Usuario toEntity(UsuarioCreateDTO dto);

    @Mapping(source = "perfil.id", target = "perfilId")
    UsuarioResponseDTO toResponseDTO(Usuario usuario);
}
```

📖 **Ver documentación detallada:** [MAPPER_EXPLICACION.md](MAPPER_EXPLICACION.md)

---

## 📤 Formato de Respuestas

Todas las respuestas de la API siguen este formato estándar:

### Respuesta Exitosa
```json
{
  "status": true,
  "mensaje": "Usuario creado exitosamente",
  "data": {
    "id": 1,
    "nombre": "Juan Pérez",
    "email": "juan@example.com",
    "telefono": "987654321",
    "activo": true,
    "perfilId": null,
    "roles": [],
    "fechaCreacion": "2025-10-01T10:30:00",
    "fechaActualizacion": "2025-10-01T10:30:00"
  },
  "timestamp": "2025-10-01T10:30:00"
}
```

### Respuesta de Error
```json
{
  "status": false,
  "mensaje": "Usuario no encontrado",
  "data": {
    "codigo": null,
    "mensaje": "Usuario no encontrado con ID: 999",
    "detalles": "uri=/api/v1/usuarios/999",
    "timestamp": "2025-10-01T10:30:00"
  },
  "timestamp": "2025-10-01T10:30:00"
}
```

### Respuesta de Validación
```json
{
  "status": false,
  "mensaje": "Error de validación",
  "data": {
    "nombre": "El nombre es obligatorio",
    "email": "El email debe ser válido"
  },
  "timestamp": "2025-10-01T10:30:00"
}
```

---

## 📚 Documentación de la API

### Swagger UI (Interactivo)
Una vez que la aplicación esté ejecutándose, visita:

```
http://localhost:8080/swagger-ui.html
```

### OpenAPI JSON
```
http://localhost:8080/api-docs
```

---

## 🧪 Testing

### Ejecutar todos los tests
```bash
mvn test
```

### Ejecutar tests específicos
```bash
mvn test -Dtest=UsuarioMapperTest
```

### Cobertura de tests
```bash
mvn clean verify
```

### Tests disponibles:
- ✅ `UsuarioMapperTest` - Pruebas de mapeo de usuarios
- ✅ `ProductoMapperTest` - Pruebas de mapeo de productos

---

## 📝 Ejemplos de Uso

### Crear un usuario
```bash
curl -X POST http://localhost:8080/api/v1/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan Pérez",
    "email": "juan@example.com",
    "telefono": "987654321"
  }'
```

### Obtener todos los usuarios
```bash
curl http://localhost:8080/api/v1/usuarios
```

### Buscar usuario por ID
```bash
curl http://localhost:8080/api/v1/usuarios/1
```

### Actualizar usuario
```bash
curl -X PUT http://localhost:8080/api/v1/usuarios/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan Carlos Pérez",
    "telefono": "912345678"
  }'
```

### Desactivar usuario
```bash
curl -X PATCH http://localhost:8080/api/v1/usuarios/1/desactivar
```

---

## 🔒 Seguridad

La aplicación incluye configuración básica de Spring Security:

- CORS habilitado para desarrollo
- Configuración de autenticación básica
- Endpoints públicos configurables

Para personalizar la seguridad, edita: `config/SecurityConfig.java`

---

## 📊 Base de Datos

### Tablas principales:
- `usuarios`
- `productos`
- `pedidos`
- `categorias`
- `perfiles`
- `roles`

### Tablas de relación (ManyToMany):
- `usuario_rol`
- `pedido_producto`

### Índices optimizados:
- Email de usuario (único)
- Nombre de usuario
- Categoría de producto
- Estado de pedido

---

## 🛠️ Troubleshooting

### Error: "JAVA_HOME not defined"
```bash
export JAVA_HOME=/path/to/java17
```

### Error: "Access denied for user"
Verifica las credenciales en `application.properties`

### Error: "Port 8080 already in use"
Cambia el puerto en `application.properties`:
```properties
server.port=8081
```

### Los mappers no se generan
```bash
mvn clean compile
```

---

## 📖 Recursos Adicionales

- [Documentación de Spring Boot](https://spring.io/projects/spring-boot)
- [Documentación de MapStruct](https://mapstruct.org/)
- [Guía de Spring Data JPA](https://spring.io/guides/gs/accessing-data-jpa/)
- [Bean Validation](https://beanvalidation.org/)
- [Swagger/OpenAPI](https://springdoc.org/)

---

## 👥 Contribuir

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -am 'Agregar nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

---

## 📄 Licencia

Este proyecto está bajo la Licencia MIT.

---

## ✉️ Contacto

**Proyecto:** API RESTful Spring Boot
**Institución:** IDAT
**Curso:** Desarrollo de Servicios Web 2

---

## 🎯 Roadmap

- [ ] Implementar autenticación JWT
- [ ] Agregar tests de integración
- [ ] Implementar caché con Redis
- [ ] Agregar métricas con Actuator
- [ ] Dockerizar la aplicación
- [ ] CI/CD con GitHub Actions
- [ ] Deploy en AWS/Heroku

---

**¡Gracias por usar este proyecto! 🚀**
