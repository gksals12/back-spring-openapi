package com.app.openapi.domain.dto.trip;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import lombok.Data;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class Body {
//    @JsonProperty("items")
    private Item items;
    private String numOfRow;
    private String pageNo;
    private String totalCount;
}
