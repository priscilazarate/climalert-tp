package climalert.demo.services;

import climalert.demo.model.RegistroClima;
import climalert.demo.repository.RegistroClimaRepository;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class AnalizadorService {

    private final RegistroClimaRepository registroRepository;
    private final EmailService emailService;

    public AnalizadorService(RegistroClimaRepository registroRepository, EmailService emailService) {
        this.registroRepository = registroRepository;
        this.emailService = emailService;
    }

    @Scheduled(fixedRate = 60000) // Se ejecuta cada 1 minuto 60000
    public void analizarCondiciones() {
        
        RegistroClima ultimoClima = registroRepository.findTopByOrderByFechaConsultaDesc();

        if (ultimoClima != null) {
            double temp = ultimoClima.getTemperatura();
            int humedad = ultimoClima.getHumedad();
            LocalDateTime fecha = ultimoClima.getFechaConsulta();

            if (temp > 35 && humedad > 60) {
                emailService.enviarAlerta(temp, humedad, fecha);
            }
        } else {
            System.out.println("No hay datos en la base todavía.");
        }
    }
}
