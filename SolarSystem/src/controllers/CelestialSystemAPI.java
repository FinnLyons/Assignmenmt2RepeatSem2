package controllers;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import models.*;
import utils.ISerializer;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CelestialSystemAPI implements ISerializer {

    private File file;
    private ArrayList<CelestialBody> celestialList;

    //constructor
    public CelestialSystemAPI(File file) {
        this.file = file;
        celestialList = new ArrayList<CelestialBody>();
    }

    /**
     * This adds a celestial object
     * @param celestial
     * @return
     */
    public boolean addCelestialObject(CelestialBody celestial) {
        return celestialList.add(celestial);
    }

    /**
     * this goes through the celestialList and if it is empty ie. has less than the index it returns null, if not it deletes the index
     * @param index
     * @return
     */
    public CelestialBody deleteCelestialIndex(int index) {
        if (celestialList.size() <= index) {
            return null;
        }
        return celestialList.remove(index);
    }

    /**
     * this removes the celestial with a given ID
     * @param Id
     * @return
     */
    public CelestialBody deleteCelestialId(int Id) {
        for (CelestialBody celestial : celestialList) {
            if (celestial.getId() == Id) {
                celestialList.remove(celestial);
                return celestial;
            }
        }
        return null;
    }

    /**
     * this returns the celestial at a given index
     * @param index
     * @return
     */
    public CelestialBody getCelestialBodyByIndex(int index) {
        if (celestialList.size() <= index) {
            return null;
        }
        return celestialList.get(index);
    }

    /**
     * this returns the celestial at a given ID
     * @param Id
     * @return
     */
    public CelestialBody getCelestialBodyById(int Id) {
        for (CelestialBody celestial : celestialList) {
            if (celestial.getId() == Id) {
                return celestial;
            }
        }
        return null;
    }

    /**
     * this returns a list of all celestial bodies, if there are none available it returns NO CELESTIAL BODIES
     * @return
     */
    public String listAllCelestialBodies() {
        if (celestialList.size() <= 0) {
            return "No Celestial Bodies";
        }
        String info = "";
        for (CelestialBody celestial : celestialList) {
            info += celestial.toString() + "\n";
        }
        return info;
    }

    /**
     * this returns a list of all gas planets, if there are none it returns NO GAS PLANETS
     * @return
     */
    public String listAllGasPlanets() {
        String info = "";
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Gas Planet")) {
                info += celestial.toString() + "\n";
            }
        }
        if (info.length() <= 0) {
            return "No Gas Planets";
        }
        return info;
    }

    /**
     * this returns a list of all ice planets, if there are none it returns NO ICE PLANETS
     * @return
     */
    public String listAllIcePlanets() {
        String info = "";
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Ice Planet")) {
                info += celestial.toString() + "\n";
            }
        }
        if (info.length() <= 0) {
            return "No Ice Planets";
        }
        return info;
    }
    /**
     * this returns a list of all stars, if there are none it returns NO STARS
     * @return
     */
    public String listAllStars() {
        String info = "";
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Star")) {
                info += celestial.toString() + "\n";
            }
        }
        if (info.length() <= 0) {
            return "No Stars";
        }
        return info;
    }
    /**
     * this returns a list of all spectral type stars, if there are none it returns NO STARS FOR SPECTRAL TYPE
     * @return
     */
    public String listAllStarsForSpectralType(char spectralType) {
        String info = "";
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Star")) {
                Star star = (Star) celestial;
                if (star.getSpectralType() == spectralType) {
                    info += celestial.toString() + "\n";
                }

            }
        }
        if (info.length() <= 0) {
            return "No stars for spectral type??";
        }
        return info;
    }

    /**
     * this allows the user to input a certain weight and then lists all celestial objects that are heavier than said weight inputted by the user
     * @param weight
     * @return
     */
    public String listAllCelestialObjectsHeavierThan(double weight) {
        String info = "";
        for (CelestialBody celestial : celestialList) {
            if (celestial.getMass() > weight) {
                info += celestial.toString() + ", ";
            }
        }
        if (info.length() <= 0) {
            return "No Celestial Objects Heavier than " + weight;
        }
        return info.substring(0, info.length() - 2);
    }

    /**
     * this allows the user to input a certain diameter and then lists all celestial objects that are smaller than said diameted inputted by the user
     * @param diameter
     * @return
     */
    public String listAllCelestialObjectsSmallerThan(double diameter) {
        String info = "";
        for (CelestialBody celestial : celestialList) {
            if (celestial.getDiameter() < diameter) {
                info += celestial.toString() + "\n";
            }
        }
        if (info.length() <= 0) {
            return "No Celestial Objects Smaller than " + diameter;
        }
        return info;
    }

    public String listAllCelestialObjectsForGivenPlanetary(PlanetarySystem planetarySystem) {
        String info = "";
        for (CelestialBody celestial : celestialList) {
            if (celestial.getPlanetarySystem() == planetarySystem) {
                info += celestial.toString() + "\n";
            }
        }
        if (info.length() <= 0) {
            return "No Celestial Objects for " + planetarySystem;
        }
        return info;
    }

    /**
     * this returns the size of the celestial list as in int telling us how many celestial bodies we have in the list
     * @return
     */
    public int numberOfCelestialBodies() {
        return celestialList.size();
    }

    /**
     * this goes through the celestial list and returns anything under the classifyBody "star" giving you an int that represents stars in the celestial body
     * @return
     */
    public int numberOfStars() {
        int count = 0;
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Star")) {
                count++;
            }
        }
        return count;
    }
    /**
     * this goes through the celestial list and returns anything under the classifyBody "ice planet" giving you an int that represents ice planets in the celestial body
     * @return
     */
    public int numberOfIcePlanets() {
        int count = 0;
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Ice Planet")) {
                count++;
            }
        }
        return count;
    }
    /**
     * this goes through the celestial list and returns anything under the classifyBody "gas planet" giving you an int that represents gas planets in the celestial body
     * @return
     */
    public int numberOfGasPlanets() {
        int count = 0;
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Gas Planet")) {
                count++;
            }
        }
        return count;
    }
    /**
     * this goes through the celestial list and returns anything under the classifyBody "dwarf planet" giving you an int that represents dwarf planets in the celestial body
     * @return
     */
    public int numberOfDwarfPlanets() {
        int count = 0;
        for (CelestialBody celestial : celestialList) {
            if (celestial.classifyBody().equals("Dwarf Planet")) {
                count++;
            }
        }
        return count;
    }

    public int numberOfCelestialBodyByChosenPlanetarySystem(PlanetarySystem planetarySystem) {
        int count = 0;
        for (CelestialBody celestial : celestialList) {
            if (celestial.getPlanetarySystem() == planetarySystem) {
                count++;
            }
        }
        return count;
    }

    /**
     * this calls the update celestial body method with the given ID and updates the new details, in this instance returning star
     * @param id
     * @param updatedDetails
     * @return
     */
    public CelestialBody updateStar(int id, Star updatedDetails) {
        return updateCelestialBody(id, updatedDetails);
    }

    /**
     * this calls the update celestial body method with the given ID and updates the new details, in this instance returning ice planet
     * @param id
     * @param updatedDetails
     * @return
     */
    public CelestialBody updateIcePlanet(int id, IcePlanet updatedDetails) {
        return updateCelestialBody(id, updatedDetails);
    }
    /**
     * this calls the update celestial body method with the given ID and updates the new details, in this instance returning gas planet
     * @param id
     * @param updatedDetails
     * @return
     */
    public CelestialBody updateGasPlanet(int id, GasPlanet updatedDetails) {
        return updateCelestialBody(id, updatedDetails);
    }

    public CelestialBody updateCelestialBody(int id, CelestialBody updatedDetails) {
        int index = 0;
        boolean found = false;
        for (CelestialBody celestial : celestialList) {
            if (celestial.getId() == id) {
                found = true;
                break;
            }
            index++;
        }
        if (!found) {
            return null;
        }
        celestialList.set(index, updatedDetails);
        return celestialList.get(index);
    }

    public boolean isValidId(int id) {
        for (CelestialBody celestial : celestialList) {
            if (celestial.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public boolean isValidIndex(int index) {
        return celestialList.size() >= index;
    }

    public void swapCelestialBody(ArrayList celestialList, int i, int j) {
        CelestialBody temp = getCelestialBodyByIndex(i);
        celestialList.set(i, getCelestialBodyByIndex(j));
        celestialList.set(j, temp);
    }

    /**
     * this swaps around the order of the list until it meets its expectation (having the list in descending order by mass) using bubble sort
     */
    public void sortByMassDescending() {
        boolean swapped;
        for (int i = 0; i < celestialList.size() - 1; i++) {
            swapped = false;
            for (int j = 0; j < celestialList.size() - 1; j++) {
                if (celestialList.get(j).getMass() < celestialList.get(j + 1).getMass()) {
                    swapCelestialBody(celestialList, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
    /**
     * this swaps around the order of the list until it meets its expectation (having the list in ascending order by diameter) using bubble sort
     */
    public void sortByDiameterAscending() {
        boolean swapped;
        for (int i = 0; i < celestialList.size() - 1; i++) {
            swapped = false;
            for (int j = 0; j < celestialList.size() - 1; j++) {
                if (celestialList.get(j).getDiameter() > celestialList.get(j + 1).getDiameter()) {
                    swapCelestialBody(celestialList, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    /**
     * this first creates a list of all gas planets, then puts them in descending order by radiation using bubble sort, then gives out only the top 5
     * @return
     */
    public String topFiveHighestRadiationGasPlanet() {
        //create a list of gas planets
        ArrayList<GasPlanet> gasPlanets = new ArrayList<GasPlanet>();
        {
            for (CelestialBody body : celestialList) {
                if (body instanceof GasPlanet) {
                    gasPlanets.add((GasPlanet) body);
                }
                //sort them by radiation level descending

                boolean swapped;
                for (int i = 0; i < gasPlanets.size() - 1; i++) {
                    swapped = false;
                    for (int j = 0; j < gasPlanets.size() - 1; j++) {
                        if (gasPlanets.get(j).getRadiationLevel() < gasPlanets.get(j + 1).getRadiationLevel()) {
                            GasPlanet temp = gasPlanets.get(j);
                            gasPlanets.set(j, gasPlanets.get(j + 1));
                            gasPlanets.set(j + 1, temp);
                            swapped = true;
                        }
                    }
                    if (!swapped) {
                        break;
                    }
                }
            }
            //return only the top 5
            String topFive = "";
            for (int i = 0; i < 5; i++) {
                topFive += gasPlanets.get(i).toString() + "\n";
            }
            return topFive;
        }
    }

    public boolean bodyHasAsPlanetarySystem(CelestialBody cb, PlanetarySystem ps) {
        return cb.getPlanetarySystem() == ps;
    }

    public void save() throws Exception {
        var xstream = new XStream(new DomDriver());
        ObjectOutputStream os = xstream.createObjectOutputStream(new FileWriter(file));
        os.writeObject(celestialList);
        os.close();
    }

    public void load() throws Exception {
        //list of classes that you wish to include in the serialisation, separated by a comma
        Class<?>[] classes = new Class[]{ CelestialBody.class, Star.class, GasPlanet.class, IcePlanet.class, DwarfPlanet.class };

        //setting up the xstream object with default security and the above classes
        XStream xstream = new XStream(new DomDriver());
        XStream.setupDefaultSecurity(xstream);
        xstream.allowTypes(classes);

        //doing the actual serialisation to an XML file
        ObjectInputStream in = xstream.createObjectInputStream(new FileReader(file));
        celestialList = (ArrayList<CelestialBody>) in.readObject();
        in.close();
    }

    @Override
    public String fileName() {
        return String.valueOf(file);
    }

}
