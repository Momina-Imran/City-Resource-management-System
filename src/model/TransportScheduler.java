package model;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;

public class TransportScheduler implements Runnable {
    private List<TransportUnit> units;
    private boolean running;

    public TransportScheduler(List<TransportUnit> units) {
        this.units = units;
        this.running = true;
    }

    public void stop() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            for (TransportUnit unit : units) {
                unit.updateStatusRandomly();
            }

            try {
                Thread.sleep(3000); 
            } catch (InterruptedException e) {
                System.out.println("Scheduler interrupted.");
                break;
            }
        }
    }
}
