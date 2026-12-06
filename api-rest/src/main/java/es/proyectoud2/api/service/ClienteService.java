package es.proyectoud2.api.service;

import es.proyectoud2.api.entity.Cliente;
import es.proyectoud2.api.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repository;
    public ClienteService(ClienteRepository repository){this.repository=repository;}
    public List<Cliente> listar(){return repository.findAll();}
    public Cliente obtener(Integer id){return repository.findById(id).orElseThrow(()->new RecursoNoEncontradoException("No existe el cliente con id "+id));}
    public Cliente crear(Cliente cliente){cliente.setId(null); return repository.save(cliente);}
    public Cliente actualizar(Integer id, Cliente datos){
        Cliente actual=obtener(id);
        actual.setDniNif(datos.getDniNif()); actual.setNombre(datos.getNombre());
        actual.setApellidos(datos.getApellidos()); actual.setTelefono(datos.getTelefono());
        actual.setDireccion(datos.getDireccion()); actual.setEmail(datos.getEmail());
        return repository.save(actual);
    }
    public void eliminar(Integer id){repository.delete(obtener(id));}
}