public class Dinamica {
    // En esta clase van los metodos accesores y encapsulamineto de datos
    // ATRIBUTOS
    private double fuerza;
    private double masa;
    private double aceleracion;
    private double peso;
    private double gravedad;
    private double friccion;
    private double normal;
    private double coeficiente;

    // CONSTRUCTOR
    public Dinamica() {
    }

    // GETTERS Y SETTERS
    public double getFuerza() {
        return fuerza;
    }
    public void setFuerza(double fuerza) {
        this.fuerza = fuerza;
    }
    public double getMasa() {
        return masa;
    }
    public void setMasa(double masa) {
        this.masa = masa;
    }
    public double getAceleracion() {
        return aceleracion;
    }
    public void setAceleracion(double aceleracion) {
        this.aceleracion = aceleracion;
    }
    public double getPeso() {
        return peso;
    }
    public void setPeso(double peso) {
        this.peso = peso;
    }
    public double getGravedad() {
        return gravedad;
    }
    public void setGravedad(double gravedad) {
        this.gravedad = gravedad;
    }
    public double getFriccion() {
        return friccion;
    }
    public void setFriccion(double friccion) {
        this.friccion = friccion;
    }
    public double getNormal() {
        return normal;
    }

    public void setNormal(double normal) {
        this.normal = normal;
    }
    public double getCoeficiente() {
        return coeficiente;
    }
    public void setCoeficiente(double coeficiente) {
        this.coeficiente = coeficiente;
    }
    // metodo para calcular fuerza
    // F = m*a
    public double calcularFuerza() {
        return masa * aceleracion;
    }
    // metodo para calcular acelaracion
    // a = F/m
    public double calcularAceleracion() {
        return fuerza / masa;
    }
    // metodo para calcular peso
    // P = m*g
    public double calcularPeso() {
        return masa * gravedad;
    }
    // metodo para calcular friccion
    // Fr = u*N
    public double calcularFriccion() {
        return coeficiente * normal;
    }











}
