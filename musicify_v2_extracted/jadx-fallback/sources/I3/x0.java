package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.j f7181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.j f7183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7186f;

    public x0(androidx.media3.exoplayer.j r1, androidx.media3.exoplayer.j r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f7181a = r1
            r0.f7182b = r3
            r0.f7183c = r2
            r1 = 0
            r0.f7184d = r1
            r0.f7185e = r1
            r0.f7186f = r1
            return
    }

    public static boolean g(androidx.media3.exoplayer.j r0) {
            int r0 = r0.getState()
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public static void k(androidx.media3.exoplayer.j r1, long r2) {
            r1.setCurrentStreamFinal()
            boolean r0 = r1 instanceof T3.e
            if (r0 == 0) goto L10
            T3.e r1 = (T3.e) r1
            boolean r0 = r1.f31643H
            F3.m.y(r0)
            r1.f20836m0 = r2
        L10:
            return
    }

    public final void a(androidx.media3.exoplayer.j r3, I3.C1287h r4) {
            r2 = this;
            androidx.media3.exoplayer.j r0 = r2.f7181a
            r1 = 1
            if (r0 == r3) goto Lc
            androidx.media3.exoplayer.j r2 = r2.f7183c
            if (r2 != r3) goto La
            goto Lc
        La:
            r2 = 0
            goto Ld
        Lc:
            r2 = r1
        Ld:
            F3.m.y(r2)
            boolean r2 = g(r3)
            if (r2 != 0) goto L17
            return
        L17:
            androidx.media3.exoplayer.j r2 = r4.f7079c
            if (r3 != r2) goto L22
            r2 = 0
            r4.f7080d = r2
            r4.f7079c = r2
            r4.f7081e = r1
        L22:
            int r2 = r3.getState()
            r4 = 2
            if (r2 != r4) goto L2c
            r3.stop()
        L2c:
            r3.disable()
            return
    }

    public final int b() {
            r1 = this;
            androidx.media3.exoplayer.j r0 = r1.f7181a
            boolean r0 = g(r0)
            androidx.media3.exoplayer.j r1 = r1.f7183c
            if (r1 == 0) goto L12
            boolean r1 = g(r1)
            if (r1 == 0) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = 0
        L13:
            int r0 = r0 + r1
            return r0
    }

    public final androidx.media3.exoplayer.j c(I3.d0 r5) {
            r4 = this;
            if (r5 == 0) goto L23
            R3.J[] r5 = r5.f7021c
            int r0 = r4.f7182b
            r1 = r5[r0]
            if (r1 != 0) goto Lb
            goto L23
        Lb:
            androidx.media3.exoplayer.j r1 = r4.f7181a
            R3.J r2 = r1.getStream()
            r3 = r5[r0]
            if (r2 != r3) goto L16
            return r1
        L16:
            androidx.media3.exoplayer.j r4 = r4.f7183c
            if (r4 == 0) goto L23
            R3.J r1 = r4.getStream()
            r5 = r5[r0]
            if (r1 != r5) goto L23
            return r4
        L23:
            r4 = 0
            return r4
    }

    public final boolean d(I3.d0 r7, androidx.media3.exoplayer.j r8) {
            r6 = this;
            r0 = 1
            if (r8 != 0) goto L4
            goto L53
        L4:
            R3.J[] r1 = r7.f7021c
            int r6 = r6.f7182b
            r1 = r1[r6]
            R3.J r2 = r8.getStream()
            if (r2 == 0) goto L53
            R3.J r2 = r8.getStream()
            if (r2 != r1) goto L42
            if (r1 == 0) goto L53
            boolean r1 = r8.hasReadStreamToEnd()
            if (r1 != 0) goto L53
            I3.d0 r1 = r7.f7030m
            I3.e0 r2 = r7.f7025g
            boolean r2 = r2.f7052h
            if (r2 == 0) goto L42
            if (r1 == 0) goto L42
            boolean r2 = r1.f7023e
            if (r2 == 0) goto L42
            boolean r2 = r8 instanceof T3.e
            if (r2 != 0) goto L41
            boolean r2 = r8 instanceof P3.b
            if (r2 != 0) goto L41
            long r2 = r8.getReadingPositionUs()
            long r4 = r1.e()
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 < 0) goto L42
            goto L53
        L41:
            return r0
        L42:
            I3.d0 r7 = r7.f7030m
            if (r7 == 0) goto L51
            R3.J[] r7 = r7.f7021c
            r6 = r7[r6]
            R3.J r7 = r8.getStream()
            if (r6 != r7) goto L51
            goto L53
        L51:
            r6 = 0
            return r6
        L53:
            return r0
    }

    public final boolean e() {
            r1 = this;
            int r1 = r1.f7184d
            r0 = 2
            if (r1 == r0) goto Lf
            r0 = 4
            if (r1 != r0) goto L9
            goto Lf
        L9:
            r0 = 3
            if (r1 != r0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final boolean f() {
            r2 = this;
            int r0 = r2.f7184d
            if (r0 == 0) goto L1a
            r1 = 2
            if (r0 == r1) goto L1a
            r1 = 4
            if (r0 != r1) goto Lb
            goto L1a
        Lb:
            androidx.media3.exoplayer.j r2 = r2.f7183c
            r2.getClass()
            int r2 = r2.getState()
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            r2 = 0
            return r2
        L1a:
            androidx.media3.exoplayer.j r2 = r2.f7181a
            boolean r2 = g(r2)
            return r2
    }

    public final void h(boolean r2) {
            r1 = this;
            r0 = 0
            if (r2 == 0) goto Lf
            boolean r2 = r1.f7185e
            if (r2 == 0) goto L1d
            androidx.media3.exoplayer.j r2 = r1.f7181a
            r2.reset()
            r1.f7185e = r0
            return
        Lf:
            boolean r2 = r1.f7186f
            if (r2 == 0) goto L1d
            androidx.media3.exoplayer.j r2 = r1.f7183c
            r2.getClass()
            r2.reset()
            r1.f7186f = r0
        L1d:
            return
    }

    public final int i(androidx.media3.exoplayer.j r12, I3.d0 r13, U3.w r14, I3.C1287h r15) throws I3.C1290k {
            r11 = this;
            r4 = 1
            if (r12 == 0) goto L8b
            int r5 = r12.getState()
            if (r5 == 0) goto L8b
            androidx.media3.exoplayer.j r5 = r11.f7181a
            if (r12 != r5) goto L16
            int r6 = r11.f7184d
            r7 = 2
            if (r6 == r7) goto L15
            r7 = 4
            if (r6 != r7) goto L16
        L15:
            return r4
        L16:
            androidx.media3.exoplayer.j r6 = r11.f7183c
            r8 = 3
            if (r12 != r6) goto L20
            int r6 = r11.f7184d
            if (r6 != r8) goto L20
            return r4
        L20:
            R3.J r6 = r12.getStream()
            R3.J[] r7 = r13.f7021c
            int r9 = r11.f7182b
            r7 = r7[r9]
            r10 = 0
            if (r6 == r7) goto L2f
            r6 = r4
            goto L30
        L2f:
            r6 = r10
        L30:
            boolean r7 = r14.b(r9)
            if (r7 == 0) goto L39
            if (r6 != 0) goto L39
            goto L8b
        L39:
            boolean r6 = r12.isCurrentStreamFinal()
            if (r6 != 0) goto L72
            U3.q[] r0 = r14.f22053c
            r0 = r0[r9]
            if (r0 == 0) goto L4a
            int r3 = r0.length()
            goto L4b
        L4a:
            r3 = r10
        L4b:
            z3.r[] r1 = new p509z3.r[r3]
        L4d:
            if (r10 >= r3) goto L5b
            r0.getClass()
            z3.r r4 = r0.getFormat(r10)
            r1[r10] = r4
            int r10 = r10 + 1
            goto L4d
        L5b:
            R3.J[] r0 = r13.f7021c
            r0 = r0[r9]
            r0.getClass()
            long r3 = r13.e()
            long r5 = r13.f7033p
            I3.e0 r2 = r13.f7025g
            R3.v$b r7 = r2.f7045a
            r2 = r0
            r0 = r12
            r0.f(r1, r2, r3, r5, r7)
            return r8
        L72:
            boolean r2 = r12.isEnded()
            if (r2 == 0) goto L8a
            r11.a(r12, r15)
            if (r7 == 0) goto L83
            boolean r2 = r11.e()
            if (r2 == 0) goto L8b
        L83:
            if (r12 != r5) goto L86
            r10 = r4
        L86:
            r11.h(r10)
            return r4
        L8a:
            return r10
        L8b:
            return r4
    }

    public final void j() {
            r1 = this;
            androidx.media3.exoplayer.j r0 = r1.f7181a
            boolean r0 = g(r0)
            if (r0 != 0) goto Lc
            r0 = 1
            r1.h(r0)
        Lc:
            androidx.media3.exoplayer.j r0 = r1.f7183c
            if (r0 == 0) goto L1b
            int r0 = r0.getState()
            if (r0 == 0) goto L17
            return
        L17:
            r0 = 0
            r1.h(r0)
        L1b:
            return
    }

    public final void l() throws I3.C1290k {
            r4 = this;
            androidx.media3.exoplayer.j r0 = r4.f7181a
            int r1 = r0.getState()
            r2 = 1
            if (r1 != r2) goto L12
            int r1 = r4.f7184d
            r3 = 4
            if (r1 == r3) goto L12
            r0.start()
            return
        L12:
            androidx.media3.exoplayer.j r0 = r4.f7183c
            if (r0 == 0) goto L24
            int r1 = r0.getState()
            if (r1 != r2) goto L24
            int r4 = r4.f7184d
            r1 = 3
            if (r4 == r1) goto L24
            r0.start()
        L24:
            return
    }
}
