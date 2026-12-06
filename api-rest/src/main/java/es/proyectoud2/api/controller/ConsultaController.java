package es.proyectoud2.api.controller;

import es.proyectoud2.api.entity.Consulta;
import es.proyectoud2.api.service.ConsultaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/consulta")
public class ConsultaController {
    private final ConsultaService service;
    public ConsultaController(ConsultaService service){this.service=service;}
    @GetMapping public List<Consulta> listar(){return service.listar();}
    @GetMapping("/{id}") public Consulta obtener(@PathVariable Integer id){return service.obtener(id);}
    @PostMapping public ResponseEntity<Consulta> crear(@Valid @RequestBody Consulta consulta){return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(consulta));}
    @PutMapping("/{id}") public Consulta actualizar(@PathVariable Integer id,@Valid @RequestBody Consulta consulta){return service.actualizar(id,consulta);}
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Integer id){service.eliminar(id);return ResponseEntity.noContent().build();}
}