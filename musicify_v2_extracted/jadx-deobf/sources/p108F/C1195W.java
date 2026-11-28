package p108F;

import p133G3.C1491f;

/* JADX INFO: renamed from: F.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1195W {

    /* JADX INFO: renamed from: a */
    public static final long[] f3562a = {-9187201950435737345L, -1};

    /* JADX INFO: renamed from: b */
    public static final C1184K f3563b = new C1184K(0);

    /* JADX INFO: renamed from: a */
    public static final int m2075a(int i10) {
        if (i10 == 7) {
            return 6;
        }
        return i10 - (i10 / 8);
    }

    /* JADX INFO: renamed from: b */
    public static final <K, V> C1184K<K, V> m2076b() {
        return new C1184K<>((Object) null);
    }

    /* JADX INFO: renamed from: c */
    public static final int m2077c(int i10) {
        if (i10 == 0) {
            return 6;
        }
        return (i10 * 2) + 1;
    }

    /* JADX INFO: renamed from: d */
    public static final int m2078d(int i10) {
        if (i10 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static final int m2079e(int i10) {
        if (i10 == 7) {
            return 8;
        }
        return C1491f.m2560a(i10, 1, 7, i10);
    }
}
