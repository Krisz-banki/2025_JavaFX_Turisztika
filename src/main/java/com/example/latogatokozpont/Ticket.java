package com.example.latogatokozpont;

public class Ticket {
    private int jegytipus_id;
    private String jegytipus_megnevezes;
    private float jegytipus_szorzo;

    public Ticket(int jegytipus_id, String jegytipus_megnevezes, float jegytipus_szorzo) {
        setJegytipus_id(jegytipus_id);
        setJegytipus_megnevezes(jegytipus_megnevezes);
        setJegytipus_szorzo(jegytipus_szorzo);
    }

    public int getJegytipus_id() {
        return jegytipus_id;
    }

    public void setJegytipus_id(int jegytipus_id) {
        this.jegytipus_id = jegytipus_id;
    }

    public String getJegytipus_megnevezes() {
        return jegytipus_megnevezes;
    }

    public void setJegytipus_megnevezes(String jegytipus_megnevezes) {
        this.jegytipus_megnevezes = jegytipus_megnevezes;
    }

    public float getJegytipus_szorzo() {
        return jegytipus_szorzo;
    }

    public void setJegytipus_szorzo(float jegytipus_szorzo) {
        this.jegytipus_szorzo = jegytipus_szorzo;
    }

    @Override
    public String toString() {
        return getJegytipus_megnevezes();
    }
}
