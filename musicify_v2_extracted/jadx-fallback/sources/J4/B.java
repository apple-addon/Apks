package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class B implements p509z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.M.d f7994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J4.B.b f7996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J4.B.a f7997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.os.Handler f7998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8000g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J4.D f8001h;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        static Zf.o m() {
                r0 = -6
                Zf.o r0 = F9.i.e(r0)
                return r0
        }

        default Zf.q<J4.v4> i(J4.B r1, J4.r4 r2, android.os.Bundle r3) {
                r0 = this;
                r0 = -6
                Zf.o r0 = F9.i.e(r0)
                return r0
        }

        default void j() {
                r0 = this;
                return
        }

        default void l(J4.B r1) {
                r0 = this;
                return
        }

        default void u(J4.B r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        default void y() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        p509z3.Q A();

        boolean B();

        B3.c C();

        void D(boolean r1);

        void E(p509z3.y r1);

        void F();

        void G();

        p509z3.P H();

        void I();

        int J();

        long K();

        z3.F.a L();

        void M(p509z3.P r1);

        long N();

        p509z3.W O();

        void P(p509z3.C7059w r1, int r2);

        p509z3.C7052o Q();

        void R(int r1, int r2);

        void S(p509z3.C7059w r1);

        void T(java.util.List<p509z3.C7059w> r1, int r2, long r3);

        long U();

        void V(int r1, java.util.List<p509z3.C7059w> r2);

        void W(p509z3.C7059w r1, long r2);

        p509z3.y X();

        void Y(z3.F.c r1);

        int Z();

        p509z3.D a();

        void a0(int r1, int r2);

        void b(p509z3.E r1);

        void b0(int r1, int r2, int r3);

        void c0(java.util.List<p509z3.C7059w> r1);

        boolean d0();

        void e0(int r1);

        void f0(J4.i4.g r1);

        void g0();

        p509z3.C7043f getAudioAttributes();

        int getBufferedPercentage();

        long getBufferedPosition();

        long getContentBufferedPosition();

        long getContentDuration();

        long getContentPosition();

        int getCurrentAdGroupIndex();

        int getCurrentAdIndexInAdGroup();

        int getCurrentPeriodIndex();

        long getCurrentPosition();

        p509z3.M getCurrentTimeline();

        long getDuration();

        boolean getPlayWhenReady();

        p509z3.E getPlaybackParameters();

        int getPlaybackState();

        int getPlaybackSuppressionReason();

        int getRepeatMode();

        boolean getShuffleModeEnabled();

        long getTotalBufferedDuration();

        float getVolume();

        void h0();

        p509z3.y i0();

        boolean isLoading();

        boolean isPlaying();

        boolean isPlayingAd();

        void j(float r1);

        void j0(java.util.List r1);

        boolean k();

        long k0();

        void l();

        J4.s4 l0();

        void m(z3.F.c r1);

        android.os.Bundle m0();

        void n();

        void n0();

        void o(int r1, boolean r2);

        Uf.E<J4.C1394f> o0();

        void p();

        Zf.q<J4.v4> p0(J4.r4 r1, android.os.Bundle r2);

        void pause();

        void play();

        void prepare();

        void q(int r1);

        android.os.Bundle q0();

        void r(p509z3.C7059w r1);

        void release();

        void s(int r1, int r2, java.util.List<p509z3.C7059w> r3);

        void seekTo(int r1, long r2);

        void seekTo(long r1);

        void seekToDefaultPosition();

        void seekToDefaultPosition(int r1);

        void setPlayWhenReady(boolean r1);

        void setRepeatMode(int r1);

        void setShuffleModeEnabled(boolean r1);

        void setVideoSurface(android.view.Surface r1);

        void setVolume(float r1);

        void stop();

        void t(int r1);

        void u(p509z3.C7043f r1, boolean r2);

        void v(int r1, int r2);

        void w();

        void x();

        void y();

        void z(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();
    }

    public B(android.content.Context r7, J4.w4 r8, android.os.Bundle r9, J4.B.a r10, android.os.Looper r11, J4.D r12, J4.C1389e r13) {
            r6 = this;
            r6.<init>()
            java.lang.String r0 = "context must not be null"
            F3.m.u(r7, r0)
            java.lang.String r0 = "token must not be null"
            F3.m.u(r8, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Init "
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " [AndroidXMedia3/1.10.1] ["
            r0.append(r1)
            java.lang.String r1 = C3.d0.f1724e
            r0.append(r1)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.f(r0)
            z3.M$d r0 = new z3.M$d
            r0.<init>()
            r6.f7994a = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6.f7999f = r0
            r6.f7997d = r10
            android.os.Handler r10 = new android.os.Handler
            r10.<init>(r11)
            r6.f7998e = r10
            r6.f8001h = r12
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r5 = r13
            J4.B$b r6 = r0.d(r1, r2, r3, r4, r5)
            r0.f7996c = r6
            r6.n0()
            return
    }

    public static void o0(Zf.q r1) {
            r0 = 0
            boolean r0 = r1.cancel(r0)
            if (r0 == 0) goto L8
            return
        L8:
            java.lang.Object r1 = Zf.m.i1(r1)     // Catch: java.lang.Throwable -> L12
            J4.B r1 = (J4.B) r1     // Catch: java.lang.Throwable -> L12
            r1.release()
            return
        L12:
            r1 = move-exception
            java.lang.String r0 = "MediaController future failed (so we couldn't release it)"
            C3.C1005x.h(r0, r1)
            return
    }

    @Override // p509z3.F
    public final p509z3.Q A() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            z3.Q r1 = r1.A()
            return r1
        L10:
            z3.Q r1 = p509z3.Q.f86674b
            return r1
    }

    @Override // p509z3.F
    public final boolean B() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L13
            boolean r1 = r1.B()
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final B3.c C() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            B3.c r1 = r1.C()
            return r1
        L10:
            B3.c r1 = B3.c.f869d
            return r1
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public final void D(boolean r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setDeviceMuted()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.D(r2)
            return
    }

    @Override // p509z3.F
    public final void E(p509z3.y r2) {
            r1 = this;
            r1.r0()
            java.lang.String r0 = "playlistMetadata must not be null"
            F3.m.u(r2, r0)
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L16
            java.lang.String r1 = "The controller is not connected. Ignoring setPlaylistMetadata()."
            C3.C1005x.g(r1)
            return
        L16:
            r1.E(r2)
            return
    }

    @Override // p509z3.F
    public final void F() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring mute()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.F()
            return
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public final void G() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring increaseDeviceVolume()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.G()
            return
    }

    @Override // p509z3.F
    public final p509z3.P H() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto Le
            z3.P r1 = p509z3.P.f86559J
            return r1
        Le:
            z3.P r1 = r1.H()
            return r1
    }

    @Override // p509z3.F
    public final void I() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekToNext()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.I()
            return
    }

    @Override // p509z3.F
    public final int J() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto Ld
            r1 = 0
            return r1
        Ld:
            int r1 = r1.J()
            return r1
    }

    @Override // p509z3.F
    public final long K() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.K()
            return r0
        L10:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // p509z3.F
    public final z3.F.a L() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto Le
            z3.F$a r1 = z3.F.a.f86457b
            return r1
        Le:
            z3.F$a r1 = r1.L()
            return r1
    }

    @Override // p509z3.F
    public final void M(p509z3.P r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L10
            java.lang.String r0 = "The controller is not connected. Ignoring setTrackSelectionParameters()."
            C3.C1005x.g(r0)
        L10:
            r1.M(r2)
            return
    }

    @Override // p509z3.F
    public final long N() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.N()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final p509z3.W O() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            z3.W r1 = r1.O()
            return r1
        L10:
            z3.W r1 = p509z3.W.f86688d
            return r1
    }

    @Override // p509z3.F
    public final void P(p509z3.C7059w r2, int r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring replaceMediaItem()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.P(r2, r3)
            return
    }

    @Override // p509z3.F
    public final p509z3.C7052o Q() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto Le
            z3.o r1 = p509z3.C7052o.f86807e
            return r1
        Le:
            z3.o r1 = r1.Q()
            return r1
    }

    @Override // p509z3.F
    public final void R(int r2, int r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setDeviceVolume()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.R(r2, r3)
            return
    }

    @Override // p509z3.F
    public final void S(p509z3.C7059w r2) {
            r1 = this;
            r1.r0()
            java.lang.String r0 = "mediaItems must not be null"
            F3.m.u(r2, r0)
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L16
            java.lang.String r1 = "The controller is not connected. Ignoring setMediaItems()."
            C3.C1005x.g(r1)
            return
        L16:
            r1.S(r2)
            return
    }

    @Override // p509z3.F
    public final void T(java.util.List<p509z3.C7059w> r5, int r6, long r7) {
            r4 = this;
            r4.r0()
            java.lang.String r0 = "mediaItems must not be null"
            F3.m.u(r5, r0)
            r0 = 0
            r1 = r0
        La:
            int r2 = r5.size()
            if (r1 >= r2) goto L21
            java.lang.Object r2 = r5.get(r1)
            if (r2 == 0) goto L18
            r2 = 1
            goto L19
        L18:
            r2 = r0
        L19:
            java.lang.String r3 = "items must not contain null, index=%s"
            F3.m.k(r1, r3, r2)
            int r1 = r1 + 1
            goto La
        L21:
            J4.B$b r4 = r4.f7996c
            boolean r0 = r4.k()
            if (r0 != 0) goto L2f
            java.lang.String r4 = "The controller is not connected. Ignoring setMediaItems()."
            C3.C1005x.g(r4)
            return
        L2f:
            r4.T(r5, r6, r7)
            return
    }

    @Override // p509z3.F
    public final long U() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.U()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final void V(int r2, java.util.List<p509z3.C7059w> r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring addMediaItems()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.V(r2, r3)
            return
    }

    @Override // p509z3.F
    public final void W(p509z3.C7059w r2, long r3) {
            r1 = this;
            r1.r0()
            java.lang.String r0 = "mediaItems must not be null"
            F3.m.u(r2, r0)
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L16
            java.lang.String r1 = "The controller is not connected. Ignoring setMediaItem()."
            C3.C1005x.g(r1)
            return
        L16:
            r1.W(r2, r3)
            return
    }

    @Override // p509z3.F
    public final p509z3.y X() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            z3.y r1 = r1.X()
            return r1
        L10:
            z3.y r1 = p509z3.y.f87122L
            return r1
    }

    @Override // p509z3.F
    public final void Y(z3.F.c r2) {
            r1 = this;
            java.lang.String r0 = "listener must not be null"
            F3.m.u(r2, r0)
            J4.B$b r1 = r1.f7996c
            r1.Y(r2)
            return
    }

    @Override // p509z3.F
    public final int Z() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.Z()
            return r1
        L10:
            r1 = -1
            return r1
    }

    @Override // p509z3.F
    public final p509z3.D a() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            z3.D r1 = r1.a()
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final void a0(int r2, int r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring moveMediaItem()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.a0(r2, r3)
            return
    }

    @Override // p509z3.F
    public final void b(p509z3.E r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setPlaybackParameters()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.b(r2)
            return
    }

    @Override // p509z3.F
    public final void b0(int r2, int r3, int r4) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring moveMediaItems()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.b0(r2, r3, r4)
            return
    }

    @Override // p509z3.F
    public final p509z3.C7059w c() {
            r4 = this;
            z3.M r0 = r4.getCurrentTimeline()
            boolean r1 = r0.p()
            if (r1 == 0) goto Lc
            r4 = 0
            return r4
        Lc:
            int r1 = r4.Z()
            r2 = 0
            z3.M$d r4 = r4.f7994a
            z3.M$d r4 = r0.m(r1, r4, r2)
            z3.w r4 = r4.f86534c
            return r4
    }

    @Override // p509z3.F
    public final void c0(java.util.List<p509z3.C7059w> r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring addMediaItems()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.c0(r2)
            return
    }

    public J4.B.b d(android.content.Context r9, J4.w4 r10, android.os.Bundle r11, android.os.Looper r12, J4.C1389e r13) {
            r8 = this;
            J4.w4$a r0 = r10.f9097a
            boolean r0 = r0.B()
            if (r0 == 0) goto L17
            J4.o1 r1 = new J4.o1
            r13.getClass()
            r3 = r8
            r2 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
        L17:
            r13 = r12
            r12 = r11
            r11 = r10
            r10 = r8
            J4.e1 r8 = new J4.e1
            r8.<init>(r9, r10, r11, r12, r13)
            return r8
    }

    @Override // p509z3.F
    public final boolean d0() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto Ld
            r1 = 0
            return r1
        Ld:
            boolean r1 = r1.d0()
            return r1
    }

    @Override // p509z3.F
    public final boolean e() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public final void e0(int r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setDeviceVolume()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.e0(r2)
            return
    }

    @Override // p509z3.F
    public final int f() {
            r0 = this;
            z3.M r0 = r0.getCurrentTimeline()
            int r0 = r0.o()
            return r0
    }

    @Override // p509z3.F
    public final void f0(J4.i4.g r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setVideoSurfaceHolder()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.f0(r2)
            return
    }

    public final android.os.Bundle g() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            android.os.Bundle r1 = r1.m0()
            return r1
        L10:
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            return r1
    }

    @Override // p509z3.F
    public final void g0() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekForward()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.g0()
            return
    }

    @Override // p509z3.F
    public final android.os.Looper getApplicationLooper() {
            r0 = this;
            android.os.Handler r0 = r0.f7998e
            android.os.Looper r0 = r0.getLooper()
            return r0
    }

    @Override // p509z3.F
    public final p509z3.C7043f getAudioAttributes() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto Le
            z3.f r1 = p509z3.C7043f.f86736i
            return r1
        Le:
            z3.f r1 = r1.getAudioAttributes()
            return r1
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.getBufferedPercentage()
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final long getBufferedPosition() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.getBufferedPosition()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final long getContentBufferedPosition() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.getContentBufferedPosition()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final long getContentDuration() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.getContentDuration()
            return r0
        L10:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // p509z3.F
    public final long getContentPosition() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.getContentPosition()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final int getCurrentAdGroupIndex() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.getCurrentAdGroupIndex()
            return r1
        L10:
            r1 = -1
            return r1
    }

    @Override // p509z3.F
    public final int getCurrentAdIndexInAdGroup() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.getCurrentAdIndexInAdGroup()
            return r1
        L10:
            r1 = -1
            return r1
    }

    @Override // p509z3.F
    public final int getCurrentPeriodIndex() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.getCurrentPeriodIndex()
            return r1
        L10:
            r1 = -1
            return r1
    }

    @Override // p509z3.F
    public final long getCurrentPosition() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.getCurrentPosition()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final p509z3.M getCurrentTimeline() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            z3.M r1 = r1.getCurrentTimeline()
            return r1
        L10:
            z3.M$a r1 = p509z3.M.f86495a
            return r1
    }

    @Override // p509z3.F
    public final long getDuration() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.getDuration()
            return r0
        L10:
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // p509z3.F
    public final boolean getPlayWhenReady() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L13
            boolean r1 = r1.getPlayWhenReady()
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final p509z3.E getPlaybackParameters() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            z3.E r1 = r1.getPlaybackParameters()
            return r1
        L10:
            z3.E r1 = p509z3.E.f86451d
            return r1
    }

    @Override // p509z3.F
    public final int getPlaybackState() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.getPlaybackState()
            return r1
        L10:
            r1 = 1
            return r1
    }

    @Override // p509z3.F
    public final int getPlaybackSuppressionReason() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.getPlaybackSuppressionReason()
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final int getRepeatMode() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            int r1 = r1.getRepeatMode()
            return r1
        L10:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final boolean getShuffleModeEnabled() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L13
            boolean r1 = r1.getShuffleModeEnabled()
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final long getTotalBufferedDuration() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.getTotalBufferedDuration()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final float getVolume() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            float r1 = r1.getVolume()
            return r1
        L10:
            r1 = 1065353216(0x3f800000, float:1.0)
            return r1
    }

    @Override // p509z3.F
    public final boolean h(int r1) {
            r0 = this;
            z3.F$a r0 = r0.L()
            boolean r0 = r0.a(r1)
            return r0
    }

    @Override // p509z3.F
    public final void h0() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekBack()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.h0()
            return
    }

    @Override // p509z3.F
    public final boolean i() {
            r4 = this;
            r4.r0()
            z3.M r0 = r4.getCurrentTimeline()
            boolean r1 = r0.p()
            if (r1 != 0) goto L1f
            int r1 = r4.Z()
            r2 = 0
            z3.M$d r4 = r4.f7994a
            z3.M$d r4 = r0.m(r1, r4, r2)
            boolean r4 = r4.f86541j
            if (r4 == 0) goto L1f
            r4 = 1
            return r4
        L1f:
            r4 = 0
            return r4
    }

    @Override // p509z3.F
    public final p509z3.y i0() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L10
            z3.y r1 = r1.i0()
            return r1
        L10:
            z3.y r1 = p509z3.y.f87122L
            return r1
    }

    @Override // p509z3.F
    public final boolean isLoading() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L13
            boolean r1 = r1.isLoading()
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L13
            boolean r1 = r1.isPlaying()
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final boolean isPlayingAd() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto L13
            boolean r1 = r1.isPlayingAd()
            if (r1 == 0) goto L13
            r1 = 1
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final void j(float r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setPlaybackSpeed()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.j(r2)
            return
    }

    @Override // p509z3.F
    public final void j0(java.util.List r5) {
            r4 = this;
            r4.r0()
            java.lang.String r0 = "mediaItems must not be null"
            F3.m.u(r5, r0)
            r0 = 0
            r1 = r0
        La:
            int r2 = r5.size()
            if (r1 >= r2) goto L21
            java.lang.Object r2 = r5.get(r1)
            if (r2 == 0) goto L18
            r2 = 1
            goto L19
        L18:
            r2 = r0
        L19:
            java.lang.String r3 = "items must not contain null, index=%s"
            F3.m.k(r1, r3, r2)
            int r1 = r1 + 1
            goto La
        L21:
            J4.B$b r4 = r4.f7996c
            boolean r0 = r4.k()
            if (r0 != 0) goto L2f
            java.lang.String r4 = "The controller is not connected. Ignoring setMediaItems()."
            C3.C1005x.g(r4)
            return
        L2f:
            r4.j0(r5)
            return
    }

    @Override // p509z3.F
    public final boolean k() {
            r4 = this;
            r4.r0()
            z3.M r0 = r4.getCurrentTimeline()
            boolean r1 = r0.p()
            if (r1 != 0) goto L1f
            int r1 = r4.Z()
            r2 = 0
            z3.M$d r4 = r4.f7994a
            z3.M$d r4 = r0.m(r1, r4, r2)
            boolean r4 = r4.f86540i
            if (r4 == 0) goto L1f
            r4 = 1
            return r4
        L1f:
            r4 = 0
            return r4
    }

    @Override // p509z3.F
    public final long k0() {
            r2 = this;
            r2.r0()
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L10
            long r0 = r2.k0()
            return r0
        L10:
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final void l() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring clearMediaItems()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.l()
            return
    }

    @Override // p509z3.F
    public final boolean l0() {
            r4 = this;
            r4.r0()
            z3.M r0 = r4.getCurrentTimeline()
            boolean r1 = r0.p()
            if (r1 != 0) goto L21
            int r1 = r4.Z()
            r2 = 0
            z3.M$d r4 = r4.f7994a
            z3.M$d r4 = r0.m(r1, r4, r2)
            boolean r4 = r4.a()
            if (r4 == 0) goto L21
            r4 = 1
            return r4
        L21:
            r4 = 0
            return r4
    }

    @Override // p509z3.F
    public final void m(z3.F.c r2) {
            r1 = this;
            r1.r0()
            java.lang.String r0 = "listener must not be null"
            F3.m.u(r2, r0)
            J4.B$b r1 = r1.f7996c
            r1.m(r2)
            return
    }

    public final void m0() {
            r3 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r1 = r3.f7998e
            android.os.Looper r1 = r1.getLooper()
            r2 = 1
            if (r0 != r1) goto Lf
            r0 = r2
            goto L10
        Lf:
            r0 = 0
        L10:
            F3.m.y(r0)
            boolean r0 = r3.f8000g
            r0 = r0 ^ r2
            F3.m.y(r0)
            r3.f8000g = r2
            J4.D r3 = r3.f8001h
            r3.f8027k = r2
            T extends J4.B r0 = r3.f8026j
            if (r0 == 0) goto L26
            r3.l(r0)
        L26:
            return
    }

    @Override // p509z3.F
    public final void n() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekToPreviousMediaItem()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.n()
            return
    }

    public final void n0(C3.InterfaceC0997o<J4.B.a> r3) {
            r2 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r1 = r2.f7998e
            android.os.Looper r1 = r1.getLooper()
            if (r0 != r1) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            F3.m.y(r0)
            J4.B$a r2 = r2.f7997d
            r3.accept(r2)
            return
    }

    @Override // p509z3.F
    public final void o(int r2, boolean r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setDeviceMuted()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.o(r2, r3)
            return
    }

    @Override // p509z3.F
    @java.lang.Deprecated
    public final void p() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring decreaseDeviceVolume()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.p()
            return
    }

    public final void p0(java.lang.Runnable r1) {
            r0 = this;
            android.os.Handler r0 = r0.f7998e
            C3.d0.S(r0, r1)
            return
    }

    @Override // p509z3.F
    public final void pause() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring pause()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.pause()
            return
    }

    @Override // p509z3.F
    public final void play() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring play()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.play()
            return
    }

    @Override // p509z3.F
    public final void prepare() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring prepare()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.prepare()
            return
    }

    @Override // p509z3.F
    public final void q(int r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring increaseDeviceVolume()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.q(r2)
            return
    }

    public final Zf.q<J4.v4> q0(J4.r4 r3, android.os.Bundle r4) {
            r2 = this;
            r2.r0()
            int r0 = r3.f8989a
            if (r0 != 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            java.lang.String r1 = "command must be a custom command"
            F3.m.m(r1, r0)
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 == 0) goto L1c
            Zf.q r2 = r2.p0(r3, r4)
            return r2
        L1c:
            r2 = -100
            Zf.o r2 = F9.i.e(r2)
            return r2
    }

    @Override // p509z3.F
    public final void r(p509z3.C7059w r2) {
            r1 = this;
            r1.r0()
            java.lang.String r0 = "mediaItems must not be null"
            F3.m.u(r2, r0)
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L16
            java.lang.String r1 = "The controller is not connected. Ignoring setMediaItem()."
            C3.C1005x.g(r1)
            return
        L16:
            r1.r(r2)
            return
    }

    public final void r0() {
            r1 = this;
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Handler r1 = r1.f7998e
            android.os.Looper r1 = r1.getLooper()
            if (r0 != r1) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            java.lang.String r0 = "MediaController method is called from a wrong thread. See javadoc of MediaController for details."
            F3.m.x(r0, r1)
            return
    }

    public final void release() {
            r3 = this;
            r3.r0()
            boolean r0 = r3.f7995b
            if (r0 == 0) goto L9
            goto L82
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Release "
            r0.<init>(r1)
            int r1 = java.lang.System.identityHashCode(r3)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r0.append(r1)
            java.lang.String r1 = " [AndroidXMedia3/1.10.1] ["
            r0.append(r1)
            java.lang.String r1 = C3.d0.f1724e
            r0.append(r1)
            java.lang.String r1 = "] ["
            r0.append(r1)
            java.util.HashSet<java.lang.String> r1 = p509z3.x.f87120a
            java.lang.Class<z3.x> r1 = p509z3.x.class
            monitor-enter(r1)
            java.lang.String r2 = p509z3.x.f87121b     // Catch: java.lang.Throwable -> L83
            monitor-exit(r1)
            r0.append(r2)
            java.lang.String r1 = "]"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            C3.C1005x.f(r0)
            r0 = 1
            r3.f7995b = r0
            android.os.Handler r1 = r3.f7998e
            r2 = 0
            r1.removeCallbacksAndMessages(r2)
            J4.B$b r1 = r3.f7996c     // Catch: java.lang.Exception -> L50
            r1.release()     // Catch: java.lang.Exception -> L50
            goto L56
        L50:
            r1 = move-exception
            java.lang.String r2 = "Exception while releasing impl"
            C3.C1005x.c(r2, r1)
        L56:
            boolean r1 = r3.f8000g
            if (r1 == 0) goto L71
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Handler r2 = r3.f7998e
            android.os.Looper r2 = r2.getLooper()
            if (r1 != r2) goto L67
            goto L68
        L67:
            r0 = 0
        L68:
            F3.m.y(r0)
            J4.B$a r0 = r3.f7997d
            r0.l(r3)
            goto L82
        L71:
            r3.f8000g = r0
            J4.D r3 = r3.f8001h
            r3.getClass()
            java.lang.SecurityException r0 = new java.lang.SecurityException
            java.lang.String r1 = "Session rejected the connection request."
            r0.<init>(r1)
            r3.m(r0)
        L82:
            return
        L83:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L83
            throw r3
    }

    @Override // p509z3.F
    public final void s(int r2, int r3, java.util.List<p509z3.C7059w> r4) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring replaceMediaItems()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.s(r2, r3, r4)
            return
    }

    @Override // p509z3.F
    public final void seekTo(int r2, long r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekTo()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.seekTo(r2, r3)
            return
    }

    @Override // p509z3.F
    public final void seekTo(long r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekTo()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.seekTo(r2)
            return
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekTo()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.seekToDefaultPosition()
            return
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition(int r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekTo()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.seekToDefaultPosition(r2)
            return
    }

    @Override // p509z3.F
    public final void setPlayWhenReady(boolean r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 == 0) goto Le
            r1.setPlayWhenReady(r2)
        Le:
            return
    }

    @Override // p509z3.F
    public final void setRepeatMode(int r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setRepeatMode()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.setRepeatMode(r2)
            return
    }

    @Override // p509z3.F
    public final void setShuffleModeEnabled(boolean r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setShuffleMode()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.setShuffleModeEnabled(r2)
            return
    }

    @Override // p509z3.F
    public final void setVideoSurface(android.view.Surface r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setVideoSurface()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.setVideoSurface(r2)
            return
    }

    @Override // p509z3.F
    public final void setVolume(float r3) {
            r2 = this;
            r2.r0()
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L10
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            java.lang.String r1 = "volume must be between 0 and 1"
            F3.m.m(r1, r0)
            J4.B$b r2 = r2.f7996c
            boolean r0 = r2.k()
            if (r0 != 0) goto L24
            java.lang.String r2 = "The controller is not connected. Ignoring setVolume()."
            C3.C1005x.g(r2)
            return
        L24:
            r2.setVolume(r3)
            return
    }

    @Override // p509z3.F
    public final void stop() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring stop()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.stop()
            return
    }

    @Override // p509z3.F
    public final void t(int r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring removeMediaItem()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.t(r2)
            return
    }

    @Override // p509z3.F
    public final void u(p509z3.C7043f r2, boolean r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring setAudioAttributes()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.u(r2, r3)
            return
    }

    @Override // p509z3.F
    public final void v(int r2, int r3) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring removeMediaItems()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.v(r2, r3)
            return
    }

    @Override // p509z3.F
    public final void w() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekToPrevious()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.w()
            return
    }

    @Override // p509z3.F
    public final void x() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring unmute()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.x()
            return
    }

    @Override // p509z3.F
    public final void y() {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring seekToNextMediaItem()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.y()
            return
    }

    @Override // p509z3.F
    public final void z(int r2) {
            r1 = this;
            r1.r0()
            J4.B$b r1 = r1.f7996c
            boolean r0 = r1.k()
            if (r0 != 0) goto L11
            java.lang.String r1 = "The controller is not connected. Ignoring decreaseDeviceVolume()."
            C3.C1005x.g(r1)
            return
        L11:
            r1.z(r2)
            return
    }
}
