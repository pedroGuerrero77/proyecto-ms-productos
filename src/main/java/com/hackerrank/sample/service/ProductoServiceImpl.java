package com.hackerrank.sample.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hackerrank.sample.model.Producto;
import com.hackerrank.sample.repository.ProductoRepository;

@Service
public class ProductoServiceImpl implements ProductoService {
	
	final private ProductoRepository repository;
	
	public ProductoServiceImpl(ProductoRepository repository){
			this.repository = repository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<Producto> findAll() {
		return (List<Producto>)repository.findAll();
	}

	@Override
	@Transactional(readOnly = true)
	public Optional<Producto> findById(Long id) {
		return repository.findById(id);
	}

}
