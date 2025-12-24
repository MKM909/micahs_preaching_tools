package com.micko.micahspreachingtools;

import android.os.Bundle;
import android.os.*;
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

public class MainActivity extends AppCompatActivity implements ProfileSettings.OnDoneClickBtn, AddBibleStudentBtSheet.OnSaveClickBtn, EditBibleStudentBtSheet.OnUpdateClickBtn, com.micko.micahspreachingtools.ui.todolist.types.DailyTasks.RefrershListener, EditNoteBtSheet.OnUpdateNoteClickBtn, AddNoteBtSheet.OnAddNoteClickBtn, ViewBibleStudentBtsheet.OnCancelClickBtn {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;
    private com.ismaeldivita.chipnavigation.ChipNavigationBar chipNavigationBar;
    
    Vibrator vibrator;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.micko.micahspreachingtools.R.layout.activity_main);
        
        java.io.FileOutputStream fos10;
        try {
            fos10 = openFileOutput("loginfile", getApplicationContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos10.write("Logged in".getBytes());
            fos10.close();
            
            
        } catch (java.io.FileNotFoundException e) {e.printStackTrace();}
        catch (java.io.IOException e) {e.printStackTrace();}
    
        getSupportFragmentManager().beginTransaction().replace(com.micko.micahspreachingtools.R.id.fragmentContainerView,new com.micko.micahspreachingtools.ui.home.HomeFragment()).commit();
        
        chipNavigationBar = findViewById(com.micko.micahspreachingtools.R.id.menu);
        chipNavigationBar.setMenuResource(com.micko.micahspreachingtools.R.menu.bottom);
        vibrator = (android.os.Vibrator) getSystemService(android.content.Context.VIBRATOR_SERVICE);
        setUpFrag();
        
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
    public void OnCancelClick(){
        relodfragment(new com.micko.micahspreachingtools.ui.bibstudent.BibStu());
    }
    
    @Override
    public void onRefresh(){
        relodfragment(new com.micko.micahspreachingtools.ui.todolist.Todolist());
    }
    
    @Override
    public void OnUpdateNoteClick(){
        relodfragment(new com.micko.micahspreachingtools.ui.home.HomeFragment());
    }
    
    @Override
    public void OnAddNoteClick(){
        relodfragment(new com.micko.micahspreachingtools.ui.home.HomeFragment());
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
                        if (android.os.Build.VERSION.SDK_INT >= 21){
                            android.view.Window window = getWindow();
                            window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                            window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                            window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.notes_bg_color));
                
                        }
                        vibrator.vibrate(50);
                        break;
                    case com.micko.micahspreachingtools.R.id.hourmanagement:
                        fragment = new com.micko.micahspreachingtools.ui.hourmanagement.HourManagement();
                        lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.hm_bg_color);
                        if (android.os.Build.VERSION.SDK_INT >= 21){
                            android.view.Window window = getWindow();
                            window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                            window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                            window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.hm_green_saturated));
                
                        }
                        vibrator.vibrate(50);
                        break;
                    case R.id.biblestudent:
                        fragment = new com.micko.micahspreachingtools.ui.bibstudent.BibStu();
                        lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.bs_bg_color);
                        if (android.os.Build.VERSION.SDK_INT >= 21){
                            android.view.Window window = getWindow();
                            window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                            window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                            window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.bs_bg_color));
                
                        }
                        vibrator.vibrate(50);
                        break;
                    case R.id.todolist:
                        fragment = new com.micko.micahspreachingtools.ui.todolist.Todolist();
                        lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.tl_bg_color);
                        if (android.os.Build.VERSION.SDK_INT >= 21){
                            android.view.Window window = getWindow();
                            window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                            window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                            window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.tl_bg_color));
                
                        }
                        vibrator.vibrate(50);
                        break;
                    case R.id.moretools:
                        fragment = new com.micko.micahspreachingtools.ui.moretools.MoreTools();
                        lastColor = ContextCompat.getColor(getApplicationContext(), com.micko.micahspreachingtools.R.color.mt_bg_color);
                        if (android.os.Build.VERSION.SDK_INT >= 21){
                            android.view.Window window = getWindow();
                            window.addFlags(android.view.WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                            window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
                            window.setStatusBarColor(getApplicationContext().getResources().getColor( com.micko.micahspreachingtools.R.color.mt_bg_color));
                
                        }
                        vibrator.vibrate(50);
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