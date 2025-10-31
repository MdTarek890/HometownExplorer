package com.example.mytravelingapp.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.mytravelingapp.data.repo.FavoritesRepository;
import com.example.mytravelingapp.models.Item;
import java.util.List;

public class FavoritesViewModel extends AndroidViewModel {
    private FavoritesRepository repository;
    private LiveData<List<Item>> allFavorites;

    public FavoritesViewModel(Application application) {
        super(application);
        repository = new FavoritesRepository(application);
        allFavorites = repository.getAllFavorites();
    }

    public LiveData<List<Item>> getAllFavorites() {
        return allFavorites;
    }

    public void deleteFavorite(Item item) {
        repository.deleteFavorite(item);
    }
}