package models;

public class Star extends StellarObject {

    public Star(String name, double mass, double diameter, PlanetarySystem planetarySystem, String energySource, char spectralType, double luminosity) {
        super(name, mass, diameter, planetarySystem, energySource, spectralType, luminosity);
    }

    public Star(String name, double mass, double diameter, String energySource, char spectralType, double luminosity) {
        super(name, mass, diameter, energySource, spectralType, luminosity);
    }

    public double calculateGravity() {
        return (getMass() * 6.67430e-11) / Math.pow((getDiameter() / 2), 2);
    }

    public String displayInfo() {
        return "Star: " + getName() + ", " + super.displayInfo();
    }

    public String classifyBody() {
        return "Star";
    }

    public String toString() {
        return "Gravity: " + calculateGravity() + ", " + super.toString();
    }
}
