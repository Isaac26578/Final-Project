public class Cinematica {

    // atributos principales y encapsulados
    private double velocidadInicial;
    private double velocidadFinal;
    private double aceleracion;
    private double tiempo;
    private double distancia;

    // agregamos un constructor vacio.
    public Cinematica() {
    }

    // metodos getter y setter
    // GETTERS Y SETTERS
    public double getVelocidadInicial() {
        return velocidadInicial;
    }
    public void setVelocidadInicial(double velocidadInicial) {
        this.velocidadInicial = velocidadInicial;
    }
    public double getVelocidadFinal() {
        return velocidadFinal;
    }
    public void setVelocidadFinal(double velocidadFinal) {
        this.velocidadFinal = velocidadFinal;
    }
    public double getAceleracion() {
        return aceleracion;
    }
    public void setAceleracion(double aceleracion) {
        this.aceleracion = aceleracion;
    }
    public double getTiempo() {
        return tiempo;
    }
    public void setTiempo(double tiempo) {
        this.tiempo = tiempo;
    }
    public double getDistancia() {
        return distancia;
    }
    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    // METODOS MRU
    // Metodo para calcular distancia MRU
    // d = v * t
    public double calcularDistanciaMRU() {
        return velocidadInicial * tiempo;
    }
    // Metodo para calcular velocidad MRU
    // v = d / t
    public double calcularVelocidadMRU() {
        return distancia / tiempo;
    }

    // Metodo para calcular tiempo del MRU
    // t = d / v
    public double calcularTiempoMRU() {
        return distancia / velocidadInicial;
    }
    // METODOS MRUA
    // Calcular velocidad final MRUA
    // vf = vi + a*t
    public double calcularVelocidadFinalMRUA() {
        return velocidadInicial + (aceleracion * tiempo);
    }

    // Calcular la distancia MRUA
    // x = vi*t + (a*t²)/2
    public double calcularDistanciaMRUA() {
        return (velocidadInicial * tiempo) + ((aceleracion *
                Math.pow(tiempo, 2)) / 2);
    }

    // Metodo para calcular acelaracion MRUA
    // a = (vf - vi)/t
    public double calcularAceleracionMRUA() {
        return (velocidadFinal- velocidadInicial) / tiempo;
    }












}
