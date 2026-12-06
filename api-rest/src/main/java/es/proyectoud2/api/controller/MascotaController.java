package es.proyectoud2.api.controller;

import es.proyectoud2.api.entity.Mascota;
import es.proyectoud2.api.service.MascotaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/mascota")
public class MascotaController {
    private final MascotaService service;
    public MascotaController(MascotaService service){this.service=service;}
    @GetMapping public List<Mascota> listar(){return service.listar();}
    @GetMapping("/{id}") public Mascota obtener(@PathVariable Integer id){return service.obtener(id);}
    @PostMapping public ResponseEntity<Mascota> crear(@Valid @RequestBody Mascota mascota){return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(mascota));}
    @PutMapping("/{id}") public Mascota actualizar(@PathVariable Integer id,@Valid @RequestBody Mascota mascota){return service.actualizar(id,mascota);}
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Integer id){service.eliminar(id);return ResponseEntity.noContent().build();}
}