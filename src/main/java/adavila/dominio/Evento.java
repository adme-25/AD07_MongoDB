package adavila.dominio;


import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Data;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
"id",
"type",
"geometry",
"properties"
})

@Data
@AllArgsConstructor
@Document(collection="eventos")

public class Evento {
	
	@JsonProperty("_id")
	private String id;
	@JsonProperty("id")
	public Integer eventoId;
	@JsonProperty("type")
	public String type;
	@JsonProperty("geometry")
	public Geometria geometry;
	@JsonProperty("properties")
	public Propiedades properties;

}
