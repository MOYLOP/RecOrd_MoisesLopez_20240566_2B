package RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Repository;

import RecOrd_MoyLopez_20240566_2B.RecOrd_MoyLopez_20240566_2B.Entity.EntityProductos;

import java.util.List;

public interface RepositoryProductos {
    EntityProductos findById(Long id);

    List<EntityProductos> findAll();

    EntityProductos save(EntityProductos entity);

    boolean existsById(Long id);

    void deleteById(Long id);
}
