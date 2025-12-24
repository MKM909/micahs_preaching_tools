package com.micko.micahspreachingtools.bottomsheets;

import android.os.Bundle;
import android.os.*;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.content.*;
import com.micko.micahspreachingtools.R;
import com.micko.micahspreachingtools.database.*;
import  com.google.android.material.bottomsheet.*;
import com.google.android.material.button.*;
import androidx.annotation.*;
import android.app.*;
import android.util.*;
import android.widget.*;
import androidx.constraintlayout.widget.*;
import com.google.android.material.textfield.*;
import com.micko.micahspreachingtools.models.*;

public class AddNoteBtSheet extends com.google.android.material.bottomsheet.BottomSheetDialogFragment implements android.view.View.OnClickListener {
	@Override
	public void onClick(android.view.View p1)
	{
		// TODO: Implement this method
	}
	
	public interface OnAddNoteClickBtn{
		void OnAddNoteClick();
	}
	
	OnAddNoteClickBtn listener;
	
	public AddNoteBtSheet(){  }
	
	NotesSqliteDatabase notesDb;
	EditText titleTxt;
	EditText contentTxt;
	ImageButton cancelBtn;
	ImageButton saveBtn;
	
	@Override
	public void onAttach(android.app.Activity activity) {
		super.onAttach(activity);
		if(activity instanceof OnAddNoteClickBtn) {
			listener = (com.micko.micahspreachingtools.bottomsheets.AddNoteBtSheet.OnAddNoteClickBtn) activity;
		} else {
			throw new IllegalArgumentException("Containing activity must implement OnAddNoteClickBtn interface");
		}
	}
	
	@Override
	public void onCreate(@androidx.annotation.Nullable android.os.Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setStyle(com.google.android.material.bottomsheet.BottomSheetDialogFragment.STYLE_NORMAL, com.micko.micahspreachingtools.R.style.BottomSheet_Transparent);
	}
	
	@androidx.annotation.Nullable
	@Override
	public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater inflater, @androidx.annotation.Nullable android.view.ViewGroup container, @androidx.annotation.Nullable android.os.Bundle savedInstanceState) {
		
		android.view.View view = android.view.View.inflate(getContext(), com.micko.micahspreachingtools.R.layout.add_notes, null);
		getDialog().setContentView(view);
		
		notesDb = new NotesSqliteDatabase(getContext());
		
		titleTxt= view.findViewById(com.micko.micahspreachingtools.R.id.titleEditTxt);
		contentTxt = view.findViewById(com.micko.micahspreachingtools.R.id.contentEditTxt);
		cancelBtn = view.findViewById(com.micko.micahspreachingtools.R.id.cancelBtn);
		saveBtn = view.findViewById(com.micko.micahspreachingtools.R.id.saveBtn);
		
		
		saveBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				String name = titleTxt.getText().toString().trim();
				String pos = contentTxt.getText().toString().trim();
				String errormsg = "Can't be left empty";
				
				if(name.isEmpty()){
					titleTxt.setError(errormsg);
				}
				else {
					if (pos.isEmpty()) {
						contentTxt.setError(errormsg);
					} else {
						notesDb.addNote(titleTxt.getText().toString(), contentTxt.getText().toString());
						Vibrator vibrator = (Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
						vibrator.vibrate(50);
						dismiss();
						
						listener.OnAddNoteClick();
					}
				}
			}
		});
		
		cancelBtn.setOnClickListener( new View.OnClickListener(){
			
			@Override
			public void onClick(View p1)
			{
				
				Vibrator vibrator = (Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(50);
				dismiss();
			}
			
			
		});
		
		return super.onCreateView(inflater, container, savedInstanceState);
	}
	
	private com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback callBack = new com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback() {
		@Override
		public void onStateChanged(@androidx.annotation.NonNull android.view.View bottomSheet, int newState) {
			if (newState == com.google.android.material.bottomsheet.BottomSheetBehavior.STATE_HIDDEN){
				dismiss();
			}
		}
		
		@Override
		public void onSlide(@androidx.annotation.NonNull android.view.View bottomSheet, float slideOffset) {
		
		}
	};
	
	
}