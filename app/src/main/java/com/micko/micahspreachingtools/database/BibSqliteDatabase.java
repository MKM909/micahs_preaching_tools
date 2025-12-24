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
import com.micko.micahspreachingtools.collections.*;

public class BibSqliteDatabase extends SQLiteOpenHelper {
	static final String ROW_ID="_id";
	static final String NAME = "name";
	static final String ADDRESS = "address";
	static final String LASTVISIT = "lastvisit";
	static final String STUDYBOOK = "studybook";
	static final String CHAPTER = "chapter";
	static final String REMARKS = "remarks";
	
	//DB PROPERTIES
	static final String DB_NAME="biblestudent_DB";
	static final String TB_NAME="biblestudent_TB";
	static final int DB_VERSION = 49;
	
	public BibSqliteDatabase(Context context) {
		
		super(context, DB_NAME, null, DB_VERSION);
	}
	@Override
	public void onCreate(SQLiteDatabase db) {
		String CREATE_BIBLESTUDENTS_TABLE = "CREATE TABLE "
													+ TB_NAME + "(" + ROW_ID
													+ " INTEGER PRIMARY KEY,"
													+ NAME + " TEXT,"
													+ ADDRESS + " TEXT,"
													+ LASTVISIT + " TEXT,"
													+ STUDYBOOK + " TEXT,"
													+ CHAPTER + " TEXT,"
													+ REMARKS + " TEXT" + ")";
		db.execSQL(CREATE_BIBLESTUDENTS_TABLE);
	}
	
	@Override
	public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
		db.execSQL("DROP TABLE IF EXISTS " + TB_NAME);
		onCreate(db);
	}
	
	//OPEN DB
	public BibSqliteDatabase openDB()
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
	
	
	public ArrayList<BibleStudent> listBibleStudent() {
		String sql = "select * from " + TB_NAME;
		SQLiteDatabase db = this.getReadableDatabase();
		ArrayList<BibleStudent> storeBibleStudent = new ArrayList<>();
		Cursor cursor = db.rawQuery(sql, null);
		if (cursor.moveToFirst()) {
			do {
				int id = Integer.parseInt(cursor.getString(0));
				String name = cursor.getString(1);
				String address = cursor.getString(2);
				String lastvisit = cursor.getString(3);
				String studybook = cursor.getString(4);
				String chapter = cursor.getString(5);
				String remarks = cursor.getString(6);
				String index = String.valueOf(name.charAt(0));
				storeBibleStudent.add(new BibleStudent(index,name,address, com.micko.micahspreachingtools.R.drawable.avatar_teacher,id,lastvisit,studybook,chapter,remarks));
			}
			while (cursor.moveToNext());
		}
		cursor.close();
		Collections.sort(storeBibleStudent, new SortAlphabetically());
		return storeBibleStudent;
	}
	public long addBibleStudent(String name,String pos,String lastvisit,String studybook,String chapter,String remarks) {
		
		try
		{
			
			ContentValues values = new ContentValues();
			values.put(NAME,name);
			values.put(ADDRESS, pos);
			values.put(LASTVISIT, lastvisit);
			values.put(STUDYBOOK, studybook);
			values.put(CHAPTER, chapter);
			values.put(REMARKS, remarks);
			
			SQLiteDatabase db = this.getWritableDatabase();
			return db.insert(TB_NAME, null, values);
			
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
		
	}
	public long updateBibleStudent(int id,String name,String pos,String lastvisit,String studybook,String chapter,String remarks) {
		
		try
		{
			
			ContentValues values = new ContentValues();
			values.put(NAME,name);
			values.put(ADDRESS, pos);
			values.put(LASTVISIT, lastvisit);
			values.put(STUDYBOOK, studybook);
			values.put(CHAPTER, chapter);
			values.put(REMARKS, remarks);
			
			SQLiteDatabase db = this.getWritableDatabase();
			return db.update(TB_NAME, values, ROW_ID + " = ?", new String[]{String.valueOf(id)});
			
			
			
		}catch (SQLException e)
		{
			e.printStackTrace();
		}
		
		return 0;
	}
	public long deleteBibleStudent(int id) {
		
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

