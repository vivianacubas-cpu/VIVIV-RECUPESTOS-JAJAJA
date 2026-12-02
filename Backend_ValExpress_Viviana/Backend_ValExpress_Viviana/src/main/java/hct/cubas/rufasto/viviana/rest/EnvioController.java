package hct.cubas.rufasto.viviana.rest;
import hct.cubas.rufasto.viviana.model.Envio;
import hct.cubas.rufasto.viviana.service.EnvioService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.*;
import jakarta.validation.Valid;
import java.util.*;
import java.io.IOException;
@RestController
@RequestMapping("/api/envios")
@CrossOrigin(origins="http://localhost:4200")
public class EnvioController {
 private final EnvioService s;
 public EnvioController(EnvioService s){this.s=s;}
 @GetMapping public List<Envio> listar(){return s.listar();}
 @PostMapping public Envio registrar(@Valid @RequestBody Envio e){return s.registrar(e);}
 @PutMapping("/{id}") public Envio editar(@PathVariable int id,@Valid @RequestBody Envio e){return s.editar(id,e);}
 @PatchMapping("/{id}/eliminar") public Envio eliminar(@PathVariable int id){return s.estado(id,false);}
 @PatchMapping("/{id}/restaurar") public Envio restaurar(@PathVariable int id){return s.estado(id,true);}
 @PostMapping(value="/importar",consumes=MediaType.MULTIPART_FORM_DATA_VALUE) public Map<String,Integer> importar(@RequestPart("archivo") MultipartFile archivo)throws IOException{return Map.of("importados",s.importar(archivo));}
 @GetMapping(value="/pdf",produces="application/pdf") public ResponseEntity<byte[]> pdf(){return archivo(s.pdf(),"envios.pdf","application/pdf");}
 @GetMapping(value="/excel",produces="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet") public ResponseEntity<byte[]> excel()throws IOException{return archivo(s.excel(),"envios.xlsx","application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");}
 private ResponseEntity<byte[]> archivo(byte[] datos,String nombre,String tipo){return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename="+nombre).contentType(MediaType.parseMediaType(tipo)).body(datos);}
}
