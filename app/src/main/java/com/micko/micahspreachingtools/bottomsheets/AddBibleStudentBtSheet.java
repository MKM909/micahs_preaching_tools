package com.micko.micahspreachingtools.bottomsheets;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.micko.micahspreachingtools.database.*;
import com.google.android.material.button.*;
import android.widget.*;
import com.google.android.material.textfield.*;
import com.google.android.material.chip.*;
import java.text.*;
import android.app.*;
import java.util.*;

public class AddBibleStudentBtSheet extends com.google.android.material.bottomsheet.BottomSheetDialogFragment implements View.OnClickListener {
	@Override
	public void onClick(View p1)
	{
		// TODO: Implement this method
	}
	
	public interface OnSaveClickBtn{
		void OnSaveClick();
	}
	
	OnSaveClickBtn listener;
	
	EditText nameEditTxt;
	EditText addressEditTxt;
	MaterialAutoCompleteTextView studyBookAutoTxt;
	Chip datePicker;
	DatePicker datePickerGone;
	EditText remarksEditTxt;
	ImageButton saveBtn, closeBtn;
	
	BibSqliteDatabase bibdatabase;
	String dateGlobal;
	
	@Override
	public void onCreate(@androidx.annotation.Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setStyle(com.google.android.material.bottomsheet.BottomSheetDialogFragment.STYLE_NORMAL, com.micko.micahspreachingtools.R.style.BottomSheet_Transparent);
	}
	
	@Override
	public void onAttach(android.app.Activity activity) {
		super.onAttach(activity);
		if(activity instanceof OnSaveClickBtn) {
			listener = (OnSaveClickBtn) activity;
		} else {
			throw new IllegalArgumentException("Containing activity must implement OnSaveClickBtn interface");
		}
	}
	
