package adavila.controlador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import adavila.dominio.Evento;
import adavila.repositorios.EventosRepositorio;


@CrossOrigin (origins= {"http://localhost:4200"})
//@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api")
public class eventoControlador {
	
	@Autowired
	EventosRepositorio eveRep;
	

	//Metodo para seleccionar eventos por territorio
	@GetMapping("/territorio/{territorio}")
	public ResponseEntity<List<Evento>> ruralesMunicipio(@PathVariable("territorio") String territorio) {
	    try {
	        List<Evento> eventosProvincia = eveRep.findByPropertiesEventterritoryname(territorio);
	        return new ResponseEntity<>(eventosProvincia, HttpStatus.OK);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	
	//Metodo para listar los tipos de evento 
	@GetMapping("/tiposEventos")
	public ResponseEntity<List<String>> getAllTipoEvento() {
	    try {
	        List<Evento> eventos = eveRep.findAll();
	        Set<String> tipos = new HashSet<>();
	        for (Evento evento : eventos) {
	            tipos.add(evento.getProperties().getEventtype());
	        }
	        List<String> tiposEventos = new ArrayList<>(tipos);
	        Collections.sort(tiposEventos);
	        return new ResponseEntity<List<String>>(tiposEventos, HttpStatus.OK);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ResponseEntity<List<String>>(HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	
	//Metodo para seleccionar los eventos según tipo y territorio 
	@GetMapping("/{tipo}/{territorio}")
	public ResponseEntity<List<Evento>> getTipoEventoTerritorio(@PathVariable String tipo, @PathVariable String territorio ) {
	    try {
	        List<Evento> eventos = eveRep.findByPropertiesEventterritoryname(territorio);
	        List<Evento> tipos = new ArrayList<Evento>();
	        for (Evento evento : eventos) {
	        	if(evento.properties.eventtype.equalsIgnoreCase(tipo)) {
	        		tipos.add(evento);
	        	}
	        }
	        return new ResponseEntity<List<Evento>>(tipos, HttpStatus.OK);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ResponseEntity<List<Evento>>(HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	
	//Metodo para seleccionar los eventos según población 
	@GetMapping("/{poblacion}")
	public ResponseEntity<List<Evento>> getEventosPoblacion(@PathVariable String poblacion ) {
	    try {
	    	
	        List<Evento> eventos = eveRep.findByPropertiesMunicipality(poblacion);

	        return new ResponseEntity<List<Evento>>(eventos, HttpStatus.OK);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ResponseEntity<List<Evento>>(HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
	
	
	//Metodo para seleccionar los eventos por parte del nombre
	@GetMapping("/buscar/{texto}")
	public ResponseEntity<List<Evento>> getEventosCabalgata(@PathVariable CharSequence texto) {
	    try {
	    	
	        List<Evento> eventos = eveRep.findAll();
	        List<Evento> buscar = new ArrayList<Evento>();
	        for (Evento evento : eventos) {
	        	if(evento.properties.documentname.toLowerCase().contains(texto)) {
	        		buscar.add(evento);
	        	}
	        }
	        

	        return new ResponseEntity<List<Evento>>(buscar, HttpStatus.OK);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return new ResponseEntity<List<Evento>>(HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}
}
