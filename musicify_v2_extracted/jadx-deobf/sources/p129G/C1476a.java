package p129G;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: G.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1476a {

    /* JADX INFO: renamed from: a */
    public static final int[] f4545a = new int[0];

    /* JADX INFO: renamed from: b */
    public static final long[] f4546b = new long[0];

    /* JADX INFO: renamed from: c */
    public static final Object[] f4547c = new Object[0];

    /* JADX INFO: renamed from: a */
    public static final int m2526a(int i10, int i11, int[] array) {
        C19981l.m26525g(array, "array");
        int i12 = i10 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            int i15 = array[i14];
            if (i15 < i11) {
                i13 = i14 + 1;
            } else {
                if (i15 <= i11) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return ~i13;
    }

    /* JADX INFO: renamed from: b */
    public static final int m2527b(long[] array, int i10, long j10) {
        C19981l.m26525g(array, "array");
        int i11 = i10 - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            long j11 = array[i13];
            if (j11 < j10) {
                i12 = i13 + 1;
            } else {
                if (j11 <= j10) {
                    return i13;
                }
                i11 = i13 - 1;
            }
        }
        return ~i12;
    }
}
