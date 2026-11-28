package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@android.annotation.SuppressLint({"WrongConstant"})
public final class B implements p316p5.e, p316p5.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.TreeMap<java.lang.Integer, androidx.room.B> f33607h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.String f33608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f33609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f33610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String[] f33611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f33612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f33613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33614g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static androidx.room.B a(p316p5.a r5) {
                java.lang.String r0 = "supportSQLiteQuery"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = r5.f68095a
                java.lang.Object[] r1 = r5.f68096b
                if (r1 == 0) goto Ld
                int r1 = r1.length
                goto Le
            Ld:
                r1 = 0
            Le:
                java.lang.String r2 = "query"
                kotlin.jvm.internal.l.g(r0, r2)
                java.util.TreeMap<java.lang.Integer, androidx.room.B> r2 = androidx.room.B.f33607h
                monitor-enter(r2)
                java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L33
                java.util.Map$Entry r3 = r2.ceilingEntry(r3)     // Catch: java.lang.Throwable -> L33
                if (r3 == 0) goto L35
                java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Throwable -> L33
                r2.remove(r4)     // Catch: java.lang.Throwable -> L33
                java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L33
                androidx.room.B r3 = (androidx.room.B) r3     // Catch: java.lang.Throwable -> L33
                r3.f33608a = r0     // Catch: java.lang.Throwable -> L33
                r3.f33614g = r1     // Catch: java.lang.Throwable -> L33
                monitor-exit(r2)
                goto L41
            L33:
                r5 = move-exception
                goto L4c
            L35:
                kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L33
                monitor-exit(r2)
                androidx.room.B r3 = new androidx.room.B
                r3.<init>(r1)
                r3.f33608a = r0
                r3.f33614g = r1
            L41:
                androidx.room.A r0 = new androidx.room.A
                r0.<init>(r3)
                java.lang.Object[] r5 = r5.f68096b
                p316p5.a.C0798a.a(r0, r5)
                return r3
            L4c:
                monitor-exit(r2)
                throw r5
        }
    }

    static {
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            androidx.room.B.f33607h = r0
            return
    }

    public B(int r2) {
            r1 = this;
            r1.<init>()
            int r2 = r2 + 1
            int[] r0 = new int[r2]
            r1.f33613f = r0
            long[] r0 = new long[r2]
            r1.f33609b = r0
            double[] r0 = new double[r2]
            r1.f33610c = r0
            java.lang.String[] r0 = new java.lang.String[r2]
            r1.f33611d = r0
            byte[][] r2 = new byte[r2][]
            r1.f33612e = r2
            return
    }

    @Override // p316p5.d
    public final void A(int r3, byte[] r4) {
            r2 = this;
            int[] r0 = r2.f33613f
            r1 = 5
            r0[r3] = r1
            byte[][] r2 = r2.f33612e
            r2[r3] = r4
            return
    }

    @Override // p316p5.d
    public final void B(int r2) {
            r1 = this;
            int[] r1 = r1.f33613f
            r0 = 1
            r1[r2] = r0
            return
    }

    @Override // p316p5.e
    public final void a(p316p5.d r7) {
            r6 = this;
            int r0 = r6.f33614g
            r1 = 1
            if (r1 > r0) goto L53
            r2 = r1
        L6:
            int[] r3 = r6.f33613f
            r3 = r3[r2]
            if (r3 == r1) goto L4b
            r4 = 2
            if (r3 == r4) goto L43
            r4 = 3
            if (r3 == r4) goto L3b
            r4 = 4
            java.lang.String r5 = "Required value was null."
            if (r3 == r4) goto L2b
            r4 = 5
            if (r3 == r4) goto L1b
            goto L4e
        L1b:
            byte[][] r3 = r6.f33612e
            r3 = r3[r2]
            if (r3 == 0) goto L25
            r7.A(r2, r3)
            goto L4e
        L25:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r5)
            throw r6
        L2b:
            java.lang.String[] r3 = r6.f33611d
            r3 = r3[r2]
            if (r3 == 0) goto L35
            r7.b0(r2, r3)
            goto L4e
        L35:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            r6.<init>(r5)
            throw r6
        L3b:
            double[] r3 = r6.f33610c
            r3 = r3[r2]
            r7.f(r2, r3)
            goto L4e
        L43:
            long[] r3 = r6.f33609b
            r3 = r3[r2]
            r7.y(r2, r3)
            goto L4e
        L4b:
            r7.B(r2)
        L4e:
            if (r2 == r0) goto L53
            int r2 = r2 + 1
            goto L6
        L53:
            return
    }

    @Override // p316p5.e
    public final java.lang.String b() {
            r1 = this;
            java.lang.String r1 = r1.f33608a
            if (r1 == 0) goto L5
            return r1
        L5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r1.<init>(r0)
            throw r1
    }

    @Override // p316p5.d
    public final void b0(int r3, java.lang.String r4) {
            r2 = this;
            int[] r0 = r2.f33613f
            r1 = 4
            r0[r3] = r1
            java.lang.String[] r2 = r2.f33611d
            r2[r3] = r4
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r0 = this;
            return
    }

    @Override // p316p5.d
    public final void f(int r3, double r4) {
            r2 = this;
            int[] r0 = r2.f33613f
            r1 = 3
            r0[r3] = r1
            double[] r2 = r2.f33610c
            r2[r3] = r4
            return
    }

    @Override // p316p5.d
    public final void y(int r3, long r4) {
            r2 = this;
            int[] r0 = r2.f33613f
            r1 = 2
            r0[r3] = r1
            long[] r2 = r2.f33609b
            r2[r3] = r4
            return
    }
}
