package com.webflux.app.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.webflux.app.models.documents.Producto;


public interface ProductoDao extends ReactiveMongoRepository<Producto, String>{

}
