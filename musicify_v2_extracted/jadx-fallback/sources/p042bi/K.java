package p042bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K<T> extends p042bi.AbstractC3139c<T> implements java.util.RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f36220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36223d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p042bi.AbstractC3138b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p042bi.K<T> f36226e;

        public a(p042bi.K<T> r2) {
                r1 = this;
                r1.<init>()
                r1.f36226e = r2
                int r0 = r2.f36223d
                r1.f36224c = r0
                int r2 = r2.f36222c
                r1.f36225d = r2
                return
        }

        @Override // p042bi.AbstractC3138b
        public final void a() {
                r4 = this;
                int r0 = r4.f36224c
                if (r0 != 0) goto L8
                r0 = 2
                r4.f36235a = r0
                return
            L8:
                bi.K<T> r1 = r4.f36226e
                java.lang.Object[] r2 = r1.f36220a
                int r3 = r4.f36225d
                r2 = r2[r3]
                r4.f36236b = r2
                r2 = 1
                r4.f36235a = r2
                int r3 = r3 + r2
                int r1 = r1.f36221b
                int r3 = r3 % r1
                r4.f36225d = r3
                int r0 = r0 + (-1)
                r4.f36224c = r0
                return
        }
    }

    public K(int r2, java.lang.Object[] r3) {
            r1 = this;
            r1.<init>()
            r1.f36220a = r3
            if (r2 < 0) goto L2a
            int r0 = r3.length
            if (r2 > r0) goto L10
            int r3 = r3.length
            r1.f36221b = r3
            r1.f36223d = r2
            return
        L10:
            java.lang.String r1 = "ring buffer filled size: "
            java.lang.String r0 = " cannot be larger than the buffer size: "
            java.lang.StringBuilder r1 = J3.C1334e.c(r2, r1, r0)
            int r2 = r3.length
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L2a:
            java.lang.String r1 = "ring buffer filled size should not be negative but it is "
            java.lang.String r1 = F9.c.a(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            int r0 = r0.f36223d
            return r0
    }

    public final void e(int r6) {
            r5 = this;
            if (r6 < 0) goto L42
            int r0 = r5.f36223d
            if (r6 > r0) goto L27
            if (r6 <= 0) goto L26
            int r0 = r5.f36222c
            int r1 = r0 + r6
            int r2 = r5.f36221b
            int r1 = r1 % r2
            java.lang.Object[] r3 = r5.f36220a
            r4 = 0
            if (r0 <= r1) goto L1c
            java.util.Arrays.fill(r3, r0, r2, r4)
            r0 = 0
            java.util.Arrays.fill(r3, r0, r1, r4)
            goto L1f
        L1c:
            java.util.Arrays.fill(r3, r0, r1, r4)
        L1f:
            r5.f36222c = r1
            int r0 = r5.f36223d
            int r0 = r0 - r6
            r5.f36223d = r0
        L26:
            return
        L27:
            java.lang.String r0 = "n shouldn't be greater than the buffer size: n = "
            java.lang.String r1 = ", size = "
            java.lang.StringBuilder r6 = J3.C1334e.c(r6, r0, r1)
            int r5 = r5.f36223d
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L42:
            java.lang.String r5 = "n shouldn't be negative but it is "
            java.lang.String r5 = F9.c.a(r6, r5)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    @Override // java.util.List
    public final T get(int r4) {
            r3 = this;
            int r0 = r3.d()
            if (r4 < 0) goto L13
            if (r4 >= r0) goto L13
            int r0 = r3.f36222c
            int r0 = r0 + r4
            int r4 = r3.f36221b
            int r0 = r0 % r4
            java.lang.Object[] r3 = r3.f36220a
            r3 = r3[r0]
            return r3
        L13:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = J3.r.d(r4, r0, r1, r2)
            r3.<init>(r4)
            throw r3
    }

    @Override // p042bi.AbstractC3139c, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator<T> iterator() {
            r1 = this;
            bi.K$a r0 = new bi.K$a
            r0.<init>(r1)
            return r0
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final java.lang.Object[] toArray() {
            r1 = this;
            int r0 = r1.d()
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r1 = r1.toArray(r0)
            return r1
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] r7) {
            r6 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = r7.length
            int r1 = r6.f36223d
            if (r0 >= r1) goto L13
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r1)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r7, r0)
        L13:
            int r0 = r6.f36223d
            int r1 = r6.f36222c
            r2 = 0
            r3 = r2
        L19:
            java.lang.Object[] r4 = r6.f36220a
            if (r3 >= r0) goto L2a
            int r5 = r6.f36221b
            if (r1 >= r5) goto L2a
            r4 = r4[r1]
            r7[r3] = r4
            int r3 = r3 + 1
            int r1 = r1 + 1
            goto L19
        L2a:
            if (r3 >= r0) goto L35
            r6 = r4[r2]
            r7[r3] = r6
            int r3 = r3 + 1
            int r2 = r2 + 1
            goto L2a
        L35:
            int r6 = r7.length
            if (r0 >= r6) goto L3b
            r6 = 0
            r7[r0] = r6
        L3b:
            return r7
    }
}
