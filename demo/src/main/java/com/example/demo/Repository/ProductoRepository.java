package com.example.demo.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Producto;

@Repository
public interface ProductoRepository extends CrudRepository<Producto, Long> {

}
