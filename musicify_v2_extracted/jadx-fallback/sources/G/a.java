package G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f4525a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f4526b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Object[] f4527c = null;

    static {
            r0 = 0
            int[] r1 = new int[r0]
            G.a.f4525a = r1
            long[] r1 = new long[r0]
            G.a.f4526b = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            G.a.f4527c = r0
            return
    }

    public static final int a(int r3, int r4, int[] r5) {
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r5, r0)
            int r3 = r3 + (-1)
            r0 = 0
        L8:
            if (r0 > r3) goto L1b
            int r1 = r0 + r3
            int r1 = r1 >>> 1
            r2 = r5[r1]
            if (r2 >= r4) goto L15
            int r0 = r1 + 1
            goto L8
        L15:
            if (r2 <= r4) goto L1a
            int r3 = r1 + (-1)
            goto L8
        L1a:
            return r1
        L1b:
            int r3 = ~r0
            return r3
    }

    public static final int b(long[] r4, int r5, long r6) {
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r4, r0)
            int r5 = r5 + (-1)
            r0 = 0
        L8:
            if (r0 > r5) goto L1d
            int r1 = r0 + r5
            int r1 = r1 >>> 1
            r2 = r4[r1]
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 >= 0) goto L17
            int r0 = r1 + 1
            goto L8
        L17:
            if (r2 <= 0) goto L1c
            int r5 = r1 + (-1)
            goto L8
        L1c:
            return r1
        L1d:
            int r4 = ~r0
            return r4
    }
}
