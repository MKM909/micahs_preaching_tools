package com.micko.micahspreachingtools.collections;

import java.util.*;
import com.micko.micahspreachingtools.models.*;

public class SortFilter implements Comparator<String> {
	private static List<String> top = Arrays.asList("All","Important");
	@Override
	public int compare(String a, String b) {
		if (top.contains(a)){ return -1; }
		if (top.contains(b)){ return 1; }
		return a.compareTo(b);
	}
}
