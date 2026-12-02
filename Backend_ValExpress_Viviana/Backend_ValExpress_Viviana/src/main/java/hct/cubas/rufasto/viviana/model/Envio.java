package hct.cubas.rufasto.viviana.model;
import jakarta.persistence.*;import jakarta.validation.constraints.*;import java.math.BigDecimal;import java.time.LocalDateTime;
@Entity @Table(name="envio") public class Envio {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Integer id;
@NotBlank @Size(max=30) @Column(name="codigo") public String codigo;
@NotBlank @Size(max=100) @Column(name="remitente") public String remitente;
@NotBlank @Size(max=100) @Column(name="destinatario") public String destinatario;
@NotBlank @Pattern(regexp="[0-9]{8,12}") @Column(name="documento") public String documento;
@Pattern(regexp="[0-9]{9}") @Column(name="telefono") public String telefono;
@NotNull @Positive @Digits(integer=8,fraction=2) @Column(name="peso") public BigDecimal peso;
@NotBlank @Size(max=30) @Column(name="tipoServicio") public String tipoServicio;
@NotBlank @Size(max=60) @Column(name="departamento") public String departamento;
@NotBlank @Size(max=60) @Column(name="provincia") public String provincia;
@NotBlank @Size(max=60) @Column(name="distrito") public String distrito;
@NotBlank @Size(max=200) @Column(name="direccion") public String direccion;
@NotBlank @Pattern(regexp="Pendiente|En tránsito|Entregado|Cancelado") @Column(name="estadoEnvio") public String estadoEnvio;
@Column(name="fechaRegistro") public LocalDateTime fechaRegistro; public boolean activo=true;
}