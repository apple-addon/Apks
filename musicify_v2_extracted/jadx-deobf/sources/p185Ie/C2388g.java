package p185Ie;

import p047C3.C0517c0;

/* JADX INFO: renamed from: Ie.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2388g {
    /* JADX INFO: renamed from: a */
    public static void m3760a(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(C0517c0.m955a(i11, "at index ", new StringBuilder(String.valueOf(i11).length() + 9)));
            }
        }
    }
}
