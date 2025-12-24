package com.micko.micahspreachingtools.ui.hourmanagement;

import androidx.lifecycle.ViewModelProvider;
import androidx.appcompat.app.*;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;
import  com.micko.micahspreachingtools.bottomsheets.*;

import android.view.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.floatingactionbutton.*;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.*;
import android.app.Dialog;
import java.io.*;
import android.content.*;

import com.micko.micahspreachingtools.R;
import com.micko.micahspreachingtools.bottomsheets.*;
import com.micko.micahspreachingtools.utils.*;

import java.util.*;

public class HourManagement extends Fragment implements ProfileSettings.OnDoneClickBtn {
    
    private HourManagementViewModel mViewModel;
    private String orientation;
    private androidx.appcompat.widget.Toolbar toolbar;
    
    View view;
    
    TextView nameTxt, statusTxt, emailTxt, fieldReportNameTxt, fieldReportMonthTxt;
    TextView monthTxt;
    TextView greetingTxt;
    ImageView profileImg, fieldReportProfileImg;
    RadioGroup fieldReportEngagementChoice;
    FloatingActionButton clearBtn;
    FloatingActionButton settingsBtn;
    ImageButton shareBtn;
    ImageButton editProfileBtn;
    
    ValueSelector biblestudiesValueSelector;
    ValueSelector hoursValueSelector;
    
    ProfileSettings profileSettings;
    
    int[] bgImgs = { R.drawable.bg1,
                     R.drawable.bg2,
                     R.drawable.bg3,
                     R.drawable.b4,
                     R.drawable.b5,
                     R.drawable.b6};
            
    Random random = new java.util.Random();
    
    public HourManagement(){
    
    }
    
    public static HourManagement newInstance() {
        return new HourManagement();
    }
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(com.micko.micahspreachingtools.R.layout.fragment_hour_management, container, false);
        
        RoundedImage roundedImage = new RoundedImage();
        
        ImageView curvedImg = view.findViewById(com.micko.micahspreachingtools.R.id.curvedImg);
        
        android.graphics.Bitmap image1 = android.graphics.BitmapFactory.decodeResource(getResources(), bgImgs[random.nextInt(bgImgs.length)]);
        curvedImg.setImageBitmap(roundedImage.getRoundedCornerBitmap(getActivity() ,
                image1,70,image1.getWidth(),image1.getHeight(),true,true,false,false ));
        
        nameTxt = view.findViewById(com.micko.micahspreachingtools.R.id.profileName);
        statusTxt = view.findViewById(com.micko.micahspreachingtools.R.id.statusTxt);
        emailTxt = view.findViewById(com.micko.micahspreachingtools.R.id.emailTxt);
        fieldReportNameTxt = view.findViewById(com.micko.micahspreachingtools.R.id.fieldreport_name_txt);
        fieldReportMonthTxt = view.findViewById(com.micko.micahspreachingtools.R.id.fieldreport_month_txt);
        
        editProfileBtn = view.findViewById(com.micko.micahspreachingtools.R.id.edit_profile_btn);
        settingsBtn = view.findViewById(com.micko.micahspreachingtools.R.id.settingsBtn);
        clearBtn = view.findViewById(com.micko.micahspreachingtools.R.id.fabClearBtn);
        shareBtn = view.findViewById(com.micko.micahspreachingtools.R.id.share_report_btn);
        fieldReportEngagementChoice = view.findViewById(com.micko.micahspreachingtools.R.id.fieldreport_engagement_choice);
        
        profileImg = view.findViewById(com.micko.micahspreachingtools.R.id.profileImg);
        fieldReportProfileImg = view.findViewById(com.micko.micahspreachingtools.R.id.fieldreport_profile_img);
    
        biblestudiesValueSelector = view.findViewById(com.micko.micahspreachingtools.R.id.biblestudentValueSelector);
        hoursValueSelector = view.findViewById(com.micko.micahspreachingtools.R.id.hoursValueSelector);
        
