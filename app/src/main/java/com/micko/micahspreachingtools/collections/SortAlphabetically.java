package com.micko.micahspreachingtools.collections;

import java.util.*;
import com.micko.micahspreachingtools.models.*;

public class SortAlphabetically implements Comparator<BibleStudent> {
	@Override
	public int compare(BibleStudent a, BibleStudent b) {
		
		return a.getName().compareToIgnoreCase(b.getName());
		
	}
}