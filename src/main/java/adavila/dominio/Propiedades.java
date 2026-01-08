package adavila.dominio;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.Data;
import lombok.NoArgsConstructor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
"documentname",
"eventtype",
"eventstartdate",
"eventenddate",
"eventcountryname",
"eventterritoryname",
"eventtownname",
"eventregistrationstartdate",
"eventregistrationenddate",
"eventonline",
"eventtimetable",
"placename",
"address",
"municipality",
"municipalitycode",
"territory",
"territorycode",
"country",
"countrycode",
"friendlyurl",
"physicalurl",
"dataxml",
"metadataxml",
"zipfile"
})

@Data
@NoArgsConstructor
public class Propiedades {
	
	@JsonProperty("documentname")
	public String documentname;
	@JsonProperty("eventtype")
	public String eventtype;
	@JsonProperty("eventstartdate")
	public String eventstartdate;
	@JsonProperty("eventenddate")
	public String eventenddate;
	@JsonProperty("eventcountryname")
	public String eventcountryname;
	@JsonProperty("eventterritoryname")
	public String eventterritoryname;
	@JsonProperty("eventtownname")
	public String eventtownname;
	@JsonProperty("eventregistrationstartdate")
	public String eventregistrationstartdate;
	@JsonProperty("eventregistrationenddate")
	public String eventregistrationenddate;
	@JsonProperty("eventonline")
	public String eventonline;
	@JsonProperty("eventtimetable")
	public String eventtimetable;
	@JsonProperty("placename")
	public String placename;
	@JsonProperty("address")
	public String address;
	@JsonProperty("municipality")
	public String municipality;
	@JsonProperty("municipalitycode")
	public String municipalitycode;
	@JsonProperty("territory")
	public String territory;
	@JsonProperty("territorycode")
	public String territorycode;
	@JsonProperty("country")
	public String country;
	@JsonProperty("countrycode")
	public String countrycode;
	@JsonProperty("friendlyurl")
	public String friendlyurl;
	@JsonProperty("physicalurl")
	public String physicalurl;
	@JsonProperty("dataxml")
	public String dataxml;
	@JsonProperty("metadataxml")
	public String metadataxml;
	@JsonProperty("zipfile")
	public String zipfile;

}
