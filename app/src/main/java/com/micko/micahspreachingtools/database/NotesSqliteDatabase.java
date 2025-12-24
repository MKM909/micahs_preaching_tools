package com.micko.micahspreachingtools.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import com.micko.micahspreachingtools.models.*;
import com.micko.micahspreachingtools.R;
import android.database.*;
import java.util.*;
import android.widget.*;

public class NotesSqliteDatabase extends SQLiteOpenHelper {
	static final String ROW_ID="id";
	static final String NAME = "name";
	static final String POSITION = "position";
	
	//DB PROPERTIES
	static final String DB_NAME="notes_DB2";
	static final String TB_NAME="notes_TB2";
	static final int DB_VERSION = 49;
	
	Context context;
	public NotesSqliteDatabase(Context context) {
		super(context, DB_NAME, null, DB_VERSION);
		this.context = context;
	}
	@Override
	public void onCreate(SQLiteDatabase db) {
		String CREATE_TASKS_TABLE = "CREATE TABLE "
											+ TB_NAME + "(" + ROW_ID
											+ " INTEGER PRIMARY KEY,"
											+ NAME + " TEXT,"
											+ POSITION + " TEXT" + ")";
		db.execSQL(CREATE_TASKS_TABLE);
	}
	
	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
		db.execSQL("DROP TABLE IF EXISTS " + TB_NAME);
		onCreate(db);
	}
	
	//OPEN DB
	public NotesSqliteDatabase openDB()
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
	
	
	
	public ArrayList<Item> listNotes() {
		String sql = "select * from " + TB_NAME;
		SQLiteDatabase db = this.getReadableDatabase();
		ArrayList<Item> storeNotes = new ArrayList<>();
		Cursor cursor = db.rawQuery(sql, null);
		if (cursor.moveToFirst()) {
			do {
				int id = Integer.parseInt(cursor.getString(0));
				String name = cursor.getString(1);
				String pos = cursor.getString(2);
				String index = String.valueOf(name.charAt(0));
				storeNotes.add(new Item(index,name,pos,R.drawable.todolist_icon,id));
			}
			while (cursor.moveToNext());
		}
		cursor.close();
		
		Collections.reverse(storeNotes);
		return storeNotes;
	}
	public long addNote(String name,String pos) {
		
		try
		{
			ContentValues values = new ContentValues();
			values.put(NAME,name);
			values.put(POSITION, pos);
			
			SQLiteDatabase db = this.getWritableDatabase();
			return db.insert(TB_NAME, null, values);
			
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
		
	}
	public long updateNote(int id,String name,String pos) {
		
		try
		{
			ContentValues values = new ContentValues();
			values.put(NAME,name);
			values.put(POSITION, pos);
			
			SQLiteDatabase db = this.getWritableDatabase();
			return db.update(TB_NAME, values, ROW_ID + " =?", new String[]{String.valueOf(id)});
			
			
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
	}
	public long deleteNote(int id) {
		
		try
		{
			SQLiteDatabase db = this.getWritableDatabase();
			return db.delete(TB_NAME, ROW_ID + " =?", new String[]{String.valueOf(id)});
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
		
	}
}
