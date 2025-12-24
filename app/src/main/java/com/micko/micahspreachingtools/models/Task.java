package com.micko.micahspreachingtools.models;

public class Task
{
	int id;
	String title;
	String task;
	String description;
	String tag;
	boolean isImportant;
	String date;
	String dateOfCompletion;
	boolean isChecked;
	
	public Task(int id,String title,String task,String description,String tag,boolean isImportant,String date,String dateOfCompletion,boolean isChecked){
		this.id = id;
		this.title = title;
		this.task = task;
		this.description = description;
		this.tag = tag;
		this.isImportant = isImportant;
		this.date = date;
		this.dateOfCompletion = dateOfCompletion;
		this.isChecked = isChecked;
		
		
	}
	
	public void setId(int id)
	{
		this.id = id;
	}
	
	public int getId()
	{
		return id;
	}
	
	public void setTitle(String title)
	{
		this.title = title;
	}
	
	public String getTitle()
	{
		return title;
	}
	
	public void setTask(String task)
	{
		this.task = task;
	}
	
	public String getTask()
	{
		return task;
	}
	
	public void setDescription(String description) {this.description = description;}
	
	public String getDescription()
	{
		return description;
	}
	
	public void setTag(String tag)
	{
		this.tag = tag;
	}
	
	public String getTag()
	{
		return tag;
	}
	
	public void setisImportant(boolean isImportant) { this.isImportant = isImportant; }
	
	public boolean getisImportant()
	{
		return isImportant;
	}
	
	public void setDate(String date) { this.date = date; }
	
	public String getDate()
	{
		return date;
	}
	
	public void setdateOfCompletion(String dateOfCompletion) { this.dateOfCompletion = dateOfCompletion; }
	
	public String getdateOfCompletion()
	{
		return dateOfCompletion;
	}
	
	public void setisChecked(boolean isChecked) { this.isChecked = isChecked; }
	
	public boolean getisChecked()
	{
		return isChecked;
	}
	
	
}

