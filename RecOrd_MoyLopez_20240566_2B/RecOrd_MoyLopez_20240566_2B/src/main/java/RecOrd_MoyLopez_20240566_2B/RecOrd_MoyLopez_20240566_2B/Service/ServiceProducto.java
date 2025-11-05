package RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Service;

import RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Entity.EntityProductos;
import RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Model.ProductoDTO;
import RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Repository.RepositoryProductos;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ServiceProducto {

    @Autowired
    private RepositoryProductos repo;

    public List<ProductoDTO> obtenertodos() {
        List<EntityProductos> productos = repo.findAll();
        return productos.stream()
                .map(this::convertirDto)
                .collect(Collectors.toList());
    }

    public ProductoDTO obtenerid(Long id) {
        EntityProductos entity = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
        return convertirDto(entity);
    }

    public ProductoDTO guardar(ProductoDTO dto) {
        validar(dto);

        EntityProductos entity = new EntityProductos();
        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        entity.setPrecio(dto.getPrecio());
        entity.setStock(dto.getStock());
        entity.setCategoria(dto.getCategoriaId());
        entity.setFechacreacion(dto.getFechaIngreso());

        EntityProductos guardado = repo.save(entity);
        return convertirDto(guardado);
    }


    public ProductoDTO actualizar(Long id, ProductoDTO dto) {
        validar(dto);

        EntityProductos entity = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado para actualizar"));

        // Actualizar campos
        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        entity.setPrecio(dto.getPrecio());
        entity.setStock(dto.getStock());
        entity.setCategoria(dto.getCategoriaId());
        entity.setFechacreacion(dto.getFechaIngreso());

        EntityProductos actualizado = repo.save(entity);
        return convertirDto(actualizado);
    }


    public void eliminar(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No se encontró el producto para eliminar");
        }
        repo.deleteById(id);
    }


    private void validar(ProductoDTO dto) {
        if (dto == null ||
                dto.getNombre() == null ||
                dto.getDescripcion() == null ||
                 dto.getPrecio() <= 0 ||
                dto.getStock() < 0 ||
                dto.getCategoriaId() == null ||
                dto.getFechaIngreso() == null) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Campos requeridos vacíos o inválidos");
        }
    }


    private ProductoDTO convertirDto(EntityProductos entityProductos) {
        ProductoDTO dto = new ProductoDTO();
        dto.setId(entityProductos.getId());
        dto.setNombre(entityProductos.getNombre());
        dto.setDescripcion(entityProductos.getDescripcion());
        dto.setPrecio(entityProductos.getPrecio());
        dto.setStock(entityProductos.getStock());
        dto.setCategoriaId(entityProductos.getCategoriaId());
        dto.setFechaIngreso(entityProductos.getFechacreacion());
        return dto;
    }
}
