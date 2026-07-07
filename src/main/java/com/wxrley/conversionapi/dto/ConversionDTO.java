package com.wxrley.conversionapi.dto;

/**
 * DTO de transferência entre Controller e Cliente.
 * Padroniza estrutura de respostas da API.
 */
public class ConversionDTO {

    private String from;
    private String to;
    private Double originalValue;
    private Double convertedValue;
    private String conversionType;

    public ConversionDTO(String from, String to, Double originalValue, Double convertedValue, String conversionType) {
        this.from = from;
        this.to = to;
        this.originalValue = originalValue;
        this.convertedValue = convertedValue;
        this.conversionType = conversionType;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public Double getOriginalValue() {
        return originalValue;
    }

    public Double getConvertedValue() {
        return convertedValue;
    }

    public String getConversionType() {
        return conversionType;
    }
}
