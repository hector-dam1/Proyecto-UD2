package es.proyectoud2.api.controller;

import es.proyectoud2.api.entity.Cliente;
import es.proyectoud2.api.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {
    private final ClienteService service;
    public ClienteController(ClienteService service){this.service=service;}
    @GetMapping public List<Cliente> listar(){return service.listar();}
    @GetMapping("/{id}") public Cliente obtener(@PathVariable Integer id){return service.obtener(id);}
    @PostMapping public ResponseEntity<Cliente> crear(@Valid @RequestBody Cliente cliente){return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(cliente));}
    @PutMapping("/{id}") public Cliente actualizar(@PathVariable Integer id,@Valid @RequestBody Cliente cliente){return service.actualizar(id,cliente);}
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Integer id){service.eliminar(id);return ResponseEntity.noContent().build();}
}