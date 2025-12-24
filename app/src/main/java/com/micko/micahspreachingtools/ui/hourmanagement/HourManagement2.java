package com.micko.micahspreachingtools.ui.hourmanagement;

import androidx.lifecycle.ViewModelProvider;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.micko.micahspreachingtools.R;

public class HourManagement2 extends Fragment {
	
	private HourManagement2ViewModel mViewModel;
	
	public static HourManagement2 newInstance() {
		return new HourManagement2();
	}
	
	@Override
	public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
							 @Nullable Bundle savedInstanceState) {
		return inflater.inflate(R.layout.fragment_hour_management2, container, false);
	}
	
	@Override
	public void onActivityCreated(@Nullable Bundle savedInstanceState) {
		super.onActivityCreated(savedInstanceState);
		mViewModel = new ViewModelProvider(this).get(HourManagement2ViewModel.class);
		// TODO: Use the ViewModel
	}
	
}