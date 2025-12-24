package com.micko.micahspreachingtools.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import com.micko.micahspreachingtools.R;
import com.micko.micahspreachingtools.models.*;
import android.database.*;
import java.util.*;
import com.micko.micahspreachingtools.collections.*;

public class TasksSqliteDatabase extends SQLiteOpenHelper {
	static final String ROW_ID="_id";
	static final String TITLE = "title";
	static final String TASK = "task";
	static final String DESCRIPTION = "description";
	static final String TAG = "tag";
	static final String ISIMPORTANT = "isimportant";
	static final String DATE = "date";
	static final String DATEOFCOMPLETION = "dateofcompletion";
	static final String ISCHECKED = "ischecked";
	
	//DB PROPERTIES
	static final String DB_NAME="DailyTasks_DB";
	static final String TB_NAME="DailyTasks_TB";
	static final int DB_VERSION = 49;
	
	public TasksSqliteDatabase(Context context) {
		
		super(context, DB_NAME, null, DB_VERSION);
	}
	@Override
	public void onCreate(SQLiteDatabase db) {
		String CREATE_TASKS_TABLE = "CREATE TABLE "
											+ TB_NAME + "(" + ROW_ID
											+ " INTEGER PRIMARY KEY,"
											+ TITLE + " TEXT,"
											+ TASK + " TEXT,"
											+ DESCRIPTION + " TEXT,"
											+ TAG + " TEXT,"
											+ ISIMPORTANT + " TEXT,"
											+ DATE + " TEXT,"
											+ DATEOFCOMPLETION + " TEXT,"
											+ ISCHECKED + " TEXT" + ")";
		db.execSQL(CREATE_TASKS_TABLE);
	}
	
	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
		db.execSQL("DROP TABLE IF EXISTS " + TB_NAME);
		onCreate(db);
	}
	
	//OPEN DB
	public TasksSqliteDatabase openDB()
	{
		try
		{
			SQLiteDatabase db=this.getWritableDatabase();
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return this;
	}
	
	
	
	public ArrayList<Task> listTasks() {
		String sql = "select * from " + TB_NAME;
		SQLiteDatabase db = this.getReadableDatabase();
		ArrayList<Task> storeTasks = new ArrayList<>();
		Cursor cursor = db.rawQuery(sql, null);
		if (cursor.moveToFirst()) {
			do {
				int id = Integer.parseInt(cursor.getString(0));
				String title = cursor.getString(1);
				String task = cursor.getString(2);
				String description = cursor.getString(3);
				String tag = cursor.getString(4);
				boolean isImportant = Boolean.parseBoolean(cursor.getString(5));
				String date = cursor.getString(6);
				String dateOfCompletion = cursor.getString(7);
				boolean isChecked = Boolean.parseBoolean(cursor.getString(8));
				storeTasks.add(new Task(id,title,task,description,tag,isImportant,date,dateOfCompletion,isChecked));
			}
			while (cursor.moveToNext());
		}
		cursor.close();
		Collections.sort(storeTasks, new SortByImportance());
		return storeTasks;
	}
	public long addTask(String title,String task,String description,String tag,boolean rawisImportant,String date,String dateOfCompletion,boolean rawisChecked) {
		
		try
		{
			String isImportant = String.valueOf(rawisImportant);
			String isChecked = String.valueOf(rawisChecked);
			
			ContentValues values = new ContentValues();
			values.put(TITLE,title);
			values.put(TASK,task);
			values.put(DESCRIPTION,description);
			values.put(TAG,tag);
			values.put(ISIMPORTANT, isImportant);
			values.put(DATE, date);
			values.put(DATEOFCOMPLETION, dateOfCompletion);
			values.put(ISCHECKED, isChecked);
			
			SQLiteDatabase db = this.getWritableDatabase();
			return db.insert(TB_NAME, null, values);
			
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
		
	}
	public long updateTask(int id,String title,String task,String description,String tag,boolean rawisImportant,String date,String dateOfCompletion,boolean rawisChecked) {
		
		try
		{
			String isImportant = String.valueOf(rawisImportant);
			String isChecked = String.valueOf(rawisChecked);
			
			ContentValues values = new ContentValues();
			values.put(TITLE,title);
			values.put(TASK,task);
			values.put(DESCRIPTION,description);
			values.put(TAG,tag);
			values.put(DATE, date);
			values.put(DATEOFCOMPLETION, dateOfCompletion);
			values.put(ISCHECKED, isChecked);
			
			SQLiteDatabase db = this.getWritableDatabase();
			return db.update(TB_NAME, values, ROW_ID + " = ?", new String[]{String.valueOf(id)});
			
			
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
	}
	public long deleteTasks(int id) {
		
		try
		{
			SQLiteDatabase db = this.getWritableDatabase();
			return db.delete(TB_NAME, ROW_ID + " = ?", new String[]{String.valueOf(id)});
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
		
	}
}

