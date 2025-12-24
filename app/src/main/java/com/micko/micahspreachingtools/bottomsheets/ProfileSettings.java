package com.micko.micahspreachingtools.bottomsheets;

import android.os.Bundle;
import android.app.*;
import android.content.*;
import android.util.*;
import android.widget.*;

import androidx.fragment.app.Fragment;
import androidx.annotation.*;
import androidx.constraintlayout.widget.*;
import androidx.cardview.widget.*;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.micko.micahspreachingtools.R;

import com.google.android.material.bottomsheet.*;

public class ProfileSettings extends com.google.android.material.bottomsheet.BottomSheetDialogFragment implements View.OnClickListener {
	@Override
	public void onClick(View p1)
	{
		// TODO: Implement this method
	}
	
	public interface OnDoneClickBtn{
		void OnDoneClick();
	}
	
	OnDoneClickBtn listener;
	EditText nameEdtxt, emailEdtxt, congregationEdtxt;
	TextView profileName, emailTxt, roleTxt, monthsetTxt, rolesetTxt;
	ImageView profileImg;
	CardView infoCard;
	LinearLayout monthPicker, rolePicker;
	ImageButton saveBtn;
	ImageButton cancelBtn;
	
	Boolean isFileSaved = false;
	
	String monthGlobal = "none";
	String yearGlobal = "none";
	String rolePickerChoiceGlobal = "none";
	
	
	@Override
	public void onCreate(@androidx.annotation.Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setStyle(BottomSheetDialogFragment.STYLE_NORMAL, com.micko.micahspreachingtools.R.style.BottomSheet_Transparent);
	}
	
	@Override
	public void onAttach(android.app.Activity activity) {
		super.onAttach(activity);
		if(activity instanceof OnDoneClickBtn) {
			listener = (OnDoneClickBtn) activity;
		} else {
			throw new IllegalArgumentException("Containing activity must implement OnDoneClickBtn interface");
		}
	}
	
	@Override
	public void onStart() {
		super.onStart();
		//Make Dialog FullScreen
		getDialog().getWindow().setLayout(android.view.WindowManager.LayoutParams.MATCH_PARENT, android.view.WindowManager.LayoutParams.MATCH_PARENT);
	
	}
	
