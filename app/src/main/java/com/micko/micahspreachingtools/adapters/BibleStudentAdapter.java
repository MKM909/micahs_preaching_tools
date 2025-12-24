package com.micko.micahspreachingtools.adapters;

import android.content.Context;
import android.graphics.Typeface;
import androidx.*;
import androidx.recyclerview.widget.RecyclerView;
import android.view.*;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.micko.micahspreachingtools.R;
import android.widget.*;
import com.micko.micahspreachingtools.utils.TextDrawable;
import com.micko.micahspreachingtools.utils.ColorGenerator;
import com.daimajia.swipe.SimpleSwipeListener;
import com.daimajia.swipe.SwipeLayout;
import com.daimajia.swipe.adapters.RecyclerSwipeAdapter;
import com.micko.micahspreachingtools.database.*;
import com.micko.micahspreachingtools.models.BibleStudent;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.List;
import android.content.*;
import android.app.*;
import android.content.res.*;
import com.google.android.material.button.*;

public class BibleStudentAdapter extends RecyclerSwipeAdapter<BibleStudentAdapter.SimpleViewHolder> implements Filterable{
	
	
	public static class SimpleViewHolder extends RecyclerView.ViewHolder {
		SwipeLayout swipeLayout;
		TextView tvItemTitle;
		TextView tvItemDescription;
		ImageView image;
		CardView onclick;
		LinearLayout container;
		LinearLayout buttonDelete;
		LinearLayout buttonShare;
		LinearLayout buttonEdit;
		
		
		public SimpleViewHolder(View itemView) {
			super(itemView);
			swipeLayout = (SwipeLayout) itemView.findViewById(R.id.swipe);
			image = itemView.findViewById(R.id.image);
			tvItemTitle = itemView.findViewById(R.id.tvItemTitle);
			tvItemDescription = itemView.findViewById(R.id.tvItemDescription);
			container = itemView.findViewById(R.id.container);
			buttonDelete = itemView.findViewById(R.id.linearLayout2);
			buttonShare = itemView.findViewById(R.id.linearLayout);
			buttonEdit = itemView.findViewById(R.id.linearLayout4);
			onclick = itemView.findViewById(R.id.detail);
			itemView.setOnClickListener(new View.OnClickListener() {
				@Override
				public void onClick(View view) {
				
				}
			});
		}
	}
	
	private List<BibleStudent> bibleStudents;
	private List<BibleStudent> bibleStudentsCopy;
	private LayoutInflater layoutInflater;
	private ClickListener clickListener;
	private Context context;
	
	public BibleStudentAdapter(Context context, List<BibleStudent> bibleStudents) {
		this.layoutInflater = LayoutInflater.from(context);
		this.bibleStudents = bibleStudents;
		this.bibleStudentsCopy = bibleStudents;
		this.context = context;
		
	}
	
	//	protected SwipeItemRecyclerMangerImpl mItemManger = new SwipeItemRecyclerMangerImpl(this);
	protected BibSqliteDatabase bibDb;
	
