package climalert.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class RegistroClima {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double temperatura;
    private int humedad;
    private LocalDateTime fechaConsulta;

    public RegistroClima() {
    }

    public RegistroClima(double temperatura, int humedad, LocalDateTime fechaConsulta) {
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.fechaConsulta = fechaConsulta;
    }

    public Long getId(){ 
        return id; 
    }

    public void setId(Long id){ 
        this.id = id; 
    }

    public double getTemperatura(){ 
        return temperatura; 
    }

    public void setTemperatura(double temperatura){ 
        this.temperatura = temperatura; 
    }

    public int getHumedad() { return humedad; }

    public void setHumedad(int humedad){ 
        this.humedad = humedad; 
    }

    public LocalDateTime getFechaConsulta(){ 
        return fechaConsulta; 
    }

    public void setFechaConsulta(LocalDateTime fechaConsulta){ 
        this.fechaConsulta = fechaConsulta; 
    }
}
