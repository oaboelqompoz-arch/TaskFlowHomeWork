package com.example.taskflowhomework.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TaskDao {

    @Insert
    void insert(Task task);

    @Update
    void update(Task task);

    @Delete
    void delete(Task task);

    @Query("SELECT * FROM tasks ORDER BY id DESC")
    List<Task> getAllTasks();

    @Query("SELECT * FROM tasks WHERE completed = 1 ORDER BY id DESC")
    List<Task> getCompletedTasks();

    @Query("SELECT * FROM tasks WHERE completed = 0 ORDER BY id DESC")
    List<Task> getPendingTasks();

    @Query("SELECT * FROM tasks WHERE title LIKE '%' || :query || '%' ORDER BY id DESC")
    List<Task> searchTasks(String query);

    @Query("SELECT * FROM tasks WHERE id = :taskId LIMIT 1")
    Task getTaskById(int taskId);

    @Query("SELECT * FROM tasks WHERE category = :category ORDER BY id DESC")
    List<Task> getTasksByCategory(String category);

    @Query("SELECT * FROM tasks ORDER BY dueDate ASC")
    List<Task> sortByDate();

    @Query("SELECT * FROM tasks ORDER BY priority DESC")
    List<Task> sortByPriority();
}