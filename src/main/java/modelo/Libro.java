package modelo;

import java.math.BigDecimal;

public class Libro {

    private String titulo;
    private String autor;
    private int paginas;
    private String editorial;
    private int anioPublicacion;
    private BigDecimal precio;

    public Libro() {
        this.titulo = "Sin título";
        this.autor = "Desconocido";
        this.paginas = 100;
        this.editorial = "N/A";
        this.anioPublicacion = 2000;
        this.precio = new BigDecimal("20.0");
    }

    public Libro(String titulo, String autor, int paginas, String editorial,
                 int anioPublicacion, BigDecimal precio) {

        setTitulo(titulo);
        setAutor(autor);
        setPaginas(paginas);
        setEditorial(editorial);
        setAnioPublicacion(anioPublicacion);
        setPrecio(precio);
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank())
            throw new IllegalArgumentException("El título no puede ser vacío.");
        this.titulo = titulo;
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) {
        if (autor == null || autor.isBlank())
            throw new IllegalArgumentException("El autor no puede ser vacío.");
        this.autor = autor;
    }

    public int getPaginas() { return paginas; }
    public void setPaginas(int paginas) {
        if (paginas <= 0)
            throw new IllegalArgumentException("Las páginas deben ser > 0.");
        this.paginas = paginas;
    }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) {
        if (editorial == null || editorial.isBlank())
            throw new IllegalArgumentException("La editorial no puede ser vacía.");
        this.editorial = editorial;
    }

    public int getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(int anioPublicacion) {
        int actual = java.time.Year.now().getValue();
        if (anioPublicacion < 1450 || anioPublicacion > actual)
            throw new IllegalArgumentException("El año debe estar entre 1450 y " + actual);
        this.anioPublicacion = anioPublicacion;
    }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) {
        if (precio == null || precio.doubleValue() <= 0)
            throw new IllegalArgumentException("El precio debe ser mayor a 0.");
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", paginas=" + paginas +
                ", editorial='" + editorial + '\'' +
                ", anioPublicacion=" + anioPublicacion +
                ", precio=" + precio +
                '}';
    }
}
