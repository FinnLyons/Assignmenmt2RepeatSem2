package models;

public class IcePlanet extends Planet {

    private String iceComposition = "30 chars";

    //constructor
    public IcePlanet(String name, double mass, double diameter, PlanetarySystem planetarySystem, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater, String iceComposition) {
        super(name, mass, diameter, planetarySystem, energySource, averageTemperature, surfaceType, hasLiquidWater);
        this.setIceComposition(iceComposition);
    }

    public IcePlanet(String name, double mass, double diameter, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater, String iceComposition) {
        super(name, mass, diameter, energySource, averageTemperature, surfaceType, hasLiquidWater);
        this.setIceComposition(iceComposition);
    }

    //getters
    public String getIceComposition() {
        return iceComposition;
    }

    //setters
    public void setIceComposition(String iceComposition) {
        if (iceComposition.length() > 30) {
            this.iceComposition = iceComposition.substring(0, 30);
        } else {
            this.iceComposition = iceComposition;
        }
    }

    public String displayInfo() {
        return "Ice Composition: " + this.getIceComposition();
    }

    public String classifyBody() {
        return "Ice Planet";
    }
    public String toString() {
        return super.toString() + ", IceComp: " + this.getIceComposition();
    }

}
