package adavila.repositorios;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import adavila.dominio.Evento;

public interface EventosRepositorio extends MongoRepository<Evento, String>{
	
	
   //Metodo para buscar por territorio
   List<Evento> findByPropertiesEventterritoryname(String territorio);
   
   //Metodo para buscar por poblacion si el nombre completo incluye el parámetro que se le pasa, obviando mayúsculas
   @Query("{ 'properties.municipality' : { $regex: ?0, $options: 'i' } }")
   List<Evento> findByPropertiesMunicipality(String poblacion);
   
   //Metodo para buscar por tipo de evento
   List<Evento> findByPropertiesEventtype(String tipo);
   

   
}
