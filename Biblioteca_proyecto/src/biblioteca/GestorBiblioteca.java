package biblioteca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GestorBiblioteca {
	private List<Material> catalogo;
	private List<Persona> usuarios;
	private List<Prestamo> prestamos;

	public GestorBiblioteca() {
		this.catalogo = new ArrayList<>();
		this.usuarios = new ArrayList<>();
	this.prestamos = new ArrayList<>();
	}

	public Persona autenticarUsuario(String id, String pwd) {
		for (Persona p : usuarios) {
			if (p.getId().equals(id) && p.login(pwd)) {
				return p;
			}
		}
		return null;
	}

	public List<Material> buscarMaterial(String titulo) {
		List<Material> resultados = new ArrayList<>();
		for (Material m : catalogo) {
			if (m.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
				resultados.add(m);
			}
		}
		return resultados;
	}

	public Prestamo procesarPrestamo(Usuario u, Material m) throws DeudaPendienteException, LimitePrestamosExcedidoException, MaterialNoDisponibleException {
		if (u.getMultaAcumulada() > 0) {
			throw new DeudaPendienteException("El usuario posee multas pendientes");
		}
		if (!u.puedeSolicitar()) {
			throw new LimitePrestamosExcedidoException("El usuario alcanzó el límite máximo de préstamos");
		}
		if (!m.isDisponible()) {
			throw new MaterialNoDisponibleException("El material no está disponible");
		}

		m.setDisponible(false);
		u.incrementarPrestamo();

		LocalDate inicio = LocalDate.now();
		LocalDate vencimiento = inicio.plusDays(14);
		String idPrestamo = "PRES-"+inicio+"-"+u.getId();

		Prestamo nuevoPrestamo = new Prestamo(idPrestamo, u, m, inicio, vencimiento);
		prestamos.add(nuevoPrestamo);

		return nuevoPrestamo;
	}

	public void procesarDevolucion(Prestamo p) {
		if (p != null && p.isActivo()) {
			LocalDate hoy = LocalDate.now();
			p.registrarDevolucion(hoy);
            
			if (hoy.isAfter(p.getFechaVencimiento())) {
				long diasAtraso = java.time.temporal.ChronoUnit.DAYS.between(p.getFechaVencimiento(), hoy);
				double multa = diasAtraso * 10.0;
				p.getUsuario().sumarMulta(multa);
			}
		}
	}

	public void calcularMultasPendientes() {
		LocalDate hoy = LocalDate.now();
		for (Prestamo p : prestamos) {
			if (p.isActivo() && hoy.isAfter(p.getFechaVencimiento())) {
				long diasAtraso = java.time.temporal.ChronoUnit.DAYS.between(p.getFechaVencimiento(), hoy);
				System.out.println("El préstamo " + p.getId() + " tiene " + diasAtraso + " días de atraso");
			}
		}
	}

	public void verificarAlarmasVencimiento() {
		for (Prestamo p : prestamos) {
			if (p.isActivo() && p.calcularDiasRestantes() <= 2) {
				System.out.println("El préstamo " + p.getId() + " vencerá en " + p.calcularDiasRestantes() + " días");
			}
		}
	}

	public void guardarDatos() {
        //Pendiente
	}

	public void cargarDatos() {
        //Pendiente
	}
}
