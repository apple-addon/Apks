package com.google.android.gms.internal.cast;

import p047C3.C0517c0;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16667W0 {
    /* JADX INFO: renamed from: a */
    public static void m20462a(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m20463b(int i10, int i11) {
        String strM20470a;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strM20470a = C16675X0.m20470a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(C0517c0.m955a(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
                }
                strM20470a = C16675X0.m20470a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM20470a);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m20464c(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m20466e(i10, i11, "index"));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m20465d(int i10, int i11, int i12) {
        String strM20466e;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM20466e = m20466e(i10, i12, "start index");
            } else {
                strM20466e = (i11 < 0 || i11 > i12) ? m20466e(i11, i12, "end index") : C16675X0.m20470a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM20466e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m20466e(int i10, int i11, String str) {
        if (i10 < 0) {
            return C16675X0.m20470a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C16675X0.m20470a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C0517c0.m955a(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
    }
}
