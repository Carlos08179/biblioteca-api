package src.models;

public class Libro {
    private int id;
    private String titulo;
    private int anio;
    private int autorId;

    public Libro() {}
    public Libro(int id, String titulo, int anio, int autorId) {
        this.id = id; this.titulo = titulo; this.anio = anio; this.autorId = autorId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }
    public int getAutorId() { return autorId; }
    public void setAutorId(int autorId) { this.autorId = autorId; }

    public String toJson() {
        return "{\"id\":" + id + ",\"titulo\":\"" + titulo + "\",\"anio\":" + anio + ",\"autorId\":" + autorId + "}";
    }
}