package com.example.latogatokozpont;

public class Event {
    private int esemeny_id, esemeny_ar;
    private String esemeny_helyszin, esemeny_tema, esemeny_datum;

    public Event(int esemeny_id, int esemeny_ar, String esemeny_datum, String esemeny_helyszin, String esemeny_tema) {
        setEsemeny_id(esemeny_id);
        setEsemeny_ar(esemeny_ar);
        setEsemeny_datum(esemeny_datum);
        setEsemeny_helyszin(esemeny_helyszin);
        setEsemeny_tema(esemeny_tema);
    }

    public String getEsemeny_datum() {
        return esemeny_datum;
    }

    public void setEsemeny_datum(String esemeny_datum) {
        this.esemeny_datum = esemeny_datum;
    }

    public int getEsemeny_id() {
        return esemeny_id;
    }

    public void setEsemeny_id(int esemeny_id) {
        this.esemeny_id = esemeny_id;
    }

    public int getEsemeny_ar() {
        return esemeny_ar;
    }

    public void setEsemeny_ar(int esemeny_ar) {
        this.esemeny_ar = esemeny_ar;
    }

    public String getEsemeny_helyszin() {
        return esemeny_helyszin;
    }

    public void setEsemeny_helyszin(String esemeny_helyszin) {
        this.esemeny_helyszin = esemeny_helyszin;
    }

    public String getEsemeny_tema() {
        return esemeny_tema;
    }

    public void setEsemeny_tema(String esemeny_tema) {
        this.esemeny_tema = esemeny_tema;
    }

    @Override
    public String toString() {
        return getEsemeny_tema();
    }
}
