package com.micko.micahspreachingtools.bottomsheets;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.micko.micahspreachingtools.R;
import com.micko.micahspreachingtools.database.*;
import  com.google.android.material.bottomsheet.*;
import com.google.android.material.button.*;
import androidx.annotation.*;
import android.app.*;
import android.content.*;
import android.util.*;
import android.widget.*;
import androidx.constraintlayout.widget.*;
import com.google.android.material.textfield.*;
import com.micko.micahspreachingtools.models.*;
import androidx.cardview.widget.*;
import android.view.animation.*;
import com.google.android.material.card.*;
import androidx.appcompat.widget.AppCompatImageButton;
import android.media.*;

public class ViewBibleStudentBtsheet extends com.google.android.material.bottomsheet.BottomSheetDialogFragment implements View.OnClickListener {
	@Override
	public void onClick(View p1)
	{
		// TODO: Implement this method
	}
	
	public interface OnCancelClickBtn{
		void OnCancelClick();
	}
	
	OnCancelClickBtn listener;
	
	BibleStudent bibleStudent;
	
	public ViewBibleStudentBtsheet(BibleStudent bibleStudent){ this.bibleStudent = bibleStudent; }
	
	BibSqliteDatabase bibdatabase;
	TextView nameTxt;
	TextView addressTxt;
	TextView lastVisitTxt;
	TextView studyBookTxt;
	TextView lastChapterTxt;
	TextView remarksTxt;
	MaterialCardView addressCard, bookCard, chapterCard, dateCard, remarkCard;
	private AppCompatImageButton ibtnIncrease, ibtnDescrease;
	
	ImageButton dateUpdateBtn, cancelBtn;
	
	BibSqliteDatabase bibSqliteDatabase;
	
	MediaPlayer mediaPlayer;
	
	int mCurrentValue;
	
	@Override
	public void onCreate(@androidx.annotation.Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setStyle(com.google.android.material.bottomsheet.BottomSheetDialogFragment.STYLE_NORMAL, com.micko.micahspreachingtools.R.style.BottomSheet_Transparent);
	}
	
	@Override
	public void onAttach(android.app.Activity activity) {
		super.onAttach(activity);
		if(activity instanceof OnCancelClickBtn) {
			listener = (OnCancelClickBtn) activity;
		} else {
			throw new IllegalArgumentException("Containing activity must implement onCancelClickBtn interface");
		}
	}
	
