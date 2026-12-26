package com.solved_Medium;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Players_With_0_1_Losses {

	public static void main(String[] args) {

		int[][] matches = { { 1, 2 }, { 1, 3 }, { 1, 5 }, { 1, 9 }, { 1, 11 }, { 2, 4 }, { 2, 5 }, { 2, 6 }, { 2, 9 },
				{ 2, 13 }, { 2, 14 }, { 3, 4 }, { 3, 5 }, { 3, 6 }, { 3, 8 }, { 3, 9 }, { 3, 11 }, { 3, 12 }, { 4, 5 },
				{ 4, 10 }, { 4, 11 }, { 4, 14 }, { 5, 7 }, { 5, 8 }, { 5, 9 }, { 5, 10 }, { 5, 12 }, { 5, 14 },
				{ 6, 7 }, { 6, 10 }, { 6, 11 }, { 6, 12 }, { 7, 8 }, { 7, 9 }, { 7, 10 }, { 7, 12 }, { 7, 14 },
				{ 8, 11 }, { 8, 12 }, { 8, 13 }, { 8, 14 }, { 9, 10 }, { 9, 11 }, { 9, 14 }, { 10, 11 }, { 10, 12 },
				{ 10, 14 }, { 11, 13 }, { 11, 14 }, { 12, 13 }, { 13, 14 } };
		System.out.println(findWinners(matches));

	}

	public static List<List<Integer>> findWinners(int[][] matches) {

		List<List<Integer>> list = new ArrayList<>();
		list.add(new ArrayList<>()); // index 0 (zero losses)
		list.add(new ArrayList<>()); // index 1 (one loss)

		HashMap<Integer, Integer> hs = new HashMap<>();

		Set<Integer> set = new TreeSet<>();
		List<Integer> l1 = new ArrayList<>();
		List<Integer> l2 = new ArrayList<>();

		for (int i = 0; i <= matches.length - 1; i++) {
			l1.add(matches[i][0]);
			l2.add(matches[i][1]);
		}

		Collections.sort(l1);
		Collections.sort(l2);

		for (int i = 0; i <= matches.length - 1; i++) {
			set.add(l1.get(i));
			set.add(l2.get(i));
		}

		for (int num : set) {
			hs.put(num, 0);
		}

		for (int i = 0; i <= l2.size() - 1; i++) {

			hs.put(l2.get(i), hs.get(l2.get(i)) + 1);

		}

		for (Map.Entry<Integer, Integer> entry : hs.entrySet()) {
			if (entry.getValue() == 0) {
				list.get(0).add(entry.getKey());
			} else if (entry.getValue() == 1) {
				list.get(1).add(entry.getKey());
			}
		}

		Collections.sort(list.get(0));
		Collections.sort(list.get(1));

		return list;

	}

}
