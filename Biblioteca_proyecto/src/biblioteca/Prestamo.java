package biblioteca;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.ChronoUnit;

public class Prestamo {
	private String id;
	private Usuario usuario;
	private Material material;
	private LocalDate fechaInicio;
	private LocalDate fechaVencimiento;
	private LocalDate fechaDevolucion;
	private boolean activo;

	public Prestamo(String id, Usuario usuario, Material material, LocalDate fechaInicio, LocalDate fechaVencimiento) {
		this.id = id;
		this.usuario = usuario;
		this.material = material;
		this.fechaInicio = fechaInicio;
		this.fechaVencimiento = fechaVencimiento;
		this.fechaDevolucion = null;
		this.activo = true;
    }

	public int calcularDiasRestantes() {
		if (!activo) return 0;
		return (int) ChronoUnit.DAYS.between(LocalDate.now(), fechaVencimiento);
	}

	public void registrarDevolucion(LocalDate fecha) {
		this.fechaDevolucion = fecha;
		this.activo = false;
		if (this.material != null) {
			this.material.setDisponible(true);
		}
		if (this.usuario != null) {
			this.usuario.disminuirPrestamo();
		}
	}

	public boolean isActivo() {
		return activo;
	}

	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public String getId() {
		return id;
	}
}