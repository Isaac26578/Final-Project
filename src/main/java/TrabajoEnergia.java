public class TrabajoEnergia {
    // clase principal de trabajo y energia
    // ATRIBUTOS
    private double trabajo;
    private double fuerza;
    private double distancia;
    private double masa;
    private double velocidad;
    private double altura;
    private double gravedad;

    // CONSTRUCTOR
    public TrabajoEnergia() {
    }

    // GETTERS Y SETTERS
    public double getTrabajo() {
        return trabajo;
    }
    public void setTrabajo(double trabajo) {
        this.trabajo = trabajo;
    }
    public double getFuerza() {
        return fuerza;
    }
    public void setFuerza(double fuerza) {
        this.fuerza = fuerza;
    }
    public double getDistancia() {
        return distancia;
    }
    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }
    public double getMasa() {
        return masa;
    }
    public void setMasa(double masa) {
        this.masa = masa;
    }
    public double getVelocidad() {
        return velocidad;
    }
    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double getGravedad() {
        return gravedad;
    }
    public void setGravedad(double gravedad) {
        this.gravedad = gravedad;
    }

    // METODOS
    // W = F*d
    public double calcularTrabajo() {
        return fuerza * distancia;
    }

    // Ec = (m*v²)/2
    public double calcularEnergiaCinetica() {
        return (masa * Math.pow(velocidad, 2)) / 2;
    }

    // Ep = m*g*h
    public double calcularEnergiaPotencial() {
        return masa * gravedad * altura;
    }

}