	@Override
	public SimpleViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
		View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.biblestudent_recycler_item, parent, false);
		return new SimpleViewHolder(view);
	}
	
	@Override
	public void onBindViewHolder(final SimpleViewHolder itemHolder, final int position) {
		final BibleStudent bibleStudent = bibleStudents.get(position);
		
		bibDb = new BibSqliteDatabase(context);
		
		
		itemHolder.tvItemTitle.setText(bibleStudent.getName());
		itemHolder.tvItemDescription.setText(bibleStudent.getAddress());
		
		ColorGenerator generator = ColorGenerator.MATERIAL; // or use DEFAULT
// generate random color
		int color1 = generator.getRandomColor();
// declare the builder object once.
		TextDrawable builder = TextDrawable.builder()
									   .beginConfig()
									   .useFont(Typeface.DEFAULT)
									   .fontSize(50)
									   .bold()
									   .toUpperCase()
									   .endConfig()
									   .buildRound(bibleStudent.getIndex(), color1);
		
		itemHolder.image.setImageDrawable(builder);
		
		itemHolder.onclick.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				if (clickListener != null) {
					clickListener.onRecyclerViewItemClick(view, bibleStudent);
				}
			}
		});
		itemHolder.swipeLayout.setOnLongClickListener(new View.OnLongClickListener() {
			@Override
			public boolean onLongClick(View view) {
				if (clickListener != null) {
					clickListener.onRecyclerViewLongItemClick(view, bibleStudent);
				}
				return true;
			}
		});
		itemHolder.swipeLayout.setShowMode(SwipeLayout.ShowMode.PullOut);
		itemHolder.swipeLayout.addSwipeListener(new SimpleSwipeListener() {
			@Override
			public void onOpen(SwipeLayout layout) {
			
			}
		});
		itemHolder.swipeLayout.setOnDoubleClickListener(new SwipeLayout.DoubleClickListener() {
			@Override
			public void onDoubleClick(SwipeLayout layout, boolean surface) {
				Toast.makeText(context, "DoubleClick on : " + bibleStudent.getName(), Toast.LENGTH_SHORT).show();
			}
		});
		itemHolder.buttonDelete.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(final View view) {
				
				view.setEnabled(false);
				
				final Dialog dialog = new Dialog(context);
				dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
				dialog.setContentView(com.micko.micahspreachingtools.R.layout.bibstudent_delete_msg);
				dialog.setCancelable(false);
				dialog.setCanceledOnTouchOutside(false);
				dialog.getWindow().setBackgroundDrawableResource(com.micko.micahspreachingtools.R.drawable.dialog_rounded_background);
				
				WindowManager.LayoutParams lp = new WindowManager.LayoutParams();
				lp.copyFrom(dialog.getWindow().getAttributes());
				lp.width = WindowManager.LayoutParams.WRAP_CONTENT;
				lp.height = WindowManager.LayoutParams.WRAP_CONTENT;
				
				
				TextView msgTxt = dialog.findViewById(R.id.msgTxt);
				msgTxt.setText("ARE YOU SURE YOU WANT TO DELETE ' " + bibleStudent.getName() + " ' .");
				MaterialButton yesBtn= (MaterialButton) dialog.findViewById(R.id.yesBtn);
				MaterialButton noBtn= (MaterialButton) dialog.findViewById(R.id.noBtn);
				
				yesBtn.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View v) {
						
						bibDb.deleteBibleStudent(bibleStudent.getId());
						Toast.makeText(view.getContext(), "Deleted " + itemHolder.tvItemTitle.getText().toString() + "!", Toast.LENGTH_SHORT).show();
						dialog.dismiss();
						if (clickListener != null) {
							clickListener.onDeleteBtnItemClick(view, bibleStudent);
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
		itemHolder.buttonEdit.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				mItemManger.removeShownLayouts(itemHolder.swipeLayout);
				if (clickListener != null) {
					clickListener.onEditBtnItemClick(view, bibleStudent);
				}
			}
		});
		itemHolder.buttonShare.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				mItemManger.removeShownLayouts(itemHolder.swipeLayout);
				if (clickListener != null) {
					clickListener.onShareBtnItemClick(view, bibleStudent);
				}
			}
		});
		
	}
	
	@Override
	public int getItemCount() {
		return bibleStudents.size();
	}
	
	
	
	@Override
	public Filter getFilter() {
		return new Filter() {
			@Override
			protected Filter.FilterResults performFiltering(CharSequence charSequence) {
				String text = charSequence.toString().toLowerCase();
				if (text.isEmpty()) {
					bibleStudents = bibleStudentsCopy;
				} else {
					List<BibleStudent> filteredList = new ArrayList<>();
					for (BibleStudent bibleStudent : bibleStudentsCopy) {
						if (bibleStudent.getName().toLowerCase().contains(text)) {
							filteredList.add(bibleStudent);
						}
					}
					bibleStudents = filteredList;
				}
				FilterResults filterResults = new FilterResults();
				filterResults.values = bibleStudents;
				return filterResults;
			}
			
			@Override
			protected void publishResults(CharSequence query, Filter.FilterResults filterResults) {
				bibleStudents = (List<com.micko.micahspreachingtools.models.BibleStudent>) filterResults.values;
				notifyDataSetChanged();
			}
		};
	}
	
	public List<BibleStudent> getItems() {
		return this.bibleStudents;
	}
	
	@Override
	public int getSwipeLayoutResourceId(int position) {
		return R.id.swipe;
	}
	
	public void setClickListener(ClickListener clickListener) {
		this.clickListener = clickListener;
	}
	
	public interface ClickListener {
		void onRecyclerViewItemClick(View view, BibleStudent bibleStudent);
		void onRecyclerViewLongItemClick(View view, BibleStudent bibleStudent);
		void onDeleteBtnItemClick(View view, BibleStudent bibleStudent);
		void onEditBtnItemClick(View view, BibleStudent bibleStudent);
		void onShareBtnItemClick(View view, BibleStudent bibleStudent);
	}
	
}
