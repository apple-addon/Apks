package F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f3552a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F.K f3553b = null;

    static {
            r0 = 2
            long[] r0 = new long[r0]
            r0 = {x0012: FILL_ARRAY_DATA , data: [-9187201950435737345, -1} // fill-array
            F.W.f3552a = r0
            F.K r0 = new F.K
            r1 = 0
            r0.<init>(r1)
            F.W.f3553b = r0
            return
    }

    public static final int a(int r1) {
            r0 = 7
            if (r1 != r0) goto L5
            r1 = 6
            return r1
        L5:
            int r0 = r1 / 8
            int r1 = r1 - r0
            return r1
    }

    public static final <K, V> F.K<K, V> b() {
            F.K r0 = new F.K
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    public static final int c(int r0) {
            if (r0 != 0) goto L4
            r0 = 6
            return r0
        L4:
            int r0 = r0 * 2
            int r0 = r0 + 1
            return r0
    }

    public static final int d(int r1) {
            if (r1 <= 0) goto La
            r0 = -1
            int r1 = java.lang.Integer.numberOfLeadingZeros(r1)
            int r1 = r0 >>> r1
            return r1
        La:
            r1 = 0
            return r1
    }

    public static final int e(int r2) {
            r0 = 7
            if (r2 != r0) goto L6
            r2 = 8
            return r2
        L6:
            r1 = 1
            int r2 = G3.f.a(r2, r1, r0, r2)
            return r2
    }
}
