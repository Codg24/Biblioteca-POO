package biblioteca;

public class Usuario extends Persona {
	private int limitePrestamos;
	private int prestamosActivos;
	private double multaAcumulada;

	public Usuario(String id, String nombre, String email, String passwordHash, int limitePrestamos) {
    	super(id, nombre, email, passwordHash);
        this.limitePrestamos = limitePrestamos;
        this.prestamosActivos = 0;
        this.multaAcumulada = 0.0;
	}

	public void incrementarPrestamo() {
    	this.prestamosActivos++;
	}

	public void disminuirPrestamo() {
    	if (this.prestamosActivos > 0) {
        	this.prestamosActivos--;
        }
	}

	public void sumarMulta(double monto) {
    	this.multaAcumulada += monto;
	}

	public void liquidarDeuda() {
    	this.multaAcumulada = 0.0;
	}

	public boolean puedeSolicitar() {
    	return this.prestamosActivos < this.limitePrestamos && this.multaAcumulada == 0;
	}

	public double getMultaAcumulada() {
		return multaAcumulada;
	}
}