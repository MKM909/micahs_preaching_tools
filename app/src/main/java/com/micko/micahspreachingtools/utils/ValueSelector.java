package com.micko.micahspreachingtools.utils;

import androidx.annotation.*;
import android.content.*;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.*;
import androidx.constraintlayout.widget.*;
import android.media.*;
import android.view.*;
import android.util.*;
import android.content.res.*;

import com.micko.micahspreachingtools.R;
import android.graphics.*;
import java.io.*;
import android.app.*;
import android.widget.*;


public class ValueSelector extends LinearLayout {
	
	private AppCompatImageButton ibtnIncrease, ibtnDescrease;
	private AppCompatTextView textView;
	
	private ImageView icon;
	private LinearLayout bgColorLyt;
	private AppCompatTextView subjectTextView;
	private ChangeListener mChangeListener;
	private MediaPlayer mediaPlayer;
	
	public int mCurrentValue;
	private int mMaxValue;
	private int mMinValue;
	private int mTextColor;
	private int mBackgroundDrawable;
	private int mIconImage;
	private int mIncreaseImage;
	private int mDecreaseImage;
	private int mIncreaseTint;
	private int mDecreaseTint;
	private boolean mSoundPress;
	private String mTitle;
	private String mFileName;
	
	private Context mContext;
	
	private StringBuffer stringBuffer0;
	
	private enum SOUND {
		TYPE1, TYPE2, TYPE3
	}
	
	public ValueSelector(@NonNull Context context) {
		super(context);
		init(context, null);
	}
	
	public ValueSelector(@NonNull Context context, @Nullable AttributeSet attrs) {
		super(context, attrs);
		init(context, attrs);
	}
	
	public ValueSelector(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
		super(context, attrs, defStyleAttr);
		init(context, attrs);
	}
	
