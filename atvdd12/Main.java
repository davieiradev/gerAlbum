package atvdd12;
import java.util.*;
public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    List<Album> albuns = new ArrayList<>();

    while (true) {
        int op = sc.nextInt();

        if (op == 1) {
            try {

            String nome = sc.next();
            String nacao = sc.next();
            String dtNasc = sc.next();
            Artista artista = new Artista(nome, nacao, dtNasc);

            int codGrav = sc.nextInt();
            String nomeInst = sc.next();
            String paisOr = sc.next();
            String ano = sc.next();
            Gravadora gravadora = new Gravadora(codGrav, nomeInst, paisOr, ano);

            int isrc = sc.nextInt();
            for (Album al : albuns) {
                if (al.getIsrc() == isrc) {
                    throw new CoDuplicado();
                }
            }
            String titulo = sc.next();
            int anoLanc = sc.nextInt();
            Album album = new Album(artista, gravadora, isrc, titulo, anoLanc);
            albuns.add(album);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            
        }

        if (op == 2) {
            try {
                if (albuns.isEmpty()) {
                    throw new AlbumNaoEnc();
                }

            int isrc = sc.nextInt();
            for (Album al : albuns) {
                if (al.getIsrc() == isrc) {
                    System.out.println(al.toString());
                }
            }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
           
        }

        if (op == 3) {
            try {
                if (albuns.isEmpty()) {
                    throw new AlbumNaoEnc();
                }

                String nome = sc.next();
                List<Album> encontrados = new ArrayList<>();
                for (Album al : albuns) {
                    if (al.getGravadora().getNome().equalsIgnoreCase(nome)) {
                        encontrados.add(al);
                    }
                }

                if (encontrados.isEmpty()) {
                    throw new GravadoraNaoEnc();
                }
                for (Album al : encontrados) {
                    if (nome.equals(al.getGravadora().getNome())) {
                        System.out.println(al.toString());
                    }
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    if (op == 4) {
        try {
            if (albuns.isEmpty()) {
                    throw new AlbumNaoEnc();
                }

                String nome = sc.next();
                List<Album> encontrados = new ArrayList<>();
                for (Album al : albuns) {
                    if (al.getArtista().getNome().equalsIgnoreCase(nome)) {
                        encontrados.add(al);
                    }
                }

                if (encontrados.isEmpty()) {
                    throw new ArtistaNaoEnc();
                }
                for (Album al : encontrados) {
                    if (nome.equals(al.getArtista().getNome())) {
                        System.out.println(al.toString());
                    }
                }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    if (op == 5) {
        break;
    }
    }
    }
}
