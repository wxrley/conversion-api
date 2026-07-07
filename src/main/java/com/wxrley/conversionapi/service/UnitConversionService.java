package com.wxrley.conversionapi.service;

import com.wxrley.conversionapi.dto.ConversionDTO;
import com.wxrley.conversionapi.validator.ConversionValidator;
import org.springframework.stereotype.Service;

/**
 * Contém a lógica de negócio da aplicação.
 * Chamado pelo Controller para processar operações.
 */
@Service
public class UnitConversionService {

    /**
     * Converte temperatura entre Celsius e Fahrenheit.
     * Valida unidades, valor e limite do zero absoluto.
     */
    public ConversionDTO convertTemperature(String from, String to, double value) {
        ConversionValidator.validate("temperature", from, to, value);
        validateAbsoluteZero(from, value);

        if (from.equalsIgnoreCase(to)) {
            return new ConversionDTO(from.toUpperCase(), to.toUpperCase(), value, value, "temperature");
        }

        double convertedValue;

        if (from.equalsIgnoreCase("C") && to.equalsIgnoreCase("F")) {
            convertedValue = (value * 9 / 5) + 32;
        } else if (from.equalsIgnoreCase("F") && to.equalsIgnoreCase("C")) {
            convertedValue = (value - 32) * 5 / 9;
        } else {
            throw new IllegalStateException("Unexpected conversion path.");
        }

        return new ConversionDTO(from.toUpperCase(), to.toUpperCase(), value, convertedValue, "temperature");
    }

    /**
     * Converte distância entre quilômetros e milhas.
     * Valida unidades e valor através do ConversionValidator.
     */
    public ConversionDTO convertDistance(String from, String to, double value) {
        ConversionValidator.validate("distance", from, to, value);

        if (from.equalsIgnoreCase(to)) {
            return new ConversionDTO(from.toUpperCase(), to.toUpperCase(), value, value, "distance");
        }

        double convertedValue;

        if (from.equalsIgnoreCase("KM") && to.equalsIgnoreCase("MI")) {
            convertedValue = value * 0.621371;
        } else if (from.equalsIgnoreCase("MI") && to.equalsIgnoreCase("KM")) {
            convertedValue = value / 0.621371;
        } else {
            throw new IllegalStateException("Unexpected conversion path.");
        }

        return new ConversionDTO(from.toUpperCase(), to.toUpperCase(), value, convertedValue, "distance");
    }

    /**
     * Valida se a temperatura não está abaixo do zero absoluto.
     * -273.15°C ou -459.67°F é o limite físico.
     */
    private void validateAbsoluteZero(String from, double value) {
        if (from.equalsIgnoreCase("C") && value < -273.15) {
            throw new IllegalArgumentException("Temperature cannot be below absolute zero (-273.15°C).");
        }
        if (from.equalsIgnoreCase("F") && value < -459.67) {
            throw new IllegalArgumentException("Temperature cannot be below absolute zero (-459.67°F).");
        }
    }
}
