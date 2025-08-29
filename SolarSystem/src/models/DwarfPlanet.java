package models;

public class DwarfPlanet extends Planet {
    private String surfaceComposition = "100 chars";

    //constructor
    public DwarfPlanet( String name, double mass, double diameter, PlanetarySystem planetarySystem, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater, String surfaceComposition) {
        super(name, mass, diameter, planetarySystem, energySource, averageTemperature, surfaceType, hasLiquidWater);
        this.setSurfaceComposition(surfaceComposition);
    }

    public DwarfPlanet( String name, double mass, double diameter, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater, String surfaceComposition) {
        super(name, mass, diameter, energySource, averageTemperature, surfaceType, hasLiquidWater);
        this.setSurfaceComposition(surfaceComposition);
    }

    //getters
    public String getSurfaceComposition() {
        return surfaceComposition;
    }

    //setters
    public void setSurfaceComposition(String surfaceComposition) {
        if (surfaceComposition.length() > 100) {
            this.surfaceComposition = surfaceComposition.substring(0, 100);
        } else {
            this.surfaceComposition = surfaceComposition;
        }
    }

    public String displayInfo(){
        return "Surface Composition: " + this.getSurfaceComposition();
    }

    public String classifyBody() {
        return "Dwarf Planet";
    }

    public String toString() {
        return super.toString() + ", SurfComp: " + this.getSurfaceComposition();
    }







}
