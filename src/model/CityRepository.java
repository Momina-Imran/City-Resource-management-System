package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;


public class CityRepository<T> {
    private List<T> items;

    public CityRepository() {
        items = new ArrayList<>();
    }

    // Add an item
    public void add(T item) {
        items.add(item);
    }

    // Remove an item
    public void remove(T item) {
        items.remove(item);
    }

    // Get all items
    public List<T> getAll() {
        return items;
    }

    // Find item by index 
    public T get(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        } else {
            return null;
        }
    }

    // Get total number of items
    public int size() {
        return items.size();
    }
}
