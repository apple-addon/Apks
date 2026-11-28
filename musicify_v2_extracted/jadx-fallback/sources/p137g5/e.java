package p137g5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements p295o5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p316p5.b f58619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f58620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f58621c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p137g5.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int[] f58622d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long[] f58623e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double[] f58624f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String[] f58625g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public byte[][] f58626h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public android.database.Cursor f58627j;

        /* JADX INFO: renamed from: g5.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0692a implements p316p5.e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ g5.e.a f58628a;

            public C0692a(g5.e.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f58628a = r1
                    return
            }

            @Override // p316p5.e
            public final void a(p316p5.d r6) {
                    r5 = this;
                    g5.e$a r5 = r5.f58628a
                    int[] r0 = r5.f58622d
                    int r0 = r0.length
                    r1 = 1
                    r2 = r1
                L7:
                    if (r2 >= r0) goto L48
                    int[] r3 = r5.f58622d
                    r3 = r3[r2]
                    if (r3 == r1) goto L3e
                    r4 = 2
                    if (r3 == r4) goto L36
                    r4 = 3
                    if (r3 == r4) goto L2b
                    r4 = 4
                    if (r3 == r4) goto L20
                    r4 = 5
                    if (r3 == r4) goto L1c
                    goto L45
                L1c:
                    r6.B(r2)
                    goto L45
                L20:
                    byte[][] r3 = r5.f58626h
                    r3 = r3[r2]
                    kotlin.jvm.internal.l.d(r3)
                    r6.A(r2, r3)
                    goto L45
                L2b:
                    java.lang.String[] r3 = r5.f58625g
                    r3 = r3[r2]
                    kotlin.jvm.internal.l.d(r3)
                    r6.b0(r2, r3)
                    goto L45
                L36:
                    double[] r3 = r5.f58624f
                    r3 = r3[r2]
                    r6.f(r2, r3)
                    goto L45
                L3e:
                    long[] r3 = r5.f58623e
                    r3 = r3[r2]
                    r6.y(r2, r3)
                L45:
                    int r2 = r2 + 1
                    goto L7
                L48:
                    return
            }

            @Override // p316p5.e
            public final java.lang.String b() {
                    r0 = this;
                    g5.e$a r0 = r0.f58628a
                    java.lang.String r0 = r0.f58620b
                    return r0
            }
        }

        public static void h(android.database.Cursor r0, int r1) {
                if (r1 < 0) goto L9
                int r0 = r0.getColumnCount()
                if (r1 >= r0) goto L9
                return
            L9:
                r0 = 25
                java.lang.String r1 = "column index out of range"
                H1.a.o(r0, r1)
                r0 = 0
                throw r0
        }

        @Override // p295o5.c
        public final void A(int r3, byte[] r4) {
                r2 = this;
                r2.a()
                r0 = 4
                r2.b(r0, r3)
                int[] r1 = r2.f58622d
                r1[r3] = r0
                byte[][] r2 = r2.f58626h
                r2[r3] = r4
                return
        }

        @Override // p295o5.c
        public final void B(int r2) {
                r1 = this;
                r1.a()
                r0 = 5
                r1.b(r0, r2)
                int[] r1 = r1.f58622d
                r1[r2] = r0
                return
        }

        @Override // p295o5.c
        public final boolean H0() {
                r1 = this;
                r1.a()
                r1.c()
                android.database.Cursor r1 = r1.f58627j
                if (r1 == 0) goto Lf
                boolean r1 = r1.moveToNext()
                return r1
            Lf:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Required value was null."
                r1.<init>(r0)
                throw r1
        }

        @Override // p295o5.c
        public final void J(int r3, java.lang.String r4) {
                r2 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r4, r0)
                r2.a()
                r0 = 3
                r2.b(r0, r3)
                int[] r1 = r2.f58622d
                r1[r3] = r0
                java.lang.String[] r2 = r2.f58625g
                r2[r3] = r4
                return
        }

        @Override // p295o5.c
        public final boolean N(int r1) {
                r0 = this;
                r0.a()
                android.database.Cursor r0 = r0.i()
                h(r0, r1)
                boolean r0 = r0.isNull(r1)
                return r0
        }

        @Override // p295o5.c
        public final int R() {
                r0 = this;
                r0.a()
                r0.c()
                android.database.Cursor r0 = r0.f58627j
                if (r0 == 0) goto Lf
                int r0 = r0.getColumnCount()
                return r0
            Lf:
                r0 = 0
                return r0
        }

        public final void b(int r5, int r6) {
                r4 = this;
                r0 = 1
                int r6 = r6 + r0
                int[] r1 = r4.f58622d
                int r2 = r1.length
                java.lang.String r3 = "copyOf(...)"
                if (r2 >= r6) goto L12
                int[] r1 = java.util.Arrays.copyOf(r1, r6)
                kotlin.jvm.internal.l.f(r1, r3)
                r4.f58622d = r1
            L12:
                if (r5 == r0) goto L4f
                r0 = 2
                if (r5 == r0) goto L40
                r0 = 3
                if (r5 == r0) goto L2f
                r0 = 4
                if (r5 == r0) goto L1e
                goto L5d
            L1e:
                byte[][] r5 = r4.f58626h
                int r0 = r5.length
                if (r0 >= r6) goto L5d
                java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)
                kotlin.jvm.internal.l.f(r5, r3)
                byte[][] r5 = (byte[][]) r5
                r4.f58626h = r5
                return
            L2f:
                java.lang.String[] r5 = r4.f58625g
                int r0 = r5.length
                if (r0 >= r6) goto L5d
                java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r6)
                kotlin.jvm.internal.l.f(r5, r3)
                java.lang.String[] r5 = (java.lang.String[]) r5
                r4.f58625g = r5
                return
            L40:
                double[] r5 = r4.f58624f
                int r0 = r5.length
                if (r0 >= r6) goto L5d
                double[] r5 = java.util.Arrays.copyOf(r5, r6)
                kotlin.jvm.internal.l.f(r5, r3)
                r4.f58624f = r5
                return
            L4f:
                long[] r5 = r4.f58623e
                int r0 = r5.length
                if (r0 >= r6) goto L5d
                long[] r5 = java.util.Arrays.copyOf(r5, r6)
                kotlin.jvm.internal.l.f(r5, r3)
                r4.f58623e = r5
            L5d:
                return
        }

        public final void c() {
                r2 = this;
                android.database.Cursor r0 = r2.f58627j
                if (r0 != 0) goto L11
                g5.e$a$a r0 = new g5.e$a$a
                r0.<init>(r2)
                p5.b r1 = r2.f58619a
                android.database.Cursor r0 = r1.B0(r0)
                r2.f58627j = r0
            L11:
                return
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
                r2 = this;
                boolean r0 = r2.f58621c
                if (r0 != 0) goto L1f
                r2.a()
                r0 = 0
                int[] r1 = new int[r0]
                r2.f58622d = r1
                long[] r1 = new long[r0]
                r2.f58623e = r1
                double[] r1 = new double[r0]
                r2.f58624f = r1
                java.lang.String[] r1 = new java.lang.String[r0]
                r2.f58625g = r1
                byte[][] r0 = new byte[r0][]
                r2.f58626h = r0
                r2.reset()
            L1f:
                r0 = 1
                r2.f58621c = r0
                return
        }

        @Override // p295o5.c
        public final void f(int r3, double r4) {
                r2 = this;
                r2.a()
                r0 = 2
                r2.b(r0, r3)
                int[] r1 = r2.f58622d
                r1[r3] = r0
                double[] r2 = r2.f58624f
                r2[r3] = r4
                return
        }

        public final android.database.Cursor i() {
                r1 = this;
                android.database.Cursor r1 = r1.f58627j
                if (r1 == 0) goto L5
                return r1
            L5:
                r1 = 21
                java.lang.String r0 = "no row"
                H1.a.o(r1, r0)
                r1 = 0
                throw r1
        }

        @Override // p295o5.c
        public final byte[] i0(int r1) {
                r0 = this;
                r0.a()
                android.database.Cursor r0 = r0.i()
                h(r0, r1)
                byte[] r0 = r0.getBlob(r1)
                java.lang.String r1 = "getBlob(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
        }

        @Override // p295o5.c
        public final long n0(int r1) {
                r0 = this;
                r0.a()
                android.database.Cursor r0 = r0.i()
                h(r0, r1)
                long r0 = r0.getLong(r1)
                return r0
        }

        @Override // p295o5.c
        public final void reset() {
                r1 = this;
                r1.a()
                android.database.Cursor r0 = r1.f58627j
                if (r0 == 0) goto La
                r0.close()
            La:
                r0 = 0
                r1.f58627j = r0
                return
        }

        @Override // p295o5.c
        public final java.lang.String s0(int r1) {
                r0 = this;
                r0.a()
                r0.c()
                android.database.Cursor r0 = r0.f58627j
                if (r0 == 0) goto L17
                h(r0, r1)
                java.lang.String r0 = r0.getColumnName(r1)
                java.lang.String r1 = "getColumnName(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
            L17:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Required value was null."
                r0.<init>(r1)
                throw r0
        }

        @Override // p295o5.c
        public final void y(int r3, long r4) {
                r2 = this;
                r2.a()
                r0 = 1
                r2.b(r0, r3)
                int[] r1 = r2.f58622d
                r1[r3] = r0
                long[] r2 = r2.f58623e
                r2[r3] = r4
                return
        }

        @Override // p295o5.c
        public final java.lang.String y0(int r1) {
                r0 = this;
                r0.a()
                android.database.Cursor r0 = r0.i()
                h(r0, r1)
                java.lang.String r0 = r0.getString(r1)
                java.lang.String r1 = "getString(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p137g5.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p316p5.f f58629d;

        public b(p316p5.b r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "db"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "sql"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>(r2, r3)
                p5.f r2 = r2.g0(r3)
                r1.f58629d = r2
                return
        }

        @Override // p295o5.c
        public final void A(int r1, byte[] r2) {
                r0 = this;
                r0.a()
                p5.f r0 = r0.f58629d
                r0.A(r1, r2)
                return
        }

        @Override // p295o5.c
        public final void B(int r1) {
                r0 = this;
                r0.a()
                p5.f r0 = r0.f58629d
                r0.B(r1)
                return
        }

        @Override // p295o5.c
        public final boolean H0() {
                r0 = this;
                r0.a()
                p5.f r0 = r0.f58629d
                r0.d()
                r0 = 0
                return r0
        }

        @Override // p295o5.c
        public final void J(int r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.a()
                p5.f r1 = r1.f58629d
                r1.b0(r2, r3)
                return
        }

        @Override // p295o5.c
        public final boolean N(int r1) {
                r0 = this;
                r0.a()
                r0 = 21
                java.lang.String r1 = "no row"
                H1.a.o(r0, r1)
                r0 = 0
                throw r0
        }

        @Override // p295o5.c
        public final int R() {
                r0 = this;
                r0.a()
                r0 = 0
                return r0
        }

        @Override // java.lang.AutoCloseable
        public final void close() {
                r1 = this;
                p5.f r0 = r1.f58629d
                r0.close()
                r0 = 1
                r1.f58621c = r0
                return
        }

        @Override // p295o5.c
        public final void f(int r1, double r2) {
                r0 = this;
                r0.a()
                p5.f r0 = r0.f58629d
                r0.f(r1, r2)
                return
        }

        @Override // p295o5.c
        public final byte[] i0(int r1) {
                r0 = this;
                r0.a()
                r0 = 21
                java.lang.String r1 = "no row"
                H1.a.o(r0, r1)
                r0 = 0
                throw r0
        }

        @Override // p295o5.c
        public final long n0(int r1) {
                r0 = this;
                r0.a()
                r0 = 21
                java.lang.String r1 = "no row"
                H1.a.o(r0, r1)
                r0 = 0
                throw r0
        }

        @Override // p295o5.c
        public final void reset() {
                r0 = this;
                return
        }

        @Override // p295o5.c
        public final java.lang.String s0(int r1) {
                r0 = this;
                r0.a()
                r0 = 21
                java.lang.String r1 = "no row"
                H1.a.o(r0, r1)
                r0 = 0
                throw r0
        }

        @Override // p295o5.c
        public final void y(int r1, long r2) {
                r0 = this;
                r0.a()
                p5.f r0 = r0.f58629d
                r0.y(r1, r2)
                return
        }

        @Override // p295o5.c
        public final java.lang.String y0(int r1) {
                r0 = this;
                r0.a()
                r0 = 21
                java.lang.String r1 = "no row"
                H1.a.o(r0, r1)
                r0 = 0
                throw r0
        }
    }

    public e(p316p5.b r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f58619a = r1
            r0.f58620b = r2
            return
    }

    public final void a() {
            r1 = this;
            boolean r1 = r1.f58621c
            if (r1 != 0) goto L5
            return
        L5:
            r1 = 21
            java.lang.String r0 = "statement is closed"
            H1.a.o(r1, r0)
            r1 = 0
            throw r1
    }
}
