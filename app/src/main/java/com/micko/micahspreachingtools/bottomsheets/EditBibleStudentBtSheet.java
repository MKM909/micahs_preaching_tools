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

public class EditBibleStudentBtSheet extends com.google.android.material.bottomsheet.BottomSheetDialogFragment implements View.OnClickListener {
	@Override
	public void onClick(View p1)
	{
		// TODO: Implement this method
	}
	
	public interface OnUpdateClickBtn{
		void OnUpdateClick();
	}
	
	OnUpdateClickBtn listener;
	
	EditText nameEditTxt;
	
	EditText addressEditTxt;
	
	MaterialAutoCompleteTextView studyBookAutoTxt;
	
	EditText remarksEditTxt;
	
	ImageButton saveBtn, closeBtn;
	
	
	BibleStudent bibleStudent;
	
	BibSqliteDatabase bibdatabase;
	
	@Override
	public void onCreate(@androidx.annotation.Nullable Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setStyle(com.google.android.material.bottomsheet.BottomSheetDialogFragment.STYLE_NORMAL, com.micko.micahspreachingtools.R.style.BottomSheet_Transparent);
	}
	
	public EditBibleStudentBtSheet(BibleStudent bibleStudent ){ this.bibleStudent = bibleStudent; }
	
	@Override
	public void onAttach(android.app.Activity activity) {
		super.onAttach(activity);
		if(activity instanceof OnUpdateClickBtn) {
			listener = (OnUpdateClickBtn) activity;
		} else {
			throw new IllegalArgumentException("Containing activity must implement OnUpdateClickBtn interface");
		}
	}
	
	@androidx.annotation.Nullable
	@Override
	public View onCreateView(@androidx.annotation.NonNull LayoutInflater inflater, @androidx.annotation.Nullable ViewGroup container, @androidx.annotation.Nullable Bundle savedInstanceState) {
		
		View view = View.inflate(getContext(), com.micko.micahspreachingtools.R.layout.edit_biblestudent_page, null);
		getDialog().setContentView(view);
		
		nameEditTxt = view.findViewById(com.micko.micahspreachingtools.R.id.nameEditTxt);
		addressEditTxt = view.findViewById(com.micko.micahspreachingtools.R.id.addressEditTxt);
		studyBookAutoTxt = view.findViewById(com.micko.micahspreachingtools.R.id.studyBookAutoTxt);
		remarksEditTxt = view.findViewById(com.micko.micahspreachingtools.R.id.remarksEditTxt);
		saveBtn = view.findViewById(com.micko.micahspreachingtools.R.id.saveBibBtn);
		closeBtn = view.findViewById(com.micko.micahspreachingtools.R.id.closeBibBtn);
		
		nameEditTxt.setText(bibleStudent.getName());
		addressEditTxt.setText(bibleStudent.getAddress());
		studyBookAutoTxt.setText(bibleStudent.getBookstudying());
		remarksEditTxt.setText(bibleStudent.getRemarks());
		
		bibdatabase = new BibSqliteDatabase(getActivity());
		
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
		
		saveBtn.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View v) {
				//!(TextUtils.isEmpty(nameTxt.getEditText().getText()) && TextUtils.isEmpty(posTxt.getEditText().getText()) && TextUtils.isEmpty(studybookTxt.getText()) && TextUtils.isEmpty(chapterTxt.getEditText().getText()) && TextUtils.isEmpty(remarksTxt.getEditText().getText()))
				if(checkAllEditTxt())
				{
					
					
					
					String fullDate = bibleStudent.getLastvisit();
					int id = bibleStudent.getId();
					
					bibdatabase.updateBibleStudent(id,nameEditTxt.getText().toString(),addressEditTxt.getText().toString(),fullDate,studyBookAutoTxt.getText().toString(), bibleStudent.getLastchapter(),remarksEditTxt.getText().toString());
					
					getDialog().dismiss();
					
					listener.OnUpdateClick();
					
					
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
						
						if(checkAllEditTxt())
						{
							
							String fullDate = bibleStudent.getLastvisit();
							int id = bibleStudent.getId();
							
							bibdatabase.updateBibleStudent(id,nameEditTxt.getText().toString(),addressEditTxt.getText().toString(),fullDate,studyBookAutoTxt.getText().toString(), bibleStudent.getLastchapter(),remarksEditTxt.getText().toString());
							
							getDialog().dismiss();
							
							listener.OnUpdateClick();
							
							
						}else{
							
							Toast.makeText(getContext(),"Please Fill in The Missing Information", android.widget.Toast.LENGTH_SHORT).show();
						}
						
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
	
	/*@NonNull @Override public Dialog onCreateDialog(Bundle savedInstanceState) {
		Dialog dialog = super.onCreateDialog(savedInstanceState);
		dialog.setOnShowListener(new DialogInterface.OnShowListener() {
			@Override public void onShow(DialogInterface dialogInterface) {
				AddBibleStudentBtSheet bottomSheetDialog = new AddBibleStudentBtSheet();
				setupFullHeight(bottomSheetDialog);
			}
		});
		return  dialog;
	}
	
	
	private void setupFullHeight(BottomSheetDialogFragment bottomSheetDialog) {
		androidx.appcompat.widget.LinearLayoutCompat bottomSheet = (androidx.appcompat.widget.LinearLayoutCompat) getDialog().findViewById(R.id.addBibBtsheet);
		BottomSheetBehavior behavior = BottomSheetBehavior.from(bottomSheet);
		ViewGroup.LayoutParams layoutParams = bottomSheet.getLayoutParams();
		
		int windowHeight = getWindowHeight();
		if (layoutParams != null) {
			layoutParams.height = windowHeight;
		}
		bottomSheet.setLayoutParams(layoutParams);
		behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
	}
	
	private int getWindowHeight() {
		// Calculate window height for fullscreen use
		DisplayMetrics displayMetrics = new DisplayMetrics();
		((Activity) getContext()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
		return displayMetrics.heightPixels;
	}*/
	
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
	
	
}