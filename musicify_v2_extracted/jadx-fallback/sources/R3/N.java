package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N implements R3.InterfaceC1870u, V3.j.a<R3.N.b> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f16657H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F3.n f16658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f.a f16659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F3.C f16660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V3.i f16661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final R3.z.a f16662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final R3.T f16663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList<R3.N.a> f16664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f16665h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V3.j f16666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p509z3.r f16667k;
    public final boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f16668x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public byte[] f16669y;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements R3.J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16670a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f16671b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ R3.N f16672c;

        public a(R3.N r1) {
                r0 = this;
                r0.<init>()
                r0.f16672c = r1
                return
        }

        @Override // R3.J
        public final int a(I3.C1281b0 r10, H3.f r11, int r12) {
                r9 = this;
                r9.b()
                R3.N r0 = r9.f16672c
                boolean r1 = r0.f16668x
                r2 = 2
                if (r1 == 0) goto L10
                byte[] r3 = r0.f16669y
                if (r3 != 0) goto L10
                r9.f16670a = r2
            L10:
                int r3 = r9.f16670a
                r4 = -4
                if (r3 != r2) goto L1a
                r9 = 4
                r11.a(r9)
                return r4
            L1a:
                r5 = r12 & 2
                r6 = 1
                if (r5 != 0) goto L4c
                if (r3 != 0) goto L22
                goto L4c
            L22:
                if (r1 != 0) goto L26
                r9 = -3
                return r9
            L26:
                byte[] r10 = r0.f16669y
                r10.getClass()
                r11.a(r6)
                r7 = 0
                r11.f6070f = r7
                r10 = r12 & 4
                if (r10 != 0) goto L45
                int r10 = r0.f16657H
                r11.o(r10)
                java.nio.ByteBuffer r10 = r11.f6068d
                byte[] r11 = r0.f16669y
                r1 = 0
                int r0 = r0.f16657H
                r10.put(r11, r1, r0)
            L45:
                r10 = r12 & 1
                if (r10 != 0) goto L4b
                r9.f16670a = r2
            L4b:
                return r4
            L4c:
                z3.r r11 = r0.f16667k
                r10.f7018b = r11
                r9.f16670a = r6
                r9 = -5
                return r9
        }

        public final void b() {
                r13 = this;
                boolean r0 = r13.f16671b
                if (r0 != 0) goto L31
                R3.N r0 = r13.f16672c
                R3.z$a r1 = r0.f16662e
                z3.r r2 = r0.f16667k
                java.lang.String r2 = r2.f86915o
                int r5 = p509z3.A.h(r2)
                R3.t r3 = new R3.t
                r6 = 0
                long r9 = C3.d0.e0(r6)
                r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r4 = 1
                z3.r r6 = r0.f16667k
                r7 = 0
                r8 = 0
                r3.<init>(r4, r5, r6, r7, r8, r9, r11)
                J4.X0 r0 = new J4.X0
                r2 = 1
                r0.<init>(r1, r2, r3)
                r1.a(r0)
                r0 = 1
                r13.f16671b = r0
            L31:
                return
        }

        @Override // R3.J
        public final boolean isReady() {
                r0 = this;
                R3.N r0 = r0.f16672c
                boolean r0 = r0.f16668x
                return r0
        }

        @Override // R3.J
        public final void maybeThrowError() throws java.io.IOException {
                r2 = this;
                R3.N r2 = r2.f16672c
                boolean r0 = r2.l
                if (r0 != 0) goto L1d
                V3.j r2 = r2.f16666j
                java.io.IOException r0 = r2.f23422c
                if (r0 != 0) goto L1c
                V3.j$c<? extends V3.j$d> r2 = r2.f23421b
                if (r2 == 0) goto L1d
                java.io.IOException r0 = r2.f23429e
                if (r0 == 0) goto L1d
                int r1 = r2.f23430f
                int r2 = r2.f23425a
                if (r1 > r2) goto L1b
                goto L1d
            L1b:
                throw r0
            L1c:
                throw r0
            L1d:
                return
        }

        @Override // R3.J
        public final int skipData(long r3) {
                r2 = this;
                r2.b()
                r0 = 0
                int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r3 <= 0) goto L12
                int r3 = r2.f16670a
                r4 = 2
                if (r3 == r4) goto L12
                r2.f16670a = r4
                r2 = 1
                return r2
            L12:
                r2 = 0
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements V3.j.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final F3.n f16673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F3.A f16674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f16675c;

        public b(F3.f r2, F3.n r3) {
                r1 = this;
                r1.<init>()
                java.util.concurrent.atomic.AtomicLong r0 = R3.C1867q.f16792g
                r0.getAndIncrement()
                r1.f16673a = r3
                F3.A r3 = new F3.A
                r3.<init>(r2)
                r1.f16674b = r3
                return
        }

        @Override // V3.j.d
        public final void cancelLoad() {
                r0 = this;
                return
        }

        @Override // V3.j.d
        public final void load() throws java.io.IOException {
                r4 = this;
                r0 = 0
                F3.A r2 = r4.f16674b
                r2.f3705b = r0
                F3.n r0 = r4.f16673a     // Catch: java.lang.Throwable -> L1d
                r2.b(r0)     // Catch: java.lang.Throwable -> L1d
                r0 = 0
            Lc:
                r1 = -1
                if (r0 == r1) goto L34
                long r0 = r2.f3705b     // Catch: java.lang.Throwable -> L1d
                int r0 = (int) r0     // Catch: java.lang.Throwable -> L1d
                byte[] r1 = r4.f16675c     // Catch: java.lang.Throwable -> L1d
                if (r1 != 0) goto L1f
                r1 = 1024(0x400, float:1.435E-42)
                byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L1d
                r4.f16675c = r1     // Catch: java.lang.Throwable -> L1d
                goto L2b
            L1d:
                r4 = move-exception
                goto L38
            L1f:
                int r3 = r1.length     // Catch: java.lang.Throwable -> L1d
                if (r0 != r3) goto L2b
                int r3 = r1.length     // Catch: java.lang.Throwable -> L1d
                int r3 = r3 * 2
                byte[] r1 = java.util.Arrays.copyOf(r1, r3)     // Catch: java.lang.Throwable -> L1d
                r4.f16675c = r1     // Catch: java.lang.Throwable -> L1d
            L2b:
                byte[] r1 = r4.f16675c     // Catch: java.lang.Throwable -> L1d
                int r3 = r1.length     // Catch: java.lang.Throwable -> L1d
                int r3 = r3 - r0
                int r0 = r2.read(r1, r0, r3)     // Catch: java.lang.Throwable -> L1d
                goto Lc
            L34:
                F3.m.z(r2)
                return
            L38:
                F3.m.z(r2)
                throw r4
        }
    }

    public N(F3.n r1, F3.f.a r2, F3.C r3, p509z3.r r4, long r5, V3.i r7, R3.z.a r8, boolean r9, W3.a r10) {
            r0 = this;
            r0.<init>()
            r0.f16658a = r1
            r0.f16659b = r2
            r0.f16660c = r3
            r0.f16667k = r4
            r0.f16665h = r5
            r0.f16661d = r7
            r0.f16662e = r8
            r0.l = r9
            R3.T r1 = new R3.T
            z3.N r2 = new z3.N
            z3.r[] r3 = new p509z3.r[]{r4}
            java.lang.String r4 = ""
            r2.<init>(r4, r3)
            z3.N[] r2 = new p509z3.N[]{r2}
            r1.<init>(r2)
            r0.f16663f = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f16664g = r1
            if (r10 == 0) goto L38
            V3.j r1 = new V3.j
            r1.<init>(r10)
            goto L3f
        L38:
            V3.j r1 = new V3.j
            java.lang.String r2 = "SingleSampleMediaPeriod"
            r1.<init>(r2)
        L3f:
            r0.f16666j = r1
            return
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f r4) {
            r3 = this;
            boolean r4 = r3.f16668x
            if (r4 != 0) goto L30
            V3.j r4 = r3.f16666j
            boolean r0 = r4.b()
            if (r0 != 0) goto L30
            java.io.IOException r0 = r4.f23422c
            if (r0 == 0) goto L11
            goto L30
        L11:
            F3.f$a r0 = r3.f16659b
            F3.f r0 = r0.createDataSource()
            F3.C r1 = r3.f16660c
            if (r1 == 0) goto L1e
            r0.a(r1)
        L1e:
            R3.N$b r1 = new R3.N$b
            F3.n r2 = r3.f16658a
            r1.<init>(r0, r2)
            V3.i r0 = r3.f16661d
            r2 = 1
            int r0 = r0.getMinimumLoadableRetryCount(r2)
            r4.d(r1, r3, r0)
            return r2
        L30:
            r3 = 0
            return r3
    }

    @Override // V3.j.a
    public final void c(V3.j.d r13, long r14, long r16, boolean r18) {
            r12 = this;
            R3.N$b r13 = (R3.N.b) r13
            F3.A r0 = r13.f16674b
            R3.q r1 = new R3.q
            android.net.Uri r3 = r0.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r0.f3707d
            long r9 = r0.f3705b
            F3.n r2 = r13.f16673a
            r5 = r14
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r7, r9)
            V3.i r13 = r12.f16661d
            r13.getClass()
            r2 = r1
            R3.z$a r1 = r12.f16662e
            r8 = 0
            long r10 = r12.f16665h
            r3 = 1
            r4 = -1
            r5 = 0
            r6 = 0
            r7 = 0
            r1.b(r2, r3, r4, r5, r6, r7, r8, r10)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void d(R3.InterfaceC1870u.a r1, long r2) {
            r0 = this;
            r1.b(r0)
            return
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long r1, boolean r3) {
            r0 = this;
            return
    }

    @Override // V3.j.a
    public final void e(V3.j.d r17, long r18, long r20, int r22) {
            r16 = this;
            r0 = r16
            r1 = r17
            R3.N$b r1 = (R3.N.b) r1
            F3.A r2 = r1.f16674b
            if (r22 != 0) goto L15
            R3.q r2 = new R3.q
            F3.n r1 = r1.f16673a
            r7 = r18
            r2.<init>(r1, r7)
            r5 = r2
            goto L27
        L15:
            r7 = r18
            R3.q r3 = new R3.q
            android.net.Uri r5 = r2.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r6 = r2.f3707d
            long r11 = r2.f3705b
            F3.n r4 = r1.f16673a
            r9 = r20
            r3.<init>(r4, r5, r6, r7, r9, r11)
            r5 = r3
        L27:
            R3.z$a r4 = r0.f16662e
            r11 = 0
            long r13 = r0.f16665h
            r6 = 1
            r7 = -1
            z3.r r8 = r0.f16667k
            r9 = 0
            r10 = 0
            r15 = r22
            r4.e(r5, r6, r7, r8, r9, r10, r11, r13, r15)
            return
    }

    @Override // V3.j.a
    public final void f(V3.j.d r13, long r14, long r16) {
            r12 = this;
            R3.N$b r13 = (R3.N.b) r13
            F3.A r0 = r13.f16674b
            long r0 = r0.f3705b
            int r0 = (int) r0
            r12.f16657H = r0
            byte[] r0 = r13.f16675c
            r0.getClass()
            r12.f16669y = r0
            r0 = 1
            r12.f16668x = r0
            R3.q r1 = new R3.q
            F3.A r0 = r13.f16674b
            android.net.Uri r3 = r0.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r4 = r0.f3707d
            int r0 = r12.f16657H
            long r9 = (long) r0
            F3.n r2 = r13.f16673a
            r5 = r14
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r7, r9)
            V3.i r13 = r12.f16661d
            r13.getClass()
            r2 = r1
            R3.z$a r1 = r12.f16662e
            r8 = 0
            long r10 = r12.f16665h
            r3 = 1
            r4 = -1
            z3.r r5 = r12.f16667k
            r6 = 0
            r7 = 0
            r1.c(r2, r3, r4, r5, r6, r7, r8, r10)
            return
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] r5, boolean[] r6, R3.J[] r7, boolean[] r8, long r9) {
            r4 = this;
            r0 = 0
        L1:
            int r1 = r5.length
            if (r0 >= r1) goto L30
            r1 = r7[r0]
            java.util.ArrayList<R3.N$a> r2 = r4.f16664g
            if (r1 == 0) goto L18
            r3 = r5[r0]
            if (r3 == 0) goto L12
            boolean r3 = r6[r0]
            if (r3 != 0) goto L18
        L12:
            r2.remove(r1)
            r1 = 0
            r7[r0] = r1
        L18:
            r1 = r7[r0]
            if (r1 != 0) goto L2d
            r1 = r5[r0]
            if (r1 == 0) goto L2d
            R3.N$a r1 = new R3.N$a
            r1.<init>(r4)
            r2.add(r1)
            r7[r0] = r1
            r1 = 1
            r8[r0] = r1
        L2d:
            int r0 = r0 + 1
            goto L1
        L30:
            return r9
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
            r2 = this;
            boolean r2 = r2.f16668x
            if (r2 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
            r2 = this;
            boolean r0 = r2.f16668x
            if (r0 != 0) goto L10
            V3.j r2 = r2.f16666j
            boolean r2 = r2.b()
            if (r2 == 0) goto Ld
            goto L10
        Ld:
            r0 = 0
            return r0
        L10:
            r0 = -9223372036854775808
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final R3.T getTrackGroups() {
            r0 = this;
            R3.T r0 = r0.f16663f
            return r0
    }

    @Override // R3.InterfaceC1870u
    public final long i(long r1, I3.A0 r3) {
            r0 = this;
            return r1
    }

    @Override // R3.K
    public final boolean isLoading() {
            r0 = this;
            V3.j r0 = r0.f16666j
            boolean r0 = r0.b()
            return r0
    }

    @Override // V3.j.a
    public final V3.j.b j(V3.j.d r24, long r25, long r27, java.io.IOException r29, int r30) {
            r23 = this;
            r0 = r23
            r11 = r29
            r1 = r30
            r2 = r24
            R3.N$b r2 = (R3.N.b) r2
            F3.A r3 = r2.f16674b
            R3.q r12 = new R3.q
            android.net.Uri r14 = r3.f3706c
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r15 = r3.f3707d
            long r3 = r3.f3705b
            F3.n r13 = r2.f16673a
            r16 = r25
            r18 = r27
            r20 = r3
            r12.<init>(r13, r14, r15, r16, r18, r20)
            long r2 = r0.f16665h
            C3.d0.e0(r2)
            V3.i$c r2 = new V3.i$c
            r2.<init>(r1, r11)
            V3.i r3 = r0.f16661d
            long r4 = r3.a(r2)
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L43
            int r3 = r3.getMinimumLoadableRetryCount(r7)
            if (r1 < r3) goto L41
            goto L43
        L41:
            r1 = r6
            goto L44
        L43:
            r1 = r7
        L44:
            boolean r3 = r0.l
            if (r3 == 0) goto L55
            if (r1 == 0) goto L55
            java.lang.String r1 = "Loading failed, treating as end-of-stream."
            C3.C1005x.h(r1, r11)
            r0.f16668x = r7
            V3.j$b r1 = V3.j.f23418e
        L53:
            r13 = r1
            goto L60
        L55:
            if (r2 == 0) goto L5d
            V3.j$b r1 = new V3.j$b
            r1.<init>(r6, r4)
            goto L53
        L5d:
            V3.j$b r1 = V3.j.f23419f
            goto L53
        L60:
            int r1 = r13.f23423a
            if (r1 == 0) goto L66
            if (r1 != r7) goto L67
        L66:
            r6 = r7
        L67:
            r1 = r6 ^ 1
            R3.z$a r2 = r0.f16662e
            r7 = 0
            long r9 = r0.f16665h
            r3 = r2
            r2 = 1
            r4 = r3
            r3 = -1
            z3.r r0 = r0.f16667k
            r5 = 0
            r6 = 0
            r22 = r4
            r4 = r0
            r0 = r22
            r22 = r12
            r12 = r1
            r1 = r22
            r0.d(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12)
            return r13
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() {
            r0 = this;
            return
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // R3.K
    public final void reevaluateBuffer(long r1) {
            r0 = this;
            return
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long r5) {
            r4 = this;
            r0 = 0
        L1:
            java.util.ArrayList<R3.N$a> r1 = r4.f16664g
            int r2 = r1.size()
            if (r0 >= r2) goto L1a
            java.lang.Object r1 = r1.get(r0)
            R3.N$a r1 = (R3.N.a) r1
            int r2 = r1.f16670a
            r3 = 2
            if (r2 != r3) goto L17
            r2 = 1
            r1.f16670a = r2
        L17:
            int r0 = r0 + 1
            goto L1
        L1a:
            return r5
    }
}
