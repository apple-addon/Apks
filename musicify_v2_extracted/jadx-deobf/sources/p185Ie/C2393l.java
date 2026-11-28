package p185Ie;

import p047C3.C0517c0;

/* JADX INFO: renamed from: Ie.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2393l {
    /* JADX INFO: renamed from: a */
    public static void m3765a(int i10, int i11) {
        String strM3768a;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strM3768a = C2394m.m3768a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(C0517c0.m955a(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
                }
                strM3768a = C2394m.m3768a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM3768a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3766b(int i10, int i11, int i12) {
        String strM3767c;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM3767c = m3767c(i10, i12, "start index");
            } else {
                strM3767c = (i11 < 0 || i11 > i12) ? m3767c(i11, i12, "end index") : C2394m.m3768a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM3767c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m3767c(int i10, int i11, String str) {
        if (i10 < 0) {
            return C2394m.m3768a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C2394m.m3768a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C0517c0.m955a(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
    }
}
