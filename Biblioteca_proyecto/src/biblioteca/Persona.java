package biblioteca;

abstract class Persona {
	protected String id;
	protected String nombre;
	protected String email;
	protected String passwordHash;

	public Persona(String id, String nombre, String email, String passwordHash) {
		this.id = id;
		this.nombre = nombre;
		this.email = email;
		this.passwordHash = passwordHash;
	}

	public boolean login(String password) {
		return this.passwordHash != null && this.passwordHash.equals(password);
	}

	public String getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}
}
