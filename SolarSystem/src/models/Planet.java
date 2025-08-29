package models;

abstract class Planet extends CelestialBody {

    private double averageTemperature = 0;
    private String surfaceType = "20 chars";
    private boolean hasLiquidWater = false;

    public Planet(String name, double mass, double diameter, PlanetarySystem planetarySystem, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater) {
        super(name, mass, diameter, planetarySystem, energySource);
        this.setAverageTemperature(averageTemperature);
        this.setSurfaceType(surfaceType);
        this.setHasLiquidWater(hasLiquidWater);
    }
    public Planet(String name, double mass, double diameter, String energySource, double averageTemperature, String surfaceType, boolean hasLiquidWater) {
        super(name, mass, diameter, energySource);
        this.setAverageTemperature(averageTemperature);
        this.setSurfaceType(surfaceType);
        this.setHasLiquidWater(hasLiquidWater);
    }

    //getters
    public double getAverageTemperature() {
        return averageTemperature;
    }

    public String getSurfaceType() {
        return surfaceType;
    }

    public boolean getHasLiquidWater() {
        return hasLiquidWater;
    }

    //setters
    public void setAverageTemperature(double averageTemperature) {
        this.averageTemperature = averageTemperature;
    }

    public void setSurfaceType(String surfaceType) {
        if (surfaceType.length() > 20) {
            this.surfaceType = surfaceType.substring(0, 20);
        } else {
            this.surfaceType = surfaceType;
        }
    }

    public void setHasLiquidWater(boolean hasLiquidWater) {
        this.hasLiquidWater = hasLiquidWater;
    }

    public double calculateGravity() {
        return (getMass() * 6.67430e-11) / Math.pow((getDiameter() / 2), 2);
    }

    public String toString() {
        return super.toString() + ", AvgTemp: " + this.getAverageTemperature() + ", SurfaceType: " + this.getSurfaceType() + ", HasWater: " + this.getHasLiquidWater();
    }
}
