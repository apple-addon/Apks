package com.apple.android.music.model;

import com.apple.android.music.playback.C13449BR;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RomanLiteralUtils {
    private static final TreeMap<Integer, String> romanNumberMap;

    static {
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        romanNumberMap = treeMap;
        treeMap.put(Integer.valueOf(C13449BR.sidePadding), "CD");
        treeMap.put(100, "C");
        treeMap.put(90, "XC");
        treeMap.put(50, "L");
        treeMap.put(40, "XL");
        treeMap.put(10, "X");
        treeMap.put(9, "IX");
        treeMap.put(5, "V");
        treeMap.put(4, "IV");
        treeMap.put(1, "I");
    }

    public static String getRomanLiteral(int i10) {
        TreeMap<Integer, String> treeMap = romanNumberMap;
        if (treeMap.containsKey(Integer.valueOf(i10))) {
            return treeMap.get(Integer.valueOf(i10));
        }
        Integer numFloorKey = treeMap.floorKey(Integer.valueOf(i10));
        if (numFloorKey == null) {
            return "";
        }
        return treeMap.get(numFloorKey) + getRomanLiteral(i10 - numFloorKey.intValue());
    }
}
