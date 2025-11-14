package com.TCC.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.TCC.app.entity.Ruta;

public interface RutaRepository extends MongoRepository<Ruta, String> {
}
