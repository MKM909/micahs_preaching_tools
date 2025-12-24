package com.micko.micahspreachingtools.ui.todolist;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.*;

import java.util.*;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.micko.micahspreachingtools.R;
import com.micko.micahspreachingtools.utils.*;
import com.micko.micahspreachingtools.ui.todolist.types.*;

import com.ogaclejapan.smarttablayout.*;
import com.ogaclejapan.smarttablayout.utils.v4.*;


public class Todolist extends Fragment implements DailyTasks.RefrershListener {

    private TodolistViewModel mViewModel;
    
    private NonSwipeViewPager viewPager;
    private SmartTabLayout smartTabLayout;
    String orientation;
    
    public Todolist(){ }
    public static Todolist newInstance() {
        return new Todolist();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_todolist, container, false);
        
        viewPager = view.findViewById(R.id.viewpager);
        smartTabLayout = view.findViewById(R.id.viewpagertab);
        
        viewPager.setPagingEnabled(false);
    
        setupViewPager(viewPager);
        smartTabLayout.setViewPager(viewPager);
        
        return view;
    }
    @Override
    public void onRefresh(){
    
        refreshItems();
    }
    
    private void setupViewPager(NonSwipeViewPager viewPager) {
        ViewPagerAdapter adapter = new ViewPagerAdapter(getChildFragmentManager());
        adapter.addFrag(new DailyTasks(), "Daily");
        adapter.addFrag(new MonthlyTasks(), "Monthly");
        adapter.addFrag(new YearlyTasks(), "Yearly");
        viewPager.setAdapter(adapter);
    }
    
    class ViewPagerAdapter extends FragmentPagerAdapter {
        private final List<Fragment> mFragmentList = new ArrayList<>();
        private final List<String> mFragmentTitleList = new ArrayList<>();
        
        public ViewPagerAdapter(FragmentManager manager) {
            super(manager);
        }
        
        @Override
        public Fragment getItem(int position) {
            return mFragmentList.get(position);
        }
        
        @Override
        public int getCount() {
            return mFragmentList.size();
        }
        
        public void addFrag(Fragment fragment, String title) {
            mFragmentList.add(fragment);
            mFragmentTitleList.add(title);
        }
        
        @Override
        public CharSequence getPageTitle(int position) {
            return mFragmentTitleList.get(position);
        }
    }
    
    
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(TodolistViewModel.class);
        // TODO: Use the ViewModel
    }
    
    public void refreshItems(){
        
        ((com.micko.micahspreachingtools.MainActivity)getActivity()).relodfragment(new com.micko.micahspreachingtools.ui.todolist.Todolist());
    }

}