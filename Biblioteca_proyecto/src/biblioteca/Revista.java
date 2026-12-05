package biblioteca;

public class Revista extends Material {
	private String issn;
	private int edicion;
	private String mesPublicacion;
    
	public Revista(String id, String titulo, String editorial, int año, String issn, int edicion, String mesPublicacion) {
    	super(id, titulo, editorial, año);
		this.issn = issn;
		this.edicion = edicion;
        this.mesPublicacion = mesPublicacion;
	}
}
