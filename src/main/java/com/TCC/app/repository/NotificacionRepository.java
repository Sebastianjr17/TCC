package com.TCC.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.TCC.app.entity.Notificacion;

public interface NotificacionRepository extends MongoRepository<Notificacion, String> {

}
