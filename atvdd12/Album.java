package atvdd12;

public class Album{
    private Artista artista;
    private Gravadora gravadora;
    private int isrc;
    private String titulo;
    private int ano;

    public Album(Artista artista, Gravadora gravadora, int isrc, String titulo, int ano){
        this.artista = artista;
        this.gravadora = gravadora;
        this.isrc = isrc;
        this.titulo = titulo;
        this.ano = ano;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    public Gravadora getGravadora() {
        return gravadora;
    }

    public void setGravadora(Gravadora gravadora) {
        this.gravadora = gravadora;
    }

    public int getIsrc() {
        return isrc;
    }

    public void setIsrc(int isrc) {
        this.isrc = isrc;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "Album [artista=" + artista + ", gravadora=" + gravadora + ", isrc=" + isrc + ", titulo=" + titulo
                + ", ano=" + ano + ", getArtista()=" + getArtista() + ", getGravadora()=" + getGravadora()
                + ", getIsrc()=" + getIsrc() + ", getTitulo()=" + getTitulo() + ", getAno()=" + getAno() + "]";
    }

    
}