	@Nullable
	@Override
	public View onCreateView(@androidx.annotation.NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
		
		View view = View.inflate(getContext(), com.micko.micahspreachingtools.R.layout.profile_set_up, null);
		getDialog().setContentView(view);
		setUpGlobals();
		
		nameEdtxt = view.findViewById(com.micko.micahspreachingtools.R.id.nameEdtxt);
		emailEdtxt = view.findViewById(com.micko.micahspreachingtools.R.id.emailEdtxt);
		congregationEdtxt = view.findViewById(com.micko.micahspreachingtools.R.id.congregationEdtxt);
		profileName = view.findViewById(com.micko.micahspreachingtools.R.id.profileName);
		profileImg = view.findViewById(com.micko.micahspreachingtools.R.id.profileImg);
		emailTxt = view.findViewById(com.micko.micahspreachingtools.R.id.emailTxt);
		roleTxt = view.findViewById(com.micko.micahspreachingtools.R.id.roleTxt);
		monthPicker = view.findViewById(com.micko.micahspreachingtools.R.id.monthpicker);
		rolePicker = view.findViewById(com.micko.micahspreachingtools.R.id.rolepicker);
		monthsetTxt = view.findViewById(com.micko.micahspreachingtools.R.id.monthsetTxt);
		rolesetTxt = view.findViewById(com.micko.micahspreachingtools.R.id.rolesetTxt);
		infoCard = view.findViewById(com.micko.micahspreachingtools.R.id.infoCard);
		saveBtn = view.findViewById(com.micko.micahspreachingtools.R.id.saveBtn);
		cancelBtn = view.findViewById(com.micko.micahspreachingtools.R.id.cancelBtn);
		
		
		monthPicker.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				singleChoiceDialog();
				
			}
		});
		
		rolePicker.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				switch (rolePickerChoiceGlobal){
					case "on":
						rolePickerChoiceGlobal = "off";
						rolesetTxt.setText("Publisher");
						roleTxt.setText("Publisher");
						break;
					case "off":
						rolePickerChoiceGlobal = "on";
						rolesetTxt.setText("Pioneer");
						roleTxt.setText("Pioneer");
						break;
					default:
						rolePickerChoiceGlobal = "off";
						rolesetTxt.setText("Publisher");
						roleTxt.setText("Publisher");
						break;
				}
			}
		});
		
		cancelBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				androidx.appcompat.app.AlertDialog alertDialog = new androidx.appcompat.app.AlertDialog.Builder(getActivity()).create();
				alertDialog.setTitle("Warning!!!");
				alertDialog.setMessage("Changes made to profile won't be saved, would you still like to continue?");
				alertDialog.setButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE, "Save Changes", new android.content.DialogInterface.OnClickListener() {
					@Override
					public void onClick(android.content.DialogInterface dialogInterface, int i) {
					
						saveChanges();
						getDialog().dismiss();
						listener.OnDoneClick();
					}
				});
				alertDialog.setButton(androidx.appcompat.app.AlertDialog.BUTTON_NEGATIVE, "Discard", new android.content.DialogInterface.OnClickListener() {
					@Override
					public void onClick(android.content.DialogInterface dialogInterface, int i) {
						getDialog().dismiss();
					}
				});
				alertDialog.show();
				
			}
		});
		
		saveBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				saveChanges();
				
				listener.OnDoneClick();
				
				getDialog().dismiss();
			}
		});
		
		setUpFilesWithViews();
		
		return super.onCreateView(inflater, container, savedInstanceState);
	}
	
	
	private com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback callBack = new BottomSheetBehavior.BottomSheetCallback() {
		@Override
		public void onStateChanged(@NonNull View bottomSheet, int newState) {
			if (newState == BottomSheetBehavior.STATE_HIDDEN){
				dismiss();
			}
			
			
		}
		
		@Override
		public void onSlide(@NonNull View bottomSheet, float slideOffset) {
		
		}
		
		
	};
	
	public void saveChanges(){
		
		//Saving changes made to the name file
		String name = nameEdtxt.getText().toString();
		saveFile("name",name);
		
		//Saving changes made to roles
		saveFile("pioneerCheck",rolePickerChoiceGlobal);
		
		//Saving changes made to month
		saveFile("month",monthGlobal);
		
		//Saving changes made to year
		saveFile("year",yearGlobal);
		
	}
	
	public void setUpGlobals(){
		
		StringBuffer stringBuffer2 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("month")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer2.append(inputString);
				
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		StringBuffer stringBufferYear = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("year")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBufferYear.append(inputString);
				
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		StringBuffer stringBuffer4 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("pioneerCheck")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer4.append(inputString);
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		monthGlobal = stringBuffer2.toString();
		yearGlobal = stringBufferYear.toString();
		rolePickerChoiceGlobal = stringBuffer4.toString();
		
	}
	
	public void setUpFilesWithViews(){
		
		StringBuffer stringBuffer = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("name")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer.append(inputString);
				
			}
		} catch (java.io.IOException e) {
			e.printStackTrace();
		}
		
		profileName.setText(stringBuffer.toString());
		nameEdtxt.setText(stringBuffer.toString());
		
		StringBuffer stringBuffer2 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("month")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer2.append(inputString);
				
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		StringBuffer stringBufferYear = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("year")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBufferYear.append(inputString);
				
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		monthsetTxt.setText(stringBuffer2.toString() + " , " + stringBufferYear.toString());
		
		StringBuffer stringBuffer3 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("profileCheck")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer3.append(inputString);
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		switch (stringBuffer3.toString()){
			case "male":
				profileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.male);
				break;
			case "female":
				profileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.female);
				break;
			default:
				profileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.male);
				break;
		}
		
		StringBuffer stringBuffer4 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("pioneerCheck")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer4.append(inputString);
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		switch (stringBuffer4.toString()){
			case "on":
				rolesetTxt.setText("Pioneer");
				roleTxt.setText("Pioneer");
				break;
			case "off":
				rolesetTxt.setText("Publisher");
				roleTxt.setText("Publisher");
				break;
			default:
				rolesetTxt.setText("Publisher");
				roleTxt.setText("Publisher");
				break;
		}
		
	}
	
	private void singleChoiceDialog() {
		
		StringBuffer stringBuffer2 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("month")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer2.append(inputString);
				
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		StringBuffer stringBufferYear = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
					getActivity().openFileInput("year")));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBufferYear.append(inputString);
				
			}
			
		} catch (java.io.IOException e) {
			e.printStackTrace();
			
		}
		
		int currentMonth = 0;
		
		switch(stringBuffer2.toString()){
			case "January":
				currentMonth = 0;
				break;
			case "February":
				currentMonth = 1;
				break;
			case "March":
				currentMonth = 2;
				break;
			case "April":
				currentMonth = 3;
				break;
			case "May":
				currentMonth = 4;
				break;
			case "June":
				currentMonth = 5;
				break;
			case "July":
				currentMonth = 6;
				break;
			case "August":
				currentMonth = 7;
				break;
			case "September":
				currentMonth = 8;
				break;
			case "October":
				currentMonth = 9;
				break;
			case "November":
				currentMonth = 10;
				break;
			case "December":
				currentMonth = 11;
				break;
			default :
				currentMonth = 0;
				break;
		}
		
		java.util.Date date = new java.util.Date();
		
		String dayOfTheWeek = (String) android.text.format.DateFormat.format("EEEE", date); // Thursday
		String dayNo        = (String) android.text.format.DateFormat.format("dd",   date); // 20
		String monthString  = (String) android.text.format.DateFormat.format("MMM",  date); // Jun
		String monthNumber  = (String) android.text.format.DateFormat.format("MM",   date); // 06
		String yearNo       = (String) android.text.format.DateFormat.format("yyyy", date); // 2013
		
		androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(getActivity());
		builder.setTitle("Select Month");
		String[] items = new String[] {"January","February","March","April","May","June","July","August","September","October","November","December"};
		builder.setSingleChoiceItems(items, currentMonth, new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialog, int which) {
				
				switch(which){
					case  0:
						monthGlobal = "January";
						yearGlobal = yearNo;
						break;
					case  1:
						monthGlobal = "February";
						yearGlobal = yearNo;
						break;
					case  2:
						monthGlobal = "March";
						yearGlobal = yearNo;
						break;
					case  3:
						monthGlobal = "April";
						yearGlobal = yearNo;
						break;
					case  4:
						monthGlobal = "May";
						yearGlobal = yearNo;
						break;
					case  5:
						monthGlobal = "June";
						yearGlobal = yearNo;
						break;
					case  6:
						monthGlobal = "July";
						yearGlobal = yearNo;
						break;
					case  7:
						monthGlobal = "August";
						yearGlobal = yearNo;
						break;
					case  8:
						monthGlobal = "September";
						yearGlobal = yearNo;
						break;
					case  9:
						monthGlobal = "October";
						yearGlobal = yearNo;
						break;
					case  10:
						monthGlobal = "November";
						yearGlobal = yearNo;
						break;
					case  11:
						monthGlobal = "December";
						yearGlobal = yearNo;
						break;
					
				}
				
				monthsetTxt.setText(monthGlobal + " , " + yearGlobal);
				dialog.dismiss();
			}
		});
		builder.setPositiveButton("Set", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialog, int which) {
				
				monthsetTxt.setText(monthGlobal + " , " + yearGlobal);
				
				dialog.dismiss();
			}
		});
		builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialog, int which) {
				dialog.dismiss();
			}
		});
		builder.setIcon(R.drawable.hour_management);
		builder.show();
	}
	
	
	public void saveFile(String fileName , String msg){
		java.io.FileOutputStream fos;
		try {
			fos = getActivity().openFileOutput(fileName, getContext().MODE_PRIVATE);
			//default mode is PRIVATE, can be APPEND etc.
			fos.write(msg.getBytes());
			fos.close();
			
			
		} catch (java.io.FileNotFoundException e) {e.printStackTrace();}
		catch (java.io.IOException e) {e.printStackTrace();}
	}
	
}