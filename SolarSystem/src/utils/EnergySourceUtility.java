package utils;

import java.util.ArrayList;

public class EnergySourceUtility {
    private static ArrayList<String> energySources = new ArrayList<>(){{
        add("Nuclear Fusion");
        add("Geothermal");
        add("Solar Powered");
        add("Tidal Heating");
    }};

    public static boolean isValidEnergySource(String energySource) {
        for (String eType:energySources){
            if (eType.equals(energySource)) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList<String> getValidEnergySources() {
        return energySources;
    }
}