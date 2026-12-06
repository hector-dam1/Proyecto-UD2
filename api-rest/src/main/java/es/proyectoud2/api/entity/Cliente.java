package es.proyectoud2.api.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="Cliente")
public class Cliente {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="ID_Cliente") private Integer id;
    @NotBlank @Size(max=15) @Column(name="DNI_NIF",nullable=false,unique=true,length=15) private String dniNif;
    @NotBlank @Size(max=60) @Column(name="Nombre",nullable=false,length=60) private String nombre;
    @NotBlank @Size(max=100) @Column(name="Apellidos",nullable=false,length=100) private String apellidos;
    @NotBlank @Pattern(regexp="\\+34[0-9]{9}") @Column(name="Telefono",nullable=false,length=16) private String telefono;
    @NotBlank @Size(max=180) @Column(name="Direccion",nullable=false,length=180) private String direccion;
    @Email @Size(max=120) @Column(name="Email",length=120) private String email;
    @OneToMany(mappedBy="cliente",fetch=FetchType.EAGER) @JsonManagedReference("cliente-mascotas") private List<Mascota> mascotas=new ArrayList<>();
    @OneToMany(mappedBy="cliente",fetch=FetchType.EAGER) @JsonManagedReference("cliente-consultas") private List<Consulta> consultas=new ArrayList<>();
    public Integer getId(){return id;} public void setId(Integer v){id=v;}
    public String getDniNif(){return dniNif;} public void setDniNif(String v){dniNif=v;}
    public String getNombre(){return nombre;} public void setNombre(String v){nombre=v;}
    public String getApellidos(){return apellidos;} public void setApellidos(String v){apellidos=v;}
    public String getTelefono(){return telefono;} public void setTelefono(String v){telefono=v;}
    public String getDireccion(){return direccion;} public void setDireccion(String v){direccion=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public List<Mascota> getMascotas(){return mascotas;} public void setMascotas(List<Mascota> v){mascotas=v;}
    public List<Consulta> getConsultas(){return consultas;} public void setConsultas(List<Consulta> v){consultas=v;}
}