package com.micko.micahspreachingtools.login;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.micko.micahspreachingtools.R;
import com.google.android.material.textfield.*;
import com.google.android.material.button.*;
import com.google.firebase.auth.*;
import com.google.firebase.database.*;
import com.micko.micahspreachingtools.models.*;
import android.content.*;
import android.widget.*;
import com.google.android.material.floatingactionbutton.*;

public class SignInActivity extends AppCompatActivity {
	
	TextInputLayout email, password;
	ExtendedFloatingActionButton signinbtn;
	TextView signuptxt;
	
	FirebaseAuth auth;
	DatabaseReference database;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		EdgeToEdge.enable(this);
		setContentView(R.layout.activity_sign_in);
		
		
		email = findViewById(com.micko.micahspreachingtools.R.id.emailTxtInputLayout);
		password = findViewById(com.micko.micahspreachingtools.R.id.passwordTxtInputLayout);
		signinbtn = findViewById(com.micko.micahspreachingtools.R.id.login_btn);
		
		auth = FirebaseAuth.getInstance();
		database = FirebaseDatabase.getInstance().getReference();
		
		signuptxt = findViewById(R.id.signup_txt);
		
		signinbtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				if(!checkAllEditTxt()){
					Toast.makeText(getApplicationContext(),"Fill In The Needed Information!", android.widget.Toast.LENGTH_SHORT).show();
				} else {
					String useremail = email.getEditText().getText().toString();
					String userpassword = password.getEditText().getText().toString();
					
					login(useremail,userpassword);
				}
				
			}
		});
		
		signuptxt.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				Intent intent = new Intent(getApplicationContext(), SignUpActivity.class);
				startActivity(intent);
			}
		});
		
	}
	
	public void login(String email, String password) {
		auth.signInWithEmailAndPassword(email, password)
				.addOnCompleteListener(task -> {
					if (task.isSuccessful()) {
						String userId = auth.getCurrentUser().getUid();
						database.child("Users").child(userId).get().addOnCompleteListener(dbTask -> {
							if (dbTask.isSuccessful()) {
								User user = dbTask.getResult().getValue(User.class);
								// Use user data
								Toast.makeText(getApplicationContext(),"Logged In", android.widget.Toast.LENGTH_SHORT).show();
								
								Intent intent = new Intent(getApplicationContext(), com.micko.micahspreachingtools.MainActivity.class);
								startActivity(intent);
							} else {
								// Handle database error
								
								Toast.makeText(getApplicationContext(),"Error , please check your internet connection and try again ", android.widget.Toast.LENGTH_SHORT).show();
								
							}
						});
						
						
					} else {
						// Handle auth error
						
						Toast.makeText(getApplicationContext(),"Error , please check your internet connection and try again ", android.widget.Toast.LENGTH_SHORT).show();
						
					}
				});
	}
	
	public boolean checkAllEditTxt(){
		if(!validateEditText(email)){
			return false;
		} else if (!validateEditText(password)) {
			return false;
		} else {
			return true;
		}
	}
	
	public boolean validateEditText(TextInputLayout txtLyt) {
		String userInput = txtLyt.getEditText().getText().toString().trim();
		String errormsg = "Can't be left empty";
		if (userInput.isEmpty()) {
			txtLyt.setError(errormsg);
			txtLyt.requestFocusFromTouch();
			return false;
		} else {
			txtLyt.setError(null);
			return true;
		}
		
	}
}