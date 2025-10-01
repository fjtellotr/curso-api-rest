package idat.pe.mi_proyecto.dto.response;

import java.time.LocalDateTime;
import java.util.List;


public class ErrorResponse {
    private String codigo;
    private String mensaje;
    private LocalDateTime timestamp;
    private String path;
    private List<String> detalles;

    public ErrorResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ErrorResponse(String codigo, String mensaje) {
        this();
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public ErrorResponse(String codigo, String mensaje, String path) {
        this(codigo, mensaje);
        this.path = path;
    }

    public ErrorResponse(String codigo, String mensaje, List<String> detalles) {
        this(codigo, mensaje);
        this.detalles = detalles;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public List<String> getDetalles() { return detalles; }
    public void setDetalles(List<String> detalles) { this.detalles = detalles; }
}
