package com.example.mytravelingapp.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.mytravelingapp.data.repo.JsonRepository;
import com.example.mytravelingapp.models.Item;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CategoryViewModel extends AndroidViewModel {
    private MutableLiveData<List<Item>> itemsLiveData;
    private List<Item> allItems;
    private JsonRepository jsonRepository;
    private String category;

    public CategoryViewModel(Application application) {
        super(application);
        itemsLiveData = new MutableLiveData<>();
        jsonRepository = new JsonRepository(application.getApplicationContext());
    }

    public void setCategory(String category) {
        this.category = category;
        loadItems();
    }

    private void loadItems() {
        allItems = jsonRepository.getItemsByCategory(category);
        itemsLiveData.setValue(allItems);
    }

    public LiveData<List<Item>> getItems() {
        return itemsLiveData;
    }

    public void searchItems(String query) {
        if (query.isEmpty()) {
            itemsLiveData.setValue(allItems);
        } else {
            List<Item> filteredItems = new ArrayList<>();
            for (Item item : allItems) {
                if (item.getTitle().toLowerCase().contains(query.toLowerCase())) {
                    filteredItems.add(item);
                }
            }
            itemsLiveData.setValue(filteredItems);
        }
    }

    public void sortItemsAZ() {
        List<Item> currentItems = itemsLiveData.getValue();
        if (currentItems != null) {
            Collections.sort(currentItems, (item1, item2) -> item1.getTitle().compareTo(item2.getTitle()));
            itemsLiveData.setValue(currentItems);
        }
    }

    public void sortItemsZA() {
        List<Item> currentItems = itemsLiveData.getValue();
        if (currentItems != null) {
            Collections.sort(currentItems, (item1, item2) -> item2.getTitle().compareTo(item1.getTitle()));
            itemsLiveData.setValue(currentItems);
        }
    }
}