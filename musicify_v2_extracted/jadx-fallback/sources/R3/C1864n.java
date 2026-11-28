package R3;

/* JADX INFO: renamed from: R3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1864n implements R3.InterfaceC1871v.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R3.C1864n.a f16769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f.a f16770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p450w4.e f16771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f16776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f16777i;

    /* JADX INFO: renamed from: R3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Z3.C2803k f16778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashMap f16779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.HashMap f16780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public F3.f.a f16781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f16782e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p450w4.e f16783f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f16784g;

        public a(Z3.C2803k r1, p450w4.e r2) {
                r0 = this;
                r0.<init>()
                r0.f16778a = r1
                r0.f16783f = r2
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                r0.f16779b = r1
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                r0.f16780c = r1
                r1 = 1
                r0.f16782e = r1
                r1 = 3
                r0.f16784g = r1
                return
        }

        public final R3.InterfaceC1871v.a a(int r6) throws java.lang.ClassNotFoundException {
                r5 = this;
                java.util.HashMap r0 = r5.f16780c
                java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
                java.lang.Object r1 = r0.get(r1)
                R3.v$a r1 = (R3.InterfaceC1871v.a) r1
                if (r1 == 0) goto Lf
                return r1
            Lf:
                java.util.HashMap r1 = r5.f16779b
                java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
                java.lang.Object r2 = r1.get(r2)
                Tf.r r2 = (Tf.r) r2
                if (r2 == 0) goto L1f
                goto L8b
            L1f:
                F3.f$a r2 = r5.f16781d
                r2.getClass()
                java.lang.Class<R3.v$a> r3 = R3.InterfaceC1871v.a.class
                if (r6 == 0) goto L74
                r4 = 1
                if (r6 == r4) goto L64
                r4 = 2
                if (r6 == r4) goto L57
                r4 = 3
                if (r6 == r4) goto L47
                r3 = 4
                if (r6 != r3) goto L3b
                R3.m r3 = new R3.m
                r3.<init>(r5, r2)
            L39:
                r2 = r3
                goto L84
            L3b:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Unrecognized contentType: "
                java.lang.String r6 = F9.c.a(r6, r0)
                r5.<init>(r6)
                throw r5
            L47:
                java.lang.String r2 = "androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory"
                java.lang.Class r2 = java.lang.Class.forName(r2)
                java.lang.Class r2 = r2.asSubclass(r3)
                R3.l r3 = new R3.l
                r3.<init>(r2)
                goto L39
            L57:
                java.lang.Class<androidx.media3.exoplayer.hls.HlsMediaSource$Factory> r4 = androidx.media3.exoplayer.hls.HlsMediaSource.Factory.class
                java.lang.Class r3 = r4.asSubclass(r3)
                R3.k r4 = new R3.k
                r4.<init>(r3, r2)
            L62:
                r2 = r4
                goto L84
            L64:
                java.lang.String r4 = "androidx.media3.exoplayer.smoothstreaming.SsMediaSource$Factory"
                java.lang.Class r4 = java.lang.Class.forName(r4)
                java.lang.Class r3 = r4.asSubclass(r3)
                R3.j r4 = new R3.j
                r4.<init>(r3, r2)
                goto L62
            L74:
                java.lang.String r4 = "androidx.media3.exoplayer.dash.DashMediaSource$Factory"
                java.lang.Class r4 = java.lang.Class.forName(r4)
                java.lang.Class r3 = r4.asSubclass(r3)
                R3.i r4 = new R3.i
                r4.<init>(r3, r2)
                goto L62
            L84:
                java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
                r1.put(r3, r2)
            L8b:
                java.lang.Object r1 = r2.get()
                R3.v$a r1 = (R3.InterfaceC1871v.a) r1
                r1.d()
                w4.e r2 = r5.f16783f
                r1.a(r2)
                boolean r2 = r5.f16782e
                r1.c(r2)
                int r5 = r5.f16784g
                r1.e(r5)
                java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
                r0.put(r5, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: R3.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Z3.InterfaceC2806n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f16785a;

        public b(p509z3.r r1) {
                r0 = this;
                r0.<init>()
                r0.f16785a = r1
                return
        }

        @Override // Z3.InterfaceC2806n
        public final void a(Z3.InterfaceC2808p r5) {
                r4 = this;
                r0 = 0
                r1 = 3
                Z3.M r0 = r5.track(r0, r1)
                Z3.F$b r1 = new Z3.F$b
                r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r1.<init>(r2)
                r5.b(r1)
                r5.endTracks()
                z3.r r4 = r4.f16785a
                z3.r$a r5 = r4.a()
                java.lang.String r1 = "text/x-unknown"
                java.lang.String r1 = p509z3.A.n(r1)
                r5.f86959n = r1
                java.lang.String r4 = r4.f86915o
                r5.f86956j = r4
                J3.C1365w.a(r5, r0)
                return
        }

        @Override // Z3.InterfaceC2806n
        public final boolean b(Z3.InterfaceC2807o r1) {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // Z3.InterfaceC2806n
        public final int c(Z3.InterfaceC2807o r1, Z3.E r2) throws java.io.IOException {
                r0 = this;
                r0 = 2147483647(0x7fffffff, float:NaN)
                Z3.j r1 = (Z3.C2802j) r1
                int r0 = r1.g(r0)
                r1 = -1
                if (r0 != r1) goto Ld
                return r1
            Ld:
                r0 = 0
                return r0
        }

        @Override // Z3.InterfaceC2806n
        public final void release() {
                r0 = this;
                return
        }

        @Override // Z3.InterfaceC2806n
        public final void seek(long r1, long r3) {
                r0 = this;
                return
        }
    }

    public C1864n(F3.f.a r3, Z3.C2803k r4) {
            r2 = this;
            w4.e r0 = new w4.e
            r0.<init>()
            r2.<init>()
            r2.f16770b = r3
            r2.f16771c = r0
            R3.n$a r1 = new R3.n$a
            r1.<init>(r4, r0)
            r2.f16769a = r1
            F3.f$a r4 = r1.f16781d
            if (r3 == r4) goto L23
            r1.f16781d = r3
            java.util.HashMap r3 = r1.f16779b
            r3.clear()
            java.util.HashMap r3 = r1.f16780c
            r3.clear()
        L23:
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f16772d = r3
            r2.f16773e = r3
            r2.f16774f = r3
            r3 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r2.f16775g = r3
            r2.f16776h = r3
            r3 = 1
            r2.f16777i = r3
            return
    }

    public static R3.InterfaceC1871v.a f(java.lang.Class r1, F3.f.a r2) {
            java.lang.Class<F3.f$a> r0 = F3.f.a.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.Exception -> L15
            java.lang.reflect.Constructor r1 = r1.getConstructor(r0)     // Catch: java.lang.Exception -> L15
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Exception -> L15
            java.lang.Object r1 = r1.newInstance(r2)     // Catch: java.lang.Exception -> L15
            R3.v$a r1 = (R3.InterfaceC1871v.a) r1     // Catch: java.lang.Exception -> L15
            return r1
        L15:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            r2.<init>(r1)
            throw r2
    }

    @Override // R3.InterfaceC1871v.a
    public final void a(p450w4.e r2) {
            r1 = this;
            r1.f16771c = r2
            R3.n$a r1 = r1.f16769a
            r1.f16783f = r2
            Z3.k r0 = r1.f16778a
            monitor-enter(r0)
            r0.f28101c = r2     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            java.util.HashMap r1 = r1.f16780c
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r1.next()
            R3.v$a r0 = (R3.InterfaceC1871v.a) r0
            r0.a(r2)
            goto L16
        L26:
            return
        L27:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
            throw r1
        L29:
            r1 = move-exception
            goto L27
    }

    @Override // R3.InterfaceC1871v.a
    public final R3.InterfaceC1871v b(p509z3.C7059w r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = 1
            z3.w$g r3 = r1.f86990b
            r3.getClass()
            z3.w$g r3 = r1.f86990b
            android.net.Uri r3 = r3.f87082a
            java.lang.String r3 = r3.getScheme()
            r4 = 0
            if (r3 == 0) goto L1f
            java.lang.String r5 = "ssai"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L1e
            goto L1f
        L1e:
            throw r4
        L1f:
            z3.w$g r3 = r1.f86990b
            java.lang.String r3 = r3.f87083b
            java.lang.String r5 = "application/x-image-uri"
            boolean r3 = java.util.Objects.equals(r3, r5)
            if (r3 != 0) goto L234
            z3.w$g r3 = r1.f86990b
            android.net.Uri r4 = r3.f87082a
            java.lang.String r3 = r3.f87083b
            int r3 = C3.d0.F(r4, r3)
            z3.w$g r4 = r1.f86990b
            long r4 = r4.f87089h
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 == 0) goto L59
            R3.n$a r4 = r0.f16769a
            Z3.k r4 = r4.f16778a
            monitor-enter(r4)
            r4.f28103e = r2     // Catch: java.lang.Throwable -> L56
            monitor-exit(r4)
            R3.n$a r4 = r0.f16769a
            Z3.k r5 = r4.f16778a
            monitor-enter(r5)
            r5.f28104f = r2     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)
            goto L59
        L53:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            throw r0
        L56:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            throw r0
        L59:
            R3.n$a r4 = r0.f16769a     // Catch: java.lang.ClassNotFoundException -> L22d
            R3.v$a r3 = r4.a(r3)     // Catch: java.lang.ClassNotFoundException -> L22d
            z3.w$f r4 = r1.f86991c
            z3.w$f$a r4 = r4.a()
            z3.w$f r5 = r1.f86991c
            long r8 = r5.f87065a
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L71
            long r8 = r0.f16772d
            r4.f87070a = r8
        L71:
            float r8 = r5.f87068d
            r9 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 != 0) goto L7e
            float r8 = r0.f16775g
            r4.f87073d = r8
        L7e:
            float r8 = r5.f87069e
            int r8 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r8 != 0) goto L88
            float r8 = r0.f16776h
            r4.f87074e = r8
        L88:
            long r8 = r5.f87066b
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 != 0) goto L92
            long r8 = r0.f16773e
            r4.f87071b = r8
        L92:
            long r8 = r5.f87067c
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 != 0) goto L9c
            long r5 = r0.f16774f
            r4.f87072c = r5
        L9c:
            z3.w$f r5 = new z3.w$f
            r5.<init>(r4)
            z3.w$f r4 = r1.f86991c
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto Lb7
            z3.w$b r1 = r1.a()
            z3.w$f$a r4 = r5.a()
            r1.l = r4
            z3.w r1 = r1.a()
        Lb7:
            R3.v r3 = r3.b(r1)
            z3.w$g r4 = r1.f86990b
            Uf.E<z3.w$j> r4 = r4.f87088g
            boolean r5 = r4.isEmpty()
            r6 = 0
            if (r5 != 0) goto L1ab
            int r5 = r4.size()
            int r5 = r5 + r2
            R3.v[] r5 = new R3.InterfaceC1871v[r5]
            r5[r6] = r3
            r3 = r6
        Ld0:
            int r7 = r4.size()
            if (r3 >= r7) goto L1a6
            boolean r7 = r0.f16777i
            r8 = -1
            if (r7 == 0) goto L18a
            z3.r$a r7 = new z3.r$a
            r7.<init>()
            java.lang.Object r9 = r4.get(r3)
            z3.w$j r9 = (p509z3.C7059w.j) r9
            java.lang.String r9 = r9.f87107b
            java.lang.String r9 = p509z3.A.n(r9)
            r7.f86959n = r9
            java.lang.Object r9 = r4.get(r3)
            z3.w$j r9 = (p509z3.C7059w.j) r9
            java.lang.String r9 = r9.f87108c
            r7.f86950d = r9
            java.lang.Object r9 = r4.get(r3)
            z3.w$j r9 = (p509z3.C7059w.j) r9
            int r9 = r9.f87109d
            r7.f86951e = r9
            java.lang.Object r9 = r4.get(r3)
            z3.w$j r9 = (p509z3.C7059w.j) r9
            int r9 = r9.f87110e
            r7.f86952f = r9
            java.lang.Object r9 = r4.get(r3)
            z3.w$j r9 = (p509z3.C7059w.j) r9
            java.lang.String r9 = r9.f87111f
            r7.f86948b = r9
            java.lang.Object r9 = r4.get(r3)
            z3.w$j r9 = (p509z3.C7059w.j) r9
            java.lang.String r9 = r9.f87112g
            r7.f86947a = r9
            z3.r r9 = new z3.r
            r9.<init>(r7)
            H6.b r7 = new H6.b
            r10 = 2
            r7.<init>(r0, r10, r9)
            F3.f$a r13 = r0.f16770b
            A6.k r14 = new A6.k
            r14.<init>(r7)
            androidx.media3.exoplayer.drm.d r7 = new androidx.media3.exoplayer.drm.d
            r7.<init>()
            V3.h r10 = new V3.h
            r10.<init>(r8)
            w4.e r8 = r0.f16771c
            boolean r8 = r8.a(r9)
            if (r8 == 0) goto L161
            z3.r$a r8 = r9.a()
            java.lang.String r11 = "application/x-media3-cues"
            java.lang.String r11 = p509z3.A.n(r11)
            r8.f86959n = r11
            java.lang.String r11 = r9.f86915o
            r8.f86956j = r11
            w4.e r11 = r0.f16771c
            int r9 = r11.b(r9)
            r8.f86937L = r9
            z3.r r9 = new z3.r
            r9.<init>(r8)
        L161:
            r18 = r9
            int r8 = r3 + 1
            java.lang.Object r9 = r4.get(r3)
            z3.w$j r9 = (p509z3.C7059w.j) r9
            android.net.Uri r9 = r9.f87106a
            java.lang.String r9 = r9.toString()
            z3.w r12 = p509z3.C7059w.c(r9)
            z3.w$g r9 = r12.f86990b
            r9.getClass()
            R3.G r11 = new R3.G
            androidx.media3.exoplayer.drm.k r15 = r7.get(r12)
            r17 = 1048576(0x100000, float:1.469368E-39)
            r16 = r10
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r5[r8] = r11
            goto L1a3
        L18a:
            F3.f$a r7 = r0.f16770b
            r7.getClass()
            V3.h r9 = new V3.h
            r9.<init>(r8)
            int r8 = r3 + 1
            java.lang.Object r10 = r4.get(r3)
            z3.w$j r10 = (p509z3.C7059w.j) r10
            R3.O r11 = new R3.O
            r11.<init>(r10, r7, r9)
            r5[r8] = r11
        L1a3:
            int r3 = r3 + r2
            goto Ld0
        L1a6:
            R3.B r3 = new R3.B
            r3.<init>(r5)
        L1ab:
            z3.w$d r0 = r1.f86993e
            long r4 = r0.f87022b
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 != 0) goto L1c2
            long r4 = r0.f87024d
            r9 = -9223372036854775808
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 != 0) goto L1c2
            boolean r0 = r0.f87026f
            if (r0 != 0) goto L1c2
            goto L21b
        L1c2:
            R3.e$a r0 = new R3.e$a
            r0.<init>(r3)
            z3.w$d r3 = r1.f86993e
            long r4 = r3.f87022b
            int r7 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r7 < 0) goto L1d0
            r6 = r2
        L1d0:
            F3.m.n(r6)
            boolean r6 = r0.f16739h
            r6 = r6 ^ r2
            F3.m.y(r6)
            r0.f16733b = r4
            long r4 = r3.f87024d
            boolean r6 = r0.f16739h
            r6 = r6 ^ r2
            F3.m.y(r6)
            r0.f16734c = r4
            boolean r4 = r3.f87027g
            r4 = r4 ^ r2
            boolean r5 = r0.f16739h
            r5 = r5 ^ r2
            F3.m.y(r5)
            r0.f16735d = r4
            boolean r4 = r3.f87025e
            boolean r5 = r0.f16739h
            r5 = r5 ^ r2
            F3.m.y(r5)
            r0.f16736e = r4
            boolean r4 = r3.f87026f
            boolean r5 = r0.f16739h
            r5 = r5 ^ r2
            F3.m.y(r5)
            r0.f16737f = r4
            boolean r3 = r3.f87028h
            boolean r4 = r0.f16739h
            r4 = r4 ^ r2
            F3.m.y(r4)
            r0.f16738g = r3
            boolean r3 = r0.f16739h
            r3 = r3 ^ r2
            F3.m.y(r3)
            r0.f16739h = r2
            R3.e r3 = new R3.e
            r3.<init>(r0)
        L21b:
            z3.w$g r0 = r1.f86990b
            r0.getClass()
            z3.w$g r0 = r1.f86990b
            z3.w$a r0 = r0.f87085d
            if (r0 != 0) goto L227
            return r3
        L227:
            java.lang.String r0 = "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider."
            C3.C1005x.g(r0)
            return r3
        L22d:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        L234:
            z3.w$g r0 = r1.f86990b
            long r0 = r0.f87089h
            int r0 = C3.d0.f1720a
            throw r4
    }

    @Override // R3.InterfaceC1871v.a
    @java.lang.Deprecated
    public final void c(boolean r2) {
            r1 = this;
            r1.f16777i = r2
            R3.n$a r1 = r1.f16769a
            r1.f16782e = r2
            Z3.k r0 = r1.f16778a
            monitor-enter(r0)
            r0.f28100b = r2     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)
            java.util.HashMap r1 = r1.f16780c
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r1.next()
            R3.v$a r0 = (R3.InterfaceC1871v.a) r0
            r0.c(r2)
            goto L16
        L26:
            return
        L27:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r1
    }

    @Override // R3.InterfaceC1871v.a
    public final void d() {
            r0 = this;
            R3.n$a r0 = r0.f16769a
            r0.getClass()
            return
    }

    @Override // R3.InterfaceC1871v.a
    public final void e(int r1) {
            r0 = this;
            R3.n$a r0 = r0.f16769a
            r0.f16784g = r1
            Z3.k r0 = r0.f16778a
            monitor-enter(r0)
            r0.f28102d = r1     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return
        Lb:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r1
    }
}
