package idat.pe.mi_proyecto.controller;

import idat.pe.mi_proyecto.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @GetMapping
    public ResponseEntity<ApiResponse<String>> getProductos() {
        return ResponseEntity.ok(ApiResponse.success("Lista de productos obtenida", "Lista de productos"));
    }
}
