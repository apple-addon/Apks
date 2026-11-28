package p372Rf;

import p118F9.C1357c;

/* JADX INFO: renamed from: Rf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5408g {
    /* JADX INFO: renamed from: a */
    public static void m8031a(int i10, int i11) {
        String strM8034a;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strM8034a = C5409h.m8034a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(C1357c.m2282a(i11, "negative size: "));
                }
                strM8034a = C5409h.m8034a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM8034a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8032b(int i10, int i11, int i12) {
        String strM8033c;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM8033c = m8033c(i10, i12, "start index");
            } else {
                strM8033c = (i11 < 0 || i11 > i12) ? m8033c(i11, i12, "end index") : C5409h.m8034a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM8033c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m8033c(int i10, int i11, String str) {
        if (i10 < 0) {
            return C5409h.m8034a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C5409h.m8034a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C1357c.m2282a(i11, "negative size: "));
    }
}
