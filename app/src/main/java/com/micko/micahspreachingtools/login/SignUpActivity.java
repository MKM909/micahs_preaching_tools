package com.micko.micahspreachingtools.login;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.*;
import com.micko.micahspreachingtools.R;
import com.google.android.material.textfield.*;
import com.google.firebase.auth.*;
import com.google.firebase.database.*;
import com.micko.micahspreachingtools.models.*;
import android.content.*;
import android.widget.*;
import com.google.android.material.floatingactionbutton.*;
import android.text.*;
import android.view.*;
import java.util.*;

public class SignUpActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener{
	
	
	TextInputLayout nameTxtLyt, emailTxtLyt, congNameTxtLyt, passwordTxtLyt, repasswordTxtLyt;
	ExtendedFloatingActionButton signupbtn;
	ScrollView scrollView;
	CheckBox termscheckBox;
	FirebaseAuth auth;
	DatabaseReference database;
	AppCompatSpinner rolePicker;
	ProgressBar progressBar;
	View line;
	
	String[] roleOptions = { "None", "Publisher", "Pioneer"};
	
	String role = "none";
	boolean rolebool = false;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		EdgeToEdge.enable(this);
		setContentView(R.layout.activity_sign_up);
		
		nameTxtLyt = findViewById(com.micko.micahspreachingtools.R.id.nameTxtInputLayout);
		emailTxtLyt = findViewById(com.micko.micahspreachingtools.R.id.emailTxtInputLayout);
		congNameTxtLyt = findViewById(com.micko.micahspreachingtools.R.id.congNameTxtInputLayout);
		passwordTxtLyt = findViewById(com.micko.micahspreachingtools.R.id.passwordTxtInputLayout);
		repasswordTxtLyt = findViewById(com.micko.micahspreachingtools.R.id.repasswordTxtInputLayout);
		
		rolePicker = findViewById(com.micko.micahspreachingtools.R.id.roleSpinner);
		rolePicker.setOnItemSelectedListener(this);
		
		ArrayAdapter arrayAdapter = new android.widget.ArrayAdapter(this, android.R.layout.simple_spinner_item, roleOptions);
		arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		rolePicker.setAdapter(arrayAdapter);
		
		signupbtn = findViewById(com.micko.micahspreachingtools.R.id.signup_btn);
		
		scrollView = findViewById(com.micko.micahspreachingtools.R.id.formscrollView);
		termscheckBox = findViewById(com.micko.micahspreachingtools.R.id.termscheckbox);
		progressBar = findViewById(com.micko.micahspreachingtools.R.id.progress);
		line = findViewById(com.micko.micahspreachingtools.R.id.line);
		
		auth = FirebaseAuth.getInstance();
		database = FirebaseDatabase.getInstance().getReference();
		
		
		signupbtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(android.view.View view) {
				
				String username = nameTxtLyt.getEditText().getText().toString();
				String useremail = emailTxtLyt.getEditText().getText().toString();
				String userpassword = passwordTxtLyt.getEditText().getText().toString();
				String usercong = congNameTxtLyt.getEditText().getText().toString();
				
				signUp(useremail,userpassword,username,usercong,role);
				
			}
		});
		
		
		
	}
	
	@Override
	public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
	
	
		switch (position){
			case 1:
				rolebool = true;
				role = "Publisher";
				break;
			case 2:
				rolebool = true;
				role = "Pioneer";
				break;
		}
	
	}
	
	@Override
	public void onNothingSelected(android.widget.AdapterView<?> parent) {
	
	}
	
	public void signUp(String email, String password, String name, String congName, String role) {
		
		// Validate inputs
		if (TextUtils.isEmpty(name)) {
			nameTxtLyt.setError("Name is required");
			return;
		}
		if (TextUtils.isEmpty(email)) {
			emailTxtLyt.setError("Email is required");
			return;
		}
		if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
			emailTxtLyt.setError("Enter a valid email");
			return;
		}
		if (TextUtils.isEmpty(congName)) {
			congNameTxtLyt.setError("Congregation name is required");
			return;
		}
		if (TextUtils.isEmpty(password) || password.length() < 6) {
			passwordTxtLyt.setError("Password must be at least 6 characters");
			return;
		}
		if (!validateRepassword()) {
			makeLongToast("Passwords Are Not the Same");
			return;
		}
		if (!rolebool) {
			makeLongToast("Role is required");
			return;
		}
		
		line.setVisibility(View.GONE);
		progressBar.setVisibility(View.VISIBLE);
		
		// Create user in Firebase Authentication
		auth.createUserWithEmailAndPassword(email, password)
				.addOnCompleteListener(task -> {
					if (task.isSuccessful()) {
						// Get user ID
						String userId = auth.getCurrentUser().getUid();
						
						// Prepare user data
						Map<String, Object> userData = new HashMap<>();
						userData.put("name", name);
						userData.put("email", email);
						userData.put("congregationName", congName);
						userData.put("role", role);
						
						// Save user data in Realtime Database
						database.child(userId).setValue(userData)
								.addOnCompleteListener(dbTask -> {
									progressBar.setVisibility(View.GONE);
									line.setVisibility(View.VISIBLE);
									if (dbTask.isSuccessful()) {
										Toast.makeText(SignUpActivity.this, "Sign-up successful!", Toast.LENGTH_SHORT).show();
										// Navigate to the next screen (e.g., home page)
										startActivity(new Intent(SignUpActivity.this, com.micko.micahspreachingtools.MainActivity.class));
										finish();
									} else {
										Toast.makeText(SignUpActivity.this, "Database error: " + dbTask.getException().getMessage(), Toast.LENGTH_LONG).show();
									}
								});
					} else {
						progressBar.setVisibility(View.GONE);
						line.setVisibility(View.VISIBLE);
						Toast.makeText(SignUpActivity.this, "Auth error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
					}
				});
	}
	
	
	public boolean checkAllEditTxt(){
		if(!validateEditText(nameTxtLyt)){
			return false;
		} else if (!validateEditText(emailTxtLyt)) {
			return false;
		} else if (!validateEditText(passwordTxtLyt)) {
			return false;
		} else if (!validateEditText(repasswordTxtLyt)) {
			return false;
		} else {
			return true;
		}
	}
	
	public boolean validateEditText(TextInputLayout txtLyt){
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
	
	public boolean validateRepassword(){
		String a = passwordTxtLyt.getEditText().getText().toString().trim();
		String b = repasswordTxtLyt.getEditText().getText().toString().trim();
		if(!a.equals(b)){
			makeShortToast("Passwords Are Not The Same!");
			return false;
		} else {
			return true;
		}
	}
	
	public boolean confirmTermsAndConditions(){
		if (!termscheckBox.isChecked()){
			scrollView.scrollToDescendant(termscheckBox);
			
			return false;
		}
		return true;
		
	}
	
	public void makeShortToast(String msg){
		Toast.makeText(getApplicationContext(),msg, android.widget.Toast.LENGTH_SHORT).show();
	}
	
	public void makeLongToast(String msg){
		Toast.makeText(getApplicationContext(),msg, android.widget.Toast.LENGTH_LONG).show();
	}
	
}