package inlupp1;

public enum Vätska {
    KRANVATTEN("kranvatten"),
    PROTEINDRYCK("proteindryck"),
    MINERALVATTEN("mineralvatten");

    private final String vätsketyp;

    Vätska(String vätsketyp){
        this.vätsketyp = vätsketyp;
    }

    public String toString(){
        return vätsketyp;
    }
}
