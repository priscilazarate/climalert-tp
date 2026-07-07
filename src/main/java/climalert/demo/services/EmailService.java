package climalert.demo.services;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarAlerta(double temperatura, int humedad, LocalDateTime fechaConsulta) {
        SimpleMailMessage mensaje = new SimpleMailMessage();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String fechaFormateada = fechaConsulta.format(formatter);
        
        String[] destinatarios = {"admin@clima.com", "emergencias@clima.com", "meteorologia@clima.com"};
        
        mensaje.setTo(destinatarios);
        mensaje.setSubject("Alerta climática detectada");
        mensaje.setText("Se han detectado condiciones climáticas inusuales en Buenos Aires.\n\n" +
                        "Fecha de registro: " + fechaFormateada + "\n\n" +                
                        "Detalle del clima actual:\n" +
                        "- Temperatura: " + temperatura + "°C\n" +
                        "- Humedad: " + humedad + "%\n\n");

        mailSender.send(mensaje);
    }
}