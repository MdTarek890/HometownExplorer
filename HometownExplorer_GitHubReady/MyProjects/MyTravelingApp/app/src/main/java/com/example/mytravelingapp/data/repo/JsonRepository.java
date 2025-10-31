package com.example.mytravelingapp.data.repo;

import android.content.Context;
import android.content.res.AssetManager;
import com.example.mytravelingapp.models.Item;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class JsonRepository {
    private Context context;
    private Gson gson;

    public JsonRepository(Context context) {
        this.context = context;
        this.gson = new Gson();
    }

    public List<Item> getItemsByCategory(String category) {
        String fileName = "data/best_" + category.toLowerCase() + ".json";
        try {
            AssetManager assetManager = context.getAssets();
            InputStream inputStream = assetManager.open(fileName);
            int size = inputStream.available();
            byte[] buffer = new byte[size];
            inputStream.read(buffer);
            inputStream.close();
            String json = new String(buffer, "UTF-8");

            Type listType = new TypeToken<ArrayList<Item>>(){}.getType();
            List<Item> items = gson.fromJson(json, listType);
            
            // Set category for each item
            for (Item item : items) {
                item.setCategory(category);
            }
            
            return items;
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    public Item getItemById(String id) {
        // In a real app, we would search through all categories
        // For simplicity, we'll just return a dummy item
        return new Item(id, "Item " + id, "Description for item " + id, "ic_launcher", "food");
    }
}