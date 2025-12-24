package com.micko.micahspreachingtools.ui.bibstudent;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.*;
import android.view.ViewGroup;
import android.widget.*;
import android.text.*;
import androidx.cardview.widget.CardView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.micko.micahspreachingtools.database.BibSqliteDatabase;
import com.micko.micahspreachingtools.R;
import java.util.*;
import android.text.format.DateFormat;
import androidx.recyclerview.widget.*;
import com.micko.micahspreachingtools.bottomsheets.*;
import com.micko.micahspreachingtools.adapters.BibleStudentAdapter;
import com.micko.micahspreachingtools.models.BibleStudent;
import androidx.annotation.*;
import androidx.lifecycle.*;
import android.content.*;
import android.provider.*;
import android.net.*;
import androidx.appcompat.app.*;

public class BibStu extends Fragment implements BibleStudentAdapter.ClickListener {

    private BibStuViewModel mViewModel;
    String orientation;
    
    View view;
    
    private RecyclerView rvItemList;
    private BibleStudentAdapter bibleStudentAdapter;
    com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton add;
    EditText search;
    CardView searchCard;
    String searchQuery;
    androidx.constraintlayout.widget.ConstraintLayout noNotes;
    
    private List<BibleStudent> bibleStudents = new ArrayList<>();
    
    private BibSqliteDatabase bibDb;
    private AddBibleStudentBtSheet addBibleStudentBtSheet;
    private ViewBibleStudentBtsheet viewBibleStudentBtSheet;
    private EditBibleStudentBtSheet editBibleStudentBtSheet;

    
    
    public BibStu(){
    
    }
    
    public static BibStu newInstance() {
        return new BibStu();
    }
    
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(com.micko.micahspreachingtools.R.layout.fragment_bib_stu, container, false);
    
        bibDb = new BibSqliteDatabase(getContext());
        
        addBibleStudentBtSheet = new AddBibleStudentBtSheet();
    
        TextView datetxt = view.findViewById(R.id.datetxt);
    
        Date date = new Date();
    
        String dayOfTheWeek = (String) DateFormat.format("EEEE", date); // Thursday
        String dayNo        = (String) DateFormat.format("dd",   date); // 20
        String monthString  = (String) DateFormat.format("MMM",  date); // Jun
        String monthNumber  = (String) DateFormat.format("MM",   date); // 06
        String yearNo       = (String) DateFormat.format("yyyy", date); // 2013
    
        String fullDateNo = dayOfTheWeek +", "+monthString+" "+dayNo;
    
        datetxt.setText(fullDateNo);
    
        rvItemList = view.findViewById(R.id.recycler_view);
        noNotes = view.findViewById(com.micko.micahspreachingtools.R.id.noNotes);
        rvItemList.setLayoutManager(new LinearLayoutManager(getContext()));
        LayoutAnimationController animation=AnimationUtils.loadLayoutAnimation(getActivity(),R.anim.layout_animation_down_to_up);
        rvItemList.setLayoutAnimation(animation);
    
        setUpItems();
    
    
        bibleStudentAdapter.setClickListener(this);
    
        search = view.findViewById(R.id.item_search_input);
        searchCard = view.findViewById(R.id.detail);
        searchQuery = search.getText().toString();
    
        final RelativeLayout item_clear_click_parent = view.findViewById(R.id.item_clear_click_parent);
    
        search.addTextChangedListener(new TextWatcher() {
        
            @Override
            public void onTextChanged(CharSequence cs, int arg1, int arg2, int arg3) {
                // When user changed the Text
                if (search.length() > 0) {
                    if (item_clear_click_parent.getVisibility() != View.VISIBLE) {
                        item_clear_click_parent.setVisibility(View.VISIBLE);
                    }
                } else {
                    item_clear_click_parent.setVisibility(View.GONE);
                }
                bibleStudentAdapter.getFilter().filter(cs);
            }
        
            @Override
            public void beforeTextChanged(CharSequence arg0, int arg1, int arg2,
                                          int arg3) {
                // TODO Auto-generated method stub
            }
        
            @Override
            public void afterTextChanged(Editable arg0) {
                // TODO Auto-generated method stub
            
            }
        });
    
    
        add = view.findViewById(R.id.fab_add);
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
    
