package com.webflux.app.repository;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.webflux.app.models.documents.Categoria;


public interface CategoriaDao extends ReactiveMongoRepository<Categoria, String>{

}
