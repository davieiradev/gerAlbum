package atvdd12;

public class CoDuplicado extends Exception {
    public CoDuplicado(){
        super();
    }
    public CoDuplicado(String message){
        super(message);
        System.out.println(message);
    }
}