        profileSettings = new ProfileSettings();
        
        fieldReportEngagementChoice.setOnCheckedChangeListener(new android.widget.RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(android.widget.RadioGroup radioGroup, int checkedId) {
                
                switch (checkedId){
                    
                    case R.id.yes:
                        saveFile("engagement","YES");
                        break;
                        
                    case R.id.no:
                        saveFile("engagement","NO");
                        break;
                        
                    default:
                        saveFile("engagement","NO");
                        break;
                }
                
                
            }
        });
        
        editProfileBtn.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View view) {
                profileSettings.setCancelable(false);
                profileSettings.show(getParentFragmentManager(),null);
            }
        });
        
        settingsBtn.setOnClickListener(new android.view.View.OnClickListener() {
            @Override
            public void onClick(android.view.View view) {
                Toast.makeText(getContext(), "COMING SOON", android.widget.Toast.LENGTH_SHORT).show();
            }
        });
        
        
        checkIfFilesAreSaved();
        checkIfProfileIsSaved();
        checkIfPionerModeIsSaved();
        setUpNameAndMonth();
    
    
        clearBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            
                final Dialog dialog = new Dialog(getActivity());
                dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
                dialog.setContentView(R.layout.delete_msg_layout);
                dialog.setCancelable(true);
                dialog.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
            
                WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
                lp.copyFrom(dialog.getWindow().getAttributes());
                lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
                lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
            
            
                Button yesBtn= (Button) dialog.findViewById(R.id.yesBtn);
                Button noBtn= (Button) dialog.findViewById(R.id.noBtn);
            
                yesBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        refreshInfo();
                        refreshFrag();
                        dialog.dismiss();
                    
                    
                    }
                });
            
            
                noBtn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dialog.dismiss();
                    
                    
                    }
                });
            
            
            
                dialog.show();
                dialog.getWindow().setAttributes(lp);
            
            }
        });
    
        shareBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
    
                StringBuffer stringBufferCheck = new StringBuffer();
                try {
                    //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                    java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
                            getActivity().openFileInput("pioneerCheck")));
                    String inputString;
                    //Reading data line by line and storing it into the stringbuffer
                    while ((inputString = inputReader.readLine()) != null) {
                        stringBufferCheck.append(inputString);
                    }
        
                } catch (java.io.IOException e) {
                    e.printStackTrace();
        
                }
    
                switch (stringBufferCheck.toString()){
                    case "on":
                        StringBuffer stringBuffer = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("name")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBuffer.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
    
    
                        //open month file to set text
                        StringBuffer stringBuffer2 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("month")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBuffer2.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
                        
                        
    
                        /*open returnvisit file to set text
                        StringBuffer stringBuffer5 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("returnvisit")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBuffer5.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }*/
    
                        //open biblestudy file to set text
                        StringBuffer stringBuffer6 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("biblestudy")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBuffer6.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
    
                        //open engagement file to set text
                        StringBuffer stringBuffer7 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("engagement")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBuffer7.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
    
                        //open hours file to set text
                        StringBuffer stringBuffer8 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("hours")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBuffer8.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
                        
                        StringBuffer stringBufferYear1 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("year")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferYear1.append(inputString);
                                
                            }
                            
                        } catch (IOException e) {
                            e.printStackTrace();
                            
                        }
    
                        String name = stringBuffer.toString();
                        String month = stringBuffer2.toString();
                        String biblestudy = stringBuffer6.toString();
                        //String returnvisit = stringBuffer5.toString();
                        String engagement = stringBuffer7.toString();
                        String hours = stringBuffer8.toString();
                        String year = stringBufferYear1.toString();
    
                        /*Create an ACTION_SEND Intent*/
                        Intent intent = new Intent(android.content.Intent.ACTION_SEND);
                        /*This will be the actual content you wish you share.*/
                        String shareBody ="FIELD SERVICE REPORT \n\n" +
                                                  "Name: " + name + "\n\n" +
                                                  "For The Month Of: " + month + " , " + year + "\n\n" +
                                                  "Engaged In Any Form Of Ministry This Month: " + engagement + "\n\n" +
                                                  "Number of Bible Studies Conducted: " + biblestudy + "\n\n" +
                                                  //"Number of Return Visit: " + returnvisit + "\n\n" +
                                                  "Hours: " + hours;
                        /*The type of the content is text, obviously.*/
                        intent.setType("text/plain");
                        /*Applying information Subject and Body.*/
                        intent.putExtra(android.content.Intent.EXTRA_SUBJECT, "FIELD SERVICE REPORT");
                        intent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                        /*Fire!*/
                        startActivity(Intent.createChooser(intent, "SHARE USING"));
                        break;
                    case "off":
                        
                        StringBuffer stringBufferName = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("name")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferName.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
    
                        //open month file to set text
                        StringBuffer stringBufferMonth = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("month")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferMonth.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
                        
    
                        //open biblestudy file to set text
                        StringBuffer stringBufferBib = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("biblestudy")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferBib.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
                        
                        //open engagement file to set text
                        StringBuffer stringBufferEn = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("engagement")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferEn.append(inputString);
                                
                                
                                
                            }
                            
                        } catch (IOException e) {
                            e.printStackTrace();
                            
                            
                        }
                        
                        StringBuffer stringBufferYear2 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("year")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferYear2.append(inputString);
                                
                            }
                            
                        } catch (IOException e) {
                            e.printStackTrace();
                            
                        }
    
                        String name1 = stringBufferName.toString();
                        String month1 = stringBufferMonth.toString();
                        String engagement1 = stringBufferEn.toString();
                        String biblestudy1 = stringBufferBib.toString();
                        String year1 = stringBufferYear2.toString();
                        
    
                        /*Create an ACTION_SEND Intent*/
                        Intent intent1 = new Intent(android.content.Intent.ACTION_SEND);
                        /*This will be the actual content you wish you share.*/
                        String shareBody1 ="FIELD SERVICE REPORT \n\n" +
                                                  "Name: " + name1 + "\n\n" +
                                                  "For The Month Of: " + month1 + " , " + year1 + "\n\n" +
                                                  "Engaged In Any Form Of Ministry: " + engagement1 + "\n\n" +
                                                  "Number of Bible Studies Conducted: " + biblestudy1;
                        /*The type of the content is text, obviously.*/
                        intent1.setType("text/plain");
                        /*Applying information Subject and Body.*/
                        intent1.putExtra(android.content.Intent.EXTRA_SUBJECT, "FIELD SERVICE REPORT");
                        intent1.putExtra(android.content.Intent.EXTRA_TEXT, shareBody1);
                        /*Fire!*/
                        startActivity(Intent.createChooser(intent1, "SHARE USING"));
                        
                        break;
                        
                    default:
                        
                        StringBuffer stringBufferName2 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("name")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferName2.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
    
                        //open month file to set text
                        StringBuffer stringBufferMonth2 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("month")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferMonth2.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
    
                        //open biblestudy file to set text
                        StringBuffer stringBufferBib2 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("biblestudy")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferBib2.append(inputString);
            
            
            
                            }
        
                        } catch (IOException e) {
                            e.printStackTrace();
        
        
                        }
                        
                        //open engagement file to set text
                        StringBuffer stringBufferEn2 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("engagement")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferEn2.append(inputString);
                                
                                
                                
                            }
                            
                        } catch (IOException e) {
                            e.printStackTrace();
                            
                            
                        }
                        
                        StringBuffer stringBufferYear3 = new StringBuffer();
                        try {
                            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
                            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                                    getActivity().openFileInput("year")));
                            String inputString;
                            //Reading data line by line and storing it into the stringbuffer
                            while ((inputString = inputReader.readLine()) != null) {
                                stringBufferYear3.append(inputString);
                                
                            }
                            
                        } catch (IOException e) {
                            e.printStackTrace();
                            
                        }
    
                        String name2 = stringBufferName2.toString();
                        String month2 = stringBufferMonth2.toString();
                        String engagement2 = stringBufferEn2.toString();
                        String biblestudy2 = stringBufferBib2.toString();
                        String year2 = stringBufferYear3.toString();
    
    
                        /*Create an ACTION_SEND Intent*/
                        Intent intent2 = new Intent(android.content.Intent.ACTION_SEND);
                        /*This will be the actual content you wish you share.*/
                        String shareBody2 ="FIELD SERVICE REPORT \n\n" +
                                                   "Name: " + name2 + "\n\n" +
                                                   "For The Month Of: " + month2 + " , " + year2 + "\n\n" +
                                                   "Engaged In Any Form Of Ministry: " + engagement2 + "\n\n" +
                                                   "Number of Bible Studies Conducted: " + biblestudy2;
                        /*The type of the content is text, obviously.*/
                        intent2.setType("text/plain");
                        /*Applying information Subject and Body.*/
                        intent2.putExtra(android.content.Intent.EXTRA_SUBJECT, "FIELD SERVICE REPORT");
                        intent2.putExtra(android.content.Intent.EXTRA_TEXT, shareBody2);
                        /*Fire!*/
                        startActivity(Intent.createChooser(intent2, "SHARE USING"));
                        break;
                }
            
                
            
            }
        });
    
    
        return view;
    }
    
    @Override
    public void OnDoneClick(){
        refreshFrag();
    }
    
    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(HourManagementViewModel.class);
        // TODO: Use the ViewModel
    }
    
    public void setUpNameAndMonth(){
        StringBuffer stringBuffer = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("name")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer.append(inputString);
                
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        nameTxt.setText(stringBuffer.toString());
        fieldReportNameTxt.setText(stringBuffer.toString());
        
        StringBuffer stringBuffer2 = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("month")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer2.append(inputString);
                
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            
        }
    
        StringBuffer stringBuffer3 = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
                    getActivity().openFileInput("profileCheck")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer3.append(inputString);
            }
        
        } catch (java.io.IOException e) {
            e.printStackTrace();
        
        }
    
        switch (stringBuffer3.toString()) {
            case "male":
                profileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.male);
                fieldReportProfileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.male);
                break;
            case "female":
                profileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.female);
                fieldReportProfileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.female);
                break;
            default:
                profileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.male);
                fieldReportProfileImg.setImageResource(com.micko.micahspreachingtools.R.drawable.male);
                break;
    
        }
    
        StringBuffer stringBuffer4 = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            java.io.BufferedReader inputReader = new java.io.BufferedReader(new java.io.InputStreamReader(
                    getActivity().openFileInput("pioneerCheck")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer4.append(inputString);
            }
        
        } catch (java.io.IOException e) {
            e.printStackTrace();
        
        }
        
        StringBuffer stringBufferYear = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("year")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBufferYear.append(inputString);
                
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            
        }
        
        fieldReportMonthTxt.setText(stringBuffer2.toString() + " , " + stringBufferYear.toString());
        float alpha = 0.5f;
        switch (stringBuffer4.toString()){
            case "on":
                
                statusTxt.setText(stringBuffer2.toString() + " , " + stringBufferYear.toString() + " ~ Pioneer");
                
                break;
            case "off":
                
                statusTxt.setText(stringBuffer2.toString() + " , " + stringBufferYear.toString() + " ~ Publisher");
                hoursValueSelector.setEnabledAllViews(false);
                hoursValueSelector.setAlpha(alpha);
                
                break;
            default:
                
                statusTxt.setText(stringBuffer2.toString() + " , " + stringBufferYear.toString() + " ~ Publisher");
                
                hoursValueSelector.setEnabledAllViews(false);
                hoursValueSelector.setAlpha(alpha);
                
                break;
        }
        
        //open engagement file to set text
        StringBuffer stringBufferEn = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("engagement")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBufferEn.append(inputString);
                
                
                
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            
            
        }
        
        RadioButton yes = view.findViewById(com.micko.micahspreachingtools.R.id.yes);
        RadioButton no = view.findViewById(com.micko.micahspreachingtools.R.id.no);
        
        switch (stringBufferEn.toString()){
            
            case "YES":
                yes.setChecked(true);
                no.setChecked(false);
                saveFile("engagement","YES");
                break;
            case "NO":
                no.setChecked(true);
                yes.setChecked(false);
                saveFile("engagement","NO");
                break;
            
        }
        
        
    }
    
    private void singleChoiceDialog() {
        
        StringBuffer stringBuffer2 = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("month")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer2.append(inputString);
                
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            
        }
        
        StringBuffer stringBufferYear = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("year")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBufferYear.append(inputString);
                
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            
        }
        
        int currentMonth = 0;
        
        switch(stringBuffer2.toString()){
            case "January":
                currentMonth = 0;
                break;
            case "February":
                currentMonth = 1;
                break;
            case "March":
                currentMonth = 2;
                break;
            case "April":
                currentMonth = 3;
                break;
            case "May":
                currentMonth = 4;
                break;
            case "June":
                currentMonth = 5;
                break;
            case "July":
                currentMonth = 6;
                break;
            case "August":
                currentMonth = 7;
                break;
            case "September":
                currentMonth = 8;
                break;
            case "October":
                currentMonth = 9;
                break;
            case "November":
                currentMonth = 10;
                break;
            case "December":
                currentMonth = 11;
                break;
            default :
                currentMonth = 0;
                break;
        }
        
        java.util.Date date = new java.util.Date();
        
        String dayOfTheWeek = (String) android.text.format.DateFormat.format("EEEE", date); // Thursday
        String dayNo        = (String) android.text.format.DateFormat.format("dd",   date); // 20
        String monthString  = (String) android.text.format.DateFormat.format("MMM",  date); // Jun
        String monthNumber  = (String) android.text.format.DateFormat.format("MM",   date); // 06
        String yearNo       = (String) android.text.format.DateFormat.format("yyyy", date); // 2013
        
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle("Select Month");
        String[] items = new String[] {"January","February","March","April","May","June","July","August","September","October","November","December"};
        builder.setSingleChoiceItems(items, currentMonth, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                
                switch(which){
                    case  0:
                        saveFile("month","January");
                        saveFile("year",yearNo);
                        break;
                    case  1:
                        saveFile("month","February");
                        saveFile("year",yearNo);
                        break;
                    case  2:
                        saveFile("month","March");
                        saveFile("year",yearNo);
                        break;
                    case  3:
                        saveFile("month","April");
                        saveFile("year",yearNo);
                        break;
                    case  4:
                        saveFile("month","May");
                        saveFile("year",yearNo);
                        break;
                    case  5:
                        saveFile("month","June");
                        saveFile("year",yearNo);
                        break;
                    case  6:
                        saveFile("month","July");
                        saveFile("year",yearNo);
                        break;
                    case  7:
                        saveFile("month","August");
                        saveFile("year",yearNo);
                        break;
                    case  8:
                        saveFile("month","September");
                        saveFile("year",yearNo);
                        break;
                    case  9:
                        saveFile("month","October");
                        saveFile("year",yearNo);
                        break;
                    case  10:
                        saveFile("month","November");
                        saveFile("year",yearNo);
                        break;
                    case  11:
                        saveFile("month","December");
                        saveFile("year",yearNo);
                        break;
                    
                }
                
                dialog.dismiss();
                
            }
        });
        builder.setPositiveButton("Set", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                refreshFrag();
            }
        });
        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.setIcon(R.drawable.hour_management);
        builder.show();
    }
    
    public void saveFile(String fileName , String msg){
        FileOutputStream fos;
        try {
            fos = getActivity().openFileOutput(fileName, getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos.write(msg.getBytes());
            fos.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
    }
    
    public void checkIfFilesAreSaved(){
        StringBuffer stringBuffer0 = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("checkstatement2")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer0.append(inputString);
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            
            savedAll();
    
            profileSettings.show(getParentFragmentManager(),null);
            
        }
        
    }
    
    public void checkIfProfileIsSaved(){
    
        StringBuffer stringBuffer0 = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("profileCheck")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer0.append(inputString);
            }
        
        } catch (IOException e) {
            e.printStackTrace();
        
            saveProfile();
        
        }
        
    }
    
    public void saveProfile(){
    
        FileOutputStream fos;
        try {
            fos = getActivity().openFileOutput("profileCheck", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos.write("male".getBytes());
            fos.close();
        
        
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
    }
    
    public void checkIfPionerModeIsSaved(){
        
        StringBuffer stringBuffer0 = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("pioneerCheck")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer0.append(inputString);
            }
            
        } catch (IOException e) {
            e.printStackTrace();
            
            savePioneerMode();
            
        }
        
    }
    
    public void savePioneerMode(){
        
        FileOutputStream fos;
        try {
            fos = getActivity().openFileOutput("pioneerCheck", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos.write("off".getBytes());
            fos.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
        refreshFrag();
        
    }
    
    public void refreshInfo(){
    
        // month file one time save
        FileOutputStream fos2;
        try {
            fos2 = getActivity().openFileOutput("month", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos2.write("MONTH".getBytes());
            fos2.close();
        
        
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
    
        // engagement file one time save
        FileOutputStream fos3;
        try {
            fos3 = getActivity().openFileOutput("engagement", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos3.write("NO".getBytes());
            fos3.close();
        
        
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
    
        /* No of returnvisit file one time save
        FileOutputStream fos5;
        try {
            fos5 = getActivity().openFileOutput("returnvisit", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos5.write("0".getBytes());
            fos5.close();
        
        
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}*/
    
        // No of biblestudies file one time save
        FileOutputStream fos6;
        try {
            fos6 = getActivity().openFileOutput("biblestudy", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos6.write("0".getBytes());
            fos6.close();
        
        
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
    
    
        // No of hours file one time save
        FileOutputStream fos8;
        try {
            fos8 = getActivity().openFileOutput("hours", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos8.write("0".getBytes());
            fos8.close();
        
        
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
    
    
    
    }
    
    public void savedAll()
    {
        
        // name file one time save
        FileOutputStream fos;
        try {
            fos = getActivity().openFileOutput("name", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos.write("YOUR NAME".getBytes());
            fos.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
        
        // month file one time save
        FileOutputStream fos2;
        try {
            fos2 = getActivity().openFileOutput("month", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos2.write("MONTH".getBytes());
            fos2.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
        // engagement file one time save
        FileOutputStream fos3;
        try {
            fos3 = getActivity().openFileOutput("engagement", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos3.write("0".getBytes());
            fos3.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
        /* No of returnvisit file one time save
        FileOutputStream fos5;
        try {
            fos5 = getActivity().openFileOutput("returnvisit", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos5.write("0".getBytes());
            fos5.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}*/
        
        // No of biblestudies file one time save
        FileOutputStream fos6;
        try {
            fos6 = getActivity().openFileOutput("biblestudy", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos6.write("0".getBytes());
            fos6.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
        // No of hours file one time save
        FileOutputStream fos8;
        try {
            fos8 = getActivity().openFileOutput("hours", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos8.write("0".getBytes());
            fos8.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
        
        
        //END OF SAVING
        
        
        // saving file to end try catch statement
        FileOutputStream fos10;
        try {
            fos10 = getActivity().openFileOutput("checkstatement2", getContext().MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos10.write("None".getBytes());
            fos10.close();
            
            
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}
        
        
    }
    public void refreshFrag(){
        
        ((com.micko.micahspreachingtools.MainActivity)getActivity()).relodfragment(new com.micko.micahspreachingtools.ui.hourmanagement.HourManagement());
    }
    
    
    
}