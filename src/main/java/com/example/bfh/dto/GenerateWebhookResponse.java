package com.example.bfh.dto;

import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.HashMap;
import java.util.Map;

/**
 * We expect fields like "webhook" and "accessToken".
 * We also capture any extra fields to avoid failures if the payload changes.
 */
public class GenerateWebhookResponse {

    @JsonProperty("webhook")
    private String webhook;

    @JsonProperty("accessToken")
    private String accessToken;

    private Map<String, Object> other = new HashMap<>();

    public String getWebhook() { return webhook; }
    public void setWebhook(String webhook) { this.webhook = webhook; }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }

    @JsonAnySetter
    public void add(String key, Object val) {
        other.put(key, val);
    }

    public Map<String, Object> getOther() {
        return other;
    }
}
