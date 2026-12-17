package pl.edu.vistula.firstrestapispring.product.api.request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class ProductRequest {

    private final String name;

    @JsonCreator
    public ProductRequest(@JsonProperty("name") String name) {
        this.name = name;
    }
}

