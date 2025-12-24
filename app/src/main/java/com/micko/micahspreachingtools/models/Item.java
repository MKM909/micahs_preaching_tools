package com.micko.micahspreachingtools.models;

public class Item {
	private String title;
	private String description;
	private int imageresource;
	private int id;
	private String index;
	
	public Item(String index,String title, String description, int imageresource,int id) {
		this.title = title;
		this.description = description;
		this.imageresource = imageresource;
		this.id = id;
		this.index = index;
	}
	
	public String getIndex(){
		return index;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public int getImage() {
		return imageresource;
	}
	
	public void setImage(int imageresource) {
		this.imageresource = imageresource;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
}
