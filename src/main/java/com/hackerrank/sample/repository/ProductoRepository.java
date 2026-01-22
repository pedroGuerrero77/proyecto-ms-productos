package com.hackerrank.sample.repository;

import org.springframework.data.repository.CrudRepository;

import com.hackerrank.sample.model.Producto;

public interface ProductoRepository extends CrudRepository<Producto, Long>{

	  
}
