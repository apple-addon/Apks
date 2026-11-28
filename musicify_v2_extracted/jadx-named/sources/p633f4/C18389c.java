package p633f4;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import p047C3.C0497K;

/* JADX INFO: renamed from: f4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18389c extends AbstractC18390d {

    /* JADX INFO: renamed from: b */
    public long f59434b;

    /* JADX INFO: renamed from: c */
    public long[] f59435c;

    /* JADX INFO: renamed from: d */
    public long[] f59436d;

    /* JADX INFO: renamed from: a */
    public static Serializable m24553a(int i10, C0497K c0497k) {
        if (i10 == 0) {
            return Double.valueOf(Double.longBitsToDouble(c0497k.m902u()));
        }
        if (i10 == 1) {
            return Boolean.valueOf(c0497k.m870A() == 1);
        }
        if (i10 == 2) {
            return m24555c(c0497k);
        }
        if (i10 != 3) {
            if (i10 == 8) {
                return m24554b(c0497k);
            }
            if (i10 != 10) {
                if (i10 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(c0497k.m902u()));
                c0497k.m884O(2);
                return date;
            }
            int iM874E = c0497k.m874E();
            ArrayList arrayList = new ArrayList(iM874E);
            for (int i11 = 0; i11 < iM874E; i11++) {
                Serializable serializableM24553a = m24553a(c0497k.m870A(), c0497k);
                if (serializableM24553a != null) {
                    arrayList.add(serializableM24553a);
                }
            }
            return arrayList;
        }
        HashMap map = new HashMap();
        while (true) {
            String strM24555c = m24555c(c0497k);
            int iM870A = c0497k.m870A();
            if (iM870A == 9) {
                return map;
            }
            Serializable serializableM24553a2 = m24553a(iM870A, c0497k);
            if (serializableM24553a2 != null) {
                map.put(strM24555c, serializableM24553a2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static HashMap<String, Object> m24554b(C0497K c0497k) {
        int iM874E = c0497k.m874E();
        HashMap<String, Object> map = new HashMap<>(iM874E);
        for (int i10 = 0; i10 < iM874E; i10++) {
            String strM24555c = m24555c(c0497k);
            Serializable serializableM24553a = m24553a(c0497k.m870A(), c0497k);
            if (serializableM24553a != null) {
                map.put(strM24555c, serializableM24553a);
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static String m24555c(C0497K c0497k) {
        int iM877H = c0497k.m877H();
        int i10 = c0497k.f1632b;
        c0497k.m884O(iM877H);
        return new String(c0497k.f1631a, i10, iM877H);
    }
}
