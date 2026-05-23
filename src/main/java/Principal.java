import javax.swing.*;

public class Principal {

    public static void main(String[] args) {
        int opcionPrincipal;
        do {

            opcionPrincipal = Integer.parseInt(JOptionPane.showInputDialog(
                    "===== MENU PRINCIPAL =====\n"
                            + "BIENVENIDO A PHYSICSYSYEM\n" +
                            "que deseas trabajar:\n"
                            + "1. Cinematica\n"
                            + "2. Dinamica\n"
                            + "3. Trabajo y Energia\n"
                            + "4. Salir\n\n"
                            + "Seleccione una opcion:"));
            switch (opcionPrincipal) {
                case 1:
                    menuCinematica();
                    break;
                case 2:
                    menuDinamica();
                    break;
                case 3:
                    //menuTrabajoEnergia();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null,
                            "Programa finalizado");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                            "Opcion invalida");
            }
        } while (opcionPrincipal != 4);
    }
    // ============================
    // MENU CINEMATICA
    // ============================

    public static void menuCinematica() {
        Cinematica c = new Cinematica();
        int opcion;
        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "===== CINEMATICA =====\n"
                            + "Que deseas calcular:\n "
                            + "1. Distancia MRU\n"
                            + "2. Velocidad MRU\n"
                            + "3. Tiempo MRU\n"
                            + "4. Velocidad Final MRUA\n"
                            + "5. Distancia MRUA\n"
                            + "6. Aceleracion MRUA\n"
                            + "7. Volver\n"
                            + "Ingresa una opcion:"));

            switch (opcion) {
                case 1:
                    // El ususario ingresa los datos y le mostramos resultados
                    c.setVelocidadInicial(Double.parseDouble(JOptionPane.showInputDialog("Ingrese velocidad:")));
                    c.setTiempo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese tiempo:")));
                    JOptionPane.showMessageDialog(null, "Distancia = " + c.calcularDistanciaMRU() + " m");
                    break;
                case 2:
                    // El ususario ingresa los datos y le mostramos resultados
                    c.setDistancia(Double.parseDouble(JOptionPane.showInputDialog("Ingrese distancia:")));
                    c.setTiempo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese tiempo:")));
                    JOptionPane.showMessageDialog(null, "Velocidad = " + c.calcularVelocidadMRU() + " m/ s");
                    break;
                case 3:
                    // El ususario ingresa los datos y le mostramos resultados
                    c.setDistancia(Double.parseDouble(JOptionPane.showInputDialog("Ingrese distancia:")));
                    c.setVelocidadInicial(Double.parseDouble(JOptionPane.showInputDialog("Ingrese velocidad:")));
                    JOptionPane.showMessageDialog(null, "Tiempo = " + c.calcularTiempoMRU() + " s");
                    break;
                case 4:
                    // El ususario ingresa los datos y le mostramos resultados
                    c.setVelocidadInicial(Double.parseDouble(JOptionPane.showInputDialog("Ingrese velocidad inicial:")));
                    c.setAceleracion(Double.parseDouble(JOptionPane.showInputDialog("Ingrese aceleracion:")));
                    c.setTiempo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese tiempo:")));
                    JOptionPane.showMessageDialog(null, "Velocidad Final = " + c.calcularVelocidadFinalMRUA() + " m/s");
                    break;

                case 5:
                    // El ususario ingresa los datos y le mostramos resultados
                    c.setVelocidadInicial(Double.parseDouble(JOptionPane.showInputDialog("Ingrese velocidad inicial:")));
                    c.setAceleracion(Double.parseDouble(JOptionPane.showInputDialog("Ingrese aceleracion:")));
                    c.setTiempo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese tiempo:")));
                    JOptionPane.showMessageDialog(null, "Distancia = " + c.calcularDistanciaMRUA() + " m");
                    break;

                case 6:
                    // El ususario ingresa los datos y le mostramos resultados
                    c.setVelocidadFinal(Double.parseDouble(JOptionPane.showInputDialog("Ingrese velocidad final:")));
                    c.setVelocidadInicial(Double.parseDouble(JOptionPane.showInputDialog("Ingrese velocidad inicial:")));
                    c.setTiempo(Double.parseDouble(JOptionPane.showInputDialog("Ingrese tiempo:")));
                    JOptionPane.showMessageDialog(null, "Aceleracion = " + c.calcularAceleracionMRUA() + " m/s²");
                    break;

                case 7:
                    break;
                default: JOptionPane.showMessageDialog(null, "Opcion invalida");
            }
        }while (opcion != 7); // se repite el bucle hasta opcion sea diferente de 7
    }

    // ============================
    // MENU DINAMICA
    // ============================
    public static void menuDinamica() {
        Dinamica d = new Dinamica();
        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "===== DINAMICA =====\n"
                            +"Que deseas calcular:\n"
                            + "1. Calcular Fuerza\n"
                            + "2. Calcular Aceleracion\n"
                            + "3. Calcular Peso\n"
                            + "4. Calcular Friccion\n"
                            + "5. Volver\n"
                            +"Ingresa una opcion: "));

            switch (opcion){
                // casos posibles
                case 1:
                    // El ususario ingresa los datos y le mostramos resultados
                    d.setMasa(Double.parseDouble(JOptionPane.showInputDialog("Ingrese masa:")));
                    d.setAceleracion(Double.parseDouble(JOptionPane.showInputDialog("Ingrese aceleracion:")));
                    JOptionPane.showMessageDialog(null, "Fuerza = " + d.calcularFuerza() + " N");
                    break;

                case 2:
                    // El ususario ingresa los datos y le mostramos resultados
                    d.setFuerza(Double.parseDouble(JOptionPane.showInputDialog("Ingrese fuerza:")));
                    d.setMasa(Double.parseDouble(JOptionPane.showInputDialog("Ingrese masa:")));
                    JOptionPane.showMessageDialog(null, "Aceleracion = " + d.calcularAceleracion() + " m/ s²");
                    break;

                case 3:
                    // El ususario ingresa los datos y le mostramos resultados
                    d.setMasa(Double.parseDouble(JOptionPane.showInputDialog("Ingrese masa:")));
                    d.setGravedad(Double.parseDouble(JOptionPane.showInputDialog("Ingrese gravedad:")));
                    JOptionPane.showMessageDialog(null, "Peso = " + d.calcularPeso() + " N");
                    break;

                case 4:
                    // El ususario ingresa los datos y le mostramos resultados
                    d.setCoeficiente(Double.parseDouble(JOptionPane.showInputDialog("Ingrese coeficiente de friccion:")));
                    d.setNormal(Double.parseDouble(JOptionPane.showInputDialog("Ingrese fuerza normal:")));
                    JOptionPane.showMessageDialog(null, "Friccion = " + d.calcularFriccion() + " N");
                    break;

                case 5:
                    break;
                default:JOptionPane.showMessageDialog(null, "Opcion invalida");

            }
        } while (opcion !=5);
    }

    // ============================
    // MENU TRABAJO Y ENERGIA

    public static void menuTrabajoEnergia(){

        TrabajoEnergia te = new TrabajoEnergia(); // creamos el objeto para trabajo y energia
        int opcion;

        do{
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "===== TRABAJO Y ENERGIA =====\n"
                            + "1. Calcular Trabajo\n"
                            + "2. Energia Cinetica\n"
                            + "3. Energia Potencial\n"
                            + "4. Volver"));

            // hacemos switch para los diferentes casos
            switch (opcion){
                // casos
                case 1:
                    te.setFuerza(Double.parseDouble(JOptionPane.showInputDialog("Ingrese fuerza:")));
                    te.setDistancia(Double.parseDouble(JOptionPane.showInputDialog("Ingrese distancia:")));
                    JOptionPane.showMessageDialog(null, "Trabajo = " + te.calcularTrabajo() + " J");
                    break;

                case 2:
                    te.setMasa(Double.parseDouble(JOptionPane.showInputDialog("Ingrese masa:")));
                    te.setVelocidad(Double.parseDouble(JOptionPane.showInputDialog("Ingrese velocidad:")));
                    JOptionPane.showMessageDialog(null, "Energia Cinetica = " + te.calcularEnergiaCinetica() + " J");
                    break;

                case 3:
                    te.setMasa(Double.parseDouble(JOptionPane.showInputDialog("Ingrese masa:")));
                    te.setGravedad(Double.parseDouble(JOptionPane.showInputDialog("Ingrese gravedad:")));
                    te.setAltura(Double.parseDouble(JOptionPane.showInputDialog("Ingrese altura:")));
                    JOptionPane.showMessageDialog(null, "Energia Potencial = " + te.calcularEnergiaPotencial() + " J");
                    break;
                case 4:
                    break;
                default: JOptionPane.showMessageDialog(null, "Opcion invalida");

            }

        }while (opcion != 4);
    }
    
} // ultimo