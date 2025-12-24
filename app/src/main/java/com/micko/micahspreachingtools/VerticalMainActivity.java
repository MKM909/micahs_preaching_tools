package com.micko.micahspreachingtools;

import android.os.Bundle;
import android.view.View;
import android.view.Menu;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.navigation.NavigationView;
import android.util.*;
import androidx.core.content.*;
import com.ismaeldivita.chipnavigation.ChipNavigationBar;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.appcompat.app.AppCompatActivity;

import com.micko.micahspreachingtools.databinding.ActivityMainBinding;
import com.micko.micahspreachingtools.bottomsheets.*;
import com.micko.micahspreachingtools.R;

public class VerticalMainActivity extends AppCompatActivity implements ProfileSettings.OnDoneClickBtn, AddBibleStudentBtSheet.OnSaveClickBtn, EditBibleStudentBtSheet.OnUpdateClickBtn, com.micko.micahspreachingtools.ui.todolist.types.DailyTasks.RefrershListener {
	
	private AppBarConfiguration mAppBarConfiguration;
	private ActivityMainBinding binding;
	private com.ismaeldivita.chipnavigation.ChipNavigationBar chipNavigationBar;
	private android.widget.LinearLayout container;
	private androidx.appcompat.widget.AppCompatImageView expandBtn;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(com.micko.micahspreachingtools.R.layout.activity_vertical);
		
		// sets the first fragment as HomeFragment
		getSupportFragmentManager().beginTransaction().replace(com.micko.micahspreachingtools.R.id.fragmentContainerView,new com.micko.micahspreachingtools.ui.home.HomeFragment()).commit();
		
		//The Reference ids
		container = findViewById(com.micko.micahspreachingtools.R.id.container1);
		chipNavigationBar = findViewById(com.micko.micahspreachingtools.R.id.menu);
		chipNavigationBar.setMenuResource(com.micko.micahspreachingtools.R.menu.bottom2);
		
		//id reference for the expand button for the chip navigation menu
		expandBtn = findViewById(com.micko.micahspreachingtools.R.id.expand_button);
		
		//Helps in the changing of background color effect
		int lastColor = androidx.core.content.ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.notes_bg_color);
		chipNavigationBar.setBackgroundColor(lastColor);
		container.setBackgroundColor(lastColor);
		expandBtn.setBackgroundColor(lastColor);
		
		//sets up the fragment with the chip navigation bar
		setUpFrag();
		
		//expand btn click listener
		expandBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				if (!(chipNavigationBar.isExpanded())) {
					android.transition.TransitionManager.beginDelayedTransition(container, new android.transition.ChangeBounds());
					chipNavigationBar.expand();
					expandBtn.setImageResource(com.micko.micahspreachingtools.R.drawable.baseline_arrow_backward_24);
				} else {
					android.transition.TransitionManager.beginDelayedTransition(container, new android.transition.ChangeBounds());
					chipNavigationBar.collapse();
					expandBtn.setImageResource(com.micko.micahspreachingtools.R.drawable.baseline_arrow_forward_24);
				}
			}
		});
		
		
	}
	
	@Override
	public void OnDoneClick(){
		relodfragment(new com.micko.micahspreachingtools.ui.hourmanagement.HourManagement());
	}
	
	@Override
	public void OnSaveClick(){
		relodfragment(new com.micko.micahspreachingtools.ui.bibstudent.BibStu());
	}
	
	@Override
	public void OnUpdateClick(){
		relodfragment(new com.micko.micahspreachingtools.ui.bibstudent.BibStu());
	}
	
	@Override
	public void onRefresh(){
		relodfragment(new com.micko.micahspreachingtools.ui.todolist.Todolist());
	}
	
	public void setUpFrag(){
		chipNavigationBar.setOnItemSelectedListener(new com.ismaeldivita.chipnavigation.ChipNavigationBar.OnItemSelectedListener() {
			@Override
			public void onItemSelected(int i) {
				androidx.fragment.app.Fragment fragment = null;
				int lastColor = 0;
				switch (i){
					case R.id.home:
						fragment = new com.micko.micahspreachingtools.ui.home.HomeFragment();
						lastColor = androidx.core.content.ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.notes_bg_color);
						chipNavigationBar.setBackgroundColor(lastColor);
						container.setBackgroundColor(lastColor);
						expandBtn.setBackgroundColor(lastColor);
						if (android.os.Build.VERSION.SDK_INT >= 21){
							android.view.Window window = getWindow();
							window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
							window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
							window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.notes_bg_color));
							
						}
						break;
					case com.micko.micahspreachingtools.R.id.hourmanagement:
						fragment = new com.micko.micahspreachingtools.ui.hourmanagement.HourManagement();
						lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.hm_bg_color);
						chipNavigationBar.setBackgroundColor(lastColor);
						container.setBackgroundColor(lastColor);
						expandBtn.setBackgroundColor(lastColor);
						if (android.os.Build.VERSION.SDK_INT >= 21){
							android.view.Window window = getWindow();
							window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
							window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
							window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.hm_bg_color));
							
						}
						break;
					case R.id.biblestudent:
						fragment = new com.micko.micahspreachingtools.ui.bibstudent.BibStu();
						lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.bs_bg_color);
						chipNavigationBar.setBackgroundColor(lastColor);
						container.setBackgroundColor(lastColor);
						expandBtn.setBackgroundColor(lastColor);
						if (android.os.Build.VERSION.SDK_INT >= 21){
							android.view.Window window = getWindow();
							window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
							window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
							window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.bs_bg_color));
							
						}
						break;
					case R.id.todolist:
						fragment = new com.micko.micahspreachingtools.ui.todolist.Todolist();
						lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.tl_bg_color);
						chipNavigationBar.setBackgroundColor(lastColor);
						container.setBackgroundColor(lastColor);
						expandBtn.setBackgroundColor(lastColor);
						if (android.os.Build.VERSION.SDK_INT >= 21){
							android.view.Window window = getWindow();
							window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
							window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
							window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.tl_bg_color));
							
						}
						break;
					case R.id.moretools:
						fragment = new com.micko.micahspreachingtools.ui.moretools.MoreTools();
						lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.mt_bg_color);
						chipNavigationBar.setBackgroundColor(lastColor);
						container.setBackgroundColor(lastColor);
						expandBtn.setBackgroundColor(lastColor);
						if (android.os.Build.VERSION.SDK_INT >= 21){
							android.view.Window window = getWindow();
							window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
							window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
							window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.mt_bg_color));
							
						}
						break;
				}
				
				getSupportFragmentManager().beginTransaction().replace(com.micko.micahspreachingtools.R.id.fragmentContainerView,fragment).commit();
				
			}
		});
	}
	
	public void relodfragment(androidx.fragment.app.Fragment frag){
		getSupportFragmentManager().beginTransaction().replace(com.micko.micahspreachingtools.R.id.fragmentContainerView,frag).commit();
	}
	
}