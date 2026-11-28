package p509z3;

/* JADX INFO: renamed from: z3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7045h implements p509z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.M.d f86751a;

    public AbstractC7045h() {
            r1 = this;
            r1.<init>()
            z3.M$d r0 = new z3.M$d
            r0.<init>()
            r1.f86751a = r0
            return
    }

    @Override // p509z3.F
    public final boolean B() {
            r6 = this;
            androidx.media3.exoplayer.c r6 = (androidx.media3.exoplayer.c) r6
            z3.M r0 = r6.getCurrentTimeline()
            boolean r1 = r0.p()
            r2 = 0
            r3 = 1
            r4 = -1
            if (r1 == 0) goto L11
            r6 = r4
            goto L26
        L11:
            int r1 = r6.Z()
            r6.M0()
            int r5 = r6.f31691H
            if (r5 != r3) goto L1d
            r5 = r2
        L1d:
            r6.M0()
            boolean r6 = r6.f31692I
            int r6 = r0.e(r1, r5, r6)
        L26:
            if (r6 == r4) goto L29
            return r3
        L29:
            return r2
    }

    @Override // p509z3.F
    public final void I() {
            r8 = this;
            r0 = r8
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r1 = r1.p()
            if (r1 != 0) goto L13
            boolean r1 = r0.isPlayingAd()
            if (r1 == 0) goto L16
        L13:
            r2 = r8
            goto L87
        L16:
            boolean r1 = r8.B()
            r4 = 9
            if (r1 == 0) goto L68
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            r3 = -1
            if (r2 == 0) goto L2b
            r1 = r3
            goto L41
        L2b:
            int r2 = r0.Z()
            r0.M0()
            int r5 = r0.f31691H
            r6 = 1
            if (r5 != r6) goto L38
            r5 = 0
        L38:
            r0.M0()
            boolean r6 = r0.f31692I
            int r1 = r1.e(r2, r5, r6)
        L41:
            if (r1 != r3) goto L47
            r8.g()
            return
        L47:
            int r2 = r0.Z()
            if (r1 != r2) goto L5c
            int r3 = r0.Z()
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 1
            r2 = r8
            r2.m0(r3, r4, r5, r7)
            return
        L5c:
            r2 = r8
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 0
            r3 = r1
            r2.m0(r3, r4, r5, r7)
            return
        L68:
            r2 = r8
            boolean r8 = r2.l0()
            if (r8 == 0) goto L83
            boolean r8 = r2.i()
            if (r8 == 0) goto L83
            int r3 = r0.Z()
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = 0
            r2.m0(r3, r4, r5, r7)
            return
        L83:
            r2.g()
            return
        L87:
            r2.g()
            return
    }

    @Override // p509z3.F
    public final long K() {
            r7 = this;
            r0 = r7
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r2 == 0) goto L13
            return r3
        L13:
            int r2 = r0.Z()
            r5 = 0
            z3.M$d r7 = r7.f86751a
            z3.M$d r1 = r1.m(r2, r7, r5)
            long r1 = r1.f86538g
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L26
            return r3
        L26:
            long r1 = r7.f86539h
            long r1 = C3.d0.z(r1)
            long r3 = r7.f86538g
            long r1 = r1 - r3
            long r3 = r0.getContentPosition()
            long r1 = r1 - r3
            return r1
    }

    @Override // p509z3.F
    public final void P(p509z3.C7059w r2, int r3) {
            r1 = this;
            int r0 = r3 + 1
            Uf.l0 r2 = Uf.E.E(r2)
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.s(r3, r0, r2)
            return
    }

    @Override // p509z3.F
    public final void S(p509z3.C7059w r1) {
            r0 = this;
            Uf.l0 r1 = Uf.E.E(r1)
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            r0.j0(r1)
            return
    }

    @Override // p509z3.F
    public final void W(p509z3.C7059w r2, long r3) {
            r1 = this;
            Uf.l0 r2 = Uf.E.E(r2)
            r0 = 0
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.T(r2, r0, r3)
            return
    }

    @Override // p509z3.F
    public final void a0(int r2, int r3) {
            r1 = this;
            if (r2 == r3) goto L9
            int r0 = r2 + 1
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.b0(r2, r0, r3)
        L9:
            return
    }

    @Override // p509z3.F
    public final p509z3.C7059w c() {
            r4 = this;
            r0 = r4
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            if (r2 == 0) goto Lf
            r4 = 0
            return r4
        Lf:
            int r0 = r0.Z()
            r2 = 0
            z3.M$d r4 = r4.f86751a
            z3.M$d r4 = r1.m(r0, r4, r2)
            z3.w r4 = r4.f86534c
            return r4
    }

    @Override // p509z3.F
    public final void c0(java.util.List<p509z3.C7059w> r2) {
            r1 = this;
            r0 = 2147483647(0x7fffffff, float:NaN)
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.V(r0, r2)
            return
    }

    public final boolean d() {
            r6 = this;
            androidx.media3.exoplayer.c r6 = (androidx.media3.exoplayer.c) r6
            z3.M r0 = r6.getCurrentTimeline()
            boolean r1 = r0.p()
            r2 = 0
            r3 = 1
            r4 = -1
            if (r1 == 0) goto L11
            r6 = r4
            goto L26
        L11:
            int r1 = r6.Z()
            r6.M0()
            int r5 = r6.f31691H
            if (r5 != r3) goto L1d
            r5 = r2
        L1d:
            r6.M0()
            boolean r6 = r6.f31692I
            int r6 = r0.k(r1, r5, r6)
        L26:
            if (r6 == r4) goto L29
            return r3
        L29:
            return r2
    }

    @Override // p509z3.F
    public final boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p509z3.F
    public final int f() {
            r0 = this;
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r0 = r0.getCurrentTimeline()
            int r0 = r0.o()
            return r0
    }

    public final void g() {
            r0 = this;
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            r0.M0()
            return
    }

    @Override // p509z3.F
    public final void g0() {
            r4 = this;
            r0 = r4
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            r0.M0()
            r1 = 12
            long r2 = r0.f31731l0
            r4.n0(r1, r2)
            return
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
            r8 = this;
            r0 = 16
            boolean r0 = r8.h(r0)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            androidx.media3.exoplayer.c r8 = (androidx.media3.exoplayer.c) r8
            long r2 = r8.getBufferedPosition()
            long r4 = r8.getDuration()
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 == 0) goto L34
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L22
            goto L34
        L22:
            r6 = 0
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r0 = 100
            if (r8 != 0) goto L2b
            return r0
        L2b:
            int r8 = C3.d0.R(r2, r4)
            int r8 = C3.d0.j(r8, r1, r0)
            return r8
        L34:
            return r1
    }

    @Override // p509z3.F
    public final long getContentDuration() {
            r4 = this;
            r0 = r4
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            if (r2 == 0) goto L13
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        L13:
            int r0 = r0.Z()
            r2 = 0
            z3.M$d r4 = r4.f86751a
            z3.M$d r4 = r1.m(r0, r4, r2)
            long r0 = r4.f86544n
            long r0 = C3.d0.e0(r0)
            return r0
    }

    @Override // p509z3.F
    public final boolean h(int r1) {
            r0 = this;
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            r0.M0()
            z3.F$a r0 = r0.f31700Q
            boolean r0 = r0.a(r1)
            return r0
    }

    @Override // p509z3.F
    public final void h0() {
            r3 = this;
            r0 = r3
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            r0.M0()
            long r0 = r0.f31730k0
            long r0 = -r0
            r2 = 11
            r3.n0(r2, r0)
            return
    }

    @Override // p509z3.F
    public final boolean i() {
            r4 = this;
            r0 = r4
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            if (r2 != 0) goto L1f
            int r0 = r0.Z()
            r2 = 0
            z3.M$d r4 = r4.f86751a
            z3.M$d r4 = r1.m(r0, r4, r2)
            boolean r4 = r4.f86541j
            if (r4 == 0) goto L1f
            r4 = 1
            return r4
        L1f:
            r4 = 0
            return r4
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
            r2 = this;
            androidx.media3.exoplayer.c r2 = (androidx.media3.exoplayer.c) r2
            int r0 = r2.getPlaybackState()
            r1 = 3
            if (r0 != r1) goto L17
            boolean r0 = r2.getPlayWhenReady()
            if (r0 == 0) goto L17
            int r2 = r2.getPlaybackSuppressionReason()
            if (r2 != 0) goto L17
            r2 = 1
            return r2
        L17:
            r2 = 0
            return r2
    }

    @Override // p509z3.F
    public final void j(float r3) {
            r2 = this;
            androidx.media3.exoplayer.c r2 = (androidx.media3.exoplayer.c) r2
            z3.E r0 = r2.getPlaybackParameters()
            z3.E r1 = new z3.E
            float r0 = r0.f86455b
            r1.<init>(r3, r0)
            r2.b(r1)
            return
    }

    @Override // p509z3.F
    public final boolean k() {
            r4 = this;
            r0 = r4
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            if (r2 != 0) goto L1f
            int r0 = r0.Z()
            r2 = 0
            z3.M$d r4 = r4.f86751a
            z3.M$d r4 = r1.m(r0, r4, r2)
            boolean r4 = r4.f86540i
            if (r4 == 0) goto L1f
            r4 = 1
            return r4
        L1f:
            r4 = 0
            return r4
    }

    @Override // p509z3.F
    public final void l() {
            r2 = this;
            r0 = 2147483647(0x7fffffff, float:NaN)
            androidx.media3.exoplayer.c r2 = (androidx.media3.exoplayer.c) r2
            r1 = 0
            r2.v(r1, r0)
            return
    }

    @Override // p509z3.F
    public final boolean l0() {
            r4 = this;
            r0 = r4
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            if (r2 != 0) goto L21
            int r0 = r0.Z()
            r2 = 0
            z3.M$d r4 = r4.f86751a
            z3.M$d r4 = r1.m(r0, r4, r2)
            boolean r4 = r4.a()
            if (r4 == 0) goto L21
            r4 = 1
            return r4
        L21:
            r4 = 0
            return r4
    }

    public abstract void m0(int r1, int r2, long r3, boolean r5);

    @Override // p509z3.F
    public final void n() {
            r1 = this;
            r0 = 6
            r1.o0(r0)
            return
    }

    public final void n0(int r10, long r11) {
            r9 = this;
            r0 = r9
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            long r1 = r0.getCurrentPosition()
            long r1 = r1 + r11
            long r11 = r0.getDuration()
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 == 0) goto L19
            long r1 = java.lang.Math.min(r1, r11)
        L19:
            r11 = 0
            long r6 = java.lang.Math.max(r1, r11)
            int r4 = r0.Z()
            r8 = 0
            r3 = r9
            r5 = r10
            r3.m0(r4, r5, r6, r8)
            return
    }

    public final void o0(int r13) {
            r12 = this;
            r0 = r12
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            r3 = -1
            if (r2 == 0) goto L10
            r5 = r3
            goto L27
        L10:
            int r2 = r0.Z()
            r0.M0()
            int r4 = r0.f31691H
            r5 = 1
            if (r4 != r5) goto L1d
            r4 = 0
        L1d:
            r0.M0()
            boolean r5 = r0.f31692I
            int r1 = r1.k(r2, r4, r5)
            r5 = r1
        L27:
            if (r5 != r3) goto L2d
            r12.g()
            return
        L2d:
            int r1 = r0.Z()
            if (r5 != r1) goto L43
            int r7 = r0.Z()
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = 1
            r6 = r12
            r8 = r13
            r6.m0(r7, r8, r9, r11)
            return
        L43:
            r4 = r12
            r6 = r13
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 0
            r4.m0(r5, r6, r7, r9)
            return
    }

    @Override // p509z3.F
    public final void pause() {
            r1 = this;
            r0 = 0
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.setPlayWhenReady(r0)
            return
    }

    @Override // p509z3.F
    public final void play() {
            r1 = this;
            r0 = 1
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.setPlayWhenReady(r0)
            return
    }

    @Override // p509z3.F
    public final void r(p509z3.C7059w r1) {
            r0 = this;
            Uf.l0 r1 = Uf.E.E(r1)
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            r0.j0(r1)
            return
    }

    @Override // p509z3.F
    public final void seekTo(int r7, long r8) {
            r6 = this;
            r2 = 10
            r5 = 0
            r0 = r6
            r1 = r7
            r3 = r8
            r0.m0(r1, r2, r3, r5)
            return
    }

    @Override // p509z3.F
    public final void seekTo(long r8) {
            r7 = this;
            r0 = r7
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            int r2 = r0.Z()
            r6 = 0
            r3 = 5
            r1 = r7
            r4 = r8
            r1.m0(r2, r3, r4, r6)
            return
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition() {
            r7 = this;
            r0 = r7
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            int r2 = r0.Z()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 0
            r3 = 4
            r1 = r7
            r1.m0(r2, r3, r4, r6)
            return
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition(int r7) {
            r6 = this;
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5 = 0
            r2 = 10
            r0 = r6
            r1 = r7
            r0.m0(r1, r2, r3, r5)
            return
    }

    @Override // p509z3.F
    public final void t(int r2) {
            r1 = this;
            int r0 = r2 + 1
            androidx.media3.exoplayer.c r1 = (androidx.media3.exoplayer.c) r1
            r1.v(r2, r0)
            return
    }

    @Override // p509z3.F
    public final void w() {
            r9 = this;
            r0 = r9
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r1 = r1.p()
            if (r1 != 0) goto L13
            boolean r1 = r0.isPlayingAd()
            if (r1 == 0) goto L15
        L13:
            r3 = r9
            goto L4f
        L15:
            boolean r1 = r9.d()
            boolean r2 = r9.l0()
            r5 = 7
            if (r2 == 0) goto L30
            boolean r2 = r9.k()
            if (r2 != 0) goto L30
            if (r1 == 0) goto L2c
            r9.o0(r5)
            return
        L2c:
            r9.g()
            return
        L30:
            if (r1 == 0) goto L43
            long r1 = r0.getCurrentPosition()
            r0.M0()
            long r3 = r0.f31733m0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L43
            r9.o0(r5)
            return
        L43:
            int r4 = r0.Z()
            r8 = 0
            r6 = 0
            r3 = r9
            r3.m0(r4, r5, r6, r8)
            return
        L4f:
            r3.g()
            return
    }

    @Override // p509z3.F
    public final void y() {
            r12 = this;
            r0 = r12
            androidx.media3.exoplayer.c r0 = (androidx.media3.exoplayer.c) r0
            z3.M r1 = r0.getCurrentTimeline()
            boolean r2 = r1.p()
            r3 = -1
            if (r2 == 0) goto L10
            r5 = r3
            goto L27
        L10:
            int r2 = r0.Z()
            r0.M0()
            int r4 = r0.f31691H
            r5 = 1
            if (r4 != r5) goto L1d
            r4 = 0
        L1d:
            r0.M0()
            boolean r5 = r0.f31692I
            int r1 = r1.e(r2, r4, r5)
            r5 = r1
        L27:
            if (r5 != r3) goto L2d
            r12.g()
            return
        L2d:
            int r1 = r0.Z()
            r6 = 8
            if (r5 != r1) goto L45
            int r7 = r0.Z()
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r11 = 1
            r8 = r6
            r6 = r12
            r6.m0(r7, r8, r9, r11)
            return
        L45:
            r4 = r12
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r9 = 0
            r4.m0(r5, r6, r7, r9)
            return
    }
}
