package models;

import utils.SpectralTypeUtility;

abstract class StellarObject extends CelestialBody {

    private char spectralType = 'M';
    private double luminosity = 1000;

    //constrcutor
    public StellarObject(String name, double mass, double diameter, PlanetarySystem planetarySystem, String energySource, char spectralType, double luminosity) {
        super(name, mass, diameter, planetarySystem, energySource);
        this.setSpectralType(spectralType);
        this.setLuminosity(luminosity);
    }
    public StellarObject(String name, double mass, double diameter, String energySource, char spectralType, double luminosity) {
        super(name, mass, diameter, energySource);
        this.setSpectralType(spectralType);
        this.setLuminosity(luminosity);
    }

    public boolean isValidStellartype(char spectralType) {
        return SpectralTypeUtility.isValidSpectralType(spectralType);
    }

    public String displayInfo() {
        return "SpectralType: " + this.spectralType + " - luminosity: " + this.luminosity;
    }

    //getters
    public char getSpectralType() {
        return spectralType;
    }

    public double getLuminosity() {
        return luminosity;
    }

    //setters
    public void setSpectralType(char spectralType) {
        if (isValidStellartype(spectralType)) {
            this.spectralType = spectralType;
        } else {
            this.spectralType = 'M';
        }
    }

    public void setLuminosity(double luminosity) {
        if (luminosity < 1000) {
            luminosity = 1000;
        } else if (luminosity > 200000) {
            luminosity = 200000;
        }
        this.luminosity = luminosity;
    }

    public String toString() {
        return super.toString() + ", " + this.displayInfo();
    }

}

/*
More Info
https://lweb.cfa.harvard.edu/~pberlind/atlas/htmls/note.html - spectral type
One fundamental property of a star is the total amount of energy it radiates each second. This energy output is called luminosity or absolute brightness.
https://www.teachastronomy.com/textbook/Properties-of-Stars/Stellar-Luminosity/#:~:text=A%20slightly%20modified%20version%20of,called%20luminosity%20or%20absolute%20brightness.

 */
