/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package treasurehuntcr;

public class Jugador {

    // Atributos
    private int codigo;
    private String alias;
    private int partidasJugadas;
    private int victorias;
    private int mejorPuntaje;

    // Constructor
    public Jugador(int codigo, String alias) {
        this.codigo = codigo;
        this.alias = alias;
        this.partidasJugadas = 0;
        this.victorias = 0;
        this.mejorPuntaje = 0;
    }

    // Métodos GET
    public int getCodigo() {
        return codigo;
    }

    public String getAlias() {
        return alias;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public int getVictorias() {
        return victorias;
    }

    public int getMejorPuntaje() {
        return mejorPuntaje;

    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void actualizarEstadisticas(int puntos, boolean gano) {

        partidasJugadas++;

        if (gano) {
            victorias++;
        }

        if (puntos > mejorPuntaje) {
            mejorPuntaje = puntos;
        }
    }
}
