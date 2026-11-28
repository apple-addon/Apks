package P3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.media3.exoplayer.a implements android.os.Handler.Callback {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final P3.a.C0160a f15285U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final androidx.media3.exoplayer.c.b f15286V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final android.os.Handler f15287W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p176i4.a f15288X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public p082de.AbstractC4927f f15289Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f15290Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f15291a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f15292b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public p509z3.z f15293c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f15294d0;

    public b(androidx.media3.exoplayer.c.b r3, android.os.Looper r4) {
            r2 = this;
            P3.a$a r0 = P3.a.f15284a
            r1 = 5
            r2.<init>(r1)
            r2.f15286V = r3
            if (r4 != 0) goto Lc
            r3 = 0
            goto L13
        Lc:
            int r3 = C3.d0.f1720a
            android.os.Handler r3 = new android.os.Handler
            r3.<init>(r4, r2)
        L13:
            r2.f15287W = r3
            r2.f15285U = r0
            i4.a r3 = new i4.a
            r4 = 1
            r3.<init>(r4)
            r2.f15288X = r3
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f15294d0 = r3
            return
    }

    public final long A(long r8) {
            r7 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 == 0) goto Ld
            r2 = r4
            goto Le
        Ld:
            r2 = r3
        Le:
            F3.m.y(r2)
            long r5 = r7.f15294d0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L18
            r3 = r4
        L18:
            F3.m.y(r3)
            long r0 = r7.f15294d0
            long r8 = r8 - r0
            return r8
    }

    @Override // androidx.media3.exoplayer.k
    public final int a(p509z3.r r2) {
            r1 = this;
            P3.a$a r1 = r1.f15285U
            boolean r1 = r1.b(r2)
            r0 = 0
            if (r1 == 0) goto L15
            int r1 = r2.f86894P
            if (r1 != 0) goto Lf
            r1 = 4
            goto L10
        Lf:
            r1 = 2
        L10:
            int r1 = androidx.media3.exoplayer.k.e(r1, r0, r0, r0)
            return r1
        L15:
            int r1 = androidx.media3.exoplayer.k.e(r0, r0, r0, r0)
            return r1
    }

    @Override // androidx.media3.exoplayer.j, androidx.media3.exoplayer.k
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = "MetadataRenderer"
            return r0
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r7) {
            r6 = this;
            int r0 = r7.what
            r1 = 1
            if (r0 != r1) goto L51
            java.lang.Object r7 = r7.obj
            z3.z r7 = (p509z3.z) r7
            androidx.media3.exoplayer.c$b r6 = r6.f15286V
            androidx.media3.exoplayer.c r0 = r6.f31752a
            z3.y r2 = r0.f31735n0
            z3.y$a r2 = r2.a()
            r3 = 0
        L14:
            z3.z$a[] r4 = r7.f87227a
            int r5 = r4.length
            if (r3 >= r5) goto L21
            r4 = r4[r3]
            r4.a(r2)
            int r3 = r3 + 1
            goto L14
        L21:
            z3.y r3 = new z3.y
            r3.<init>(r2)
            r0.f31735n0 = r3
            z3.y r2 = r0.q0()
            z3.y r3 = r0.f31701R
            boolean r3 = r2.equals(r3)
            C3.w<z3.F$c> r4 = r0.f31732m
            if (r3 != 0) goto L42
            r0.f31701R = r2
            I3.M r0 = new I3.M
            r0.<init>(r6)
            r6 = 14
            r4.c(r6, r0)
        L42:
            C2.a r6 = new C2.a
            r0 = 3
            r6.<init>(r7, r0)
            r7 = 28
            r4.c(r7, r6)
            r4.b()
            return r1
        L51:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
    }

    @Override // androidx.media3.exoplayer.a, androidx.media3.exoplayer.j
    public final boolean isEnded() {
            r0 = this;
            boolean r0 = r0.f15291a0
            return r0
    }

    @Override // androidx.media3.exoplayer.j
    public final boolean isReady() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.media3.exoplayer.a
    public final void p() {
            r2 = this;
            r0 = 0
            r2.f15293c0 = r0
            r2.f15289Y = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.f15294d0 = r0
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void r(long r1, boolean r3, boolean r4) {
            r0 = this;
            r1 = 0
            r0.f15293c0 = r1
            r1 = 0
            r0.f15290Z = r1
            r0.f15291a0 = r1
            return
    }

    @Override // androidx.media3.exoplayer.j
    public final void render(long r7, long r9) {
            r6 = this;
            r9 = 1
            r10 = r9
        L2:
            if (r10 == 0) goto Le9
            boolean r10 = r6.f15290Z
            r0 = 0
            if (r10 != 0) goto L76
            z3.z r10 = r6.f15293c0
            if (r10 != 0) goto L76
            i4.a r10 = r6.f15288X
            r10.g()
            I3.b0 r1 = r6.f31650c
            r1.a()
            int r2 = r6.y(r1, r10, r0)
            r3 = -4
            if (r2 != r3) goto L68
            r1 = 4
            boolean r1 = r10.e(r1)
            if (r1 == 0) goto L28
            r6.f15290Z = r9
            goto L76
        L28:
            long r1 = r10.f6070f
            long r3 = r6.f31658x
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L76
            long r1 = r6.f15292b0
            r10.f59560j = r1
            r10.p()
            de.f r1 = r6.f15289Y
            int r2 = C3.d0.f1720a
            z3.z r1 = r1.J0(r10)
            if (r1 == 0) goto L76
            java.util.ArrayList r2 = new java.util.ArrayList
            z3.z$a[] r3 = r1.f87227a
            int r3 = r3.length
            r2.<init>(r3)
            r6.z(r1, r2)
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L76
            z3.z r1 = new z3.z
            long r3 = r10.f6070f
            long r3 = r6.A(r3)
            z3.z$a[] r10 = new z3.z.a[r0]
            java.lang.Object[] r10 = r2.toArray(r10)
            z3.z$a[] r10 = (z3.z.a[]) r10
            r1.<init>(r3, r10)
            r6.f15293c0 = r1
            goto L76
        L68:
            r10 = -5
            if (r2 != r10) goto L76
            java.lang.Object r10 = r1.f7018b
            z3.r r10 = (p509z3.r) r10
            r10.getClass()
            long r1 = r10.f86920t
            r6.f15292b0 = r1
        L76:
            z3.z r10 = r6.f15293c0
            if (r10 == 0) goto Ldc
            long r1 = r10.f87228b
            long r3 = r6.A(r7)
            int r10 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r10 > 0) goto Ldc
            z3.z r10 = r6.f15293c0
            android.os.Handler r1 = r6.f15287W
            if (r1 == 0) goto L92
            android.os.Message r10 = r1.obtainMessage(r9, r10)
            r10.sendToTarget()
            goto Ld7
        L92:
            androidx.media3.exoplayer.c$b r1 = r6.f15286V
            androidx.media3.exoplayer.c r2 = r1.f31752a
            z3.y r3 = r2.f31735n0
            z3.y$a r3 = r3.a()
        L9c:
            z3.z$a[] r4 = r10.f87227a
            int r5 = r4.length
            if (r0 >= r5) goto La8
            r4 = r4[r0]
            r4.a(r3)
            int r0 = r0 + r9
            goto L9c
        La8:
            z3.y r0 = new z3.y
            r0.<init>(r3)
            r2.f31735n0 = r0
            z3.y r0 = r2.q0()
            z3.y r3 = r2.f31701R
            boolean r3 = r0.equals(r3)
            C3.w<z3.F$c> r4 = r2.f31732m
            if (r3 != 0) goto Lc9
            r2.f31701R = r0
            I3.M r0 = new I3.M
            r0.<init>(r1)
            r1 = 14
            r4.c(r1, r0)
        Lc9:
            C2.a r0 = new C2.a
            r1 = 3
            r0.<init>(r10, r1)
            r10 = 28
            r4.c(r10, r0)
            r4.b()
        Ld7:
            r10 = 0
            r6.f15293c0 = r10
            r10 = r9
            goto Ldd
        Ldc:
            r10 = r0
        Ldd:
            boolean r0 = r6.f15290Z
            if (r0 == 0) goto L2
            z3.z r0 = r6.f15293c0
            if (r0 != 0) goto L2
            r6.f15291a0 = r9
            goto L2
        Le9:
            return
    }

    @Override // androidx.media3.exoplayer.a
    public final void w(p509z3.r[] r3, long r4, long r6, R3.InterfaceC1871v.b r8) {
            r2 = this;
            r4 = 0
            r3 = r3[r4]
            P3.a$a r4 = r2.f15285U
            de.f r3 = r4.a(r3)
            r2.f15289Y = r3
            z3.z r3 = r2.f15293c0
            if (r3 == 0) goto L24
            long r4 = r2.f15294d0
            long r0 = r3.f87228b
            long r4 = r4 + r0
            long r4 = r4 - r6
            int r8 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r8 != 0) goto L1a
            goto L22
        L1a:
            z3.z r8 = new z3.z
            z3.z$a[] r3 = r3.f87227a
            r8.<init>(r4, r3)
            r3 = r8
        L22:
            r2.f15293c0 = r3
        L24:
            r2.f15294d0 = r6
            return
    }

    public final void z(p509z3.z r7, java.util.ArrayList r8) {
            r6 = this;
            r0 = 0
        L1:
            z3.z$a[] r1 = r7.f87227a
            int r2 = r1.length
            if (r0 >= r2) goto L48
            r2 = r1[r0]
            z3.r r2 = r2.getWrappedMetadataFormat()
            if (r2 == 0) goto L40
            P3.a$a r3 = r6.f15285U
            boolean r4 = r3.b(r2)
            if (r4 == 0) goto L40
            de.f r2 = r3.a(r2)
            r1 = r1[r0]
            byte[] r1 = r1.getWrappedMetadataBytes()
            r1.getClass()
            i4.a r3 = r6.f15288X
            r3.g()
            int r4 = r1.length
            r3.o(r4)
            java.nio.ByteBuffer r4 = r3.f6068d
            int r5 = C3.d0.f1720a
            r4.put(r1)
            r3.p()
            z3.z r1 = r2.J0(r3)
            if (r1 == 0) goto L45
            r6.z(r1, r8)
            goto L45
        L40:
            r1 = r1[r0]
            r8.add(r1)
        L45:
            int r0 = r0 + 1
            goto L1
        L48:
            return
    }
}
