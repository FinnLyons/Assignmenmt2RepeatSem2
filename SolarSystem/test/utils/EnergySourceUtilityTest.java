package utils;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
class EnergySourceUtilityTest {
    @Test
    void testSetValidSpectralTypes(){
        assertTrue(EnergySourceUtility.isValidEnergySource("Nuclear Fusion"));
        assertTrue(EnergySourceUtility.isValidEnergySource("Geothermal"));
        assertTrue(EnergySourceUtility.isValidEnergySource("Solar Powered"));
        assertTrue(EnergySourceUtility.isValidEnergySource("Tidal Heating"));
    }
    @Test
    void testSetInValidSpectralTypes(){
        assertFalse(EnergySourceUtility.isValidEnergySource(""));
        assertFalse(EnergySourceUtility.isValidEnergySource("awdiiawjfnesf;jknsefkjen fs"));
        assertFalse(EnergySourceUtility.isValidEnergySource("5y5unjf"));
        assertFalse(EnergySourceUtility.isValidEnergySource("NOT A THING"));
    }
  
}