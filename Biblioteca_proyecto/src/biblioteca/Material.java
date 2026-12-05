package biblioteca;

abstract class Material {
	protected String id;
	protected String titulo;
	protected String editorial;
	protected int añoPublicacion;
	protected boolean disponible;
	
	public Material(String id, String titulo, String editorial, int año) {
		this.id = id;
		this.titulo = titulo;
		this.editorial = editorial;
		this.añoPublicacion = año;
		this.disponible = true;
	}
	
	public boolean isDisponible() {
		return disponible;
	}
	
	public void setDisponible(boolean estado) {
		this.disponible = estado;
	}

	public String getTitulo() {
		return titulo;
	}
}
