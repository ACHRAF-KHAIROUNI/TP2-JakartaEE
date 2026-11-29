package ma.emsi.khairouni;

import ma.emsi.khairouni.outil.meteo.MeteoTool;

public class TestMeteo {

    public static void main(String[] args) {

        MeteoTool meteoTool = new MeteoTool();

        boolean pluiePrevue = meteoTool.isPluiePrevue(
                31.63,
                -7.98,
                0,
                3
        );

        System.out.println("Pluie prévue à Marrakech : " + pluiePrevue);
    }
}
