package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X3.C2711e.a f25770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X3.o f25771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X3.o.a f25772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C3.T<p509z3.W> f25773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3.T<java.lang.Long> f25774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3.C1007z f25775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final X3.p f25776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f25777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f25778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f25779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p509z3.W f25780k;
    public long l;

    public y(X3.C2711e.a r3, X3.o r4, X3.p r5) {
            r2 = this;
            r2.<init>()
            r2.f25770a = r3
            r2.f25771b = r4
            r2.f25776g = r5
            X3.o$a r3 = new X3.o$a
            r3.<init>()
            r2.f25772c = r3
            C3.T r3 = new C3.T
            r3.<init>()
            r2.f25773d = r3
            C3.T r3 = new C3.T
            r3.<init>()
            r2.f25774e = r3
            C3.z r3 = new C3.z
            r3.<init>()
            r4 = 16
            int r5 = java.lang.Integer.bitCount(r4)
            r0 = 1
            if (r5 == r0) goto L33
            r4 = 15
            int r4 = java.lang.Integer.highestOneBit(r4)
            int r4 = r4 << r0
        L33:
            r5 = 0
            r3.f1835a = r5
            r1 = -1
            r3.f1836b = r1
            r3.f1837c = r5
            long[] r5 = new long[r4]
            r3.f1838d = r5
            int r4 = r4 - r0
            r3.f1839e = r4
            r2.f25775f = r3
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f25777h = r3
            z3.W r5 = p509z3.W.f86688d
            r2.f25780k = r5
            r2.f25778i = r3
            r2.f25779j = r3
            return
    }

    public final void a(long r24, long r26) throws I3.C1290k {
            r23 = this;
            r0 = r23
        L2:
            C3.z r1 = r0.f25775f
            int r2 = r1.f1837c
            if (r2 != 0) goto L9
            return
        L9:
            if (r2 == 0) goto L13c
            long[] r2 = r1.f1838d
            int r3 = r1.f1835a
            r5 = r2[r3]
            C3.T<java.lang.Long> r2 = r0.f25774e
            java.lang.Object r2 = r2.f(r5)
            java.lang.Long r2 = (java.lang.Long) r2
            r3 = 2
            X3.o r4 = r0.f25771b
            if (r2 == 0) goto L31
            long r7 = r2.longValue()
            long r9 = r0.l
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L31
            long r7 = r2.longValue()
            r0.l = r7
            r4.e(r3)
        L31:
            long r11 = r0.l
            X3.o$a r15 = r0.f25772c
            r2 = r4
            X3.o r4 = r0.f25771b
            r13 = 0
            r14 = 0
            r7 = r24
            r9 = r26
            int r4 = r4.a(r5, r7, r9, r11, r13, r14, r15)
            r7 = 4
            r8 = 5
            if (r4 == r8) goto L4f
            if (r4 == r7) goto L4f
            long r9 = r15.f25739a
            X3.p r11 = r0.f25776g
            r11.a(r5, r9)
        L4f:
            X3.e$a r9 = r0.f25770a
            r10 = 3
            r11 = 1
            X3.e r12 = r9.f25591b
            if (r4 == 0) goto L8c
            if (r4 == r11) goto L8c
            if (r4 == r3) goto L6f
            if (r4 == r10) goto L6f
            if (r4 == r7) goto L6c
            if (r4 != r8) goto L62
            return
        L62:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = java.lang.String.valueOf(r4)
            r0.<init>(r1)
            throw r0
        L6c:
            r0.f25778i = r5
            goto L2
        L6f:
            r0.f25778i = r5
            r1.a()
            java.util.concurrent.Executor r1 = r12.f25588i
            A3.b r2 = new A3.b
            r3 = 3
            r2.<init>(r9, r3)
            r1.execute(r2)
            java.util.ArrayDeque r1 = r12.f25583d
            java.lang.Object r1 = r1.remove()
            X3.J$b r1 = (X3.J.b) r1
            r1.b()
            goto L2
        L8c:
            r0.f25778i = r5
            r3 = 0
            if (r4 != 0) goto L93
            r4 = r11
            goto L94
        L93:
            r4 = r3
        L94:
            long r5 = r1.a()
            C3.T<z3.W> r1 = r0.f25773d
            java.lang.Object r1 = r1.f(r5)
            z3.W r1 = (p509z3.W) r1
            if (r1 == 0) goto Ldb
            z3.W r7 = p509z3.W.f86688d
            boolean r7 = r1.equals(r7)
            if (r7 != 0) goto Ldb
            z3.W r7 = r0.f25780k
            boolean r7 = r1.equals(r7)
            if (r7 != 0) goto Ldb
            r0.f25780k = r1
            z3.r$a r7 = new z3.r$a
            r7.<init>()
            int r8 = r1.f86692a
            r7.f86966u = r8
            int r8 = r1.f86693b
            r7.f86967v = r8
            java.lang.String r8 = "video/raw"
            java.lang.String r8 = p509z3.A.n(r8)
            r7.f86959n = r8
            z3.r r8 = new z3.r
            r8.<init>(r7)
            r9.f25590a = r8
            java.util.concurrent.Executor r7 = r12.f25588i
            J4.P1 r8 = new J4.P1
            r13 = 2
            r8.<init>(r9, r13, r1)
            r7.execute(r8)
        Ldb:
            if (r4 == 0) goto Le4
            long r7 = java.lang.System.nanoTime()
        Le1:
            r19 = r7
            goto Le7
        Le4:
            long r7 = r15.f25740b
            goto Le1
        Le7:
            int r1 = r2.f25729e
            if (r1 == r10) goto Lec
            goto Led
        Lec:
            r11 = r3
        Led:
            r2.f25729e = r10
            C3.Q r1 = r2.l
            r1.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r3 = C3.d0.N(r3)
            r2.f25731g = r3
            if (r11 == 0) goto L10f
            android.view.Surface r1 = r12.f25584e
            if (r1 == 0) goto L10f
            java.util.concurrent.Executor r1 = r12.f25588i
            A3.a r2 = new A3.a
            r3 = 2
            r2.<init>(r9, r3)
            r1.execute(r2)
        L10f:
            z3.r r1 = r9.f25590a
            if (r1 != 0) goto L120
            z3.r$a r1 = new z3.r$a
            r1.<init>()
            z3.r r2 = new z3.r
            r2.<init>(r1)
            r21 = r2
            goto L122
        L120:
            r21 = r1
        L122:
            X3.n r1 = r12.f25589j
            r22 = 0
            r16 = r1
            r17 = r5
            r16.a(r17, r19, r21, r22)
            r7 = r19
            java.util.ArrayDeque r1 = r12.f25583d
            java.lang.Object r1 = r1.remove()
            X3.J$b r1 = (X3.J.b) r1
            r1.a(r7)
            goto L2
        L13c:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }
}
