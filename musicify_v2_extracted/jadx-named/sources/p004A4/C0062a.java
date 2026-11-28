package p004A4;

import android.text.TextUtils;
import p112F3.C1255m;
import p127Fi.C1443i;

/* JADX INFO: renamed from: A4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0062a {

    /* JADX INFO: renamed from: a */
    public final int f224a;

    /* JADX INFO: renamed from: b */
    public final int f225b;

    /* JADX INFO: renamed from: c */
    public final int f226c;

    /* JADX INFO: renamed from: d */
    public final int f227d;

    /* JADX INFO: renamed from: e */
    public final int f228e;

    /* JADX INFO: renamed from: f */
    public final int f229f;

    public C0062a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f224a = i10;
        this.f225b = i11;
        this.f226c = i12;
        this.f227d = i13;
        this.f228e = i14;
        this.f229f = i15;
    }

    /* JADX INFO: renamed from: a */
    public static C0062a m179a(String str) {
        C1255m.m2200n(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < strArrSplit.length; i15++) {
            String strM2492l = C1443i.m2492l(strArrSplit[i15].trim());
            strM2492l.getClass();
            switch (strM2492l) {
                case "end":
                    i12 = i15;
                    break;
                case "text":
                    i14 = i15;
                    break;
                case "layer":
                    i10 = i15;
                    break;
                case "start":
                    i11 = i15;
                    break;
                case "style":
                    i13 = i15;
                    break;
            }
        }
        if (i11 == -1 || i12 == -1 || i14 == -1) {
            return null;
        }
        return new C0062a(i10, i11, i12, i13, i14, strArrSplit.length);
    }
}
