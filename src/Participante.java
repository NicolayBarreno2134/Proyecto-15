import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class Participante {
    public static final int MAX_PARTIDAS = 20;
    private String nombre;
    private int edad;
    private String idJugador;
    private String correo;

    public Participante(String nombre, int edad, String idJugador, String correo) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        if (nombre.length() < 3) {
            throw new IllegalArgumentException("El nombre debe tener minimo 3 caracteres.");
        }
        if (edad < 18) {
            throw new IllegalArgumentException("El participante debe ser mayor de 18 años.");
        }
        if (idJugador == null || idJugador.length() > 5) {
            throw new IllegalArgumentException("El id del jugador debe tener maximo 5 caracteres.");
        }
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacio.");
        }

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(correo.trim());
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Formato de correo no valido.");
        }

        this.nombre = nombre;
        this.edad = edad;
        this.idJugador = idJugador;
        this.correo = correo.trim().toLowerCase();
    }

    // Getters
    public String getNombre(){
        return nombre;
    }
    public int getEdad(){
        return edad;
    }
    public String getIdJugador(){
        return idJugador;
    }
    public String getCorreo(){
        return correo;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        if (nombre.length() < 3)
            throw new IllegalArgumentException("El nombre debe tener minimo 3 caracteres.");
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        if (edad < 18)
            throw new IllegalArgumentException("El participante debe ser mayor de 18 años.");
        this.edad = edad;
    }

    public void setIdJugador(String idJugador) {
        if (idJugador == null || idJugador.length() > 5)
            throw new IllegalArgumentException("El id debe tener maximo 5 caracteres.");
        this.idJugador = idJugador;
    }

    public void setCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty())
            throw new IllegalArgumentException("El correo no puede estar vacio.");
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher  = pattern.matcher(correo.trim());
        if (!matcher.matches())
            throw new IllegalArgumentException("Formato de correo no valido.");
        this.correo = correo.trim().toLowerCase();
    }

    public abstract void mostrarResultados();
}