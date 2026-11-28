package p206Je;

import p118F9.C1357c;

/* JADX INFO: renamed from: Je.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2899j {
    /* JADX INFO: renamed from: a */
    public static void m4732a(int i10, int i11) {
        String strM4735a;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strM4735a = C2901l.m4735a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(C1357c.m2282a(i11, "negative size: "));
                }
                strM4735a = C2901l.m4735a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM4735a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4733b(int i10, int i11, int i12) {
        String strM4734c;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM4734c = m4734c(i10, i12, "start index");
            } else {
                strM4734c = (i11 < 0 || i11 > i12) ? m4734c(i11, i12, "end index") : C2901l.m4735a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM4734c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m4734c(int i10, int i11, String str) {
        if (i10 < 0) {
            return C2901l.m4735a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C2901l.m4735a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C1357c.m2282a(i11, "negative size: "));
    }
}
