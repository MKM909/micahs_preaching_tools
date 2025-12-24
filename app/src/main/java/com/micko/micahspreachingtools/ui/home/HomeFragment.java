package com.micko.micahspreachingtools.ui.home;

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
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.micko.micahspreachingtools.models.Item;
import com.micko.micahspreachingtools.adapters.ItemAdapter;
import com.micko.micahspreachingtools.database.NotesSqliteDatabase;
import com.micko.micahspreachingtools.databinding.FragmentHomeBinding;
import com.micko.micahspreachingtools.R;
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
import com.micko.micahspreachingtools.bottomsheets.*;

public class HomeFragment extends Fragment implements ItemAdapter.ClickListener{

    private FragmentHomeBinding binding;
    
    private RecyclerView rvItemList;
    private ItemAdapter itemAdapter;
    com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton add;
    EditText name;
    TextView si;
    CardView searchCard;
    EditText description;
    EditText nameTxt,posTxt,search;
    Button updateBtn,deleteBtn;
    String searchQuery;
    String orientation;
    
    androidx.constraintlayout.widget.ConstraintLayout noNotes;
    
    private List<Item> items = new ArrayList<>();
    
    private NotesSqliteDatabase notesDb;
    private ViewNoteBtSheet viewNoteBtSheet;
    public HomeFragment(){
    
    }
    
    

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View view = binding.getRoot();
    
    
        StringBuffer stringBuffer = new StringBuffer();
        try {
            //Attaching BufferedReader to the FileInputStream by the help of InputStreamReader
            BufferedReader inputReader = new BufferedReader(new InputStreamReader(
                    getActivity().openFileInput("true")));
            String inputString;
            //Reading data line by line and storing it into the stringbuffer
            while ((inputString = inputReader.readLine()) != null) {
                stringBuffer.append(inputString + "\n");
            }
        
        } catch (IOException e) {
            e.printStackTrace();
        
            AlertDialog.Builder adb2 = new AlertDialog.Builder(getActivity());
            adb2.setTitle("Alert");
            adb2.setMessage("To use "+getString(R.string.app_name)+"< make sure to allow all app permissions. Do that by going to the app settings and tap permissions and then enable them all.");
            adb2.setCancelable(false);
        
            adb2.setPositiveButton("Go To App settings", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which){
                
                    Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    Uri uri = Uri.fromParts("package", getContext().getPackageName(), null);
                    intent.setData(uri);
                    startActivity(intent);
                
                
                }
            });
            adb2.setNegativeButton("Dismiss", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which){
                
                
                
                }
            });
        
            adb2.show();
        
        }
    
    
        FileOutputStream fos;
        try {
            fos = getActivity().openFileOutput("true", Context.MODE_PRIVATE);
            //default mode is PRIVATE, can be APPEND etc.
            fos.write("saved".getBytes());
            fos.close();
        
        
        } catch (FileNotFoundException e) {e.printStackTrace();}
        catch (IOException e) {e.printStackTrace();}

        
        notesDb = new NotesSqliteDatabase(getContext());
    
        TextView datetxt = view.findViewById(R.id.datetxt);
    
        Date date = new Date();
    
        String dayOfTheWeek = (String) DateFormat.format("EEEE", date); // Thursday
        String dayNo          = (String) DateFormat.format("dd",   date); // 20
        String monthString  = (String) DateFormat.format("MMM",  date); // Jun
        String monthNumber  = (String) DateFormat.format("MM",   date); // 06
        String yearNo         = (String) DateFormat.format("yyyy", date); // 2013
    
        String fullDateNo = dayOfTheWeek +", "+monthString+" "+dayNo;
    
        datetxt.setText(fullDateNo);
    
        rvItemList = view.findViewById(R.id.recycler_view1);
        noNotes = view.findViewById(com.micko.micahspreachingtools.R.id.noNotes);
        rvItemList.setLayoutManager(new LinearLayoutManager(getContext()));
        LayoutAnimationController animation=AnimationUtils.loadLayoutAnimation(getActivity(),R.anim.layout_animation_down_to_up);
        rvItemList.setLayoutAnimation(animation);
    
        setUpItems();
    
    
        itemAdapter.setClickListener(this);
    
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
                itemAdapter.getFilter().filter(cs);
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
            
               AddNoteBtSheet addNoteBtSheet = new AddNoteBtSheet();
               addNoteBtSheet.show(getParentFragmentManager(),null);
            
            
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
    public void onRecyclerViewItemClick(View view,final Item item) {
        showToast("Click on " + item.getTitle() + "!");
        
        viewNoteBtSheet = new ViewNoteBtSheet(item);
        viewNoteBtSheet.show(getParentFragmentManager(), null);
    }
    
    @Override
    public void onRecyclerViewLongItemClick(View view,final Item item) {
        showToast("Long click on " + item.getTitle() + "!");
        
        
    }
    
    @Override
    public void onDeleteBtnItemClick(View view, Item itemModel)
    {
        
        android.os.Vibrator vibrator = (android.os.Vibrator) getContext().getSystemService(android.content.Context.VIBRATOR_SERVICE);
        vibrator.vibrate(50);
        refreshItems();
    }
    
    @Override
    public void onEditBtnItemClick(View view, Item item)
    {
        EditNoteBtSheet editNoteBtSheet = new EditNoteBtSheet(item);
        editNoteBtSheet.show(getParentFragmentManager(), null);
    }
    
    @Override
    public void onShareBtnItemClick(View view, Item item)
    {
        /*Create an ACTION_SEND Intent*/
        Intent intent = new Intent(android.content.Intent.ACTION_SEND);
        /*This will be the actual content you wish you share.*/
        String shareBody = item.getTitle() + "\n" + item.getDescription();
        /*The type of the content is text, obviously.*/
        intent.setType("text/plain");
        /*Applying information Subject and Body.*/
        intent.putExtra(android.content.Intent.EXTRA_SUBJECT, item.getTitle());
        intent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
        /*Fire!*/
        startActivity(Intent.createChooser(intent, "SHARE USING"));
        
    }
    
    private void showDialog()
    {
        final Dialog d = new Dialog(getActivity());
        d.requestWindowFeature(Window.FEATURE_NO_TITLE);
        d.setCancelable(true);
        d.setContentView(R.layout.add_notes);
        d.getWindow().setBackgroundDrawableResource(R.drawable.dialog_rounded_background);
        
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
        lp.copyFrom(d.getWindow().getAttributes());
        lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
        lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
        //layout of dialog
        
        nameTxt= (EditText) d.findViewById(R.id.nameEditTxt);
        posTxt= (EditText) d.findViewById(R.id.posEditTxt);
        ImageButton savebtn = d.findViewById(R.id.saveBtn);
        
        //ONCLICK LISTENERS
        savebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameTxt.getText().toString().trim();
                String pos = posTxt.getText().toString().trim();
                String errormsg = "Can't be left empty";
                
                if(name.isEmpty()){
                    nameTxt.setError(errormsg);
                }
                else{
                    if(pos.isEmpty()){
                        posTxt.setError(errormsg);
                    }else{
                        notesDb.addNote(nameTxt.getText().toString(),posTxt.getText().toString());
                        refreshItems();
                        d.dismiss();
                    }
                }
                
            }
        });
        
        ImageButton cancelBtn = d.findViewById(R.id.cancelBtn);
        cancelBtn.setOnClickListener( new View.OnClickListener(){
            @Override
            public void onClick(View p1)
            {
                d.dismiss();
            }
        });
        
        //SHOW DIALOG
        d.show();
        d.getWindow().setAttributes(lp);
        
    }
    
    //SAVE
    
    
    
    public void setUpItems(){
        
        items = notesDb.listNotes();
        
        itemAdapter = new ItemAdapter(getContext() , items);
        
        
        if(!(items.size()<1))
        {
           noNotes.setVisibility(View.GONE);
           rvItemList.setVisibility(View.VISIBLE);
           ((ItemAdapter) itemAdapter).setMode(Attributes.Mode.Single);
            
            
            rvItemList.setAdapter(itemAdapter);
            rvItemList.setNestedScrollingEnabled(false);
        }else{
           noNotes.setVisibility(View.VISIBLE);
           rvItemList.setVisibility(View.GONE);
            showToast("There's nothing here");
        }
        
        
        if (notesDb != null) {
            notesDb.close();
        }
        
    }
    
    
    public void refreshItems(){
        
        if (notesDb != null) {
            notesDb.close();
        }
        
        ((com.micko.micahspreachingtools.MainActivity)getActivity()).relodfragment(new com.micko.micahspreachingtools.ui.home.HomeFragment());
    
    }
    
    private void showToast(String str) {
        Toast.makeText(getContext(), str, Toast.LENGTH_SHORT).show();
    }
    
    
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}