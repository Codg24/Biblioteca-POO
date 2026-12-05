package biblioteca;

public class Ebook extends Libro {
	private int tamanoMB;
	private String formato;
	private String url;
	
	public Ebook(String id, String titulo, String editorial, int año, String isbn, String autor, int numpag, String genero, int tamano, String formato, String url) {
		super(id, titulo, editorial, año, isbn, autor, numpag, genero);
		this.tamanoMB = tamano;
		this.formato = formato;
		this.url = url;
	}
}