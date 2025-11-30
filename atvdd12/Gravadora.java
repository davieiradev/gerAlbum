package atvdd12;

public class Gravadora {
        private int cod;
        private String nome;
        private String pais;
        private String ano;
        
        public Gravadora(int cod, String nome, String pais, String ano) {
            this.cod = cod;
            this.nome = nome;
            this.pais = pais;
            this.ano = ano;
        }

        public int getCod() {
            return cod;
        }

        public void setCod(int cod) {
            this.cod = cod;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getPais() {
            return pais;
        }

        public void setPais(String pais) {
            this.pais = pais;
        }

        public String getAno() {
            return ano;
        }

        public void setAno(String ano) {
            this.ano = ano;
        }

        @Override
        public String toString() {
            return "Gravadora [cod=" + cod + ", nome=" + nome + ", pais=" + pais + ", ano=" + ano + ", getCod()="
                    + getCod() + ", getNome()=" + getNome() + ", getPais()=" + getPais() + ", getAno()=" + getAno()
                    + "]";
        }
        
}
