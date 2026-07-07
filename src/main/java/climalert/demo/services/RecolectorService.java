package climalert.demo.services;

import climalert.demo.dto.ClimaResponseDTO;
import climalert.demo.model.RegistroClima;
import climalert.demo.repository.RegistroClimaRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RecolectorService {

    private final ClimaService climaService;
    private final RegistroClimaRepository registroRepository;

    public RecolectorService(ClimaService climaService, RegistroClimaRepository registroRepository) {
        this.climaService = climaService;
        this.registroRepository = registroRepository;
    }

    @Scheduled(fixedRate = 300000) // 300000 = 5 minutos
    public void recolectarYGuardarClima() {
        try {
            ClimaResponseDTO resultado = climaService.fetchCurrentWeather();
            
            double temp = resultado.getCurrent().getTempC();
            int humedad = resultado.getCurrent().getHumidity();
            
            RegistroClima nuevoRegistro = new RegistroClima(temp, humedad, LocalDateTime.now());
            registroRepository.save(nuevoRegistro);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}