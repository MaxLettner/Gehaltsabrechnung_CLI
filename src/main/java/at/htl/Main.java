package at.htl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    static void main() {
        LohnAbrechnung test = new LohnAbrechnung("Franz", "5-8",  50, 100);
        try{
            GehaltsAbrechnung test2 = new GehaltsAbrechnung("Franz", "5-18",  3000);
        }catch(Exception e){
            IO.println(e.getMessage());
        }


        ArrayList<Abrechnung> list = new ArrayList<Abrechnung>();

        list.add(test);
        //list.add(test2);

        IO.println(list.get(0).toString());
        //IO.println(list.get(1).toString());

    }
}
