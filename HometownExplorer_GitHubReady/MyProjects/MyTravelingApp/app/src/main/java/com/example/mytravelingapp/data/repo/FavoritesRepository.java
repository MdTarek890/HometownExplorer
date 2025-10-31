package com.example.mytravelingapp.data.repo;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.mytravelingapp.data.local.FavoriteDao;
import com.example.mytravelingapp.data.local.FavoriteDatabase;
import com.example.mytravelingapp.models.Item;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FavoritesRepository {
    private FavoriteDao favoriteDao;
    private LiveData<List<Item>> allFavorites;
    private ExecutorService executorService;

    public FavoritesRepository(Application application) {
        FavoriteDatabase database = FavoriteDatabase.getDatabase(application);
        favoriteDao = database.favoriteDao();
        allFavorites = favoriteDao.getAllFavorites();
        executorService = Executors.newFixedThreadPool(2);
    }

    public LiveData<List<Item>> getAllFavorites() {
        return allFavorites;
    }

    public void insertFavorite(Item item) {
        executorService.execute(() -> favoriteDao.insertFavorite(item));
    }

    public void deleteFavorite(Item item) {
        executorService.execute(() -> favoriteDao.deleteFavorite(item));
    }

    public Item getFavoriteItemById(String id) {
        return favoriteDao.getFavoriteItemById(id);
    }

    public void deleteFavoriteById(String id) {
        executorService.execute(() -> favoriteDao.deleteFavoriteById(id));
    }
}