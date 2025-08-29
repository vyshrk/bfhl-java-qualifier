package com.example.bfh.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SubmitFinalQueryRequest {

    @JsonProperty("finalQuery")
    private String finalQuery;

    public SubmitFinalQueryRequest() {}
    public SubmitFinalQueryRequest(String finalQuery) {
        this.finalQuery = finalQuery;
    }

    public String getFinalQuery() { return finalQuery; }
    public void setFinalQuery(String finalQuery) { this.finalQuery = finalQuery; }
}
