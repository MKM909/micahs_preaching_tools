package com.micko.micahspreachingtools.utils;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager.widget.ViewPager;
import android.view.*;

public class NonSwipeViewPager extends ViewPager {
	
	public NonSwipeViewPager(@androidx.annotation.NonNull Context context) {
		super(context);
	}
	
	public NonSwipeViewPager(@androidx.annotation.NonNull Context context, @androidx.annotation.Nullable AttributeSet attrs) {
		super(context, attrs);
	}
	
	boolean isPagingEnabled = true;
	
	public void setPagingEnabled(boolean enabled){
		this.isPagingEnabled = enabled;
	}
	
	@android.annotation.SuppressLint("ClickableViewAccessibility")
	@Override
	public boolean onTouchEvent(MotionEvent event){
		return isPagingEnabled && super.onTouchEvent(event);
	}
	
	@Override
	public boolean onInterceptTouchEvent(MotionEvent event){
		return isPagingEnabled && super.onInterceptTouchEvent(event);
	}
	
}
