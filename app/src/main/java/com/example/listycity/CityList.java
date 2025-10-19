package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * This is a class that keeps a list of city objects
 */
public class CityList {
    private List<City> cities = new ArrayList<>();
    private int length = 0; // Keeps track of number of cities!
    /**
     * This adds a city to the list if the city does not exist
     * @param city
     * This is a candidate city to add
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
        length += 1;
    }
    /**
     * This returns a sorted list of cities
     * @return
     * Return the sorted list
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }
    /**
     * This returns true or false depending on if city is found
     * @param city
     * This is a candidate city to see if its in the list
     * @return
     * Return true if found, false if not
     */
    public boolean hasCity(City city){
        for (int i = 0 ; i < length; ++i){
            if ((cities.get(i).getCityName().compareTo(city.getCityName())==0)&&(cities.get(i).getProvinceName().compareTo(city.getProvinceName())==0)){
                return true;
            }
        }
        return false; // if not found
    }
    /**
     * This deletes the given city if its in the list, if not, it throws an exception
     * @param city
     * This is a candidate city to delete
     */
    public void delete(City city){
        for (int i = 0 ; i < length; ++i){
            if ((cities.get(i).getCityName().compareTo(city.getCityName())==0)&&(cities.get(i).getProvinceName().compareTo(city.getProvinceName())==0)){
                cities.remove(i);
                length = length -1;
                return;
            }
        }
        throw new IllegalArgumentException(); // If it doesn't return in the for loop, this happens
    }
    /**
     * This returns an int for how many cities are in the list
     * @return
     * returns int value for how many cities are in the list
     */
    public int countCities(){
        return length;
    }
}