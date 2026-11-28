package A4;

import F3.m;
import Fi.i;
import android.text.TextUtils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f266f;

    public a(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.f261a = i10;
        this.f262b = i11;
        this.f263c = i12;
        this.f264d = i13;
        this.f265e = i14;
        this.f266f = i15;
    }

    public static a a(String str) {
        m.n(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < strArrSplit.length; i15++) {
            String strL = i.l(strArrSplit[i15].trim());
            strL.getClass();
            switch (strL) {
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
        return new a(i10, i11, i12, i13, i14, strArrSplit.length);
    }
}
