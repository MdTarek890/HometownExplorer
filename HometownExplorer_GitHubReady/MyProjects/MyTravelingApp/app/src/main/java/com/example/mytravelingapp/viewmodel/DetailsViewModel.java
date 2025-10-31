package com.example.mytravelingapp.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.mytravelingapp.data.repo.FavoritesRepository;
import com.example.mytravelingapp.data.repo.JsonRepository;
import com.example.mytravelingapp.models.Item;

public class DetailsViewModel extends AndroidViewModel {
    private MutableLiveData<Item> itemLiveData;
    private JsonRepository jsonRepository;
    private FavoritesRepository favoritesRepository;
    private MutableLiveData<Boolean> isFavoriteLiveData;

    public DetailsViewModel(Application application) {
        super(application);
        itemLiveData = new MutableLiveData<>();
        isFavoriteLiveData = new MutableLiveData<>();
        jsonRepository = new JsonRepository(application.getApplicationContext());
        favoritesRepository = new FavoritesRepository(application);
    }

    public void loadItem(String itemId) {
        // In a real implementation, we would find the item by ID across all categories
        Item item = jsonRepository.getItemById(itemId);
        itemLiveData.setValue(item);
        
        // Check if item is favorite
        Item favoriteItem = favoritesRepository.getFavoriteItemById(itemId);
        isFavoriteLiveData.setValue(favoriteItem != null);
    }

    public LiveData<Item> getItem() {
        return itemLiveData;
    }

    public LiveData<Boolean> isFavorite() {
        return isFavoriteLiveData;
    }

    public void toggleFavorite(Item item) {
        Boolean currentFavoriteStatus = isFavoriteLiveData.getValue();
        if (currentFavoriteStatus != null && currentFavoriteStatus) {
            // Remove from favorites
            favoritesRepository.deleteFavoriteById(item.getId());
            isFavoriteLiveData.setValue(false);
        } else {
            // Add to favorites
            favoritesRepository.insertFavorite(item);
            isFavoriteLiveData.setValue(true);
        }
    }
}