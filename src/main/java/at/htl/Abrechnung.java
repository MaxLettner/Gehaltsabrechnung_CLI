package at.htl;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Abrechnung{
    protected String _name;
    protected long _id;
    private static long _staticID = 0;
    protected String _abrechnungsperiode;
    protected Character _abrechnungstyp;

    Abrechnung( String name, String abrechnungsperiode, Character abrechnungstyp) {
        _name = name;
        _abrechnungsperiode = abrechnungsperiode;
        _abrechnungstyp = abrechnungstyp;

        _id = ++_staticID;
        checkAbrechnungsperiode();
    }

    private void checkAbrechnungsperiode(){
        Pattern pattern = Pattern.compile("\\s*(1[0-2]|[1-9])\\s*-\\s*(1[0-2]|[1-9])\\s*");
        Matcher matcher = pattern.matcher(_abrechnungsperiode);
        if(!matcher.matches()){
            throw new FalseInputException("Abrechnungsperiode war im falschenFormat!");
        }
    }

    @Override
    public String toString(){
        return String.format("Name: %s ID: %d Abrechnungsperiode: %s Abrechnungstyp: %s", _name, _id, _abrechnungsperiode, _abrechnungstyp);
    }
}
