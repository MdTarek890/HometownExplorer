package com.example.mytravelingapp.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Delete;
import com.example.mytravelingapp.models.Item;
import java.util.List;

@Dao
public interface FavoriteDao {
    @Query("SELECT * FROM favorite_items")
    LiveData<List<Item>> getAllFavorites();

    @Insert
    void insertFavorite(Item item);

    @Delete
    void deleteFavorite(Item item);

    @Query("SELECT * FROM favorite_items WHERE id = :id")
    LiveData<Item> getFavoriteById(String id);

    @Query("SELECT * FROM favorite_items WHERE id = :id")
    Item getFavoriteItemById(String id);

    @Query("DELETE FROM favorite_items WHERE id = :id")
    void deleteFavoriteById(String id);
}