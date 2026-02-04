package ejercicio1;
import ejercicio1.Instrument;
import ejercicio1.PercussionInstrument;
import ejercicio1.StringInstrument;
import ejercicio1.WindInstrument;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Instrument> instruments = new ArrayList<>();


        Instrument i1 = new WindInstrument("Flauta", 40);
        Instrument i2 = new StringInstrument("Gitar",120);
        Instrument i3 = new PercussionInstrument("Drum",200);

        instruments.add(i1);
        instruments.add(i2);
        instruments.add(i3);

        for(int i = 0; i < instruments.size(); i++){
            Instrument instrument = instruments.get(i);
            instrument.play();
        }
    }



}