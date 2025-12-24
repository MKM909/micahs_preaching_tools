package com.micko.micahspreachingtools;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;
import android.content.Intent;
import android.os.Bundle;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.animation.Animation;
import android.view.*;
import android.widget.*;
import android.os.*;
import java.lang.*;
import com.google.firebase.auth.*;

public class SplashScreen extends AppCompatActivity {

    private static int SPLASH_SCREEN = 5000;

    Animation topAnim,bottomAnim;
    TextView sloganTxt;
    ImageView preachingImg;
    Handler handler = new Handler();
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);
        
        if (android.os.Build.VERSION.SDK_INT >= 30){
            
            WindowInsetsController controller = getWindow().getInsetsController();
            if (controller != null) {
                controller.hide(WindowInsets.Type.statusBars());
                controller.hide(WindowInsets.Type.navigationBars());
            }
            
        }else{
            
            getWindow().getDecorView().setSystemUiVisibility(android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE | android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | android.view.View.SYSTEM_UI_FLAG_FULLSCREEN | android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
            
        }
        
        topAnim = AnimationUtils.loadAnimation(SplashScreen.this,R.anim.top_animation);
        bottomAnim = AnimationUtils.loadAnimation(SplashScreen.this, R.anim.bottom_animation);

        preachingImg = findViewById(R.id.preachingSplashImg);
        sloganTxt = findViewById(R.id.sloganTxt);
    
        Thread splash=new Thread() {
            public void run() {
            
                try{
                
                    // Start the lengthy operation in a background thread
                
                    new Thread(new Runnable() {
                        @Override
                        public void run() {
                            preachingImg.setAnimation(topAnim);
                            sloganTxt.setAnimation(bottomAnim);
    
                               /* try{
                                    Thread.sleep(0);
                                }catch(InterruptedException e){
                                    e.printStackTrace();
                                }
                                // Update the progress bar
                            
                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                    
                                    }
                                });*/
                        }
                    
                    }).start();

                    // set sleep time
                    sleep(2500);
                    
                    FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
                    
                    /*if (user != null){
                        // User is Signed In
                        
                        android.content.Intent intent = new android.content.Intent(getBaseContext(), com.micko.micahspreachingtools.MainActivity.class);
                        startActivity(intent);
                        finish();
                    } else{
                        //No user is Signed In
                        
                        android.content.Intent intent = new android.content.Intent(getBaseContext(), com.micko.micahspreachingtools.login.SignInActivity.class);
                        startActivity(intent);
                        finish();
                    }*/
                    
                    android.content.Intent intent = new android.content.Intent(getBaseContext(), com.micko.micahspreachingtools.login.SignInActivity.class);
                    startActivity(intent);
                    finish();
                   
                    
                }catch (Exception e){
                
                }
            }
        
        };
        splash.start();
    

    }
}