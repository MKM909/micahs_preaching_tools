package com.micko.micahspreachingtools.adapters;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import android.view.*;
import android.view.animation.*;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.micko.micahspreachingtools.R;
import android.widget.*;
import com.daimajia.swipe.SwipeLayout;
import com.micko.micahspreachingtools.database.*;
import com.micko.micahspreachingtools.models.Task;
import java.util.ArrayList;
import java.util.List;
import android.app.*;
import androidx.core.widget.*;
import com.google.android.material.chip.*;
import java.io.*;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ItemHolder> implements Filterable {
	private List<Task> tasks;
	private List<Task> taskscopy;
	private LayoutInflater layoutInflater;
	private ClickListener clickListener;
	private OnDeleteBtnItemClick deleteBtnItemClick;
	private OnCheckBtnItemClick checkBtnItemClick;
	private OnEditBtnItemClick editBtnItemClick;
	private OnShareBtnItemClick shareBtnItemClick;
	private Context context;
	private VideoView v;
	
	public TaskAdapter(Context context, List<Task> tasks) {
		this.layoutInflater = LayoutInflater.from(context);
		this.tasks = tasks;
		this.taskscopy = tasks;
		this.context = context;
		
	}
	
	protected TasksSqliteDatabase tasksDb;
	
	@Override
	public TaskAdapter.ItemHolder onCreateViewHolder(ViewGroup parent, int position) {
		View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.task_recycler_item, parent, false);
		ItemHolder task = new ItemHolder(view);
		return task;
	}
	
	@Override
	public void onBindViewHolder(final ItemHolder taskHolder, final int position) {
		final Task task = tasks.get(position);
		
		tasksDb = new TasksSqliteDatabase(context);
		
		
		taskHolder.titleTxt.setText(task.getTitle());
		taskHolder.taskItem.setText(task.getTask());
		taskHolder.descriptionTxt.setText(task.getDescription());
		taskHolder.dateTxt.setText("Date Issued : " + task.getDate());
		
		if(!task.getisChecked()){
			taskHolder.taskItem.setChecked(false);
			taskHolder.taskItem.setTextColor(context.getColor(com.micko.micahspreachingtools.R.color.blackTextColor));
		}else {
			taskHolder.taskItem.setChecked(true);
			taskHolder.taskItem.setTextColor(context.getColor(com.micko.micahspreachingtools.R.color.greyText));
		}
		
		/*try(BufferedReader br = new java.io.BufferedReader(new StringReader(task.getTag()))) {
			
			String str;
			 while ((str = br.readLine()) != null){
				 int firstSpacePosition = str.indexOf(" ");
				 
				 //get the first word
				 String firstWord = str.substring(0,firstSpacePosition);
				 
				 //get the last word
				 String lastWord = str.substring(str.lastIndexOf(" ")+1);
				
				 //get the middle word
				 String middleWordRaw = str.substring(str.lastIndexOf("|")+1);
				
				 firstSpacePosition = middleWordRaw.indexOf(" ");
				 
				 String middleWord = middleWordRaw.substring(0,firstSpacePosition);
				 
				 taskHolder.chip1.setText("#"+firstWord);
				 taskHolder.chip2.setText("#"+middleWord);
				 taskHolder.chip3.setText("#"+lastWord);
			 }
				
			}catch(IOException e){
			e.printStackTrace();
		}*/
		
		taskHolder.chip1.setText("#" + task.getTag());
		taskHolder.dateOfCompletionTxt.setText("Status : " + task.getdateOfCompletion());
		taskHolder.taskItem.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
			@Override
			public void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean b) {
				int id = task.getId();
				String title = task.getTitle();
				String taskStr = task.getTask();
				String tag = task.getTag();
				String des = task.getDescription();
				String date = task.getDate();
				String dateOfCompletion = task.getdateOfCompletion();
				boolean isImportant = task.getisImportant();
				
				if(!b){
					tasksDb.updateTask(id,title,taskStr,des,tag,isImportant,date,dateOfCompletion,false);
				}else {
					tasksDb.updateTask(id,title,taskStr,des,tag,isImportant,date,dateOfCompletion,true);
				}
				if (checkBtnItemClick != null) {
					checkBtnItemClick.onCheckBtnItemClick(compoundButton, task, b);
				}
			}
		});
		
		taskHolder.dropDownBtn.setOnClickListener(new android.view.View.OnClickListener() {
			@Override
			public void onClick(View view) {
				
				taskHolder.toggleSectionText(view);
			}
		});
		
		
		taskHolder.onclick.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				if (clickListener != null) {
					clickListener.onRecyclerViewItemClick(view, task);
				}
			}
		});
		
		taskHolder.buttonDelete.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(final View view) {
				
				view.setEnabled(false);
				
				final Dialog dialog = new Dialog(context);
				dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
				dialog.setContentView(com.micko.micahspreachingtools.R.layout.task_delete_msg);
				dialog.setCancelable(false);
				dialog.setCanceledOnTouchOutside(false);
				dialog.getWindow().setBackgroundDrawableResource(com.micko.micahspreachingtools.R.drawable.dialog_rounded_background);
				
				WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
				lp.copyFrom(dialog.getWindow().getAttributes());
				lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
				lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
				
				
				TextView msgTxt = dialog.findViewById(R.id.msgTxt);
				msgTxt.setText("ARE YOU SURE YOU WANT TO DELETE ' " + task.getTitle() + " ' .");
				Button yesBtn = (Button) dialog.findViewById(R.id.yesBtn);
				Button noBtn = (Button) dialog.findViewById(R.id.noBtn);
				
				yesBtn.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						
						tasksDb.deleteTasks(task.getId());
						Toast.makeText(view.getContext(), "Deleted " + taskHolder.titleTxt.getText().toString() + "!", Toast.LENGTH_SHORT).show();
						dialog.dismiss();
						if (deleteBtnItemClick != null) {
							deleteBtnItemClick.onDeleteBtnItemClick(view, task);
						}
						
						view.setEnabled(true);
					}
				});
				
				
				noBtn.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						dialog.dismiss();
						
						view.setEnabled(true);
					}
				});
				
				
				dialog.show();
				dialog.getWindow().setAttributes(lp);
				
				
			}
		});
		taskHolder.buttonEdit.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				if (editBtnItemClick != null) {
					editBtnItemClick.onEditBtnItemClick(view, task);
				}
			}
		});
		taskHolder.buttonShare.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				if (shareBtnItemClick != null) {
					shareBtnItemClick.onShareBtnItemClick(view, task);
				}
			}
		});
		
	}
	
	@Override
	public int getItemCount() {
		return tasks.size();
	}
	
	
	@Override
	public Filter getFilter() {
		return new Filter() {
			@Override
			protected Filter.FilterResults performFiltering(CharSequence charSequence) {
				String text = charSequence.toString().toLowerCase();
				if (text.isEmpty()) {
					tasks = taskscopy;
				} else {
					List<Task> filteredList = new ArrayList<>();
					for (Task item : taskscopy) {
						
						switch(text){
							case "important":
								if (!item.getisImportant()){
									showToast("this condition works");
								}else{
									showToast("this condition works");
									filteredList.add(item);
								}
								break;
							default:
								if(item.getTag().toLowerCase().contains(text)) {
									filteredList.add(item);
									showToast(text);
								}
								break;
						}
					}
					tasks = filteredList;
				}
				FilterResults filterResults = new FilterResults();
				filterResults.values = tasks;
				return filterResults;
			}
			
			@Override
			protected void publishResults(CharSequence query, Filter.FilterResults filterResults) {
				tasks = (List<Task>) filterResults.values;
				notifyDataSetChanged();
			}
		};
	}
	
	public List<Task> getTasks() {
		return this.tasks;
	}
	
	
	
	public class ItemHolder extends RecyclerView.ViewHolder {
		SwipeLayout swipeLayout;
		TextView titleTxt;
		TextView descriptionTxt;
		com.google.android.material.checkbox.MaterialCheckBox taskItem;
		Chip chip1;
		ImageButton dropDownBtn;
		LinearLayout hiddenLayout;
		NestedScrollView nested_content;
		TextView dateTxt;
		TextView dateOfCompletionTxt;
		LinearLayout onclick;
		LinearLayout container;
		ImageButton buttonDelete;
		ImageButton buttonShare;
		ImageButton buttonEdit;
		
		
		public ItemHolder(View itemView) {
			super(itemView);
			titleTxt = itemView.findViewById(R.id.titleTxt);
			descriptionTxt = itemView.findViewById(com.micko.micahspreachingtools.R.id.descriptionTxt);
			taskItem = itemView.findViewById(com.micko.micahspreachingtools.R.id.taskItem);
			dropDownBtn = itemView.findViewById(com.micko.micahspreachingtools.R.id.dropDownbtn);
			hiddenLayout = itemView.findViewById(com.micko.micahspreachingtools.R.id.hiddenLayout);
			dateTxt = itemView.findViewById(com.micko.micahspreachingtools.R.id.dateTxt);
			dateOfCompletionTxt = itemView.findViewById(com.micko.micahspreachingtools.R.id.dateOfCompletion);
			nested_content = itemView.findViewById(com.micko.micahspreachingtools.R.id.nested_content);
			chip1 = itemView.findViewById(com.micko.micahspreachingtools.R.id.firstTag);
			buttonDelete = itemView.findViewById(com.micko.micahspreachingtools.R.id.deleteBtn);
			buttonShare = itemView.findViewById(com.micko.micahspreachingtools.R.id.shareBtn);
			buttonEdit = itemView.findViewById(com.micko.micahspreachingtools.R.id.editBtn);
			onclick = itemView.findViewById(R.id.detail);
			itemView.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
				
				}
			});
		}
		
		
		public boolean toggleArrow(View view) {
			if (view.getRotation() == 0) {
				view.animate().setDuration(200).rotation(180);
				return true;
			} else {
				view.animate().setDuration(200).rotation(0);
				return false;
			}
		}
		
		private void toggleSectionText(View view) {
			boolean show = toggleArrow(view);
			if (show) {
				expand(hiddenLayout, () -> nestedScrollTo(nested_content, hiddenLayout));
				titleTxt.setVisibility(android.view.View.VISIBLE);
			} else {
				collapse(hiddenLayout);
				titleTxt.setVisibility(android.view.View.GONE);
			}
		}
		
		public void expand(final View v, final com.micko.micahspreachingtools.adapters.TaskAdapter.AnimListener animListener) {
			Animation a = expandAction(v);
			a.setAnimationListener(new Animation.AnimationListener() {
				@Override
				public void onAnimationStart(Animation animation) {
				}
				
				@Override
				public void onAnimationEnd(Animation animation) {
					animListener.onFinish();
				}
				
				@Override
				public void onAnimationRepeat(Animation animation) {
				
				}
			});
			v.startAnimation(a);
		}
		
		private Animation expandAction(final View v) {
			v.measure(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
			final int targetedHeight = v.getMeasuredHeight();
			
			v.getLayoutParams().height = 0;
			v.setVisibility(View.VISIBLE);
			Animation a = new Animation() {
				@Override
				protected void applyTransformation(float interpolatedTime, Transformation t) {
					v.getLayoutParams().height = interpolatedTime == 1
														 ? ViewGroup.LayoutParams.WRAP_CONTENT
														 : (int) (targetedHeight * interpolatedTime);
					v.requestLayout();
				}
				
				@Override
				public boolean willChangeBounds() {
					return true;
				}
			};
			
			a.setDuration((int) (targetedHeight / v.getContext().getResources().getDisplayMetrics().density));
			v.startAnimation(a);
			return a;
		}
		
		public void nestedScrollTo(final NestedScrollView nested, final View targetView) {
			nested.post(() -> nested.scrollTo(500, targetView.getBottom()));
		}
		
		public void collapse(final View v) {
			final int initialHeight = v.getMeasuredHeight();
			
			Animation a = new Animation() {
				@Override
				protected void applyTransformation(float interpolatedTime, Transformation t) {
					if (interpolatedTime == 1) {
						v.setVisibility(View.GONE);
					} else {
						v.getLayoutParams().height = initialHeight - (int) (initialHeight * interpolatedTime);
						v.requestLayout();
					}
				}
				
				@Override
				public boolean willChangeBounds() {
					return true;
				}
			};
			
			a.setDuration((int) (initialHeight / v.getContext().getResources().getDisplayMetrics().density));
			v.startAnimation(a);
		}
		
	}
	
	public interface ClickListener {
		void onRecyclerViewItemClick(View view, Task taskModel);
		
		void onRecyclerViewLongItemClick(View view, Task taskModel);
		
	}
	public interface OnDeleteBtnItemClick {
		void onDeleteBtnItemClick(View view, Task taskModel);
	}
	public interface OnEditBtnItemClick {
		void onEditBtnItemClick(View view, Task taskModel);
	}
	public interface OnShareBtnItemClick {
		void onShareBtnItemClick(View view, Task taskModel);
	}
	public interface OnCheckBtnItemClick {
		void onCheckBtnItemClick(View view, Task taskModel,boolean state);
	}
	
	public void setClickListener(ClickListener clickListener) {
		this.clickListener = clickListener;
	}
	
	public void setOnDeleteBtnItemClickListener(OnDeleteBtnItemClick deleteBtnItemClick) {
		this.deleteBtnItemClick = deleteBtnItemClick;
	}
	
	public void setOnEditBtnItemClickListener(OnEditBtnItemClick editBtnItemClick) { this.editBtnItemClick = editBtnItemClick; }
	
	public void setOnShareBtnItemClickListener(OnShareBtnItemClick shareBtnItemClick) {
		this.shareBtnItemClick = shareBtnItemClick;
	}
	
	public void setOnCheckBtnItemClickListener(OnCheckBtnItemClick checkBtnItemClick) {
		this.checkBtnItemClick = checkBtnItemClick;
	}
	
	public interface AnimListener {
		void onFinish();
	}
	
	private void showToast(String str) {
		Toast.makeText((context.getApplicationContext()), str, Toast.LENGTH_SHORT).show();
	}
	
}

