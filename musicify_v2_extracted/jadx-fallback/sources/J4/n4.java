package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n4 extends p509z3.C7055s {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p509z3.M {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final java.lang.Object f8834j = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p509z3.C7059w f8835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f8836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f8837g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final p509z3.C7059w.f f8838h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f8839i;

        static {
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                J4.n4.a.f8834j = r0
                return
        }

        public a(J4.n4 r3) {
                r2 = this;
                r2.<init>()
                z3.w r0 = r3.c()
                r2.f8835e = r0
                boolean r0 = r3.k()
                r2.f8836f = r0
                boolean r0 = r3.i()
                r2.f8837g = r0
                boolean r0 = r3.l0()
                if (r0 == 0) goto L1e
                z3.w$f r0 = p509z3.C7059w.f.f87059f
                goto L1f
            L1e:
                r0 = 0
            L1f:
                r2.f8838h = r0
                long r0 = r3.getContentDuration()
                long r0 = C3.d0.N(r0)
                r2.f8839i = r0
                return
        }

        @Override // p509z3.M
        public final int b(java.lang.Object r1) {
                r0 = this;
                java.lang.Object r0 = J4.n4.a.f8834j
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto La
                r0 = 0
                return r0
            La:
                r0 = -1
                return r0
        }

        @Override // p509z3.M
        public final z3.M.b f(int r11, z3.M.b r12, boolean r13) {
                r10 = this;
                java.lang.Object r1 = J4.n4.a.f8834j
                r12.getClass()
                z3.a r8 = p509z3.C7038a.f86695f
                r9 = 0
                r3 = 0
                long r4 = r10.f8839i
                r6 = 0
                r2 = r1
                r0 = r12
                r0.i(r1, r2, r3, r4, r6, r8, r9)
                r10 = 0
                r0.f86509f = r10
                return r0
        }

        @Override // p509z3.M
        public final int h() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // p509z3.M
        public final java.lang.Object l(int r1) {
                r0 = this;
                java.lang.Object r0 = J4.n4.a.f8834j
                return r0
        }

        @Override // p509z3.M
        public final z3.M.d m(int r22, z3.M.d r23, long r24) {
                r21 = this;
                r0 = r21
                java.lang.Object r1 = J4.n4.a.f8834j
                long r2 = r0.f8839i
                r17 = 0
                r15 = r2
                z3.w r2 = r0.f8835e
                r3 = 0
                r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                boolean r10 = r0.f8836f
                boolean r11 = r0.f8837g
                z3.w$f r12 = r0.f8838h
                r13 = 0
                r18 = 0
                r19 = 0
                r0 = r23
                r0.b(r1, r2, r3, r4, r6, r8, r10, r11, r12, r13, r15, r17, r18, r19)
                r1 = 0
                r0.l = r1
                return r0
        }

        @Override // p509z3.M
        public final int o() {
                r0 = this;
                r0 = 1
                return r0
        }
    }

    @Override // p509z3.F
    public final p509z3.Q A() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.Q r0 = r0.A()
            return r0
    }

    @Override // p509z3.F
    public final boolean B() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.B()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final B3.c C() {
            r0 = this;
            r0.q0()
            B3.c r0 = super.C()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    @java.lang.Deprecated
    public final void D(boolean r1) {
            r0 = this;
            r0.q0()
            super.D(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void E(p509z3.y r1) {
            r0 = this;
            r0.q0()
            super.E(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void F() {
            r0 = this;
            r0.q0()
            super.F()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    @java.lang.Deprecated
    public final void G() {
            r0 = this;
            r0.q0()
            super.G()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final p509z3.P H() {
            r0 = this;
            r0.q0()
            z3.P r0 = super.H()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void I() {
            r0 = this;
            r0.q0()
            super.I()
            return
    }

    @Override // p509z3.F
    public final int J() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.J()
            return r0
    }

    @Override // p509z3.F
    public final long K() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.K()
            return r0
    }

    @Override // p509z3.F
    public final z3.F.a L() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.F$a r0 = r0.L()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void M(p509z3.P r1) {
            r0 = this;
            r0.q0()
            super.M(r1)
            return
    }

    @Override // p509z3.F
    public final long N() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.N()
            return r0
    }

    @Override // p509z3.F
    public final p509z3.W O() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.W r0 = r0.O()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void P(p509z3.C7059w r1, int r2) {
            r0 = this;
            r0.q0()
            super.P(r1, r2)
            return
    }

    @Override // p509z3.F
    public final p509z3.C7052o Q() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.o r0 = r0.Q()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void R(int r1, int r2) {
            r0 = this;
            r0.q0()
            super.R(r1, r2)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void S(p509z3.C7059w r1) {
            r0 = this;
            r0.q0()
            super.S(r1)
            return
    }

    @Override // p509z3.F
    public final void T(java.util.List<p509z3.C7059w> r1, int r2, long r3) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.T(r1, r2, r3)
            return
    }

    @Override // p509z3.F
    public final long U() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.U()
            return r0
    }

    @Override // p509z3.F
    public final void V(int r1, java.util.List<p509z3.C7059w> r2) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.V(r1, r2)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void W(p509z3.C7059w r1, long r2) {
            r0 = this;
            r0.q0()
            super.W(r1, r2)
            return
    }

    @Override // p509z3.F
    public final p509z3.y X() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.y r0 = r0.X()
            return r0
    }

    @Override // p509z3.F
    public final void Y(z3.F.c r4) {
            r3 = this;
            r3.q0()
            java.util.IdentityHashMap<z3.F$c, z3.s$a> r0 = r3.f86972b
            monitor-enter(r0)
            java.util.IdentityHashMap<z3.F$c, z3.s$a> r1 = r3.f86972b     // Catch: java.lang.Throwable -> L16
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L16
            z3.s$a r1 = (p509z3.C7055s.a) r1     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            z3.s$a r1 = new z3.s$a     // Catch: java.lang.Throwable -> L16
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r3 = move-exception
            goto L24
        L18:
            z3.F r2 = r3.f86971a     // Catch: java.lang.Throwable -> L16
            r2.Y(r1)     // Catch: java.lang.Throwable -> L16
            java.util.IdentityHashMap<z3.F$c, z3.s$a> r3 = r3.f86972b     // Catch: java.lang.Throwable -> L16
            r3.put(r4, r1)     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r3
    }

    @Override // p509z3.F
    public final int Z() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.Z()
            return r0
    }

    @Override // p509z3.F
    public final p509z3.D a() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.D r0 = r0.a()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void a0(int r1, int r2) {
            r0 = this;
            r0.q0()
            super.a0(r1, r2)
            return
    }

    @Override // p509z3.F
    public final void b(p509z3.E r1) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.b(r1)
            return
    }

    @Override // p509z3.F
    public final void b0(int r1, int r2, int r3) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.b0(r1, r2, r3)
            return
    }

    @Override // p509z3.F
    public final p509z3.C7059w c() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.w r0 = r0.c()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void c0(java.util.List<p509z3.C7059w> r1) {
            r0 = this;
            r0.q0()
            super.c0(r1)
            return
    }

    public final z3.F.d d() {
            r17 = this;
            r0 = r17
            r1 = 16
            boolean r1 = r0.h(r1)
            r2 = 17
            boolean r2 = r0.h(r2)
            r3 = 0
            if (r2 == 0) goto L17
            int r4 = r0.Z()
            r7 = r4
            goto L18
        L17:
            r7 = r3
        L18:
            r4 = 1
            if (r7 < 0) goto L1d
            r5 = r4
            goto L1e
        L1d:
            r5 = r3
        L1e:
            F3.m.y(r5)
            if (r2 == 0) goto L29
            int r5 = r0.getCurrentPeriodIndex()
            r10 = r5
            goto L2a
        L29:
            r10 = r3
        L2a:
            if (r10 < 0) goto L2e
            r5 = r4
            goto L2f
        L2e:
            r5 = r3
        L2f:
            F3.m.y(r5)
            r5 = 0
            if (r2 == 0) goto L63
            z3.M r2 = r0.getCurrentTimeline()
            boolean r8 = r2.p()
            if (r8 != 0) goto L63
            int r8 = r2.o()
            if (r7 >= r8) goto L48
            r8 = r4
            goto L49
        L48:
            r8 = r3
        L49:
            F3.m.y(r8)
            z3.M$d r8 = new z3.M$d
            r8.<init>()
            z3.M$d r2 = r2.m(r7, r8, r5)
            int r8 = r2.f86545o
            int r2 = r2.f86546p
            int r2 = C3.d0.j(r10, r8, r2)
            if (r10 != r2) goto L60
            r3 = r4
        L60:
            F3.m.y(r3)
        L63:
            r2 = r5
            z3.F$d r5 = new z3.F$d
            if (r1 == 0) goto L6e
            z3.w r4 = r0.c()
        L6c:
            r8 = r4
            goto L70
        L6e:
            r4 = 0
            goto L6c
        L70:
            if (r1 == 0) goto L77
            long r11 = r0.getCurrentPosition()
            goto L78
        L77:
            r11 = r2
        L78:
            if (r1 == 0) goto L7e
            long r2 = r0.getContentPosition()
        L7e:
            r13 = r2
            r2 = -1
            if (r1 == 0) goto L88
            int r3 = r0.getCurrentAdGroupIndex()
            r15 = r3
            goto L89
        L88:
            r15 = r2
        L89:
            if (r1 == 0) goto L8f
            int r2 = r0.getCurrentAdIndexInAdGroup()
        L8f:
            r16 = r2
            r6 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r13, r15, r16)
            return r5
    }

    @Override // p509z3.C7055s, p509z3.F
    public final boolean d0() {
            r0 = this;
            r0.q0()
            boolean r0 = super.d0()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    @java.lang.Deprecated
    public final void e0(int r1) {
            r0 = this;
            r0.q0()
            super.e0(r1)
            return
    }

    @Override // p509z3.F
    public final int f() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.f()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void f0(J4.i4.g r1) {
            r0 = this;
            r0.q0()
            super.f0(r1)
            return
    }

    public final J4.u4 g() {
            r23 = this;
            r0 = 16
            r1 = r23
            boolean r0 = r1.h(r0)
            J4.u4 r1 = new J4.u4
            z3.F$d r2 = r23.d()
            r3 = 0
            if (r0 == 0) goto L19
            boolean r4 = r23.isPlayingAd()
            if (r4 == 0) goto L19
            r4 = 1
            goto L1a
        L19:
            r4 = r3
        L1a:
            long r5 = android.os.SystemClock.elapsedRealtime()
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r0 == 0) goto L2a
            long r9 = r23.getDuration()
            goto L2b
        L2a:
            r9 = r7
        L2b:
            r11 = 0
            if (r0 == 0) goto L34
            long r13 = r23.getBufferedPosition()
            goto L35
        L34:
            r13 = r11
        L35:
            if (r0 == 0) goto L3b
            int r3 = r23.getBufferedPercentage()
        L3b:
            if (r0 == 0) goto L42
            long r15 = r23.getTotalBufferedDuration()
            goto L43
        L42:
            r15 = r11
        L43:
            if (r0 == 0) goto L4a
            long r17 = r23.K()
            goto L4c
        L4a:
            r17 = r7
        L4c:
            if (r0 == 0) goto L52
            long r7 = r23.getContentDuration()
        L52:
            if (r0 == 0) goto L58
            long r11 = r23.getContentBufferedPosition()
        L58:
            r19 = r9
            r10 = r3
            r3 = r4
            r4 = r5
            r21 = r15
            r15 = r7
            r6 = r19
            r8 = r13
            r13 = r17
            r17 = r11
            r11 = r21
            r1.<init>(r2, r3, r4, r6, r8, r10, r11, r13, r15, r17)
            return r1
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void g0() {
            r0 = this;
            r0.q0()
            super.g0()
            return
    }

    @Override // p509z3.F
    public final p509z3.C7043f getAudioAttributes() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.f r0 = r0.getAudioAttributes()
            return r0
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.getBufferedPercentage()
            return r0
    }

    @Override // p509z3.F
    public final long getBufferedPosition() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.getBufferedPosition()
            return r0
    }

    @Override // p509z3.F
    public final long getContentBufferedPosition() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.getContentBufferedPosition()
            return r0
    }

    @Override // p509z3.F
    public final long getContentDuration() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.getContentDuration()
            return r0
    }

    @Override // p509z3.F
    public final long getContentPosition() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.getContentPosition()
            return r0
    }

    @Override // p509z3.F
    public final int getCurrentAdGroupIndex() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.getCurrentAdGroupIndex()
            return r0
    }

    @Override // p509z3.F
    public final int getCurrentAdIndexInAdGroup() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.getCurrentAdIndexInAdGroup()
            return r0
    }

    @Override // p509z3.F
    public final int getCurrentPeriodIndex() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.getCurrentPeriodIndex()
            return r0
    }

    @Override // p509z3.F
    public final long getCurrentPosition() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.getCurrentPosition()
            return r0
    }

    @Override // p509z3.F
    public final p509z3.M getCurrentTimeline() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.M r0 = r0.getCurrentTimeline()
            return r0
    }

    @Override // p509z3.F
    public final long getDuration() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.getDuration()
            return r0
    }

    @Override // p509z3.F
    public final boolean getPlayWhenReady() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.getPlayWhenReady()
            return r0
    }

    @Override // p509z3.F
    public final p509z3.E getPlaybackParameters() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.E r0 = r0.getPlaybackParameters()
            return r0
    }

    @Override // p509z3.F
    public final int getPlaybackState() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.getPlaybackState()
            return r0
    }

    @Override // p509z3.F
    public final int getPlaybackSuppressionReason() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.getPlaybackSuppressionReason()
            return r0
    }

    @Override // p509z3.F
    public final int getRepeatMode() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            int r0 = r0.getRepeatMode()
            return r0
    }

    @Override // p509z3.F
    public final boolean getShuffleModeEnabled() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.getShuffleModeEnabled()
            return r0
    }

    @Override // p509z3.F
    public final long getTotalBufferedDuration() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.getTotalBufferedDuration()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final float getVolume() {
            r0 = this;
            r0.q0()
            float r0 = super.getVolume()
            return r0
    }

    @Override // p509z3.F
    public final boolean h(int r1) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.h(r1)
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void h0() {
            r0 = this;
            r0.q0()
            super.h0()
            return
    }

    @Override // p509z3.F
    public final boolean i() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.i()
            return r0
    }

    @Override // p509z3.F
    public final p509z3.y i0() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            z3.y r0 = r0.i0()
            return r0
    }

    @Override // p509z3.F
    public final boolean isLoading() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.isLoading()
            return r0
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.isPlaying()
            return r0
    }

    @Override // p509z3.F
    public final boolean isPlayingAd() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.isPlayingAd()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void j(float r1) {
            r0 = this;
            r0.q0()
            super.j(r1)
            return
    }

    @Override // p509z3.F
    public final void j0(java.util.List r1) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.j0(r1)
            return
    }

    @Override // p509z3.F
    public final boolean k() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.k()
            return r0
    }

    @Override // p509z3.F
    public final long k0() {
            r2 = this;
            r2.q0()
            z3.F r2 = r2.f86971a
            long r0 = r2.k0()
            return r0
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void l() {
            r0 = this;
            r0.q0()
            super.l()
            return
    }

    @Override // p509z3.F
    public final boolean l0() {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            boolean r0 = r0.l0()
            return r0
    }

    @Override // p509z3.F
    public final void m(z3.F.c r3) {
            r2 = this;
            r2.q0()
            java.util.IdentityHashMap<z3.F$c, z3.s$a> r0 = r2.f86972b
            monitor-enter(r0)
            java.util.IdentityHashMap<z3.F$c, z3.s$a> r1 = r2.f86972b     // Catch: java.lang.Throwable -> L18
            java.lang.Object r1 = r1.remove(r3)     // Catch: java.lang.Throwable -> L18
            z3.F$c r1 = (z3.F.c) r1     // Catch: java.lang.Throwable -> L18
            z3.F r2 = r2.f86971a     // Catch: java.lang.Throwable -> L18
            if (r1 == 0) goto L13
            r3 = r1
        L13:
            r2.m(r3)     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L18:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r2
    }

    public final p509z3.C7059w m0() {
            r1 = this;
            r0 = 16
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto Ld
            z3.w r1 = r1.c()
            return r1
        Ld:
            r1 = 0
            return r1
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void n() {
            r0 = this;
            r0.q0()
            super.n()
            return
    }

    public final p509z3.M n0() {
            r1 = this;
            r0 = 17
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto Ld
            z3.M r1 = r1.getCurrentTimeline()
            return r1
        Ld:
            z3.w r0 = r1.m0()
            if (r0 == 0) goto L19
            J4.n4$a r0 = new J4.n4$a
            r0.<init>(r1)
            return r0
        L19:
            z3.M$a r1 = p509z3.M.f86495a
            return r1
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void o(int r1, boolean r2) {
            r0 = this;
            r0.q0()
            super.o(r1, r2)
            return
    }

    public final p509z3.y o0() {
            r1 = this;
            r0 = 18
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto Ld
            z3.y r1 = r1.i0()
            return r1
        Ld:
            z3.y r1 = p509z3.y.f87122L
            return r1
    }

    @Override // p509z3.C7055s, p509z3.F
    @java.lang.Deprecated
    public final void p() {
            r0 = this;
            r0.q0()
            super.p()
            return
    }

    public final boolean p0() {
            r1 = this;
            r0 = 23
            boolean r0 = r1.h(r0)
            if (r0 == 0) goto L10
            boolean r1 = r1.d0()
            if (r1 == 0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void pause() {
            r0 = this;
            r0.q0()
            super.pause()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void play() {
            r0 = this;
            r0.q0()
            super.play()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void prepare() {
            r0 = this;
            r0.q0()
            super.prepare()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void q(int r1) {
            r0 = this;
            r0.q0()
            super.q(r1)
            return
    }

    public final void q0() {
            r1 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            z3.F r1 = r1.f86971a
            android.os.Looper r1 = r1.getApplicationLooper()
            if (r0 != r1) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            F3.m.y(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void r(p509z3.C7059w r1) {
            r0 = this;
            r0.q0()
            super.r(r1)
            return
    }

    @Override // p509z3.F
    public final void s(int r1, int r2, java.util.List<p509z3.C7059w> r3) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.s(r1, r2, r3)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekTo(int r1, long r2) {
            r0 = this;
            r0.q0()
            super.seekTo(r1, r2)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekTo(long r1) {
            r0 = this;
            r0.q0()
            super.seekTo(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekToDefaultPosition() {
            r0 = this;
            r0.q0()
            super.seekToDefaultPosition()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void seekToDefaultPosition(int r1) {
            r0 = this;
            r0.q0()
            super.seekToDefaultPosition(r1)
            return
    }

    @Override // p509z3.F
    public final void setPlayWhenReady(boolean r1) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.setPlayWhenReady(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setRepeatMode(int r1) {
            r0 = this;
            r0.q0()
            super.setRepeatMode(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setShuffleModeEnabled(boolean r1) {
            r0 = this;
            r0.q0()
            super.setShuffleModeEnabled(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setVideoSurface(android.view.Surface r1) {
            r0 = this;
            r0.q0()
            super.setVideoSurface(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void setVolume(float r1) {
            r0 = this;
            r0.q0()
            super.setVolume(r1)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void stop() {
            r0 = this;
            r0.q0()
            super.stop()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void t(int r1) {
            r0 = this;
            r0.q0()
            super.t(r1)
            return
    }

    @Override // p509z3.F
    public final void v(int r1, int r2) {
            r0 = this;
            r0.q0()
            z3.F r0 = r0.f86971a
            r0.v(r1, r2)
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void w() {
            r0 = this;
            r0.q0()
            super.w()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void x() {
            r0 = this;
            r0.q0()
            super.x()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void y() {
            r0 = this;
            r0.q0()
            super.y()
            return
    }

    @Override // p509z3.C7055s, p509z3.F
    public final void z(int r1) {
            r0 = this;
            r0.q0()
            super.z(r1)
            return
    }
}
