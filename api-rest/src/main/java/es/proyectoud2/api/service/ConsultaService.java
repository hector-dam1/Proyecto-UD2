package es.proyectoud2.api.service;

import es.proyectoud2.api.entity.Consulta;
import es.proyectoud2.api.repository.ConsultaRepository;
import es.proyectoud2.api.repository.ClienteRepository;
import es.proyectoud2.api.repository.MascotaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ConsultaService {
    private final ConsultaRepository repository;
    private final ClienteRepository clientes;
    private final MascotaRepository mascotas;
    public ConsultaService(ConsultaRepository repository, ClienteRepository clientes, MascotaRepository mascotas){this.repository=repository;this.clientes=clientes;this.mascotas=mascotas;}
    public List<Consulta> listar(){return repository.findAll();}
    public Consulta obtener(Integer id){return repository.findById(id).orElseThrow(()->new RecursoNoEncontradoException("No existe la consulta con id "+id));}
    @Transactional public Consulta crear(Consulta consulta){
        if(consulta.getCliente()==null || consulta.getCliente().getId()==null || consulta.getMascota()==null || consulta.getMascota().getId()==null)
            throw new IllegalArgumentException("Debes indicar cliente.id y mascota.id");
        consulta.setCliente(clientes.findById(consulta.getCliente().getId()).orElseThrow(()->new RecursoNoEncontradoException("No existe el cliente indicado")));
        consulta.setMascota(mascotas.findById(consulta.getMascota().getId()).orElseThrow(()->new RecursoNoEncontradoException("No existe la mascota indicada")));
        if(!consulta.getMascota().getCliente().getId().equals(consulta.getCliente().getId()))
            throw new IllegalArgumentException("La mascota no pertenece al cliente indicado");
        consulta.setId(null); return repository.save(consulta);
    }
    @Transactional public Consulta actualizar(Integer id, Consulta datos){
        Consulta actual=obtener(id);
        actual.setFecha(datos.getFecha()); actual.setNota(datos.getNota()); actual.setEstado(datos.getEstado());
        actual.setIdVeterinario(datos.getIdVeterinario());
        if(datos.getCliente()!=null && datos.getCliente().getId()!=null)
            actual.setCliente(clientes.findById(datos.getCliente().getId()).orElseThrow(()->new RecursoNoEncontradoException("No existe el cliente indicado")));
        if(datos.getMascota()!=null && datos.getMascota().getId()!=null)
            actual.setMascota(mascotas.findById(datos.getMascota().getId()).orElseThrow(()->new RecursoNoEncontradoException("No existe la mascota indicada")));
        if(!actual.getMascota().getCliente().getId().equals(actual.getCliente().getId()))
            throw new IllegalArgumentException("La mascota no pertenece al cliente indicado");
        return repository.save(actual);
    }
    public void eliminar(Integer id){repository.delete(obtener(id));}
}