	@androidx.annotation.Nullable
	@Override
	public View onCreateView(@androidx.annotation.NonNull LayoutInflater inflater, @androidx.annotation.Nullable ViewGroup container, @androidx.annotation.Nullable Bundle savedInstanceState) {
		
		View view = View.inflate(getContext(), com.micko.micahspreachingtools.R.layout.add_biblestudent_page, null);
		getDialog().setContentView(view);
		
		nameEditTxt = view.findViewById(com.micko.micahspreachingtools.R.id.nameEditTxt);
		addressEditTxt = view.findViewById(com.micko.micahspreachingtools.R.id.addressEditTxt);
		datePicker = view.findViewById(com.micko.micahspreachingtools.R.id.chipDate);
		datePickerGone = view.findViewById(com.micko.micahspreachingtools.R.id.Calendar);
		studyBookAutoTxt = view.findViewById(com.micko.micahspreachingtools.R.id.studyBookAutoTxt);
		remarksEditTxt = view.findViewById(com.micko.micahspreachingtools.R.id.remarksEditTxt);
		saveBtn = view.findViewById(com.micko.micahspreachingtools.R.id.saveBibBtn);
		closeBtn = view.findViewById(com.micko.micahspreachingtools.R.id.closeBibBtn);
		
		bibdatabase = new BibSqliteDatabase(getActivity());
		
		setDateGlobal();
		
		String [] studyBooks ={"Enjoy Life Forever",
				"How to remain in Gods Love",
				"Learn From The Great Teacher",
				"Lessons You Can Learn From The Bible",
				"What Can The Bible Teach Us",
				"What Does The Bible Really Teach",
				"Keep Yourselves In Gods Love",
				"What Is The Kingdom Of God",
		         "Will Suffering Ever End",
		         "What Is God's Kingdom",
		         "Where Can We Find Answers To Life's Big Questions",
		         "Can The Dead Really Live Again",
		         "Who Really Controls The World",
		         "How Do You View The Bible",
		         "How Do You View The Future",};
		
		ArrayAdapter <String> adapter = new ArrayAdapter<String>(getContext(),android.R.layout.select_dialog_item,studyBooks);
		studyBookAutoTxt.setThreshold(2);
		studyBookAutoTxt.setAdapter(adapter);
		
		datePicker.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				java.util.Calendar c = java.util.Calendar.getInstance();
				
				int mYear = c.get(java.util.Calendar.YEAR);
				
				int mMonth = c.get(java.util.Calendar.MONTH);
				
				int mDay = c.get(java.util.Calendar.DAY_OF_MONTH);
				
				if(android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N){
					if(getActivity() != null){
						final DatePickerDialog datePickerDialog = new DatePickerDialog(getActivity(), new android.app.DatePickerDialog.OnDateSetListener() {
							@Override
							public void onDateSet(android.widget.DatePicker mdatePicker, int rawyear, int monthOfYear, int dayOfMonth) {
								
								int actualMonthOfYear = Integer.parseInt(String.valueOf(monthOfYear)) + 1;
								
								String day = String.valueOf(dayOfMonth);
								String month = String.valueOf(actualMonthOfYear);
								String year = String.valueOf(rawyear);
								
								String fullDate = day + "/" + month + "/" + year;
								
								dateGlobal = dateConverter(fullDate);
								
								datePicker.setText(dateGlobal);
								
							}
						}, mYear,mMonth,mDay);
						
						datePickerDialog.show();
					}
				}
				
			}
		});
		
		saveBtn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				//!(TextUtils.isEmpty(nameTxt.getEditText().getText()) && TextUtils.isEmpty(posTxt.getEditText().getText()) && TextUtils.isEmpty(studybookTxt.getText()) && TextUtils.isEmpty(chapterTxt.getEditText().getText()) && TextUtils.isEmpty(remarksTxt.getEditText().getText()))
				if(checkAllEditTxt()){
					
					bibdatabase.addBibleStudent(nameEditTxt.getText().toString(), addressEditTxt.getText().toString(),dateGlobal,studyBookAutoTxt.getText().toString(),"0", remarksEditTxt.getText().toString());
					
					getDialog().dismiss();
					
					listener.OnSaveClick();
					
					
				}else{
					
					Toast.makeText(getContext(),"Please Fill in The Missing Information", android.widget.Toast.LENGTH_SHORT).show();
				}
				
				
				
			}
		});
		
		closeBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				androidx.appcompat.app.AlertDialog alertDialog = new androidx.appcompat.app.AlertDialog.Builder(getActivity()).create();
				alertDialog.setTitle("Warning!!!");
				alertDialog.setMessage("You Have Not Saved The Changes You Made");
				alertDialog.setButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE, "Save Changes", new android.content.DialogInterface.OnClickListener() {
					@Override
					public void onClick(android.content.DialogInterface dialogInterface, int i) {
						
						bibdatabase.addBibleStudent(nameEditTxt.getText().toString(), addressEditTxt.getText().toString(),dateGlobal,studyBookAutoTxt.getText().toString(),"0", remarksEditTxt.getText().toString());
						
						getDialog().dismiss();
						
						listener.OnSaveClick();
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
		
		
		return super.onCreateView(inflater, container, savedInstanceState);
	}
	
	private com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback callBack = new com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback() {
		@Override
		public void onStateChanged(@androidx.annotation.NonNull View bottomSheet, int newState) {
			if (newState == com.google.android.material.bottomsheet.BottomSheetBehavior.STATE_HIDDEN){
				dismiss();
			}
		}
		
		@Override
		public void onSlide(@androidx.annotation.NonNull View bottomSheet, float slideOffset) {
		
		}
	};
	
	public boolean checkAllEditTxt(){
		if(!validateEditText(nameEditTxt)){
			return false;
		} else if (!validateEditText(addressEditTxt)) {
			return false;
		} else if (!validateEditText(studyBookAutoTxt)) {
			return false;
		} else if (!validateEditText(remarksEditTxt)) {
			return false;
		} else {
			return true;
		}
	}
	
	public boolean validateEditText(EditText txtLyt){
		String userInput = txtLyt.getText().toString().trim();
		String errormsg = "Can't be left empty";
		if(userInput.isEmpty()){
			txtLyt.setError(errormsg);
			txtLyt.requestFocusFromTouch();
			return false;
		}
		else{
			txtLyt.setError(null);
			return true;
		}
	}
	
	public boolean validateEditText(MaterialAutoCompleteTextView txtLyt){
		String userInput = txtLyt.getText().toString().trim();
		String errormsg = "Can't be left empty";
		if(userInput.isEmpty()){
			txtLyt.setError(errormsg);
			txtLyt.requestFocusFromTouch();
			return false;
		}
		else{
			txtLyt.setError(null);
			return true;
		}
	}
	
	
	
	public String dateConverter(String dateStr){
		
		SimpleDateFormat originalFormat = new java.text.SimpleDateFormat("dd/MM/yyyy");
		
		SimpleDateFormat targetFormat = new java.text.SimpleDateFormat("EEEE dd, MMMM yyyy");
		
		try{
			Date date = originalFormat.parse(dateStr);
			
			String formattedDate = targetFormat.format(date);
			
			return formattedDate;
			
		}catch (Exception e){
			
			e.printStackTrace();
			
			
		}
		return "incorrect date format";
	}
	
	public void setDateGlobal(){
		int rawday = datePickerGone.getDayOfMonth() + 3;
		int rawmonth = datePickerGone.getMonth();
		int rawyear = datePickerGone.getYear();
		
		String day = String.valueOf(rawday);
		String month = String.valueOf(rawmonth);
		String year = String.valueOf(rawyear);
		
		String fullDate = day + "/" + month + "/" + year;
		
		dateGlobal = dateConverter(fullDate);
		datePicker.setText(dateGlobal);
	}
	
	
}