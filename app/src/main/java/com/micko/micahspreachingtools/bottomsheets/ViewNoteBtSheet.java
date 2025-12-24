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

public class ViewNoteBtSheet extends com.google.android.material.bottomsheet.BottomSheetDialogFragment implements android.view.View.OnClickListener {
	@Override
	public void onClick(android.view.View p1)
	{
		// TODO: Implement this method
	}
	
	Item noteItem;
	
	public ViewNoteBtSheet(Item noteItem){ this.noteItem = noteItem; }
	
	NotesSqliteDatabase notesDb;
	TextView titleTxt;
	TextView contentTxt;
	ImageButton cancelBtn;
	
	@Override
	public void onCreate(@androidx.annotation.Nullable android.os.Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setStyle(com.google.android.material.bottomsheet.BottomSheetDialogFragment.STYLE_NORMAL, com.micko.micahspreachingtools.R.style.BottomSheet_Transparent);
	}
	
	@androidx.annotation.Nullable
	@Override
	public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater inflater, @androidx.annotation.Nullable android.view.ViewGroup container, @androidx.annotation.Nullable android.os.Bundle savedInstanceState) {
		
		android.view.View view = android.view.View.inflate(getContext(), com.micko.micahspreachingtools.R.layout.view_note, null);
		getDialog().setContentView(view);
		
		titleTxt= view.findViewById(com.micko.micahspreachingtools.R.id.nameTxt);
		contentTxt = view.findViewById(com.micko.micahspreachingtools.R.id.posTxt);
		cancelBtn = view.findViewById(com.micko.micahspreachingtools.R.id.cancelBtn);
		
		String title = noteItem.getTitle();
		String content = noteItem.getDescription();
		final int id = noteItem.getId();
		
		titleTxt.setText(title);
		contentTxt.setText(content);
		
		titleTxt.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
				ClipData clipData = ClipData.newPlainText("Note Title",noteItem.getTitle());
				clipboardManager.setPrimaryClip(clipData);
				
				Toast.makeText(getContext(),"Text Copied", android.widget.Toast.LENGTH_SHORT).show();
				
				Vibrator vibrator = (Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				return false;
			}
		});
		
		contentTxt.setOnLongClickListener(new android.view.View.OnLongClickListener() {
			@Override
			public boolean onLongClick(android.view.View view) {
				ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE);
				ClipData clipData = ClipData.newPlainText("Note Content",noteItem.getDescription());
				clipboardManager.setPrimaryClip(clipData);
				
				Toast.makeText(getContext(),"Text Copied", android.widget.Toast.LENGTH_SHORT).show();
				
				Vibrator vibrator = (Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
				vibrator.vibrate(100);
				
				return false;
			}
		});
		
		cancelBtn.setOnClickListener( new View.OnClickListener(){
			
			@Override
			public void onClick(View p1)
			{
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