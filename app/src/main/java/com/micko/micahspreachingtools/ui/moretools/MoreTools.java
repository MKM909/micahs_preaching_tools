package com.micko.micahspreachingtools.ui.moretools;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.graphics.*;

import com.micko.micahspreachingtools.R;
import com.micko.micahspreachingtools.utils.*;

public class MoreTools extends Fragment {

    private MoreToolsViewModel mViewModel;

    public static MoreTools newInstance() {
        return new MoreTools();
    }
    
    
    View view;
    RoundedImage roundedImage;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        
        view = inflater.inflate(com.micko.micahspreachingtools.R.layout.fragment_more_tools , container, false);
       
        
        return view;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(MoreToolsViewModel.class);
        // TODO: Use the ViewModel
    }

}