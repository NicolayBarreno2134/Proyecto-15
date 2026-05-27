public class JugadorProfesional extends Participante implements Puntaje, DineroObtenido {
    private int victorias;
    private int derrotas;
    private int totalPartidas;

    public JugadorProfesional(String nombre, int edad, String idJugador, String correo,
                              int victorias, int derrotas, int totalPartidas) {
        super(nombre, edad, idJugador, correo);
        if (totalPartidas > Participante.MAX_PARTIDAS) {
            throw new IllegalArgumentException("El total de partidas no puede superar " + Participante.MAX_PARTIDAS + ".");
        }
        this.victorias = victorias;
        this.derrotas = derrotas;
        this.totalPartidas = totalPartidas;
    }

    @Override
    public double calcularPuntaje() {
        if (totalPartidas == 0) return 0;
        return (double)(victorias - derrotas) / totalPartidas;
    }

    @Override
    public double pagaJugador() {
        if (derrotas>victorias) {
            return 0;
        }else{
            return calcularPuntaje() * 50.50;
            }
    }


    @Override
    public void mostrarResultados() {
        System.out.println("=== JUGADOR PROFESIONAL ===");
        System.out.println("Nombre: " + getNombre());
        System.out.println("Id del Jugador: " + getIdJugador());
        System.out.println("Correo: " + getCorreo());
        System.out.println("Edad: " + getEdad());
        System.out.println("Total Partidas: " + totalPartidas);
        System.out.println("Victorias: " + victorias);
        System.out.println("Derrotas: " + derrotas);
        System.out.println("Puntaje Final: " + calcularPuntaje());
        System.out.println("Dinero Ganado: $" + pagaJugador());
    }

    public int getVictorias(){
        return victorias;
    }
    public int getDerrotas(){
        return derrotas;
    }
    public int getTotalPartidas(){
        return totalPartidas;
    }
}