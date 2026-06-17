package de.faesm.utils;

public class Math {
    public static String convertTicks(int ticks) {
        String zeit = "";
        int tage;
        int stunden;
        int minuten;
        int sekunden;

        sekunden = (ticks / 20)%60;
        minuten = (ticks / (20 * 60))%60;
        stunden = (ticks / (20 * 60 * 60))%24;
        tage = ticks / (20  * 60 * 60 * 24);
        String sek = sekunden > 9 ? String.valueOf(sekunden) : 0 + String.valueOf(sekunden);
        String min = minuten > 9 ? String.valueOf(minuten) : 0 + String.valueOf(minuten);
        String st = stunden > 9 ? String.valueOf(stunden) : 0 + String.valueOf(stunden);
        String ta = tage > 9 ? String.valueOf(tage) : 0 + String.valueOf(tage);

        return "§c§l" + ta + ":" + st + ":" + min + ":" + sek;
    }
}
