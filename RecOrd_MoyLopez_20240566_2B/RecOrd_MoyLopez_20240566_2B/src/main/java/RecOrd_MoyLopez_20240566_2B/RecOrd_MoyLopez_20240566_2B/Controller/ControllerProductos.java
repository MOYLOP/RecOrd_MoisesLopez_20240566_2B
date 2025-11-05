package RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Controller;


import RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Entity.EntityProductos;
import RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Model.ProductoDTO;
import RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Service.ServiceProducto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.Collections;
import java.util.List;

@RequestMapping("/Productos")
@RestController
public class ControllerProductos {
    @Autowired
    private ServiceProducto  Service;

    @GetMapping("/Obtener")

    public List<Object> obtener ()
    {
        return Collections.singletonList(Service.obtenertodos());
    }

    @GetMapping("/Bucar/{id}")
    public ResponseEntity<ProductoDTO> obtenerID(@PathVariable Long id)
    {
        ProductoDTO busca = Service.obtenerid(id);
        return ResponseEntity.ok(busca);
    }

    @PostMapping("/Guardar")
    public ResponseEntity<ProductoDTO> Guardar(@Validated @RequestBody ProductoDTO dto) {
        ProductoDTO guarda = Service.guardar(dto);
        return ResponseEntity.ok(guarda);
    }

    @PutMapping("/Actualizar/{id}")
    public ResponseEntity<ProductoDTO> Actualizar(@PathVariable Long id, @Validated @RequestBody ProductoDTO dto)
    {
        ProductoDTO actualiza = Service.actualizar(id,dto);
        return ResponseEntity.ok(actualiza);
    }

    @DeleteMapping("/Eliminar/{id}")
    public ResponseEntity<String> eliminar (@PathVariable Long id) {
        Service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
