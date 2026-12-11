
package com.example.myapplication;

import java.io.Serializable;

public class MagazinDeModa implements Serializable {

    private String numeMagazin;
    private String locatie;
    private boolean reduceri;
    private boolean online;
    private String categorie;
    private float rating;
    private boolean livrareDisponibila;

    public MagazinDeModa(String numeMagazin, String locatie, boolean reduceri, boolean online,
                         String categorie, float rating, boolean livrareDisponibila) {

        this.numeMagazin = numeMagazin;
        this.locatie = locatie;
        this.reduceri = reduceri;
        this.online = online;
        this.categorie = categorie;
        this.rating = rating;
        this.livrareDisponibila = livrareDisponibila;
    }

    public String getNumeMagazin() {
        return numeMagazin;
    }

    public String getLocatie() {
        return locatie;
    }

    public boolean isReducerI() {
        return reduceri;
    }

    public boolean isOnline() {
        return online;
    }

    public String getCategorie() {
        return categorie;
    }

    public float getRating() {
        return rating;
    }

    public boolean isLivrareDisponibila() {
        return livrareDisponibila;
    }

    @Override
    public String toString() {
        return "Magazin: " + numeMagazin +
                "\nLocatie: " + locatie +
                "\nReducerI: " + reduceri +
                "\nTip: " + (online ? "Online" : "Fizic") +
                "\nCategorie: " + categorie +
                "\nRating: " + rating +
                "\nLivrare disponibila: " + livrareDisponibila;
    }
}