                view.setEnabled(false);
                addBibleStudentBtSheet.setCancelable(false);
                addBibleStudentBtSheet.show(getParentFragmentManager(),null);
                view.setEnabled(true);
            
            
            }
        });
    
        item_clear_click_parent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            
                search.setText("");
                refreshItems();
            }
        });
    
    
        return view;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(BibStuViewModel.class);
        // TODO: Use the ViewModel
    }
    
    @Override
    public void onRecyclerViewItemClick(View view,final BibleStudent bibleStudent) {
        showToast("Click on " + bibleStudent.getName() + "!");
        viewBibleStudentBtSheet = new ViewBibleStudentBtsheet(bibleStudent);
        viewBibleStudentBtSheet.setCancelable(false);
        view.setEnabled(false);
        viewBibleStudentBtSheet.show(getParentFragmentManager(), null);
        view.setEnabled(true);
    }
    
    @Override
    public void onRecyclerViewLongItemClick(View view,final BibleStudent bibleStudent) {
        showToast("Long click on " + bibleStudent.getName() + "!");
    }
    
    @Override
    public void onDeleteBtnItemClick(View view, final BibleStudent bibleStudent)
    {
        refreshItems();
    }
    
    @Override
    public void onEditBtnItemClick(View view, final BibleStudent bibleStudent) {
        editBibleStudentBtSheet = new com.micko.micahspreachingtools.bottomsheets.EditBibleStudentBtSheet(bibleStudent);
        view.setEnabled(false);
        editBibleStudentBtSheet.show(getParentFragmentManager(), null);
        view.setEnabled(true);
    }
    @Override
    public void onShareBtnItemClick(View view,final BibleStudent biblestudent)
    {
    
        /*Create an ACTION_SEND Intent*/
        Intent intent = new Intent(android.content.Intent.ACTION_SEND);
        /*This will be the actual content you wish you share.*/
        String shareBody = "Bible Student Info \n" + "Name : " + biblestudent.getName() + "\n" +"Address : " + biblestudent.getAddress() + "\n" + "Last Time I Visited Him/Her : " + biblestudent.getLastvisit() + "\n" +"The Book I Am Studying Him/Her : " + biblestudent.getBookstudying() + "\n" +"Last Chapter I Studied Him/Her : " + biblestudent.getLastchapter() + "\n" +"Remarks On My Bible Student : " + biblestudent.getRemarks();
        /*The type of the content is text, obviously.*/
        intent.setType("text/plain");
        /*Applying information Subject and Body.*/
        intent.putExtra(android.content.Intent.EXTRA_SUBJECT, biblestudent.getName());
        intent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
        /*Fire!*/
        startActivity(Intent.createChooser(intent, "SHARE USING"));
    
    }
    
    public void setUpItems(){
       
       bibleStudents = bibDb.listBibleStudent();
        
        bibleStudentAdapter = new BibleStudentAdapter(getContext() , bibleStudents);
        
        
        if(!(bibleStudents.size()<1))
        {
            noNotes.setVisibility(View.GONE);
            rvItemList.setVisibility(View.VISIBLE);
            ((BibleStudentAdapter)bibleStudentAdapter).setMode(com.daimajia.swipe.util.Attributes.Mode.Single);
            
            
            rvItemList.setAdapter(bibleStudentAdapter);
            rvItemList.setNestedScrollingEnabled(false);
        }else{
            noNotes.setVisibility(View.VISIBLE);
            rvItemList.setVisibility(View.GONE);
            showToast("There's nothing here");
        }
        
        
        if (bibDb != null) {
            bibDb.close();
        }
        
    }
    
    
    public void refreshItems(){
        if (bibDb != null) {
            bibDb.close();
        }
        ((com.micko.micahspreachingtools.MainActivity)getActivity()).relodfragment(new com.micko.micahspreachingtools.ui.bibstudent.BibStu());
        
        
    }
    
    private void showToast(String str) {
        Toast.makeText(getContext(), str, Toast.LENGTH_SHORT).show();
    }
}