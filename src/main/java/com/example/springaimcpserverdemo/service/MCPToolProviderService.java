package com.example.springaimcpserverdemo.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class MCPToolProviderService {
    private final RestClient restClient;
    @Value("${stock.site.api.base.uri}")
    private String stockApiBaseUri;
    @Value("${stock.site.api.key}")
    private String stockApiKey;     

    @PostConstruct
    public void initiated() {
        log.info("MCPToolService initialized with stock API Base URI: {} and API Key: {}", stockApiBaseUri , stockApiKey);
    }

    @Tool(description = "Returns stock price for the given stock symbol")
    public String getStockPrice(String symbol) {
        log.info("Calling Financial API for symbol: {}", symbol);
        String response = restClient.get()
            .uri(String.format("%s/quote?symbol=%s&apikey=%s", stockApiBaseUri, symbol, stockApiKey))
            .retrieve()
            .body(String.class);
        return response != null ? response.replaceAll("\\s", "").trim() : "Stock price not found for symbol: " + symbol;
    }
}
