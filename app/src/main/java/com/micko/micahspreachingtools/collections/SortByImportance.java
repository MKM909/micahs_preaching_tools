package com.micko.micahspreachingtools.collections;

import java.util.*;
import com.micko.micahspreachingtools.models.*;

public class SortByImportance implements Comparator<Task> {
	@Override
	public int compare(Task a, Task b) {
		return Boolean.compare(b.getisImportant(),a.getisImportant());
	}
}
