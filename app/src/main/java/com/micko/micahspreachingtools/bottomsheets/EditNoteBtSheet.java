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

public class EditNoteBtSheet extends com.google.android.material.bottomsheet.BottomSheetDialogFragment implements android.view.View.OnClickListener {
	@Override
	public void onClick(android.view.View p1)
	{
		// TODO: Implement this method
	}
	
	public interface OnUpdateNoteClickBtn{
		void OnUpdateNoteClick();
	}
	
	OnUpdateNoteClickBtn listener;
	
	Item noteItem;
	
	public EditNoteBtSheet(Item noteItem){ this.noteItem = noteItem; }
	
	NotesSqliteDatabase notesDb;
	EditText titleTxt;
	EditText contentTxt;
	ImageButton cancelBtn;
	ImageButton updateBtn;
	
	@Override
	public void onAttach(android.app.Activity activity) {
		super.onAttach(activity);
		if(activity instanceof OnUpdateNoteClickBtn) {
			listener = (OnUpdateNoteClickBtn) activity;
		} else {
			throw new IllegalArgumentException("Containing activity must implement OnUpdateNoteClickBtn interface");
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
		
		android.view.View view = android.view.View.inflate(getContext(), com.micko.micahspreachingtools.R.layout.edit_note, null);
		getDialog().setContentView(view);
		
		notesDb = new NotesSqliteDatabase(getContext());
		
		titleTxt= view.findViewById(com.micko.micahspreachingtools.R.id.nameEditTxt);
		contentTxt = view.findViewById(com.micko.micahspreachingtools.R.id.posEditTxt);
		cancelBtn = view.findViewById(com.micko.micahspreachingtools.R.id.cancelBtn);
		updateBtn = view.findViewById(com.micko.micahspreachingtools.R.id.updateBtn);
		
		String title = noteItem.getTitle();
		String content = noteItem.getDescription();
		final int id = noteItem.getId();
		
		titleTxt.setText(title);
		contentTxt.setText(content);
		updateBtn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				String name = titleTxt.getText().toString().trim();
				String pos = contentTxt.getText().toString().trim();
				String errormsg = "Can't be left empty";
				
				if(name.isEmpty()){
					titleTxt.setError(errormsg);
				}
				else{
					if(pos.isEmpty()){
						contentTxt.setError(errormsg);
					}else{
						notesDb.updateNote(id,titleTxt.getText().toString(),contentTxt.getText().toString());
						Vibrator vibrator = (Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
						vibrator.vibrate(50);
						dismiss();
						
						listener.OnUpdateNoteClick();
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