package es.proyectoud2.api.entity;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity @Table(name="`Consulta`")
public class Consulta {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="ID_Consulta") private Integer id;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="ID_Cliente",nullable=false) @JsonBackReference("cliente-consultas") private Cliente cliente;
 @Transient private Integer clienteId;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="ID_Mascota",nullable=false) @JsonBackReference("mascota-consultas") private Mascota mascota;
 @Transient private Integer mascotaId;
 @NotNull @Column(name="ID_Veterinario",nullable=false) private Integer idVeterinario;
 @NotNull @Column(name="Fecha",nullable=false) private LocalDateTime fecha;
 @Column(name="Nota",columnDefinition="TEXT") private String nota;
 @NotBlank @Pattern(regexp="Pendiente|Asistida|No asistida") @Column(name="Estado",nullable=false) private String estado="Pendiente";
 public Integer getId(){return id;} public void setId(Integer v){id=v;}
 public Cliente getCliente(){return cliente;} public void setCliente(Cliente v){cliente=v;if(v!=null)clienteId=v.getId();}
 public Integer getClienteId(){return cliente!=null?cliente.getId():clienteId;} public void setClienteId(Integer v){clienteId=v;}
 public Mascota getMascota(){return mascota;} public void setMascota(Mascota v){mascota=v;if(v!=null)mascotaId=v.getId();}
 public Integer getMascotaId(){return mascota!=null?mascota.getId():mascotaId;} public void setMascotaId(Integer v){mascotaId=v;}
 public Integer getIdVeterinario(){return idVeterinario;} public void setIdVeterinario(Integer v){idVeterinario=v;}
 public LocalDateTime getFecha(){return fecha;} public void setFecha(LocalDateTime v){fecha=v;}
 public String getNota(){return nota;} public void setNota(String v){nota=v;}
 public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
}