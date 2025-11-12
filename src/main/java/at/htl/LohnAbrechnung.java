package at.htl;

public class LohnAbrechnung extends Abrechnung{
    private long _stundenlohn;
    private long _arbeitsstunden;

    LohnAbrechnung(String name, String abrechnungsperiode,long stundenlohn, long arbeitsstunden) {
        _stundenlohn = stundenlohn;
        _arbeitsstunden = arbeitsstunden;
        super(name, abrechnungsperiode, 'L');
    }

    @Override
    public String toString(){
        return String.format(super.toString() + String.format(" Stundenlohn: %s Arbeitsstunden: %s ", _stundenlohn, _arbeitsstunden));
    }
}