	@androidx.annotation.Nullable
	@Override
	public View onCreateView(@androidx.annotation.NonNull LayoutInflater inflater, @androidx.annotation.Nullable ViewGroup container, @androidx.annotation.Nullable Bundle savedInstanceState) {
		
		View view = View.inflate(getContext(), com.micko.micahspreachingtools.R.layout.view_biblestudent_page, null);
		getDialog().setContentView(view);
		
		mCurrentValue = Integer.parseInt(bibleStudent.getLastchapter());
		
		nameTxt = view.findViewById(R.id.nameTxt);
		addressTxt = view.findViewById(R.id.addressTxt);
		lastVisitTxt = view.findViewById(R.id.lastVisitTxt);
		studyBookTxt = view.findViewById(R.id.studyBookTxt);
		lastChapterTxt = view.findViewById(R.id.lastChapterTxt);
		remarksTxt = view.findViewById(R.id.remarksTxt);
		
		addressCard = view.findViewById(com.micko.micahspreachingtools.R.id.addresscard);
		dateCard = view.findViewById(com.micko.micahspreachingtools.R.id.datecard);
		bookCard = view.findViewById(com.micko.micahspreachingtools.R.id.bookcard);
		chapterCard = view.findViewById(com.micko.micahspreachingtools.R.id.chaptercard);
		remarkCard = view.findViewById(com.micko.micahspreachingtools.R.id.remarkcard);
		
		dateUpdateBtn = view.findViewById(com.micko.micahspreachingtools.R.id.dateUpdateBtn);
		cancelBtn = view.findViewById(com.micko.micahspreachingtools.R.id.cancelBtn);
		ibtnDescrease = view.findViewById(com.micko.micahspreachingtools.R.id.imageButton_decrease);
		ibtnIncrease = view.findViewById(com.micko.micahspreachingtools.R.id.imageButton_increase);
		
		mediaPlayer = MediaPlayer.create(getContext(), R.raw.sound_button_press_plastic);
		
		bibSqliteDatabase = new BibSqliteDatabase(getActivity());
		
		String name = bibleStudent.getName();
		String address = bibleStudent.getAddress();
		String lastvisit = bibleStudent.getLastvisit();
		String studybook = bibleStudent.getBookstudying();
		String lastchapter = bibleStudent.getLastchapter();
		String remarks = bibleStudent.getRemarks();
		
		nameTxt.setText(name);
		addressTxt.setText(address);
		lastVisitTxt.setText(lastvisit);
		studyBookTxt.setText(studybook);
		lastChapterTxt.setText("Chapter : \n" + lastchapter);
		remarksTxt.setText(remarks);
		
		addressCard.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				
				Animation scaleUp = AnimationUtils.loadAnimation(getContext(), com.micko.micahspreachingtools.R.anim.scale_up);
				addressCard.startAnimation(scaleUp);
				
				ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
				ClipData clipData = ClipData.newPlainText("BibleStudent Adress",address);
				clipboardManager.setPrimaryClip(clipData);
				
				Toast.makeText(getContext(),"Address Copied", android.widget.Toast.LENGTH_SHORT).show();
				
				android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				return false;
			}
		});
		
		dateCard.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				
				Animation scaleUp = AnimationUtils.loadAnimation(getContext(), com.micko.micahspreachingtools.R.anim.scale_up);
				dateCard.startAnimation(scaleUp);
				
				ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
				ClipData clipData = ClipData.newPlainText("BibleStudent Last Visit Date",lastvisit);
				clipboardManager.setPrimaryClip(clipData);
				
				Toast.makeText(getContext(),"Date Copied", android.widget.Toast.LENGTH_SHORT).show();
				
				android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				return false;
			}
		});
		
		bookCard.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				
				Animation scaleUp = AnimationUtils.loadAnimation(getContext(), com.micko.micahspreachingtools.R.anim.scale_up);
				bookCard.startAnimation(scaleUp);
				
				ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
				ClipData clipData = ClipData.newPlainText("BibleStudent Study Book",studybook);
				clipboardManager.setPrimaryClip(clipData);
				
				Toast.makeText(getContext(),"Publication Naame Copied", android.widget.Toast.LENGTH_SHORT).show();
				
				android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				return false;
			}
		});
		
		chapterCard.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				
				Animation scaleUp = AnimationUtils.loadAnimation(getContext(), com.micko.micahspreachingtools.R.anim.scale_up);
				chapterCard.startAnimation(scaleUp);
				
				ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
				ClipData clipData = ClipData.newPlainText("BibleStudent Current Chapter","Chapter : " + lastchapter);
				clipboardManager.setPrimaryClip(clipData);
				
				Toast.makeText(getContext(),"Current Chapter Copied", android.widget.Toast.LENGTH_SHORT).show();
				
				android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				return false;
			}
		});
		
		remarkCard.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				
				Animation scaleUp = AnimationUtils.loadAnimation(getContext(), com.micko.micahspreachingtools.R.anim.scale_up);
				remarkCard.startAnimation(scaleUp);
				
				ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
				ClipData clipData = ClipData.newPlainText("BibleStudent  Remarks","Remarks On " + name + " : " + remarks);
				clipboardManager.setPrimaryClip(clipData);
				
				Toast.makeText(getContext(),"Remarks On " + name + " Copied", android.widget.Toast.LENGTH_SHORT).show();
				
				android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				return false;
			}
		});
		
		dateUpdateBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				
				java.util.Date date = new java.util.Date();
				
				String dayOfTheWeek = (String) android.text.format.DateFormat.format("EEEE", date); // Thursday
				String dayNo          = (String) android.text.format.DateFormat.format("dd",   date); // 20
				String monthString  = (String) android.text.format.DateFormat.format("MMM",  date); // Jun
				String monthNumber  = (String) android.text.format.DateFormat.format("MM",   date); // 06
				String yearNo         = (String) android.text.format.DateFormat.format("yyyy", date); // 2013
				
				String fullDateNo = dayOfTheWeek + " " + dayNo + ", "+monthString+" "+yearNo;
				
				bibSqliteDatabase.updateBibleStudent(bibleStudent.getId(),bibleStudent.getName(),bibleStudent.getAddress(),fullDateNo,bibleStudent.getBookstudying(),bibleStudent.getLastchapter(),bibleStudent.getRemarks());
				
				lastVisitTxt.setText(fullDateNo);
				
				android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				Toast.makeText(getContext(),"Changed , Long Click To Customise The Date.", android.widget.Toast.LENGTH_LONG).show();
				
			}
		});
		
		dateUpdateBtn.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				
				android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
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
								
								bibSqliteDatabase.updateBibleStudent(bibleStudent.getId(),bibleStudent.getName(),bibleStudent.getAddress(),dateConverter(fullDate),bibleStudent.getBookstudying(),bibleStudent.getLastchapter(),bibleStudent.getRemarks());
								
								lastVisitTxt.setText(dateConverter(fullDate));
								
								
							}
						}, mYear,mMonth,mDay);
						
						datePickerDialog.show();
					}
				}
				
				return false;
			}
		});
		
		cancelBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				getDialog().dismiss();
				listener.OnCancelClick();
				
			}
		});
		
		ibtnIncrease.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				
				int mMaxValue = 5000;
				sound();
				if (mCurrentValue < mMaxValue){
					mCurrentValue = mCurrentValue + 1;
					lastChapterTxt.setText("Chapter : \n " + String.valueOf(mCurrentValue));
					String smCurrentValue = String.valueOf(mCurrentValue);
					bibSqliteDatabase.updateBibleStudent(bibleStudent.getId(),bibleStudent.getName(),bibleStudent.getAddress(),bibleStudent.getLastvisit(),bibleStudent.getBookstudying(),smCurrentValue,bibleStudent.getRemarks());
				}
				
			}
		});
		
		ibtnDescrease.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				int mMaxValue = 5000;
				sound();
				if (mCurrentValue < mMaxValue){
					mCurrentValue = mCurrentValue - 1;
					lastChapterTxt.setText("Chapter : \n " + String.valueOf(mCurrentValue));
					String smCurrentValue = String.valueOf(mCurrentValue);
					bibSqliteDatabase.updateBibleStudent(bibleStudent.getId(),bibleStudent.getName(),bibleStudent.getAddress(),bibleStudent.getLastvisit(),bibleStudent.getBookstudying(),smCurrentValue,bibleStudent.getRemarks());
				}
				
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
	
	public String dateConverter(String dateStr){
		
		java.text.SimpleDateFormat originalFormat = new java.text.SimpleDateFormat("dd/MM/yyyy");
		
		java.text.SimpleDateFormat targetFormat = new java.text.SimpleDateFormat("EEEE dd, MMMM yyyy");
		
		try{
			java.util.Date date = originalFormat.parse(dateStr);
			
			String formattedDate = targetFormat.format(date);
			
			return formattedDate;
			
		}catch (Exception e){
			
			e.printStackTrace();
			
			
		}
		return "incorrect date format";
	}
	
	private void sound() {
		if (mediaPlayer.isPlaying()){
			mediaPlayer.stop();
		}
		try {
			mediaPlayer.start();
		} catch (Exception e) {
		
		}
	}
	
}