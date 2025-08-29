package models;

public class GasPlanet extends Planet {

    private String gasComposition = "20 chars";
    private double radiationLevel = 0.9;
    private String coreComposition = "UNKOWN";

    //constructor
    public GasPlanet(String name, double mass, double diameter, PlanetarySystem planetarySystem, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater, String gasComposition, String coreComposition, double radiationLevel) {
        super(name, mass, diameter, planetarySystem, energySource, averageTemperature, surfaceType, hasLiquidWater);
        this.setGasComposition(gasComposition);
        this.setCoreComposition(coreComposition);
        this.setRadiationLevel(radiationLevel);
    }

    public GasPlanet(String name, double mass, double diameter, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater, String gasComposition, String coreComposition, double radiationLevel) {
        super(name, mass, diameter, energySource, averageTemperature, surfaceType, hasLiquidWater);
        this.setGasComposition(gasComposition);
        this.setCoreComposition(coreComposition);
        this.setRadiationLevel(radiationLevel);
    }

    //getters
    public String getGasComposition() {
        return gasComposition;
    }

    public double getRadiationLevel() {
        return radiationLevel;
    }

    public String getCoreComposition() {
        return coreComposition;
    }

    //setters
    public void setGasComposition(String gasComposition) {
        if (gasComposition.length() > 20) {
            this.gasComposition = gasComposition.substring(0, 20);
        } else {
            this.gasComposition = gasComposition;
        }
    }

    public void setRadiationLevel(double radiationLevel) {
        this.radiationLevel = radiationLevel;
    }

    public void setCoreComposition(String coreComposition) {
        this.coreComposition = coreComposition;
    }

    public String displayInfo() {
        return "Gas Composition: " + this.getGasComposition() + " Core Composition: " + this.getCoreComposition() + " Radiation Level: " + getRadiationLevel();
    }

    public String classifyBody() {
        return "Gas Planet";
    }

    public String toString() {
        return super.toString() + ", GasComp: " + this.getGasComposition() + ", CoreComp: " + this.getCoreComposition() + ", Rads: " + this.getRadiationLevel();
    }

}
