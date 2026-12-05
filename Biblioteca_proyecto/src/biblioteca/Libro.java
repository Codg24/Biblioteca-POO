package biblioteca;

abstract class Libro extends Material {
	private String isbn;
	private String autor;
	private int numPaginas;
	private String genero;
	
	public Libro(String id, String titulo, String editorial, int año, String isbn, String autor, int numpag, String genero) {
		super(id, titulo, editorial, año);
		this.isbn = isbn;
		this.autor = autor;
		this.numPaginas = numpag;
		this.genero = genero;
	}
}
