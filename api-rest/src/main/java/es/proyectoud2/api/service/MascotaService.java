package es.proyectoud2.api.service;
import es.proyectoud2.api.entity.Mascota;
import es.proyectoud2.api.repository.MascotaRepository;
import es.proyectoud2.api.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class MascotaService {
 private final MascotaRepository repository; private final ClienteRepository clientes;
 public MascotaService(MascotaRepository repository,ClienteRepository clientes){this.repository=repository;this.clientes=clientes;}
 public List<Mascota> listar(){return repository.findAll();}
 public Mascota obtener(Integer id){return repository.findById(id).orElseThrow(()->new RecursoNoEncontradoException("No existe la mascota con id "+id));}
 @Transactional public Mascota crear(Mascota mascota){
  if(mascota.getClienteId()==null)throw new IllegalArgumentException("Debes indicar clienteId");
  mascota.setCliente(clientes.findById(mascota.getClienteId()).orElseThrow(()->new RecursoNoEncontradoException("No existe el cliente indicado")));
  mascota.setId(null);return repository.save(mascota);
 }
 @Transactional public Mascota actualizar(Integer id,Mascota datos){
  Mascota actual=obtener(id); actual.setNombre(datos.getNombre());actual.setRaza(datos.getRaza());
  actual.setFechaNacimiento(datos.getFechaNacimiento());actual.setFechaDefuncion(datos.getFechaDefuncion());
  actual.setNumChip(datos.getNumChip());actual.setPeso(datos.getPeso());actual.setEstado(datos.getEstado());
  if(datos.getClienteId()!=null)actual.setCliente(clientes.findById(datos.getClienteId()).orElseThrow(()->new RecursoNoEncontradoException("No existe el cliente indicado")));
  return repository.save(actual);
 }
 public void eliminar(Integer id){repository.delete(obtener(id));}
}