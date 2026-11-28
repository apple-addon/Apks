package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O0 implements J3.InterfaceC1328b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f7913A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f7914B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f7915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.concurrent.Executor f7916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J3.M f7917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.media.metrics.PlaybackSession f7918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z3.M.d f7920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z3.M.b f7921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.lang.Long> f7922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, java.lang.Long> f7923i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f7924j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.media.metrics.PlaybackMetrics.Builder f7925k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f7926m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7927n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p509z3.D f7928o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public J3.O0.b f7929p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public J3.O0.b f7930q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public J3.O0.b f7931r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p509z3.r f7932s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p509z3.r f7933t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public p509z3.r f7934u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7935v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f7936x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f7937y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f7938z;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7940b;

        public a(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f7939a = r1
                r0.f7940b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f7941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f7942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f7943c;

        public b(p509z3.r r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f7941a = r1
                r0.f7942b = r2
                r0.f7943c = r3
                return
        }
    }

    public O0(android.content.Context r1, android.media.metrics.PlaybackSession r2) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f7915a = r1
            r0.f7918d = r2
            java.util.concurrent.Executor r1 = C3.C0984b.e()
            r0.f7916b = r1
            z3.M$d r1 = new z3.M$d
            r1.<init>()
            r0.f7920f = r1
            z3.M$b r1 = new z3.M$b
            r1.<init>()
            r0.f7921g = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f7923i = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f7922h = r1
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.f7919e = r1
            r1 = 0
            r0.f7926m = r1
            r0.f7927n = r1
            J3.M r1 = new J3.M
            r1.<init>()
            r0.f7917c = r1
            r1.f7897d = r0
            return
    }

    @Override // J3.InterfaceC1328b
    public final void a(I3.C1284e r3) {
            r2 = this;
            int r0 = r2.f7937y
            int r1 = r3.f7040g
            int r0 = r0 + r1
            r2.f7937y = r0
            int r0 = r2.f7938z
            int r3 = r3.f7038e
            int r0 = r0 + r3
            r2.f7938z = r0
            return
    }

    @Override // J3.InterfaceC1328b
    public final void b(J3.InterfaceC1328b.a r5, R3.C1869t r6) {
            r4 = this;
            R3.v$b r0 = r5.f7952d
            if (r0 != 0) goto L5
            goto L29
        L5:
            J3.O0$b r1 = new J3.O0$b
            z3.r r2 = r6.f16820c
            r2.getClass()
            r0.getClass()
            z3.M r5 = r5.f7950b
            J3.M r3 = r4.f7917c
            java.lang.String r5 = r3.c(r5, r0)
            int r0 = r6.f16821d
            r1.<init>(r2, r0, r5)
            int r5 = r6.f16819b
            if (r5 == 0) goto L30
            r6 = 1
            if (r5 == r6) goto L2d
            r6 = 2
            if (r5 == r6) goto L30
            r6 = 3
            if (r5 == r6) goto L2a
        L29:
            return
        L2a:
            r4.f7931r = r1
            return
        L2d:
            r4.f7930q = r1
            return
        L30:
            r4.f7929p = r1
            return
    }

    @Override // J3.InterfaceC1328b
    public final void c(J3.InterfaceC1328b.a r8, int r9, long r10) {
            r7 = this;
            R3.v$b r0 = r8.f7952d
            if (r0 == 0) goto L3e
            z3.M r8 = r8.f7950b
            J3.M r1 = r7.f7917c
            java.lang.String r8 = r1.c(r8, r0)
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.f7923i
            java.lang.Object r1 = r0.get(r8)
            java.lang.Long r1 = (java.lang.Long) r1
            java.util.HashMap<java.lang.String, java.lang.Long> r7 = r7.f7922h
            java.lang.Object r2 = r7.get(r8)
            java.lang.Long r2 = (java.lang.Long) r2
            r3 = 0
            if (r1 != 0) goto L22
            r5 = r3
            goto L26
        L22:
            long r5 = r1.longValue()
        L26:
            long r5 = r5 + r10
            java.lang.Long r10 = java.lang.Long.valueOf(r5)
            r0.put(r8, r10)
            if (r2 != 0) goto L31
            goto L35
        L31:
            long r3 = r2.longValue()
        L35:
            long r9 = (long) r9
            long r3 = r3 + r9
            java.lang.Long r9 = java.lang.Long.valueOf(r3)
            r7.put(r8, r9)
        L3e:
            return
    }

    @Override // J3.InterfaceC1328b
    public final void d(R3.C1869t r1) {
            r0 = this;
            int r1 = r1.f16818a
            r0.w = r1
            return
    }

    @Override // J3.InterfaceC1328b
    public final void e(androidx.media3.exoplayer.c r24, J3.InterfaceC1328b.C0071b r25) {
            r23 = this;
            r0 = r23
            r6 = r25
            r7 = 0
            r8 = 1
            z3.q r1 = r6.f7959a
            android.util.SparseBooleanArray r1 = r1.f86832a
            int r1 = r1.size()
            if (r1 != 0) goto L12
            goto L67b
        L12:
            r1 = r7
        L13:
            z3.q r2 = r6.f7959a
            android.util.SparseBooleanArray r2 = r2.f86832a
            int r2 = r2.size()
            r9 = 11
            if (r1 >= r2) goto Leb
            z3.q r2 = r6.f7959a
            int r2 = r2.b(r1)
            android.util.SparseArray<J3.b$a> r3 = r6.f7960b
            java.lang.Object r3 = r3.get(r2)
            J3.b$a r3 = (J3.InterfaceC1328b.a) r3
            r3.getClass()
            if (r2 != 0) goto L8a
            J3.M r4 = r0.f7917c
            monitor-enter(r4)
            J3.O0 r2 = r4.f7897d     // Catch: java.lang.Throwable -> L65
            r2.getClass()     // Catch: java.lang.Throwable -> L65
            z3.M r2 = r4.f7898e     // Catch: java.lang.Throwable -> L65
            z3.M r5 = r3.f7950b     // Catch: java.lang.Throwable -> L65
            r4.f7898e = r5     // Catch: java.lang.Throwable -> L65
            java.util.HashMap<java.lang.String, J3.M$a> r5 = r4.f7896c     // Catch: java.lang.Throwable -> L65
            java.util.Collection r5 = r5.values()     // Catch: java.lang.Throwable -> L65
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L65
        L4a:
            boolean r9 = r5.hasNext()     // Catch: java.lang.Throwable -> L65
            if (r9 == 0) goto L83
            java.lang.Object r9 = r5.next()     // Catch: java.lang.Throwable -> L65
            J3.M$a r9 = (J3.M.a) r9     // Catch: java.lang.Throwable -> L65
            z3.M r10 = r4.f7898e     // Catch: java.lang.Throwable -> L65
            boolean r10 = r9.b(r2, r10)     // Catch: java.lang.Throwable -> L65
            if (r10 == 0) goto L67
            boolean r10 = r9.a(r3)     // Catch: java.lang.Throwable -> L65
            if (r10 == 0) goto L4a
            goto L67
        L65:
            r0 = move-exception
            goto L88
        L67:
            r5.remove()     // Catch: java.lang.Throwable -> L65
            java.lang.String r10 = r9.f7901a     // Catch: java.lang.Throwable -> L65
            java.lang.String r11 = r4.f7899f     // Catch: java.lang.Throwable -> L65
            boolean r10 = r10.equals(r11)     // Catch: java.lang.Throwable -> L65
            if (r10 == 0) goto L77
            r4.a(r9)     // Catch: java.lang.Throwable -> L65
        L77:
            boolean r10 = r9.f7905e     // Catch: java.lang.Throwable -> L65
            if (r10 == 0) goto L4a
            J3.O0 r10 = r4.f7897d     // Catch: java.lang.Throwable -> L65
            java.lang.String r9 = r9.f7901a     // Catch: java.lang.Throwable -> L65
            r10.i(r3, r9)     // Catch: java.lang.Throwable -> L65
            goto L4a
        L83:
            r4.d(r3)     // Catch: java.lang.Throwable -> L65
            monitor-exit(r4)
            goto Le8
        L88:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L65
            throw r0
        L8a:
            if (r2 != r9) goto Le3
            J3.M r2 = r0.f7917c
            int r4 = r0.l
            monitor-enter(r2)
            J3.O0 r5 = r2.f7897d     // Catch: java.lang.Throwable -> Lc8
            r5.getClass()     // Catch: java.lang.Throwable -> Lc8
            if (r4 != 0) goto L9a
            r4 = r8
            goto L9b
        L9a:
            r4 = r7
        L9b:
            java.util.HashMap<java.lang.String, J3.M$a> r5 = r2.f7896c     // Catch: java.lang.Throwable -> Lc8
            java.util.Collection r5 = r5.values()     // Catch: java.lang.Throwable -> Lc8
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> Lc8
        La5:
            boolean r9 = r5.hasNext()     // Catch: java.lang.Throwable -> Lc8
            if (r9 == 0) goto Ldc
            java.lang.Object r9 = r5.next()     // Catch: java.lang.Throwable -> Lc8
            J3.M$a r9 = (J3.M.a) r9     // Catch: java.lang.Throwable -> Lc8
            boolean r10 = r9.a(r3)     // Catch: java.lang.Throwable -> Lc8
            if (r10 == 0) goto La5
            r5.remove()     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r10 = r9.f7901a     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r11 = r2.f7899f     // Catch: java.lang.Throwable -> Lc8
            boolean r10 = r10.equals(r11)     // Catch: java.lang.Throwable -> Lc8
            if (r10 == 0) goto Lca
            r2.a(r9)     // Catch: java.lang.Throwable -> Lc8
            goto Lca
        Lc8:
            r0 = move-exception
            goto Le1
        Lca:
            boolean r11 = r9.f7905e     // Catch: java.lang.Throwable -> Lc8
            if (r11 == 0) goto La5
            if (r4 == 0) goto Ld4
            if (r10 == 0) goto Ld4
            boolean r10 = r9.f7906f     // Catch: java.lang.Throwable -> Lc8
        Ld4:
            J3.O0 r10 = r2.f7897d     // Catch: java.lang.Throwable -> Lc8
            java.lang.String r9 = r9.f7901a     // Catch: java.lang.Throwable -> Lc8
            r10.i(r3, r9)     // Catch: java.lang.Throwable -> Lc8
            goto La5
        Ldc:
            r2.d(r3)     // Catch: java.lang.Throwable -> Lc8
            monitor-exit(r2)
            goto Le8
        Le1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc8
            throw r0
        Le3:
            J3.M r2 = r0.f7917c
            r2.e(r3)
        Le8:
            int r1 = r1 + r8
            goto L13
        Leb:
            long r2 = android.os.SystemClock.elapsedRealtime()
            boolean r1 = r6.a(r7)
            if (r1 == 0) goto L10b
            android.util.SparseArray<J3.b$a> r1 = r6.f7960b
            java.lang.Object r1 = r1.get(r7)
            J3.b$a r1 = (J3.InterfaceC1328b.a) r1
            r1.getClass()
            android.media.metrics.PlaybackMetrics$Builder r4 = r0.f7925k
            if (r4 == 0) goto L10b
            z3.M r4 = r1.f7950b
            R3.v$b r1 = r1.f7952d
            r0.h(r4, r1)
        L10b:
            r10 = 2
            boolean r1 = r6.a(r10)
            if (r1 == 0) goto L17e
            android.media.metrics.PlaybackMetrics$Builder r1 = r0.f7925k
            if (r1 == 0) goto L17e
            z3.Q r1 = r24.A()
            Uf.E<z3.Q$a> r1 = r1.f86676a
            Uf.E$b r1 = r1.B(r7)
        L120:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L144
            java.lang.Object r5 = r1.next()
            z3.Q$a r5 = (z3.Q.a) r5
            r13 = r7
        L12d:
            int r14 = r5.f86681a
            if (r13 >= r14) goto L120
            boolean[] r14 = r5.f86685e
            boolean r14 = r14[r13]
            if (r14 == 0) goto L142
            z3.N r14 = r5.f86682b
            z3.r[] r14 = r14.f86553d
            r14 = r14[r13]
            z3.p r14 = r14.f86919s
            if (r14 == 0) goto L142
            goto L145
        L142:
            int r13 = r13 + r8
            goto L12d
        L144:
            r14 = 0
        L145:
            if (r14 == 0) goto L17e
            android.media.metrics.PlaybackMetrics$Builder r1 = r0.f7925k
            int r5 = C3.d0.f1720a
            android.media.metrics.PlaybackMetrics$Builder r1 = J3.C1331c0.a(r1)
            r5 = r7
        L150:
            int r13 = r14.f86823d
            if (r5 >= r13) goto L17a
            z3.p$b[] r13 = r14.f86820a
            r13 = r13[r5]
            java.util.UUID r13 = r13.f86825b
            java.util.UUID r15 = p509z3.C7048k.f86768e
            boolean r15 = r13.equals(r15)
            if (r15 == 0) goto L164
            r5 = 3
            goto L17b
        L164:
            java.util.UUID r15 = p509z3.C7048k.f86769f
            boolean r15 = r13.equals(r15)
            if (r15 == 0) goto L16e
            r5 = r10
            goto L17b
        L16e:
            java.util.UUID r15 = p509z3.C7048k.f86767d
            boolean r13 = r13.equals(r15)
            if (r13 == 0) goto L178
            r5 = 6
            goto L17b
        L178:
            int r5 = r5 + r8
            goto L150
        L17a:
            r5 = r8
        L17b:
            J3.C1333d0.b(r1, r5)
        L17e:
            r1 = 1011(0x3f3, float:1.417E-42)
            boolean r1 = r6.a(r1)
            if (r1 == 0) goto L18b
            int r1 = r0.f7913A
            int r1 = r1 + r8
            r0.f7913A = r1
        L18b:
            z3.D r1 = r0.f7928o
            r14 = 5
            r4 = 4
            if (r1 != 0) goto L1a1
            r17 = r4
            r4 = r10
            r16 = 8
            r18 = 7
            r19 = 6
            r22 = 9
            r10 = r8
            r8 = 13
            goto L44b
        L1a1:
            int r13 = r0.w
            if (r13 != r4) goto L1a7
            r13 = r8
            goto L1a8
        L1a7:
            r13 = r7
        L1a8:
            int r10 = r1.f86448a
            r15 = 1001(0x3e9, float:1.403E-42)
            if (r10 != r15) goto L1c3
            J3.O0$a r10 = new J3.O0$a
            r13 = 20
            r10.<init>(r13, r7)
            r17 = r4
            r8 = 13
            r16 = 8
        L1bb:
            r18 = 7
            r19 = 6
            r22 = 9
            goto L41a
        L1c3:
            boolean r15 = r1 instanceof I3.C1290k
            if (r15 == 0) goto L1d4
            r15 = r1
            I3.k r15 = (I3.C1290k) r15
            int r4 = r15.f7095k
            if (r4 != r8) goto L1d0
            r4 = r8
            goto L1d1
        L1d0:
            r4 = r7
        L1d1:
            int r15 = r15.f7092H
            goto L1d6
        L1d4:
            r4 = r7
            r15 = r4
        L1d6:
            java.lang.Throwable r5 = r1.getCause()
            r5.getClass()
            boolean r11 = r5 instanceof java.io.IOException
            r20 = 25
            r21 = 26
            r12 = 24
            r9 = 27
            r8 = 23
            if (r11 == 0) goto L36f
            boolean r4 = r5 instanceof F3.w
            if (r4 == 0) goto L1ff
            F3.w r5 = (F3.w) r5
            J3.O0$a r10 = new J3.O0$a
            int r4 = r5.f3811c
            r10.<init>(r14, r4)
        L1f8:
            r8 = 13
            r16 = 8
            r17 = 4
            goto L1bb
        L1ff:
            boolean r4 = r5 instanceof F3.v
            if (r4 != 0) goto L207
            boolean r4 = r5 instanceof p509z3.B
            if (r4 == 0) goto L210
        L207:
            r4 = 4
            r5 = 8
            r8 = 9
            r9 = 7
            r11 = 6
            goto L362
        L210:
            boolean r4 = r5 instanceof F3.u
            if (r4 != 0) goto L218
            boolean r11 = r5 instanceof F3.D.a
            if (r11 == 0) goto L21c
        L218:
            r8 = 9
            goto L2e5
        L21c:
            r4 = 1002(0x3ea, float:1.404E-42)
            if (r10 != r4) goto L228
            J3.O0$a r10 = new J3.O0$a
            r4 = 21
            r10.<init>(r4, r7)
            goto L1f8
        L228:
            boolean r4 = r5 instanceof androidx.media3.exoplayer.drm.f.a
            if (r4 == 0) goto L29b
            java.lang.Throwable r4 = r5.getCause()
            r4.getClass()
            boolean r5 = r4 instanceof android.media.MediaDrm.MediaDrmStateException
            if (r5 == 0) goto L259
            android.media.MediaDrm$MediaDrmStateException r4 = (android.media.MediaDrm.MediaDrmStateException) r4
            java.lang.String r4 = r4.getDiagnosticInfo()
            int r4 = C3.d0.x(r4)
            int r5 = C3.d0.w(r4)
            switch(r5) {
                case 6002: goto L252;
                case 6003: goto L24f;
                case 6004: goto L24c;
                case 6005: goto L249;
                default: goto L248;
            }
        L248:
            goto L253
        L249:
            r9 = r21
            goto L253
        L24c:
            r9 = r20
            goto L253
        L24f:
            r9 = 28
            goto L253
        L252:
            r9 = r12
        L253:
            J3.O0$a r10 = new J3.O0$a
            r10.<init>(r9, r4)
            goto L1f8
        L259:
            boolean r5 = r4 instanceof android.media.MediaDrmResetException
            if (r5 == 0) goto L263
            J3.O0$a r10 = new J3.O0$a
            r10.<init>(r9, r7)
            goto L1f8
        L263:
            boolean r5 = r4 instanceof android.media.NotProvisionedException
            if (r5 == 0) goto L26d
            J3.O0$a r10 = new J3.O0$a
            r10.<init>(r12, r7)
            goto L1f8
        L26d:
            boolean r5 = r4 instanceof android.media.DeniedByServerException
            if (r5 == 0) goto L27a
            J3.O0$a r10 = new J3.O0$a
            r4 = 29
            r10.<init>(r4, r7)
            goto L1f8
        L27a:
            boolean r5 = r4 instanceof androidx.media3.exoplayer.drm.z
            if (r5 == 0) goto L285
            J3.O0$a r10 = new J3.O0$a
            r10.<init>(r8, r7)
            goto L1f8
        L285:
            boolean r4 = r4 instanceof androidx.media3.exoplayer.drm.b.c
            if (r4 == 0) goto L292
            J3.O0$a r10 = new J3.O0$a
            r11 = 28
            r10.<init>(r11, r7)
            goto L1f8
        L292:
            J3.O0$a r10 = new J3.O0$a
            r4 = 30
            r10.<init>(r4, r7)
            goto L1f8
        L29b:
            boolean r4 = r5 instanceof F3.s.b
            if (r4 == 0) goto L2d0
            java.lang.Throwable r4 = r5.getCause()
            boolean r4 = r4 instanceof java.io.FileNotFoundException
            if (r4 == 0) goto L2d0
            java.lang.Throwable r4 = r5.getCause()
            r4.getClass()
            java.lang.Throwable r4 = r4.getCause()
            boolean r5 = r4 instanceof android.system.ErrnoException
            if (r5 == 0) goto L2c7
            android.system.ErrnoException r4 = (android.system.ErrnoException) r4
            int r4 = r4.errno
            int r5 = android.system.OsConstants.EACCES
            if (r4 != r5) goto L2c7
            J3.O0$a r10 = new J3.O0$a
            r4 = 32
            r10.<init>(r4, r7)
            goto L1f8
        L2c7:
            J3.O0$a r10 = new J3.O0$a
            r4 = 31
            r10.<init>(r4, r7)
            goto L1f8
        L2d0:
            J3.O0$a r10 = new J3.O0$a
            r8 = 9
            r10.<init>(r8, r7)
        L2d7:
            r22 = r8
            r8 = 13
            r16 = 8
            r17 = 4
            r18 = 7
            r19 = 6
            goto L41a
        L2e5:
            android.content.Context r9 = r0.f7915a
            C3.F r9 = C3.F.a(r9)
            int r9 = r9.b()
            r10 = 1
            if (r9 != r10) goto L2f9
            J3.O0$a r10 = new J3.O0$a
            r4 = 3
            r10.<init>(r4, r7)
            goto L2d7
        L2f9:
            java.lang.Throwable r9 = r5.getCause()
            boolean r10 = r9 instanceof java.net.UnknownHostException
            if (r10 == 0) goto L315
            J3.O0$a r10 = new J3.O0$a
            r11 = 6
            r10.<init>(r11, r7)
            r22 = r8
            r19 = r11
            r8 = 13
            r16 = 8
            r17 = 4
            r18 = 7
            goto L41a
        L315:
            r11 = 6
            boolean r9 = r9 instanceof java.net.SocketTimeoutException
            if (r9 == 0) goto L32e
            J3.O0$a r10 = new J3.O0$a
            r9 = 7
            r10.<init>(r9, r7)
            r22 = r8
            r18 = r9
            r19 = r11
            r8 = 13
            r16 = 8
            r17 = 4
            goto L41a
        L32e:
            r9 = 7
            if (r4 == 0) goto L34c
            F3.u r5 = (F3.u) r5
            int r4 = r5.f3810b
            r10 = 1
            if (r4 != r10) goto L34c
            J3.O0$a r10 = new J3.O0$a
            r4 = 4
            r10.<init>(r4, r7)
            r17 = r4
            r22 = r8
            r18 = r9
            r19 = r11
            r8 = 13
            r16 = 8
            goto L41a
        L34c:
            r4 = 4
            J3.O0$a r10 = new J3.O0$a
            r5 = 8
            r10.<init>(r5, r7)
        L354:
            r17 = r4
            r16 = r5
            r22 = r8
            r18 = r9
            r19 = r11
        L35e:
            r8 = 13
            goto L41a
        L362:
            J3.O0$a r10 = new J3.O0$a
            if (r13 == 0) goto L369
            r12 = 10
            goto L36b
        L369:
            r12 = 11
        L36b:
            r10.<init>(r12, r7)
            goto L354
        L36f:
            r11 = 28
            r16 = 8
            r17 = 4
            r18 = 7
            r19 = 6
            r22 = 9
            if (r4 == 0) goto L38a
            if (r15 == 0) goto L382
            r10 = 1
            if (r15 != r10) goto L38a
        L382:
            J3.O0$a r10 = new J3.O0$a
            r4 = 35
            r10.<init>(r4, r7)
            goto L35e
        L38a:
            if (r4 == 0) goto L397
            r10 = 3
            if (r15 != r10) goto L397
            J3.O0$a r10 = new J3.O0$a
            r4 = 15
            r10.<init>(r4, r7)
            goto L35e
        L397:
            if (r4 == 0) goto L3a2
            r4 = 2
            if (r15 != r4) goto L3a2
            J3.O0$a r10 = new J3.O0$a
            r10.<init>(r8, r7)
            goto L35e
        L3a2:
            boolean r4 = r5 instanceof O3.u.a
            if (r4 == 0) goto L3b7
            O3.u$a r5 = (O3.u.a) r5
            java.lang.String r4 = r5.f14572d
            int r4 = C3.d0.x(r4)
            J3.O0$a r10 = new J3.O0$a
            r8 = 13
            r10.<init>(r8, r4)
            goto L41a
        L3b7:
            r8 = 13
            boolean r4 = r5 instanceof O3.q
            r10 = 14
            if (r4 == 0) goto L3ca
            O3.q r5 = (O3.q) r5
            J3.O0$a r4 = new J3.O0$a
            int r5 = r5.f14486a
            r4.<init>(r10, r5)
        L3c8:
            r10 = r4
            goto L41a
        L3ca:
            boolean r4 = r5 instanceof java.lang.OutOfMemoryError
            if (r4 == 0) goto L3d4
            J3.O0$a r4 = new J3.O0$a
            r4.<init>(r10, r7)
            goto L3c8
        L3d4:
            boolean r4 = r5 instanceof K3.C1615s
            if (r4 == 0) goto L3e2
            K3.s r5 = (K3.C1615s) r5
            J3.O0$a r10 = new J3.O0$a
            r4 = 17
            r10.<init>(r4, r7)
            goto L41a
        L3e2:
            boolean r4 = r5 instanceof K3.C1617u
            if (r4 == 0) goto L3f2
            K3.u r5 = (K3.C1617u) r5
            J3.O0$a r10 = new J3.O0$a
            r4 = 18
            int r5 = r5.f10422a
            r10.<init>(r4, r5)
            goto L41a
        L3f2:
            boolean r4 = r5 instanceof android.media.MediaCodec.CryptoException
            if (r4 == 0) goto L413
            android.media.MediaCodec$CryptoException r5 = (android.media.MediaCodec.CryptoException) r5
            int r4 = r5.getErrorCode()
            int r5 = C3.d0.w(r4)
            switch(r5) {
                case 6002: goto L40c;
                case 6003: goto L40a;
                case 6004: goto L407;
                case 6005: goto L404;
                default: goto L403;
            }
        L403:
            goto L40d
        L404:
            r9 = r21
            goto L40d
        L407:
            r9 = r20
            goto L40d
        L40a:
            r9 = r11
            goto L40d
        L40c:
            r9 = r12
        L40d:
            J3.O0$a r10 = new J3.O0$a
            r10.<init>(r9, r4)
            goto L41a
        L413:
            J3.O0$a r10 = new J3.O0$a
            r4 = 22
            r10.<init>(r4, r7)
        L41a:
            android.media.metrics.PlaybackErrorEvent$Builder r4 = J3.u0.b()
            long r11 = r0.f7919e
            long r11 = r2 - r11
            android.media.metrics.PlaybackErrorEvent$Builder r4 = C3.C.b(r4, r11)
            int r5 = r10.f7939a
            android.media.metrics.PlaybackErrorEvent$Builder r4 = C3.D.c(r4, r5)
            int r5 = r10.f7940b
            android.media.metrics.PlaybackErrorEvent$Builder r4 = J3.C1339g0.b(r4, r5)
            android.media.metrics.PlaybackErrorEvent$Builder r1 = J3.C1341h0.b(r4, r1)
            android.media.metrics.PlaybackErrorEvent r1 = J3.C1345j0.b(r1)
            J3.M0 r4 = new J3.M0
            r4.<init>(r0, r1)
            java.util.concurrent.Executor r1 = r0.f7916b
            r1.execute(r4)
            r10 = 1
            r0.f7914B = r10
            r4 = 0
            r0.f7928o = r4
            r4 = 2
        L44b:
            boolean r1 = r6.a(r4)
            if (r1 == 0) goto L469
            z3.Q r1 = r24.A()
            boolean r5 = r1.a(r4)
            boolean r9 = r1.a(r10)
            r4 = 3
            boolean r10 = r1.a(r4)
            if (r5 != 0) goto L46d
            if (r9 != 0) goto L46d
            if (r10 == 0) goto L469
            goto L46d
        L469:
            r11 = r17
            r9 = 0
            goto L4bf
        L46d:
            if (r5 != 0) goto L48b
            z3.r r1 = r0.f7932s
            r4 = 0
            boolean r1 = java.util.Objects.equals(r1, r4)
            if (r1 == 0) goto L47b
            r11 = r17
            goto L48e
        L47b:
            z3.r r1 = r0.f7932s
            if (r1 != 0) goto L481
            r5 = 1
            goto L482
        L481:
            r5 = r7
        L482:
            r0.f7932s = r4
            r1 = 1
            r11 = r17
            r0.j(r1, r2, r4, r5)
            goto L48e
        L48b:
            r11 = r17
            r4 = 0
        L48e:
            if (r9 != 0) goto L4a6
            z3.r r1 = r0.f7933t
            boolean r1 = java.util.Objects.equals(r1, r4)
            if (r1 == 0) goto L499
            goto L4a6
        L499:
            z3.r r1 = r0.f7933t
            if (r1 != 0) goto L49f
            r5 = 1
            goto L4a0
        L49f:
            r5 = r7
        L4a0:
            r0.f7933t = r4
            r1 = 0
            r0.j(r1, r2, r4, r5)
        L4a6:
            if (r10 != 0) goto L4be
            z3.r r1 = r0.f7934u
            boolean r1 = java.util.Objects.equals(r1, r4)
            if (r1 == 0) goto L4b1
            goto L4be
        L4b1:
            z3.r r1 = r0.f7934u
            if (r1 != 0) goto L4b7
            r5 = 1
            goto L4b8
        L4b7:
            r5 = r7
        L4b8:
            r0.f7934u = r4
            r1 = 2
            r0.j(r1, r2, r4, r5)
        L4be:
            r9 = r4
        L4bf:
            J3.O0$b r1 = r0.f7929p
            boolean r1 = r0.f(r1)
            if (r1 == 0) goto L4ec
            J3.O0$b r1 = r0.f7929p
            z3.r r4 = r1.f7941a
            int r5 = r4.w
            r10 = -1
            if (r5 == r10) goto L4ec
            int r1 = r1.f7942b
            z3.r r5 = r0.f7932s
            boolean r5 = java.util.Objects.equals(r5, r4)
            if (r5 == 0) goto L4db
            goto L4ea
        L4db:
            z3.r r5 = r0.f7932s
            if (r5 != 0) goto L4e3
            if (r1 != 0) goto L4e3
            r5 = 1
            goto L4e4
        L4e3:
            r5 = r1
        L4e4:
            r0.f7932s = r4
            r1 = 1
            r0.j(r1, r2, r4, r5)
        L4ea:
            r0.f7929p = r9
        L4ec:
            J3.O0$b r1 = r0.f7930q
            boolean r1 = r0.f(r1)
            if (r1 == 0) goto L514
            J3.O0$b r1 = r0.f7930q
            z3.r r4 = r1.f7941a
            int r1 = r1.f7942b
            z3.r r5 = r0.f7933t
            boolean r5 = java.util.Objects.equals(r5, r4)
            if (r5 == 0) goto L503
            goto L512
        L503:
            z3.r r5 = r0.f7933t
            if (r5 != 0) goto L50b
            if (r1 != 0) goto L50b
            r5 = 1
            goto L50c
        L50b:
            r5 = r1
        L50c:
            r0.f7933t = r4
            r1 = 0
            r0.j(r1, r2, r4, r5)
        L512:
            r0.f7930q = r9
        L514:
            J3.O0$b r1 = r0.f7931r
            boolean r1 = r0.f(r1)
            if (r1 == 0) goto L53c
            J3.O0$b r1 = r0.f7931r
            z3.r r4 = r1.f7941a
            int r1 = r1.f7942b
            z3.r r5 = r0.f7934u
            boolean r5 = java.util.Objects.equals(r5, r4)
            if (r5 == 0) goto L52b
            goto L53a
        L52b:
            z3.r r5 = r0.f7934u
            if (r5 != 0) goto L533
            if (r1 != 0) goto L533
            r5 = 1
            goto L534
        L533:
            r5 = r1
        L534:
            r0.f7934u = r4
            r1 = 2
            r0.j(r1, r2, r4, r5)
        L53a:
            r0.f7931r = r9
        L53c:
            android.content.Context r1 = r0.f7915a
            C3.F r1 = C3.F.a(r1)
            int r1 = r1.b()
            switch(r1) {
                case 0: goto L55f;
                case 1: goto L55c;
                case 2: goto L55a;
                case 3: goto L558;
                case 4: goto L556;
                case 5: goto L553;
                case 6: goto L549;
                case 7: goto L551;
                case 8: goto L549;
                case 9: goto L54e;
                case 10: goto L54b;
                default: goto L549;
            }
        L549:
            r15 = 1
            goto L560
        L54b:
            r15 = r18
            goto L560
        L54e:
            r15 = r16
            goto L560
        L551:
            r15 = 3
            goto L560
        L553:
            r15 = r19
            goto L560
        L556:
            r15 = r14
            goto L560
        L558:
            r15 = r11
            goto L560
        L55a:
            r15 = 2
            goto L560
        L55c:
            r15 = r22
            goto L560
        L55f:
            r15 = r7
        L560:
            int r1 = r0.f7927n
            if (r15 == r1) goto L584
            r0.f7927n = r15
            android.media.metrics.NetworkEvent$Builder r1 = J3.t0.a()
            android.media.metrics.NetworkEvent$Builder r1 = J3.Y.a(r1, r15)
            long r4 = r0.f7919e
            long r4 = r2 - r4
            android.media.metrics.NetworkEvent$Builder r1 = J3.C1327a0.a(r1, r4)
            android.media.metrics.NetworkEvent r1 = J3.C1329b0.a(r1)
            J3.L0 r4 = new J3.L0
            r4.<init>(r0, r7, r1)
            java.util.concurrent.Executor r1 = r0.f7916b
            r1.execute(r4)
        L584:
            int r1 = r24.getPlaybackState()
            r4 = 2
            if (r1 == r4) goto L58d
            r0.f7935v = r7
        L58d:
            I3.k r1 = r24.a()
            if (r1 != 0) goto L598
            r0.f7936x = r7
            r1 = 10
            goto L5a3
        L598:
            r1 = 10
            boolean r4 = r6.a(r1)
            if (r4 == 0) goto L5a3
            r10 = 1
            r0.f7936x = r10
        L5a3:
            int r4 = r24.getPlaybackState()
            boolean r5 = r0.f7935v
            if (r5 == 0) goto L5af
            r9 = r14
        L5ac:
            r10 = 1
            goto L5fe
        L5af:
            boolean r5 = r0.f7936x
            if (r5 == 0) goto L5b5
            r9 = r8
            goto L5ac
        L5b5:
            if (r4 != r11) goto L5ba
            r9 = 11
            goto L5ac
        L5ba:
            r9 = 12
            r5 = 2
            if (r4 != r5) goto L5de
            int r4 = r0.f7926m
            if (r4 == 0) goto L5dc
            if (r4 == r5) goto L5dc
            if (r4 != r9) goto L5c8
            goto L5dc
        L5c8:
            boolean r4 = r24.getPlayWhenReady()
            if (r4 != 0) goto L5d1
            r9 = r18
            goto L5ac
        L5d1:
            int r4 = r24.getPlaybackSuppressionReason()
            if (r4 == 0) goto L5d9
            r9 = r1
            goto L5ac
        L5d9:
            r9 = r19
            goto L5ac
        L5dc:
            r9 = r5
            goto L5ac
        L5de:
            r10 = 3
            if (r4 != r10) goto L5f4
            boolean r1 = r24.getPlayWhenReady()
            if (r1 != 0) goto L5e9
            r9 = r11
            goto L5ac
        L5e9:
            int r1 = r24.getPlaybackSuppressionReason()
            if (r1 == 0) goto L5f2
            r9 = r22
            goto L5ac
        L5f2:
            r9 = r10
            goto L5ac
        L5f4:
            r10 = 1
            if (r4 != r10) goto L5fc
            int r1 = r0.f7926m
            if (r1 == 0) goto L5fc
            goto L5fe
        L5fc:
            int r9 = r0.f7926m
        L5fe:
            int r1 = r0.f7926m
            if (r1 == r9) goto L625
            r0.f7926m = r9
            r0.f7914B = r10
            android.media.metrics.PlaybackStateEvent$Builder r1 = J3.N.b()
            int r4 = r0.f7926m
            android.media.metrics.PlaybackStateEvent$Builder r1 = J3.C1353n0.c(r1, r4)
            long r4 = r0.f7919e
            long r2 = r2 - r4
            android.media.metrics.PlaybackStateEvent$Builder r1 = J3.C1355o0.a(r1, r2)
            android.media.metrics.PlaybackStateEvent r1 = J3.C1359q0.b(r1)
            Cg.d r2 = new Cg.d
            r2.<init>(r0, r10, r1)
            java.util.concurrent.Executor r1 = r0.f7916b
            r1.execute(r2)
        L625:
            r1 = 1028(0x404, float:1.44E-42)
            boolean r2 = r6.a(r1)
            if (r2 == 0) goto L67b
            J3.M r2 = r0.f7917c
            android.util.SparseArray<J3.b$a> r0 = r6.f7960b
            java.lang.Object r0 = r0.get(r1)
            J3.b$a r0 = (J3.InterfaceC1328b.a) r0
            r0.getClass()
            monitor-enter(r2)
            java.lang.String r1 = r2.f7899f     // Catch: java.lang.Throwable -> L64e
            if (r1 == 0) goto L650
            java.util.HashMap<java.lang.String, J3.M$a> r3 = r2.f7896c     // Catch: java.lang.Throwable -> L64e
            java.lang.Object r1 = r3.get(r1)     // Catch: java.lang.Throwable -> L64e
            J3.M$a r1 = (J3.M.a) r1     // Catch: java.lang.Throwable -> L64e
            r1.getClass()     // Catch: java.lang.Throwable -> L64e
            r2.a(r1)     // Catch: java.lang.Throwable -> L64e
            goto L650
        L64e:
            r0 = move-exception
            goto L679
        L650:
            java.util.HashMap<java.lang.String, J3.M$a> r1 = r2.f7896c     // Catch: java.lang.Throwable -> L64e
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L64e
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L64e
        L65a:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L64e
            if (r3 == 0) goto L677
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L64e
            J3.M$a r3 = (J3.M.a) r3     // Catch: java.lang.Throwable -> L64e
            r1.remove()     // Catch: java.lang.Throwable -> L64e
            boolean r4 = r3.f7905e     // Catch: java.lang.Throwable -> L64e
            if (r4 == 0) goto L65a
            J3.O0 r4 = r2.f7897d     // Catch: java.lang.Throwable -> L64e
            if (r4 == 0) goto L65a
            java.lang.String r3 = r3.f7901a     // Catch: java.lang.Throwable -> L64e
            r4.i(r0, r3)     // Catch: java.lang.Throwable -> L64e
            goto L65a
        L677:
            monitor-exit(r2)
            return
        L679:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L64e
            throw r0
        L67b:
            return
    }

    public final boolean f(J3.O0.b r2) {
            r1 = this;
            if (r2 == 0) goto L15
            java.lang.String r2 = r2.f7943c
            J3.M r1 = r1.f7917c
            monitor-enter(r1)
            java.lang.String r0 = r1.f7899f     // Catch: java.lang.Throwable -> L12
            monitor-exit(r1)
            boolean r1 = r2.equals(r0)
            if (r1 == 0) goto L15
            r1 = 1
            return r1
        L12:
            r2 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r2
        L15:
            r1 = 0
            return r1
    }

    public final void g() {
            r7 = this;
            android.media.metrics.PlaybackMetrics$Builder r0 = r7.f7925k
            r1 = 0
            if (r0 == 0) goto L6f
            boolean r2 = r7.f7914B
            if (r2 == 0) goto L6f
            int r2 = r7.f7913A
            A1.i.f(r0, r2)
            android.media.metrics.PlaybackMetrics$Builder r0 = r7.f7925k
            int r2 = r7.f7937y
            A1.j.e(r0, r2)
            android.media.metrics.PlaybackMetrics$Builder r0 = r7.f7925k
            int r2 = r7.f7938z
            A1.k.e(r0, r2)
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.f7922h
            java.lang.String r2 = r7.f7924j
            java.lang.Object r0 = r0.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            android.media.metrics.PlaybackMetrics$Builder r2 = r7.f7925k
            r3 = 0
            if (r0 != 0) goto L2e
            r5 = r3
            goto L32
        L2e:
            long r5 = r0.longValue()
        L32:
            C3.W.b(r2, r5)
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.f7923i
            java.lang.String r2 = r7.f7924j
            java.lang.Object r0 = r0.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            android.media.metrics.PlaybackMetrics$Builder r2 = r7.f7925k
            if (r0 != 0) goto L45
            r5 = r3
            goto L49
        L45:
            long r5 = r0.longValue()
        L49:
            J3.C1347k0.b(r2, r5)
            android.media.metrics.PlaybackMetrics$Builder r2 = r7.f7925k
            if (r0 == 0) goto L5a
            long r5 = r0.longValue()
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L5a
            r0 = 1
            goto L5b
        L5a:
            r0 = r1
        L5b:
            J3.C1349l0.b(r2, r0)
            android.media.metrics.PlaybackMetrics$Builder r0 = r7.f7925k
            android.media.metrics.PlaybackMetrics r0 = J3.C1351m0.a(r0)
            J3.N0 r2 = new J3.N0
            r3 = 0
            r2.<init>(r7, r3, r0)
            java.util.concurrent.Executor r0 = r7.f7916b
            r0.execute(r2)
        L6f:
            r0 = 0
            r7.f7925k = r0
            r7.f7924j = r0
            r7.f7913A = r1
            r7.f7937y = r1
            r7.f7938z = r1
            r7.f7932s = r0
            r7.f7933t = r0
            r7.f7934u = r0
            r7.f7914B = r1
            return
    }

    public final void h(p509z3.M r9, R3.InterfaceC1871v.b r10) {
            r8 = this;
            android.media.metrics.PlaybackMetrics$Builder r0 = r8.f7925k
            if (r10 != 0) goto L5
            goto Le
        L5:
            java.lang.Object r10 = r10.f16825a
            int r10 = r9.b(r10)
            r1 = -1
            if (r10 != r1) goto Lf
        Le:
            return
        Lf:
            z3.M$b r1 = r8.f7921g
            r2 = 0
            r9.f(r10, r1, r2)
            int r10 = r1.f86506c
            z3.M$d r1 = r8.f7920f
            r9.n(r10, r1)
            z3.w r9 = r1.f86534c
            z3.w$g r9 = r9.f86990b
            r10 = 2
            r3 = 1
            if (r9 != 0) goto L25
            goto L3a
        L25:
            android.net.Uri r2 = r9.f87082a
            java.lang.String r9 = r9.f87083b
            int r9 = C3.d0.F(r2, r9)
            if (r9 == 0) goto L39
            if (r9 == r3) goto L37
            if (r9 == r10) goto L35
            r2 = r3
            goto L3a
        L35:
            r2 = 4
            goto L3a
        L37:
            r2 = 5
            goto L3a
        L39:
            r2 = 3
        L3a:
            J3.z0.a(r0, r2)
            long r4 = r1.f86544n
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 == 0) goto L5f
            boolean r9 = r1.l
            if (r9 != 0) goto L5f
            boolean r9 = r1.f86541j
            if (r9 != 0) goto L5f
            boolean r9 = r1.a()
            if (r9 != 0) goto L5f
            long r4 = r1.f86544n
            long r4 = C3.d0.e0(r4)
            J3.B0.b(r0, r4)
        L5f:
            boolean r9 = r1.a()
            if (r9 == 0) goto L66
            goto L67
        L66:
            r10 = r3
        L67:
            J3.C0.b(r0, r10)
            r8.f7914B = r3
            return
    }

    public final void i(J3.InterfaceC1328b.a r1, java.lang.String r2) {
            r0 = this;
            R3.v$b r1 = r1.f7952d
            if (r1 == 0) goto La
            boolean r1 = r1.b()
            if (r1 != 0) goto L16
        La:
            java.lang.String r1 = r0.f7924j
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L13
            goto L16
        L13:
            r0.g()
        L16:
            java.util.HashMap<java.lang.String, java.lang.Long> r1 = r0.f7922h
            r1.remove(r2)
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r0.f7923i
            r0.remove(r2)
            return
    }

    public final void j(int r4, long r5, p509z3.r r7, int r8) {
            r3 = this;
            r0 = 0
            android.media.metrics.TrackChangeEvent$Builder r4 = J3.s0.a(r4)
            long r1 = r3.f7919e
            long r5 = r5 - r1
            android.media.metrics.TrackChangeEvent$Builder r4 = J3.C1357p0.b(r4, r5)
            r5 = 1
            if (r7 == 0) goto L90
            J3.O.c(r4)
            r6 = 2
            if (r8 == r5) goto L1e
            r1 = 3
            if (r8 == r6) goto L1f
            if (r8 == r1) goto L1c
            r1 = r5
            goto L1f
        L1c:
            r1 = 4
            goto L1f
        L1e:
            r1 = r6
        L1f:
            J3.P.c(r4, r1)
            java.lang.String r8 = r7.f86914n
            if (r8 == 0) goto L29
            J3.Q.a(r4, r8)
        L29:
            java.lang.String r8 = r7.f86915o
            if (r8 == 0) goto L30
            J3.S.b(r4, r8)
        L30:
            java.lang.String r8 = r7.f86912k
            if (r8 == 0) goto L37
            J3.T.b(r4, r8)
        L37:
            r8 = -1
            int r1 = r7.f86911j
            if (r1 == r8) goto L3f
            J3.U.b(r4, r1)
        L3f:
            int r1 = r7.f86922v
            if (r1 == r8) goto L46
            J3.V.a(r4, r1)
        L46:
            int r1 = r7.w
            if (r1 == r8) goto L4d
            J3.W.b(r4, r1)
        L4d:
            int r1 = r7.f86885G
            if (r1 == r8) goto L54
            J3.X.a(r4, r1)
        L54:
            int r1 = r7.f86886H
            if (r1 == r8) goto L5b
            J3.A0.a(r4, r1)
        L5b:
            java.lang.String r1 = r7.f86905d
            if (r1 == 0) goto L84
            int r2 = C3.d0.f1720a
            java.lang.String r2 = "-"
            java.lang.String[] r8 = r1.split(r2, r8)
            r1 = r8[r0]
            int r2 = r8.length
            if (r2 < r6) goto L6f
            r6 = r8[r5]
            goto L70
        L6f:
            r6 = 0
        L70:
            android.util.Pair r6 = android.util.Pair.create(r1, r6)
            java.lang.Object r8 = r6.first
            java.lang.String r8 = (java.lang.String) r8
            J3.F0.a(r4, r8)
            java.lang.Object r6 = r6.second
            if (r6 == 0) goto L84
            java.lang.String r6 = (java.lang.String) r6
            J3.G0.a(r4, r6)
        L84:
            float r6 = r7.f86925z
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 == 0) goto L93
            J3.H0.a(r4, r6)
            goto L93
        L90:
            J3.I0.a(r4)
        L93:
            r3.f7914B = r5
            android.media.metrics.TrackChangeEvent r4 = J3.J0.a(r4)
            J3.K0 r5 = new J3.K0
            r5.<init>(r3, r0, r4)
            java.util.concurrent.Executor r3 = r3.f7916b
            r3.execute(r5)
            return
    }

    @Override // J3.InterfaceC1328b
    public final void onPlayerError(p509z3.D r1) {
            r0 = this;
            r0.f7928o = r1
            return
    }

    @Override // J3.InterfaceC1328b
    public final void onPositionDiscontinuity(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L5
            r1.f7935v = r0
        L5:
            r1.l = r2
            return
    }

    @Override // J3.InterfaceC1328b
    public final void onVideoSizeChanged(p509z3.W r5) {
            r4 = this;
            J3.O0$b r0 = r4.f7929p
            if (r0 == 0) goto L27
            z3.r r1 = r0.f7941a
            int r2 = r1.w
            r3 = -1
            if (r2 != r3) goto L27
            z3.r$a r1 = r1.a()
            int r2 = r5.f86692a
            r1.f86966u = r2
            int r5 = r5.f86693b
            r1.f86967v = r5
            z3.r r5 = new z3.r
            r5.<init>(r1)
            J3.O0$b r1 = new J3.O0$b
            int r2 = r0.f7942b
            java.lang.String r0 = r0.f7943c
            r1.<init>(r5, r2, r0)
            r4.f7929p = r1
        L27:
            return
    }
}
