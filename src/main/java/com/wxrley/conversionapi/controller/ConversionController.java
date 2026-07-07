package com.wxrley.conversionapi.controller;

import com.wxrley.conversionapi.dto.ConversionDTO;
import com.wxrley.conversionapi.service.CurrencyConversionService;
import com.wxrley.conversionapi.service.UnitConversionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Recebe requisições HTTP da API.
 * Delega processamento aos Services e retorna respostas.
 * Swagger UI: http://localhost:8080/swagger-ui/index.html
 */
@Tag(name = "Conversion API", description = "Endpoints for currency, temperature and distance conversion")
@RestController
@RequestMapping("/convert")
public class ConversionController {

    private final CurrencyConversionService currencyService;
    private final UnitConversionService unitService;

    public ConversionController(CurrencyConversionService currencyService, UnitConversionService unitService) {
        this.currencyService = currencyService;
        this.unitService = unitService;
    }

    @Operation(summary = "Convert currencies")
    @GetMapping("/currency")
    public ResponseEntity<ConversionDTO> convertCurrency(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double value) {

        ConversionDTO result = currencyService.convert(from, to, value);
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Convert temperatures")
    @GetMapping("/unit/temperature")
    public ResponseEntity<ConversionDTO> convertTemperature(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double value) {

        ConversionDTO result = unitService.convertTemperature(from, to, value);
        return ResponseEntity.ok(result);
    }

    @Operation(summary = "Convert distances")
    @GetMapping("/unit/distance")
    public ResponseEntity<ConversionDTO> convertDistance(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double value) {

        ConversionDTO result = unitService.convertDistance(from, to, value);
        return ResponseEntity.ok(result);
    }
}
