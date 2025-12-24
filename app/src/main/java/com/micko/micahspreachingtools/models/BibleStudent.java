package com.micko.micahspreachingtools.models;

public class BibleStudent
{
	private String index;
	private String name;
	private String address;
	private int imageresource;
	private int id;
	private String lastvisit;
	private String bookstudying;
	private String lastchapter;
	private String remarks;
	
	public BibleStudent(String index,String name, String addres, int imageresource,int id,String lastvisit,String bookstudying,String lastchapter,String remarks) {
		this.name = name;
		this.address = addres;
		this.imageresource = imageresource;
		this.id = id;
		this.lastvisit = lastvisit;
		this.bookstudying = bookstudying;
		this.lastchapter = lastchapter;
		this.remarks = remarks;
		this.index = index;
	}
	
	public String getIndex(){
		return index;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getAddress() {
		return address;
	}
	
	public void setAddress(String address) {
		this.address = address;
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
	
	public String getLastvisit() {
		return lastvisit;
	}
	
	public void setLastvisit(String lastvisit) {
		this.lastvisit = lastvisit;
	}
	
	public String getBookstudying() {
		return bookstudying;
	}
	
	public void setBookstudying(String bookstudying) {
		this.bookstudying = bookstudying;
	}
	
	public String getLastchapter() {
		return lastchapter;
	}
	
	public void setLastchapter(String lastchapter) {
		this.lastchapter = lastchapter;
	}
	
	public String getRemarks() {
		return remarks;
	}
	
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
	
	
}
