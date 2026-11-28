package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RomanLiteralUtils {
    private static final java.util.TreeMap<java.lang.Integer, java.lang.String> romanNumberMap = null;

    static {
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            com.apple.android.music.model.RomanLiteralUtils.romanNumberMap = r0
            r1 = 400(0x190, float:5.6E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "CD"
            r0.put(r1, r2)
            r1 = 100
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "C"
            r0.put(r1, r2)
            r1 = 90
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "XC"
            r0.put(r1, r2)
            r1 = 50
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "L"
            r0.put(r1, r2)
            r1 = 40
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "XL"
            r0.put(r1, r2)
            r1 = 10
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "X"
            r0.put(r1, r2)
            r1 = 9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "IX"
            r0.put(r1, r2)
            r1 = 5
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "V"
            r0.put(r1, r2)
            r1 = 4
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "IV"
            r0.put(r1, r2)
            r1 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "I"
            r0.put(r1, r2)
            return
    }

    public RomanLiteralUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.lang.String getRomanLiteral(int r3) {
            java.util.TreeMap<java.lang.Integer, java.lang.String> r0 = com.apple.android.music.model.RomanLiteralUtils.romanNumberMap
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r1 = r0.containsKey(r1)
            if (r1 == 0) goto L17
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            return r3
        L17:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.Object r1 = r0.floorKey(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L26
            java.lang.String r3 = ""
            return r3
        L26:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.append(r0)
            int r0 = r1.intValue()
            int r3 = r3 - r0
            java.lang.String r3 = getRomanLiteral(r3)
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }
}
