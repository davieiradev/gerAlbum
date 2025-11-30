package atvdd12;

public class Artista {
    private String nome;
    private String nacao;
    private String datanasc;

    
    public Artista(String nome, String nacao, String datanasc) {
        this.nome = nome;
        this.nacao = nacao;
        this.datanasc = datanasc;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getNacao() {
        return nacao;
    }


    public void setNacao(String nacao) {
        this.nacao = nacao;
    }


    public String getDatanasc() {
        return datanasc;
    }


    public void setDatanasc(String datanasc) {
        this.datanasc = datanasc;
    }


    @Override
    public String toString() {
        return "Artista [nome=" + nome + ", nacao=" + nacao + ", datanasc=" + datanasc + ", getNome()=" + getNome()
                + ", getNacao()=" + getNacao() + ", getDatanasc()=" + getDatanasc();
    }

    
}
