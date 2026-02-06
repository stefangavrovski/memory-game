package com.example.memorytest;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class ScoreDatabaseHelper extends SQLiteOpenHelper {
    private static final String TAG = "ScoreDatabaseHelper";
    private static final String DATABASE_NAME = "scores.db";
    private static final int DATABASE_VERSION = 1;
    // Table name and column names
    private static final String TABLE_SCORES = "scores";
    private static final String COLUMN_PLAYER_NAME = "player_name";
    private static final String COLUMN_SCORE = "score";
    // SQL statement to create the scores table
    private static final String SQL_CREATE_SCORES_TABLE =
            "CREATE TABLE " + TABLE_SCORES + " (" +
                    COLUMN_PLAYER_NAME + " TEXT PRIMARY KEY, " +
                    COLUMN_SCORE + " INTEGER)";
    public ScoreDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_SCORES_TABLE);
        Log.d(TAG, "Database created");
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Handle database upgrades if needed
    }
    // Method to add or update a player's score
    public void addOrUpdateScore(String playerName, int score) {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("INSERT OR REPLACE INTO " + TABLE_SCORES + " (" +
                COLUMN_PLAYER_NAME + ", " + COLUMN_SCORE + ") VALUES (?, ?)", new Object[]{playerName, score});
        db.close();
    }
    // Method to get the highest score for a player
    public int getHighestScore(String playerName) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_SCORE + " FROM " + TABLE_SCORES +
                " WHERE " + COLUMN_PLAYER_NAME + " = ?", new String[]{playerName});
        int highestScore = 0;
        if (cursor.moveToFirst()) {
            highestScore = cursor.getInt(0);
        }
        cursor.close();
        db.close();
        return highestScore;
    }
}
