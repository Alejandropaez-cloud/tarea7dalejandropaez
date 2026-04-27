package daw;

import java.util.List;

public class Precipitacion {
    
    // Clase POJO para la clase precipitación.
    // Atributos.
    private List<Integer> fecha;
    private String estacionMeteorologica;
    private String provincia;
    private double precipitacion;

    public Precipitacion(){
        // Constructor vacio.
    }

    // getters y setters
    public List<Integer> getFecha() {
        return fecha;
    }

    public void setFecha(List<Integer> fecha) {
        this.fecha = fecha;
    }

    public String getEstacionMeteorologica() {
        return estacionMeteorologica;
    }

    public void setEstacionMeteorologica(String estacionMeteorologica) {
        this.estacionMeteorologica = estacionMeteorologica;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public double getPrecipitacion() {
        return precipitacion;
    }

    public void setPrecipitacion(double precipitacion) {
        this.precipitacion = precipitacion;
    }

    // Método toString
    @Override
    public String toString() {
        return "Precipitacion [fecha=" + fecha + ", estacionMeteorologica=" + estacionMeteorologica + ", provincia="
                + provincia + ", precipitacion=" + precipitacion + "]";
    }

}
