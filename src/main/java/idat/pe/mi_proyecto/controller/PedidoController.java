package idat.pe.mi_proyecto.controller;

import idat.pe.mi_proyecto.dto.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @GetMapping
    public ResponseEntity<ApiResponse<String>> getPedidos() {
        return ResponseEntity.ok(ApiResponse.success("Lista de pedidos obtenida", "Lista de pedidos"));
    }
}
