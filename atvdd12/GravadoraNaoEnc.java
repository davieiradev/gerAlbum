package atvdd12;

public class GravadoraNaoEnc extends Exception {
    public GravadoraNaoEnc(){
        super();
    }
    public GravadoraNaoEnc(String message){
        System.out.println(message);
    }
}
