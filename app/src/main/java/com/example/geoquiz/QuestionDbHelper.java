package com.example.geoquiz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class QuestionDbHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "dbQuestion";
    private static final int DB_VERSION = 1;
    private static final String TABLE_QUEST = "questions";

    public QuestionDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_QUEST +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                " question TEXT, opt1 TEXT, opt2 TEXT, opt3 TEXT, answer INTEGER)";
        db.execSQL(sql);
        ajouterQuestionsDeBase(db);
    }

    private void ajouterQuestionsDeBase(SQLiteDatabase db) {
        ajouterQuestion(db, new Question("Capitale de la France ?", "Paris", "Lyon", "Marseille", 1));
        ajouterQuestion(db, new Question("Plus grand continent ?", "Afrique", "Asie", "Europe", 2));
        ajouterQuestion(db, new Question("Océan entre Amérique et Europe ?", "Pacifique", "Atlantique", "Indien", 2));
    }

    private void ajouterQuestion(SQLiteDatabase db, Question q) {
        ContentValues cv = new ContentValues();
        cv.put("question", q.getQuestion());
        cv.put("opt1", q.getOpt1());
        cv.put("opt2", q.getOpt2());
        cv.put("opt3", q.getOpt3());
        cv.put("answer", q.getAnswerIndex());
        db.insert(TABLE_QUEST, null, cv);
    }

    public List<Question> getAllQuestions(SQLiteDatabase db) {

        List<Question> list = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_QUEST, null);

        if (cursor.moveToFirst()) {
            do {
                Question q = new Question();
                q.setId(cursor.getInt(0));
                q.setQuestion(cursor.getString(1));
                q.setOpt1(cursor.getString(2));
                q.setOpt2(cursor.getString(3));
                q.setOpt3(cursor.getString(4));
                q.setAnswerIndex(cursor.getInt(5));
                list.add(q);

            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUEST);
        onCreate(db);
    }
}
