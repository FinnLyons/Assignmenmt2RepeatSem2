package models;

public abstract class CelestialBody {

    private int id = 1000;
    private String name = "Jupiter";
    private double mass = 0.1f;
    private double diameter = 0.5f;
    private PlanetarySystem planetarySystem;
    private static int nextId = 1000;
    private String energySource;

    //constructor
    public CelestialBody(String name, double mass, double diameter, PlanetarySystem planetarySystem, String energySource) {
        this.setName(name);
        this.setMass(mass);
        this.setDiameter(diameter);
        this.setPlanetarySystem(planetarySystem);
        this.setEnergySource(energySource);
    }

    public CelestialBody(String name, double mass, double diameter, String energySource) {
        this.setName(name);
        this.setMass(mass);
        this.setDiameter(diameter);
        this.setEnergySource(energySource);
    }

    public abstract String displayInfo();

    public abstract double calculateGravity();

    public abstract String classifyBody();

    public String toString() {
        return "Id: " + this.getId() + ", Name: " + this.getName() + ", Diameter: " + this.getDiameter() + ", Mass: " + this.getMass() + ", EnergySource: " + this.getEnergySource();
    }

    //setters
    public void setEnergySource(String energySource) {
        if (utils.EnergySourceUtility.isValidEnergySource(energySource)) {
            this.energySource = energySource;
        } else {
            this.energySource = "UNKNOWN";
        }
    }

    public void setName(String name) {
        if (name.length() > 30) {
            this.name = name.substring(0, 30);
        } else {
            this.name = name;
        }
    }

    public void setPlanetarySystem(PlanetarySystem planetarySystem) {
        this.planetarySystem = planetarySystem;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setMass(double mass) {
        if (mass < 0.1) {
            mass = 0.1;
        }
        this.mass = mass;
    }

    public void setDiameter(double diameter) {
        if (diameter < 0.5) {
            diameter = 0.5;
        }
        this.diameter = diameter;
    }

    //getters
    public String getEnergySource() {
        return this.energySource;
    }

    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    public double getDiameter() {
        return diameter;
    }

    public PlanetarySystem getPlanetarySystem() {
        return planetarySystem;
    }

    public int getId() {
        return id;
    }

}

/*
Extra Information
A celestial body is any object that astronomers observe in outer space.
They are also sometimes referred to as "celestial objects", "astronomical objects", or "heavenly bodies."
This can include planets, stars, moons, asteroids, comets, or even nebulae and galaxies.

 */
