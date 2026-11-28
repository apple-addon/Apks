package com.google.android.gms.internal.play_billing;

import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17487r {
    /* JADX INFO: renamed from: a */
    public static void m22146a(int i10, int i11) {
        String strM22157a;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strM22157a = C17500u.m22157a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(C1357c.m2282a(i11, "negative size: "));
                }
                strM22157a = C17500u.m22157a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strM22157a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22147b(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m22149d(i10, i11, "index"));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m22148c(int i10, int i11, int i12) {
        String strM22149d;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM22149d = m22149d(i10, i12, "start index");
            } else {
                strM22149d = (i11 < 0 || i11 > i12) ? m22149d(i11, i12, "end index") : C17500u.m22157a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM22149d);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m22149d(int i10, int i11, String str) {
        if (i10 < 0) {
            return C17500u.m22157a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C17500u.m22157a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(C1357c.m2282a(i11, "negative size: "));
    }
}
