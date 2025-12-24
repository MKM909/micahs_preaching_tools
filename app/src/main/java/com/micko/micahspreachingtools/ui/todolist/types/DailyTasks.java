package com.micko.micahspreachingtools.ui.todolist.types;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.micko.micahspreachingtools.R;
import android.view.animation.*;
import android.widget.*;
import android.text.*;
import androidx.cardview.widget.CardView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.micko.micahspreachingtools.models.*;
import com.micko.micahspreachingtools.adapters.*;
import com.micko.micahspreachingtools.database.*;
import java.io.*;
import java.util.*;
import android.content.*;
import android.provider.*;
import android.net.*;
import androidx.appcompat.app.*;
import com.google.android.material.dialog.*;
import android.text.format.DateFormat;
import androidx.recyclerview.widget.*;
import android.app.Dialog;
import android.view.*;
import com.daimajia.swipe.util.*;
import com.google.android.material.textfield.*;
import androidx.appcompat.widget.*;
import com.google.android.material.bottomsheet.*;
import androidx.constraintlayout.widget.*;
import com.micko.micahspreachingtools.*;

/**
 * A simple {@link Fragment} subclass.zzz
 * Use the {@link DailyTasks#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DailyTasks extends Fragment{
	
	// TODO: Rename parameter arguments, choose names that match
	// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
	private static final String ARG_PARAM1 = "param1";
	private static final String ARG_PARAM2 = "param2";
	
	// TODO: Rename and change types of parameters
	private String mParam1;
	private String mParam2;
	
	public DailyTasks() {
		// Required empty public constructor
	}
	
	/**
	 * Use this factory method to create a new instance of
	 * this fragment using the provided parameters.
	 *
	 * @param param1 Parameter 1.
	 * @param param2 Parameter 2.
	 * @return A new instance of fragment DailyTasks.
	 */
	// TODO: Rename and change types and number of parameters
	public static DailyTasks newInstance(String param1, String param2) {
		DailyTasks fragment = new DailyTasks();
		Bundle args = new Bundle();
		args.putString(ARG_PARAM1, param1);
		args.putString(ARG_PARAM2, param2);
		fragment.setArguments(args);
		return fragment;
	}
	
	@Override
	public void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		if (getArguments() != null) {
			mParam1 = getArguments().getString(ARG_PARAM1);
			mParam2 = getArguments().getString(ARG_PARAM2);
		}
	}
	
	private RecyclerView rvItemList;
	private TaskAdapter taskAdapter;
	com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton add;
	private List<Task> tasks = new ArrayList<>();
	
	private Spinner spinner;
	private Set<String> tags = new HashSet<>();
	List<String> filteredTags;
	TasksSqliteDatabase tasksDb;
	ArrayAdapter arrayAdapter;
	RefrershListener refreshLishetener;
	ConstraintLayout noNotes;
	TextView infoTxt;
	
	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
							 Bundle savedInstanceState) {
		View view = inflater.inflate(R.layout.fragment_daily_tasks, container, false);
		// Inflate the layout for this fragment
		
		showToast("Still In Development , So There Might Be Some Bugs");
		android.app.Activity main = new MainActivity();
		tasksDb = new TasksSqliteDatabase(getContext());
		if(main instanceof RefrershListener) {
			refreshLishetener = (RefrershListener) main;
		} else {
			throw new IllegalArgumentException("Containing activity must implement refreshlistener interface");
		}
		
		
		
		rvItemList = view.findViewById(R.id.recycler_view);
		infoTxt = view.findViewById(com.micko.micahspreachingtools.R.id.infoTxt);
		spinner = view.findViewById(com.micko.micahspreachingtools.R.id.spinner2);
		noNotes = view.findViewById(com.micko.micahspreachingtools.R.id.noNotes);
		rvItemList.setLayoutManager(new LinearLayoutManager(getContext()));
		LayoutAnimationController animation=AnimationUtils.loadLayoutAnimation(getActivity(),R.anim.layout_animation_down_to_up);
		rvItemList.setLayoutAnimation(animation);
		
		setUpItems();
		filteredTags = new ArrayList<>(tags);
		arrayAdapter = new ArrayAdapter(getActivity(), android.R.layout.select_dialog_item, filteredTags);
		arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		spinner.setAdapter(arrayAdapter);
		spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
			@Override
			public void onItemSelected(android.widget.AdapterView<?> adapterView, android.view.View view, int i, long l) {
				String tag = filteredTags.get(i);
				if(tag == "All"){
					taskAdapter.getFilter().filter("");
				}else if(tag == "Important"){
					taskAdapter.getFilter().filter("important");
				}else {
					taskAdapter.getFilter().filter(tag);
				}
			}
			
			@Override
			public void onNothingSelected(android.widget.AdapterView<?> adapterView) {
			
			}
		});
		
		
		
		add = view.findViewById(com.micko.micahspreachingtools.R.id.fab_add);
		add.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				addBtsheet();
			}
		});
		
		taskAdapter.setClickListener(new com.micko.micahspreachingtools.adapters.TaskAdapter.ClickListener() {
			@Override
			public void onRecyclerViewItemClick(android.view.View view, com.micko.micahspreachingtools.models.Task taskModel) {
				showToast("Click on " + taskModel.getTitle() + "!");
			}
			
			@Override
			public void onRecyclerViewLongItemClick(android.view.View view, com.micko.micahspreachingtools.models.Task taskModel) {
				showToast("Long click on " + taskModel.getTitle() + "!");
			}
		});
		
		taskAdapter.setOnDeleteBtnItemClickListener(new com.micko.micahspreachingtools.adapters.TaskAdapter.OnDeleteBtnItemClick() {
			@Override
			public void onDeleteBtnItemClick(android.view.View view, com.micko.micahspreachingtools.models.Task taskModel) {
				setUpItems();
				refreshLishetener.onRefresh();
			}
		});
		
		taskAdapter.setOnCheckBtnItemClickListener(new com.micko.micahspreachingtools.adapters.TaskAdapter.OnCheckBtnItemClick() {
			@Override
			public void onCheckBtnItemClick(android.view.View view, com.micko.micahspreachingtools.models.Task task, boolean state) {
			refreshLishetener.onRefresh();
			}
		});
		
		taskAdapter.setOnEditBtnItemClickListener(new com.micko.micahspreachingtools.adapters.TaskAdapter.OnEditBtnItemClick() {
			@Override
			public void onEditBtnItemClick(android.view.View view, com.micko.micahspreachingtools.models.Task taskModel) {
				showToast("Still In Development");
			}
		});
		
		taskAdapter.setOnShareBtnItemClickListener(new com.micko.micahspreachingtools.adapters.TaskAdapter.OnShareBtnItemClick() {
			@Override
			public void onShareBtnItemClick(android.view.View view, com.micko.micahspreachingtools.models.Task taskModel) {
				showToast("Still In Development");
			}
		});
		
		return view;
	}
	
	
	public void addBtsheet(){
		View btsheetView = getLayoutInflater().inflate(com.micko.micahspreachingtools.R.layout.add_task_btsheet,null);
		BottomSheetDialog btSheet = new BottomSheetDialog(getActivity());
		btSheet.setContentView(btsheetView);
		
		ImageButton saveBtn = btSheet.findViewById(com.micko.micahspreachingtools.R.id.saveBtn);
		TextInputLayout titleTxtLyt = btSheet.findViewById(com.micko.micahspreachingtools.R.id.titleTxt);
		TextInputLayout taskItem = btSheet.findViewById(com.micko.micahspreachingtools.R.id.taskItem);
		AppCompatCheckBox isImp = btSheet.findViewById(com.micko.micahspreachingtools.R.id.isImportant);
		TextInputLayout tagTxtLyt = btSheet.findViewById(com.micko.micahspreachingtools.R.id.tag);
		TextInputLayout desTxtLyt = btSheet.findViewById(com.micko.micahspreachingtools.R.id.descriptionTxt);
		TextView dateTxt = btSheet.findViewById(com.micko.micahspreachingtools.R.id.dateTxt);
		
		saveBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				String title;
				String task = taskItem.getEditText().getText().toString().trim();
				String tag = tagTxtLyt.getEditText().getText().toString().trim();;
				String des;
				boolean isImportant;
				String errormsg = "Can't be left empty";
				
				Date date = new Date();
				
				String dayOfTheWeek = (String) DateFormat.format("EEEE", date); // Thursday
				String dayNo          = (String) DateFormat.format("dd",   date); // 20
				String monthString  = (String) DateFormat.format("MMM",  date); // Jun
				String monthNumber  = (String) DateFormat.format("MM",   date); // 06
				String yearNo         = (String) DateFormat.format("yyyy", date); // 2013
				
				String fullDateNo = dayOfTheWeek +", "+monthString+" "+dayNo;
				
				if(!titleTxtLyt.getEditText().getText().toString().isEmpty()){
					title = titleTxtLyt.getEditText().getText().toString().trim();
				}else{
					title = "None";
				}
				
				if(!desTxtLyt.getEditText().getText().toString().isEmpty()){
					des = desTxtLyt.getEditText().getText().toString().trim();
				}else{
					des = "None";
				}
				
				if(!isImp.isChecked()){
					isImportant = false;
				}else{
					isImportant = true;
				}
				
				if(task.isEmpty()){
					taskItem.setError(errormsg);
				}
				else{
					if(tag.isEmpty()){
						tagTxtLyt.setError(errormsg);
					}else{
						tasksDb.addTask(title,task,des,tag,isImportant,fullDateNo,"Uncompleted",false);
						refreshLishetener.onRefresh();
						btSheet.dismiss();
					}
				}
				
			}
		});
		
		btSheet.show();
	}
	
	public void setUpItems(){
		
		tasks = tasksDb.listTasks();
		
		taskAdapter = new TaskAdapter(getContext(),tasks);
		
		if(!(tasks.size()<1))
		{
			noNotes.setVisibility(View.GONE);
			rvItemList.setVisibility(View.VISIBLE);
			
			rvItemList.setAdapter(taskAdapter);
			rvItemList.setNestedScrollingEnabled(false);
			
			tags.add("All");
			tags.add("Important");
			
			for(Task taskItem : tasks){
				tags.add(taskItem.getTag());
			}
			
			
			
		}else{
			noNotes.setVisibility(View.VISIBLE);
			rvItemList.setVisibility(View.GONE);
			showToast("There's nothing here");
		}
		
		List<Task> completedTasks = new ArrayList<>();
		List<Task> uncompletedTasks = new ArrayList<>();
		
		for(Task taskItem : tasks){
			if(!taskItem.getisChecked()){
				uncompletedTasks.add(taskItem);
			}else{
				completedTasks.add(taskItem);
			}
		}
		
		infoTxt.setText("You Have " + uncompletedTasks.size() + " Uncompleted Tasks and " + completedTasks.size() + " Completed Tasks");
		
		
		
		if (tasksDb != null) {
			tasksDb.close();
		}
		
	}
	
	
	public void refreshItems(){
		
		/*if (taskDb != null) {
			taskDb.close();
		}*/
		
		/*if(!(orientation == "vertical")) {
			((com.micko.micahspreachingtools.MainActivity)getActivity()).relodfragment(new com.micko.micahspreachingtools.ui.home.HomeFragment("horizontal"));
		}else{
			((com.micko.micahspreachingtools.VerticalMainActivity)getActivity()).relodfragment(new com.micko.micahspreachingtools.ui.home.HomeFragment("horizontal"));
		}*/
		
	}
	
	private void showToast(String str) {
		Toast.makeText(getContext(), str, Toast.LENGTH_SHORT).show();
	}
	
	public interface RefrershListener{
		void onRefresh();
	}
	
	
	
}