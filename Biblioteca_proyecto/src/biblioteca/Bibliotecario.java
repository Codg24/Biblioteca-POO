package biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Bibliotecario extends Persona {
	private String turno;

	public Bibliotecario(String id, String nombre, String email, String passwordHash, String turno) {
		super(id, nombre, email, passwordHash);
    	this.turno = turno;
	}

	public void registrarMaterial(Material m) {
		System.out.println("Registrando " + m.getTitulo());
    }

    public void darDeBajaMaterial(String id) {
    	System.out.println("Material " + id + " dado de baja");
    }

	public List<Prestamo> generarReporteProximosVencer() {
		return new ArrayList<>();
	}
}
