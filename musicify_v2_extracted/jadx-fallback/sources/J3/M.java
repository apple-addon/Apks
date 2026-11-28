package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final J3.L f7892h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.util.Random f7893i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.M.d f7894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z3.M.b f7895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, J3.M.a> f7896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public J3.O0 f7897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p509z3.M f7898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f7899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f7900g;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f7901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7902b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f7903c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final R3.InterfaceC1871v.b f7904d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f7905e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f7906f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ J3.M f7907g;

        public a(J3.M r1, java.lang.String r2, int r3, R3.InterfaceC1871v.b r4) {
                r0 = this;
                r0.<init>()
                r0.f7907g = r1
                r0.f7901a = r2
                r0.f7902b = r3
                if (r4 != 0) goto Le
                r1 = -1
                goto L10
            Le:
                long r1 = r4.f16828d
            L10:
                r0.f7903c = r1
                if (r4 == 0) goto L1c
                boolean r1 = r4.b()
                if (r1 == 0) goto L1c
                r0.f7904d = r4
            L1c:
                return
        }

        public final boolean a(J3.InterfaceC1328b.a r7) {
                r6 = this;
                R3.v$b r0 = r7.f7952d
                if (r0 != 0) goto Lb
                int r6 = r6.f7902b
                int r7 = r7.f7951c
                if (r6 == r7) goto L5a
                goto L58
            Lb:
                long r1 = r6.f7903c
                r3 = -1
                int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r3 != 0) goto L14
                goto L5a
            L14:
                long r3 = r0.f16828d
                int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r1 <= 0) goto L1b
                goto L58
            L1b:
                R3.v$b r6 = r6.f7904d
                if (r6 != 0) goto L20
                goto L5a
            L20:
                z3.M r7 = r7.f7950b
                java.lang.Object r1 = r0.f16825a
                int r1 = r7.b(r1)
                java.lang.Object r2 = r6.f16825a
                int r7 = r7.b(r2)
                long r2 = r0.f16828d
                long r4 = r6.f16828d
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 < 0) goto L5a
                if (r1 >= r7) goto L39
                goto L5a
            L39:
                if (r1 <= r7) goto L3c
                goto L58
            L3c:
                boolean r7 = r0.b()
                int r1 = r6.f16826b
                if (r7 == 0) goto L51
                int r7 = r0.f16826b
                if (r7 > r1) goto L58
                if (r7 != r1) goto L5a
                int r6 = r6.f16827c
                int r7 = r0.f16827c
                if (r7 <= r6) goto L5a
                goto L58
            L51:
                r6 = -1
                int r7 = r0.f16829e
                if (r7 == r6) goto L58
                if (r7 <= r1) goto L5a
            L58:
                r6 = 1
                return r6
            L5a:
                r6 = 0
                return r6
        }

        public final boolean b(p509z3.M r7, p509z3.M r8) {
                r6 = this;
                int r0 = r6.f7902b
                int r1 = r7.o()
                r2 = 0
                r3 = -1
                if (r0 < r1) goto L13
                int r7 = r8.o()
                if (r0 >= r7) goto L11
                goto L38
            L11:
                r0 = r3
                goto L38
            L13:
                J3.M r1 = r6.f7907g
                z3.M$d r4 = r1.f7894a
                r7.n(r0, r4)
                z3.M$d r0 = r1.f7894a
                int r4 = r0.f86545o
            L1e:
                int r5 = r0.f86546p
                if (r4 > r5) goto L11
                java.lang.Object r5 = r7.l(r4)
                int r5 = r8.b(r5)
                if (r5 == r3) goto L35
                z3.M$b r7 = r1.f7895b
                z3.M$b r7 = r8.f(r5, r7, r2)
                int r0 = r7.f86506c
                goto L38
            L35:
                int r4 = r4 + 1
                goto L1e
            L38:
                r6.f7902b = r0
                if (r0 != r3) goto L3d
                goto L4c
            L3d:
                R3.v$b r6 = r6.f7904d
                if (r6 != 0) goto L42
                goto L4a
            L42:
                java.lang.Object r6 = r6.f16825a
                int r6 = r8.b(r6)
                if (r6 == r3) goto L4c
            L4a:
                r6 = 1
                return r6
            L4c:
                return r2
        }
    }

    static {
            J3.L r0 = new J3.L
            r0.<init>()
            J3.M.f7892h = r0
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            J3.M.f7893i = r0
            return
    }

    public M() {
            r2 = this;
            r2.<init>()
            z3.M$d r0 = new z3.M$d
            r0.<init>()
            r2.f7894a = r0
            z3.M$b r0 = new z3.M$b
            r0.<init>()
            r2.f7895b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f7896c = r0
            z3.M$a r0 = p509z3.M.f86495a
            r2.f7898e = r0
            r0 = -1
            r2.f7900g = r0
            return
    }

    public final void a(J3.M.a r5) {
            r4 = this;
            long r0 = r5.f7903c
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto Le
            boolean r5 = r5.f7905e
            if (r5 == 0) goto Le
            r4.f7900g = r0
        Le:
            r5 = 0
            r4.f7899f = r5
            return
    }

    public final J3.M.a b(int r18, R3.InterfaceC1871v.b r19) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            java.util.HashMap<java.lang.String, J3.M$a> r3 = r0.f7896c
            java.util.Collection r4 = r3.values()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L16:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto La2
            java.lang.Object r8 = r4.next()
            J3.M$a r8 = (J3.M.a) r8
            long r9 = r8.f7903c
            r11 = -1
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L52
            int r9 = r8.f7902b
            if (r1 != r9) goto L52
            if (r2 == 0) goto L52
            J3.M r9 = r8.f7907g
            java.util.HashMap<java.lang.String, J3.M$a> r10 = r9.f7896c
            java.lang.String r13 = r9.f7899f
            java.lang.Object r10 = r10.get(r13)
            J3.M$a r10 = (J3.M.a) r10
            if (r10 == 0) goto L45
            long r13 = r10.f7903c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 == 0) goto L45
            goto L4a
        L45:
            long r9 = r9.f7900g
            r13 = 1
            long r13 = r13 + r9
        L4a:
            long r9 = r2.f16828d
            int r13 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r13 < 0) goto L52
            r8.f7903c = r9
        L52:
            R3.v$b r9 = r8.f7904d
            if (r2 == 0) goto L5c
            long r13 = r2.f16828d
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 != 0) goto L5e
        L5c:
            r15 = r11
            goto L82
        L5e:
            if (r9 != 0) goto L6e
            boolean r10 = r2.b()
            if (r10 != 0) goto L16
            r15 = r11
            long r11 = r8.f7903c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 != 0) goto L16
            goto L86
        L6e:
            r15 = r11
            long r10 = r9.f16828d
            int r10 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r10 != 0) goto L16
            int r10 = r2.f16826b
            int r11 = r9.f16826b
            if (r10 != r11) goto L16
            int r10 = r2.f16827c
            int r11 = r9.f16827c
            if (r10 != r11) goto L16
            goto L86
        L82:
            int r10 = r8.f7902b
            if (r1 != r10) goto L16
        L86:
            long r10 = r8.f7903c
            int r12 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r12 == 0) goto L9e
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 >= 0) goto L91
            goto L9e
        L91:
            if (r12 != 0) goto L16
            int r10 = C3.d0.f1720a
            R3.v$b r10 = r5.f7904d
            if (r10 == 0) goto L16
            if (r9 == 0) goto L16
            r5 = r8
            goto L16
        L9e:
            r5 = r8
            r6 = r10
            goto L16
        La2:
            if (r5 != 0) goto Lb4
            J3.L r4 = J3.M.f7892h
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            J3.M$a r5 = new J3.M$a
            r5.<init>(r0, r4, r1, r2)
            r3.put(r4, r5)
        Lb4:
            return r5
    }

    public final synchronized java.lang.String c(p509z3.M r3, R3.InterfaceC1871v.b r4) {
            r2 = this;
            monitor-enter(r2)
            java.lang.Object r0 = r4.f16825a     // Catch: java.lang.Throwable -> L13
            z3.M$b r1 = r2.f7895b     // Catch: java.lang.Throwable -> L13
            z3.M$b r3 = r3.g(r0, r1)     // Catch: java.lang.Throwable -> L13
            int r3 = r3.f86506c     // Catch: java.lang.Throwable -> L13
            J3.M$a r3 = r2.b(r3, r4)     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = r3.f7901a     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)
            return r3
        L13:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r3
    }

    public final void d(J3.InterfaceC1328b.a r8) {
            r7 = this;
            z3.M r0 = r8.f7950b
            boolean r0 = r0.p()
            java.util.HashMap<java.lang.String, J3.M$a> r1 = r7.f7896c
            if (r0 == 0) goto L1b
            java.lang.String r8 = r7.f7899f
            if (r8 == 0) goto L63
            java.lang.Object r8 = r1.get(r8)
            J3.M$a r8 = (J3.M.a) r8
            r8.getClass()
            r7.a(r8)
            return
        L1b:
            java.lang.String r0 = r7.f7899f
            java.lang.Object r0 = r1.get(r0)
            J3.M$a r0 = (J3.M.a) r0
            int r1 = r8.f7951c
            R3.v$b r2 = r8.f7952d
            J3.M$a r3 = r7.b(r1, r2)
            java.lang.String r3 = r3.f7901a
            r7.f7899f = r3
            r7.e(r8)
            if (r2 == 0) goto L63
            boolean r8 = r2.b()
            if (r8 == 0) goto L63
            long r3 = r2.f16828d
            if (r0 == 0) goto L54
            long r5 = r0.f7903c
            int r8 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r8 != 0) goto L54
            R3.v$b r8 = r0.f7904d
            if (r8 == 0) goto L54
            int r0 = r8.f16826b
            int r5 = r2.f16826b
            if (r0 != r5) goto L54
            int r8 = r8.f16827c
            int r0 = r2.f16827c
            if (r8 == r0) goto L63
        L54:
            R3.v$b r8 = new R3.v$b
            java.lang.Object r0 = r2.f16825a
            r8.<init>(r0, r3)
            r7.b(r1, r8)
            J3.O0 r7 = r7.f7897d
            r7.getClass()
        L63:
            return
    }

    public final synchronized void e(J3.InterfaceC1328b.a r9) {
            r8 = this;
            monitor-enter(r8)
            J3.O0 r0 = r8.f7897d     // Catch: java.lang.Throwable -> L54
            r0.getClass()     // Catch: java.lang.Throwable -> L54
            z3.M r0 = r9.f7950b     // Catch: java.lang.Throwable -> L54
            boolean r0 = r0.p()     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L10
            monitor-exit(r8)
            return
        L10:
            R3.v$b r0 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L57
            long r0 = r0.f16828d     // Catch: java.lang.Throwable -> L54
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3a
            java.util.HashMap<java.lang.String, J3.M$a> r4 = r8.f7896c     // Catch: java.lang.Throwable -> L54
            java.lang.String r5 = r8.f7899f     // Catch: java.lang.Throwable -> L54
            java.lang.Object r4 = r4.get(r5)     // Catch: java.lang.Throwable -> L54
            J3.M$a r4 = (J3.M.a) r4     // Catch: java.lang.Throwable -> L54
            if (r4 == 0) goto L2f
            long r4 = r4.f7903c     // Catch: java.lang.Throwable -> L54
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 == 0) goto L2f
            goto L34
        L2f:
            long r4 = r8.f7900g     // Catch: java.lang.Throwable -> L54
            r6 = 1
            long r4 = r4 + r6
        L34:
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L3a
            monitor-exit(r8)
            return
        L3a:
            java.util.HashMap<java.lang.String, J3.M$a> r0 = r8.f7896c     // Catch: java.lang.Throwable -> L54
            java.lang.String r1 = r8.f7899f     // Catch: java.lang.Throwable -> L54
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L54
            J3.M$a r0 = (J3.M.a) r0     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L57
            long r4 = r0.f7903c     // Catch: java.lang.Throwable -> L54
            int r1 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r1 != 0) goto L57
            int r0 = r0.f7902b     // Catch: java.lang.Throwable -> L54
            int r1 = r9.f7951c     // Catch: java.lang.Throwable -> L54
            if (r0 == r1) goto L57
            monitor-exit(r8)
            return
        L54:
            r9 = move-exception
            goto L100
        L57:
            int r0 = r9.f7951c     // Catch: java.lang.Throwable -> L54
            R3.v$b r1 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            J3.M$a r0 = r8.b(r0, r1)     // Catch: java.lang.Throwable -> L54
            java.lang.String r1 = r8.f7899f     // Catch: java.lang.Throwable -> L54
            if (r1 != 0) goto L67
            java.lang.String r1 = r0.f7901a     // Catch: java.lang.Throwable -> L54
            r8.f7899f = r1     // Catch: java.lang.Throwable -> L54
        L67:
            R3.v$b r1 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            r2 = 1
            if (r1 == 0) goto Lb7
            boolean r1 = r1.b()     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto Lb7
            R3.v$b r1 = new R3.v$b     // Catch: java.lang.Throwable -> L54
            R3.v$b r3 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            java.lang.Object r4 = r3.f16825a     // Catch: java.lang.Throwable -> L54
            long r5 = r3.f16828d     // Catch: java.lang.Throwable -> L54
            int r3 = r3.f16826b     // Catch: java.lang.Throwable -> L54
            r1.<init>(r4, r5, r3)     // Catch: java.lang.Throwable -> L54
            int r3 = r9.f7951c     // Catch: java.lang.Throwable -> L54
            J3.M$a r1 = r8.b(r3, r1)     // Catch: java.lang.Throwable -> L54
            boolean r3 = r1.f7905e     // Catch: java.lang.Throwable -> L54
            if (r3 != 0) goto Lb7
            r1.f7905e = r2     // Catch: java.lang.Throwable -> L54
            z3.M r1 = r9.f7950b     // Catch: java.lang.Throwable -> L54
            R3.v$b r3 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            java.lang.Object r3 = r3.f16825a     // Catch: java.lang.Throwable -> L54
            z3.M$b r4 = r8.f7895b     // Catch: java.lang.Throwable -> L54
            r1.g(r3, r4)     // Catch: java.lang.Throwable -> L54
            z3.M$b r1 = r8.f7895b     // Catch: java.lang.Throwable -> L54
            R3.v$b r3 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            int r3 = r3.f16826b     // Catch: java.lang.Throwable -> L54
            long r3 = r1.d(r3)     // Catch: java.lang.Throwable -> L54
            long r3 = C3.d0.e0(r3)     // Catch: java.lang.Throwable -> L54
            z3.M$b r1 = r8.f7895b     // Catch: java.lang.Throwable -> L54
            long r5 = r1.f86508e     // Catch: java.lang.Throwable -> L54
            long r5 = C3.d0.e0(r5)     // Catch: java.lang.Throwable -> L54
            long r3 = r3 + r5
            r5 = 0
            java.lang.Math.max(r5, r3)     // Catch: java.lang.Throwable -> L54
            J3.O0 r1 = r8.f7897d     // Catch: java.lang.Throwable -> L54
            r1.getClass()     // Catch: java.lang.Throwable -> L54
        Lb7:
            boolean r1 = r0.f7905e     // Catch: java.lang.Throwable -> L54
            if (r1 != 0) goto Lc2
            r0.f7905e = r2     // Catch: java.lang.Throwable -> L54
            J3.O0 r1 = r8.f7897d     // Catch: java.lang.Throwable -> L54
            r1.getClass()     // Catch: java.lang.Throwable -> L54
        Lc2:
            java.lang.String r1 = r0.f7901a     // Catch: java.lang.Throwable -> L54
            java.lang.String r3 = r8.f7899f     // Catch: java.lang.Throwable -> L54
            boolean r1 = r1.equals(r3)     // Catch: java.lang.Throwable -> L54
            if (r1 == 0) goto Lfe
            boolean r1 = r0.f7906f     // Catch: java.lang.Throwable -> L54
            if (r1 != 0) goto Lfe
            r0.f7906f = r2     // Catch: java.lang.Throwable -> L54
            J3.O0 r1 = r8.f7897d     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = r0.f7901a     // Catch: java.lang.Throwable -> L54
            r1.getClass()     // Catch: java.lang.Throwable -> L54
            R3.v$b r2 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto Le4
            boolean r2 = r2.b()     // Catch: java.lang.Throwable -> L54
            if (r2 == 0) goto Le4
            goto Lfe
        Le4:
            r1.g()     // Catch: java.lang.Throwable -> L54
            r1.f7924j = r0     // Catch: java.lang.Throwable -> L54
            android.media.metrics.PlaybackMetrics$Builder r0 = J3.E0.a()     // Catch: java.lang.Throwable -> L54
            android.media.metrics.PlaybackMetrics$Builder r0 = J3.C1335e0.a(r0)     // Catch: java.lang.Throwable -> L54
            android.media.metrics.PlaybackMetrics$Builder r0 = J3.C1337f0.b(r0)     // Catch: java.lang.Throwable -> L54
            r1.f7925k = r0     // Catch: java.lang.Throwable -> L54
            z3.M r0 = r9.f7950b     // Catch: java.lang.Throwable -> L54
            R3.v$b r9 = r9.f7952d     // Catch: java.lang.Throwable -> L54
            r1.h(r0, r9)     // Catch: java.lang.Throwable -> L54
        Lfe:
            monitor-exit(r8)
            return
        L100:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            throw r9
    }
}
