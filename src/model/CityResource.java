package model;


import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;



public abstract class CityResource {
    protected String resourceID;
    protected String location;
    protected String status;

    public CityResource(String resourceID, String location, String status) {
        this.resourceID = resourceID;
        this.location = location;
        this.status = status;
    }
   
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus(){
        return status;
    }

    public abstract double calculateMaintenanceCost();

    @Override
    public String toString() {
        return "ID: " + resourceID + ", Location: " + location + ", Status: " + status;
    }
}