	private void init(final Context context, AttributeSet attrs){
		if (context == null)
			return;
		TypedArray ta = context.getTheme().obtainStyledAttributes(attrs, R.styleable.ValueSelector,  0, 0);
		try {
			
			setLayoutParams(new LinearLayout.LayoutParams(
					android.widget.LinearLayout.LayoutParams.MATCH_PARENT,
					android.widget.LinearLayout.LayoutParams.WRAP_CONTENT
			));
			
			mFileName = ta.getString(R.styleable.ValueSelector_vs_fileName);
			
			fileCheck(context);
			setContext(context);
			
			View view = View.inflate(context, R.layout.value_selector, null);
			ibtnIncrease = view.findViewById(R.id.imageButton_increase);
			ibtnDescrease = view.findViewById(R.id.imageButton_decrease);
			textView = view.findViewById(R.id.textView_value);
			subjectTextView = view.findViewById(R.id.txt_subject);
			icon = view.findViewById(R.id.value_selector_icon);
			bgColorLyt = view.findViewById(R.id.bglayout);
			
			
			mTitle = ta.getString(R.styleable.ValueSelector_vs_counterTitle);
			mCurrentValue = ta.getInt(R.styleable.ValueSelector_vs_currentValue, getInv(context));
			mMaxValue = ta.getInt(R.styleable.ValueSelector_vs_maxValue, 5000);
			mMinValue = ta.getInt(R.styleable.ValueSelector_vs_minValue, 0);
			mTextColor = ta.getColor(R.styleable.ValueSelector_vs_textColor, Color.BLACK);
			mBackgroundDrawable = ta.getResourceId(R.styleable.ValueSelector_vs_backgroundDrawable, com.micko.micahspreachingtools.R.drawable.middle_curved_bg);
			mIconImage = ta.getResourceId(R.styleable.ValueSelector_vs_iconDrawable, com.micko.micahspreachingtools.R.drawable.baseline_people_24);
			mIncreaseImage = ta.getResourceId(R.styleable.ValueSelector_vs_increaseDrawable, R.drawable.ic_add_black_24dp);
			mDecreaseImage = ta.getResourceId(R.styleable.ValueSelector_vs_decreaseDrawable, R.drawable.ic_minus_24dp);
			mSoundPress = ta.getBoolean(R.styleable.ValueSelector_vs_soundPress, true);
			mIncreaseTint = ta.getColor(R.styleable.ValueSelector_vs_increaseTint, Color.BLACK);
			mDecreaseTint = ta.getColor(R.styleable.ValueSelector_vs_decreaseTint, Color.BLACK);
			switch (SOUND.values()[ta.getInt(R.styleable.ValueSelector_vs_soundType, 0)]){
				case TYPE1:
					mediaPlayer = MediaPlayer.create(context, R.raw.sound_button_press_plastic);
					break;
				case TYPE2:
					mediaPlayer = MediaPlayer.create(context, R.raw.sound_button_press_multimedia);
					break;
				case TYPE3:
					mediaPlayer = MediaPlayer.create(context, R.raw.sound_ex_machina_buttons);
					break;
				default:
					mediaPlayer = MediaPlayer.create(context, R.raw.sound_button_press_plastic);
			}
			ibtnIncrease.setColorFilter(mIncreaseTint);
			ibtnDescrease.setColorFilter(mDecreaseTint);
			textView.setTextColor(mTextColor);
			subjectTextView.setTextColor(mTextColor);
			bgColorLyt.setBackgroundResource(mBackgroundDrawable);
			icon.setImageResource(mIconImage);
			ibtnIncrease.setImageResource(mIncreaseImage);
			ibtnDescrease.setImageResource(mDecreaseImage);
			textView.setText(String.valueOf(mCurrentValue));
			subjectTextView.setText(mTitle);
			ibtnIncrease.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					
					sound();
					if (mCurrentValue < mMaxValue){
						mCurrentValue += 1;
						textView.setText(String.valueOf(mCurrentValue));
						FileOutputStream fos;
						try {
							fos = context.openFileOutput(mFileName, context.MODE_PRIVATE);
							//default mode is PRIVATE, can be APPEND etc.
							fos.write(String.valueOf(mCurrentValue).getBytes());
							fos.close();
							
							
						} catch (FileNotFoundException e) {e.printStackTrace();}
						catch (IOException e) {e.printStackTrace();}
						if (mChangeListener != null)
							mChangeListener.listener(mCurrentValue);
						
					}
					
				}
			});
			ibtnDescrease.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
					
					sound();
					if (mCurrentValue > mMinValue){
						mCurrentValue -= 1;
						textView.setText(String.valueOf(mCurrentValue));
						FileOutputStream fos;
						try {
							fos = context.openFileOutput(mFileName, context.MODE_PRIVATE);
							//default mode is PRIVATE, can be APPEND etc.
							fos.write(String.valueOf(mCurrentValue).getBytes());
							fos.close();
							
							
						} catch (FileNotFoundException e) {e.printStackTrace();}
						catch (IOException e) {e.printStackTrace();}
						if (mChangeListener != null)
							mChangeListener.listener(mCurrentValue);
						
					}
					
				}
			});
			textView.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View v) {
				
				
				}
			});
			
			
			addView(view);
		}finally {
			ta.recycle();
		}
	}
	
	private void sound() {
		if (mSoundPress){
			if (mediaPlayer.isPlaying()){
				mediaPlayer.stop();
			}
			try {
				mediaPlayer.start();
			} catch (Exception e) {
			
			}
		}
	}
	
	public void setEnabledAllViews(boolean enabledAllViews){
		
		if(!enabledAllViews){
			ibtnDescrease.setEnabled(false);
			ibtnIncrease.setEnabled(false);
		}else{
			ibtnDescrease.setEnabled(true);
			ibtnIncrease.setEnabled(true);
		}
		
	}
	
	public void setChangeListener(ChangeListener mChangeListener) {
		this.mChangeListener = mChangeListener;
	}
	
	public static interface ChangeListener {
		void listener(int value);
	}
	public  void setCurrentValue(int CurrentValue){
		this.mCurrentValue = CurrentValue;
	}
	
	public  void setMaxValue(int MaxValue){
		this.mMaxValue = MaxValue;
	}
	
	public  void setMinValue(int MinValue){
		this.mMinValue = MinValue;
	}
	
	public int getMinValue(){
		return this.mMinValue;
	}
	
	public int getMaxValue(){
		return this.mMaxValue;
	}
	
	public int getCurrentValue(){
		return this.mCurrentValue;
	}
	
	private void setContext(Context c){
		this.mContext = c;
	}
	
	private Context getmContext(){
		return mContext;
	}
	
	private void fileCheck(Context c){
		stringBuffer0 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
					c.openFileInput(mFileName)));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer0.append(inputString);
			}
			
		} catch (IOException e) {
			e.printStackTrace();
			FileOutputStream fos4;
			try {
				fos4 = c.openFileOutput(mFileName, getContext().MODE_PRIVATE);
				//default mode is PRIVATE, can be APPEND etc.
				fos4.write("0".getBytes());
				fos4.close();
				
				
			} catch (FileNotFoundException error) {error.printStackTrace();}
			catch (IOException error) {error.printStackTrace();}
		}
	}
	
	private int getInv(Context c){
		int val;
		StringBuffer stringBuffer4 = new StringBuffer();
		try {
			//Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
			BufferedReader inputReader = new BufferedReader(new InputStreamReader(
					c.openFileInput(mFileName)));
			String inputString;
			//Reading data line by line and storing it into the stringbuffer
			while ((inputString = inputReader.readLine()) != null) {
				stringBuffer4.append(inputString);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		String valstr = (stringBuffer4.toString());
		val = Integer.parseInt(valstr);
		
		return val;
		
	}
	
}
