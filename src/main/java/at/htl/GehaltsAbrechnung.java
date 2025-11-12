package at.htl;

public class GehaltsAbrechnung extends Abrechnung{
    private long _gehalt;


    GehaltsAbrechnung(String name, String abrechnungsperiode, long gehalt){
        _gehalt = gehalt;
        super(name, abrechnungsperiode, 'G');
    }

    @Override
    public String toString(){
        return super.toString() + String.format(" Gehalt: %s", _gehalt);
    }
}
