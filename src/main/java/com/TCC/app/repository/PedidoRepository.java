package com.TCC.app.repository;

import com.TCC.app.entity.Pedido;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface PedidoRepository extends MongoRepository<Pedido, String> {

    // Buscar los pedidos por estado (por ejemplo, "nuevo", "asignado", "en_camino", "completado")
    List<Pedido> findByEstado(String estado);

    // Buscar los pedidos asignados a un conductor por el correo del conductor
    List<Pedido> findByConductorAsignado(String conductorCorreo);

    // Buscar un pedido por el correo del cliente
    Pedido findByCorreoCliente(String correoCliente);  // Verifica que este método esté correcto
}
