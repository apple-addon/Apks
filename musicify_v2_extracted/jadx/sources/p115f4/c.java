package p115f4;

import C3.K;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f57891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long[] f57892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long[] f57893d;

    public static Serializable a(int i10, K k10) {
        if (i10 == 0) {
            return Double.valueOf(Double.longBitsToDouble(k10.u()));
        }
        if (i10 == 1) {
            return Boolean.valueOf(k10.A() == 1);
        }
        if (i10 == 2) {
            return c(k10);
        }
        if (i10 != 3) {
            if (i10 == 8) {
                return b(k10);
            }
            if (i10 != 10) {
                if (i10 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(k10.u()));
                k10.O(2);
                return date;
            }
            int iE = k10.E();
            ArrayList arrayList = new ArrayList(iE);
            for (int i11 = 0; i11 < iE; i11++) {
                Serializable serializableA = a(k10.A(), k10);
                if (serializableA != null) {
                    arrayList.add(serializableA);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strC = c(k10);
            int iA = k10.A();
            if (iA == 9) {
                return map;
            }
            Serializable serializableA2 = a(iA, k10);
            if (serializableA2 != null) {
                map.put(strC, serializableA2);
            }
        }
    }

    public static HashMap<String, Object> b(K k10) {
        int iE = k10.E();
        HashMap<String, Object> map = new HashMap<>(iE);
        for (int i10 = 0; i10 < iE; i10++) {
            String strC = c(k10);
            Serializable serializableA = a(k10.A(), k10);
            if (serializableA != null) {
                map.put(strC, serializableA);
            }
        }
        return map;
    }

    public static String c(K k10) {
        int iH = k10.H();
        int i10 = k10.f1639b;
        k10.O(iH);
        return new String(k10.f1638a, i10, iH);
    }
}
