package climalert.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CurrentDTO {
    
    @JsonProperty("temp_c")
    private double tempC;
    
    private int humidity;

    public double getTempC() {
        return tempC;
    }

    public void setTempC(double tempC) {
        this.tempC = tempC;
    }

    public int getHumidity() {
        return humidity;
    }

    public void setHumidity(int humidity) {
        this.humidity = humidity;
    }
}
