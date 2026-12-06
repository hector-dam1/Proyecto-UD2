package es.proyectoud2.api.entity;
import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity @Table(name="`Mascota`")
public class Mascota {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="ID_Mascota") private Integer id;
 @ManyToOne(fetch=FetchType.EAGER,optional=false) @JoinColumn(name="ID_Cliente",nullable=false) @JsonBackReference("cliente-mascotas") private Cliente cliente;
 @Transient private Integer clienteId;
 @NotBlank @Size(max=60) @Column(name="Nombre",nullable=false,length=60) private String nombre;
 @NotBlank @Size(max=80) @Column(name="Raza",nullable=false,length=80) private String raza;
 @NotNull @Column(name="Fecha_Nacimiento",nullable=false) private LocalDate fechaNacimiento;
 @Column(name="Fecha_Defuncion") private LocalDate fechaDefuncion;
 @NotBlank @Size(max=30) @Column(name="Num_Chip",nullable=false,unique=true,length=30) private String numChip;
 @DecimalMin("0.01") @Column(name="Peso",precision=6,scale=2) private BigDecimal peso;
 @Column(name="Estado",length=500) private String estado;
 @OneToMany(mappedBy="mascota",fetch=FetchType.EAGER) @JsonManagedReference("mascota-consultas") private Set<Consulta> consultas=new HashSet<>();
 public Integer getId(){return id;} public void setId(Integer v){id=v;}
 public Cliente getCliente(){return cliente;} public void setCliente(Cliente v){cliente=v; if(v!=null) clienteId=v.getId();}
 public Integer getClienteId(){return cliente!=null?cliente.getId():clienteId;} public void setClienteId(Integer v){clienteId=v;}
 public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
 public String getRaza(){return raza;} public void setRaza(String v){raza=v;}
 public LocalDate getFechaNacimiento(){return fechaNacimiento;} public void setFechaNacimiento(LocalDate v){fechaNacimiento=v;}
 public LocalDate getFechaDefuncion(){return fechaDefuncion;} public void setFechaDefuncion(LocalDate v){fechaDefuncion=v;}
 public String getNumChip(){return numChip;} public void setNumChip(String v){numChip=v;}
 public BigDecimal getPeso(){return peso;} public void setPeso(BigDecimal v){peso=v;}
 public String getEstado(){return estado;} public void setEstado(String v){estado=v;}
 public Set<Consulta> getConsultas(){return consultas;} public void setConsultas(Set<Consulta> v){consultas=v;}
}