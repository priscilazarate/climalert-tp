package climalert.demo.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import climalert.demo.dto.ClimaResponseDTO;

@Service
public class ClimaService {

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.location}")
    private String location;

    private final RestTemplate restTemplate;

    public ClimaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ClimaResponseDTO fetchCurrentWeather() {
        String fullUrl = apiUrl + "?key=" + apiKey + "&q=" + location;
        
        return restTemplate.getForObject(fullUrl, ClimaResponseDTO.class);
    }
}
