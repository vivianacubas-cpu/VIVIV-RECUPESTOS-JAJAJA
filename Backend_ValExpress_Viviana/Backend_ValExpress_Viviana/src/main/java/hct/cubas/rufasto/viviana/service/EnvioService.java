package hct.cubas.rufasto.viviana.service;

import hct.cubas.rufasto.viviana.model.Envio;
import hct.cubas.rufasto.viviana.repository.EnvioRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.Validator;
import org.apache.commons.csv.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
@Service
public class EnvioService {
 private final EnvioRepository repo;
 private final Validator validator;
 public EnvioService(EnvioRepository repo,Validator validator){this.repo=repo;this.validator=validator;}
 public java.util.List<Envio> listar(){return repo.findAllByOrderByFechaRegistroDesc();}
 public Envio buscar(int id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 public Envio registrar(Envio e){e.id=null;e.activo=true;e.fechaRegistro=java.time.LocalDateTime.now();return repo.save(e);}
 public Envio editar(int id,Envio d){Envio e=buscar(id);e.codigo=d.codigo;e.remitente=d.remitente;e.destinatario=d.destinatario;e.documento=d.documento;e.telefono=d.telefono;e.peso=d.peso;e.tipoServicio=d.tipoServicio;e.departamento=d.departamento;e.provincia=d.provincia;e.distrito=d.distrito;e.direccion=d.direccion;e.estadoEnvio=d.estadoEnvio;return repo.save(e);}
 public Envio estado(int id,boolean activo){Envio e=buscar(id);e.activo=activo;return repo.save(e);}
 public int importar(MultipartFile archivo) throws IOException {
  java.util.List<Envio> lista=new ArrayList<>();
  try(var reader=new InputStreamReader(archivo.getInputStream(),StandardCharsets.UTF_8);var csv=CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build().parse(reader)){
   for(var r:csv){Envio e=new Envio();e.codigo=r.get("codigo").trim();e.remitente=r.get("remitente").trim();e.destinatario=r.get("destinatario").trim();e.documento=r.get("documento").trim();e.telefono=r.get("telefono").trim();e.peso=new java.math.BigDecimal(r.get("peso").trim());e.tipoServicio=r.get("tipoServicio").trim();e.departamento=r.get("departamento").trim();e.provincia=r.get("provincia").trim();e.distrito=r.get("distrito").trim();e.direccion=r.get("direccion").trim();e.estadoEnvio=r.get("estadoEnvio").trim();e.fechaRegistro=java.time.LocalDateTime.now();if(!validator.validate(e).isEmpty())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Fila invalida: "+r.getRecordNumber());lista.add(e);}
  }catch(IllegalArgumentException ex){throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"CSV invalido");}
  repo.saveAll(lista);return lista.size();
 }
 private String[] encabezados(){return new String[]{"codigo","remitente","destinatario","documento","telefono","peso","tipoServicio","departamento","provincia","distrito","direccion","estadoEnvio","fechaRegistro","activo"};}
 private String[] fila(Envio e){return new String[]{String.valueOf(e.codigo),String.valueOf(e.remitente),String.valueOf(e.destinatario),String.valueOf(e.documento),String.valueOf(e.telefono),String.valueOf(e.peso),String.valueOf(e.tipoServicio),String.valueOf(e.departamento),String.valueOf(e.provincia),String.valueOf(e.distrito),String.valueOf(e.direccion),String.valueOf(e.estadoEnvio),String.valueOf(e.fechaRegistro),String.valueOf(e.activo)};}
 public byte[] excel() throws IOException {try(var libro=new XSSFWorkbook();var out=new ByteArrayOutputStream()){var hoja=libro.createSheet("Envios");var cab=hoja.createRow(0);String[] h=encabezados();for(int j=0;j<h.length;j++)cab.createCell(j).setCellValue(h[j]);int i=1;for(var e:listar()){var row=hoja.createRow(i++);String[] f=fila(e);for(int j=0;j<f.length;j++)row.createCell(j).setCellValue(f[j]);}for(int j=0;j<h.length;j++)hoja.autoSizeColumn(j);libro.write(out);return out.toByteArray();}}
 public byte[] pdf(){var out=new ByteArrayOutputStream();var doc=new Document(PageSize.A4.rotate());PdfWriter.getInstance(doc,out);doc.open();doc.add(new Paragraph("Reporte de envios"));var tabla=new PdfPTable(14);for(String h:encabezados())tabla.addCell(h);tabla.setHeaderRows(1);for(var e:listar())for(String f:fila(e))tabla.addCell(f);doc.add(tabla);doc.close();return out.toByteArray();}
}
