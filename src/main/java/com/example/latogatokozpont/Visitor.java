package com.example.latogatokozpont;

public class Visitor {
    private int latoato_id;
    private String latogato_nev, latogato_nemzetiseg, latogato_datum;

    public Visitor(int latoato_id, String latogato_nev, String latogato_nemzetiseg, String latogato_datum) {
        setLatoato_id(latoato_id);
        setLatogato_nev(latogato_nev);
        setLatogato_nemzetiseg(latogato_nemzetiseg);
        setLatogato_datum(latogato_datum);
    }

    public int getLatoato_id() {
        return latoato_id;
    }

    public void setLatoato_id(int latoato_id) {
        this.latoato_id = latoato_id;
    }

    public String getLatogato_nev() {
        return latogato_nev;
    }

    public void setLatogato_nev(String latogato_nev) {
        this.latogato_nev = latogato_nev;
    }

    public String getLatogato_nemzetiseg() {
        return latogato_nemzetiseg;
    }

    public void setLatogato_nemzetiseg(String latogato_nemzetiseg) {
        this.latogato_nemzetiseg = latogato_nemzetiseg;
    }

    public String getLatogato_datum() {
        return latogato_datum;
    }

    public void setLatogato_datum(String latogato_datum) {
        this.latogato_datum = latogato_datum;
    }

    @Override
    public String toString() {
        return getLatogato_nev();
    }
}
