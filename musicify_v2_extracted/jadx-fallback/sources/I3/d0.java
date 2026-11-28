package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f7019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f7020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R3.J[] f7021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7023e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7024f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public I3.e0 f7025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean[] f7027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.k[] f7028j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U3.v f7029k;
    public final androidx.media3.exoplayer.h l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public I3.d0 f7030m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public R3.T f7031n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public U3.w f7032o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f7033p;

    public d0(androidx.media3.exoplayer.k[] r8, long r9, U3.v r11, V3.b r12, androidx.media3.exoplayer.h r13, I3.e0 r14, U3.w r15) {
            r7 = this;
            r2 = r14
            r7.<init>()
            r7.f7028j = r8
            r7.f7033p = r9
            r7.f7029k = r11
            r7.l = r13
            R3.v$b r3 = r2.f7045a
            java.lang.Object r4 = r3.f16825a
            r7.f7020b = r4
            r7.f7025g = r2
            R3.T r4 = R3.T.f16694d
            r7.f7031n = r4
            r4 = r15
            r7.f7032o = r4
            int r4 = r8.length
            R3.J[] r4 = new R3.J[r4]
            r7.f7021c = r4
            int r0 = r8.length
            boolean[] r0 = new boolean[r0]
            r7.f7027i = r0
            r13.getClass()
            int r0 = I3.AbstractC1278a.f7012g
            java.lang.Object r0 = r3.f16825a
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r4 = r0.first
            java.lang.Object r0 = r0.second
            R3.v$b r0 = r3.a(r0)
            java.util.HashMap r3 = r13.f32011d
            java.lang.Object r3 = r3.get(r4)
            androidx.media3.exoplayer.h$c r3 = (androidx.media3.exoplayer.h.c) r3
            r3.getClass()
            java.util.HashSet r4 = r13.f32014g
            r4.add(r3)
            java.util.HashMap<androidx.media3.exoplayer.h$c, androidx.media3.exoplayer.h$b> r4 = r13.f32013f
            java.lang.Object r4 = r4.get(r3)
            androidx.media3.exoplayer.h$b r4 = (androidx.media3.exoplayer.h.b) r4
            if (r4 == 0) goto L57
            I3.h0 r5 = r4.f32022b
            R3.v r4 = r4.f32021a
            r4.a(r5)
        L57:
            java.util.ArrayList r4 = r3.f32026c
            r4.add(r0)
            R3.s r4 = r3.f32024a
            long r5 = r2.f7046b
            R3.r r0 = r4.D(r0, r12, r5)
            java.util.IdentityHashMap<R3.u, androidx.media3.exoplayer.h$c> r4 = r13.f32010c
            r4.put(r0, r3)
            r13.c()
            long r3 = r2.f7049e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L88
            R3.d r1 = new R3.d
            boolean r2 = r2.f7051g
            r2 = r2 ^ 1
            r5 = 0
            r9 = r0
            r8 = r1
            r10 = r2
            r13 = r3
            r11 = r5
            r8.<init>(r9, r10, r11, r13)
            r0 = r8
        L88:
            r7.f7019a = r0
            return
    }

    public final long a(U3.w r17, long r18, boolean r20, boolean[] r21) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L6:
            int r4 = r1.f22051a
            r5 = 1
            if (r3 >= r4) goto L1e
            if (r20 != 0) goto L16
            U3.w r4 = r0.f7032o
            boolean r4 = r1.a(r4, r3)
            if (r4 == 0) goto L16
            goto L17
        L16:
            r5 = r2
        L17:
            boolean[] r4 = r0.f7027i
            r4[r3] = r5
            int r3 = r3 + 1
            goto L6
        L1e:
            r3 = r2
        L1f:
            androidx.media3.exoplayer.k[] r4 = r0.f7028j
            int r6 = r4.length
            r7 = -2
            R3.J[] r8 = r0.f7021c
            if (r3 >= r6) goto L35
            r4 = r4[r3]
            androidx.media3.exoplayer.a r4 = (androidx.media3.exoplayer.a) r4
            int r4 = r4.f31649b
            if (r4 != r7) goto L32
            r4 = 0
            r8[r3] = r4
        L32:
            int r3 = r3 + 1
            goto L1f
        L35:
            r0.b()
            r0.f7032o = r1
            r0.c()
            java.lang.Object r9 = r0.f7019a
            R3.J[] r12 = r0.f7021c
            U3.q[] r10 = r1.f22053c
            boolean[] r11 = r0.f7027i
            r14 = r18
            r13 = r21
            long r9 = r9.g(r10, r11, r12, r13, r14)
            r3 = r2
        L4e:
            int r6 = r4.length
            if (r3 >= r6) goto L6b
            r6 = r4[r3]
            androidx.media3.exoplayer.a r6 = (androidx.media3.exoplayer.a) r6
            int r6 = r6.f31649b
            if (r6 != r7) goto L68
            U3.w r6 = r0.f7032o
            boolean r6 = r6.b(r3)
            if (r6 == 0) goto L68
            G.b r6 = new G.b
            r6.<init>()
            r8[r3] = r6
        L68:
            int r3 = r3 + 1
            goto L4e
        L6b:
            r0.f7024f = r2
            r3 = r2
        L6e:
            int r6 = r8.length
            if (r3 >= r6) goto L96
            r6 = r8[r3]
            if (r6 == 0) goto L87
            boolean r6 = r1.b(r3)
            F3.m.y(r6)
            r6 = r4[r3]
            androidx.media3.exoplayer.a r6 = (androidx.media3.exoplayer.a) r6
            int r6 = r6.f31649b
            if (r6 == r7) goto L93
            r0.f7024f = r5
            goto L93
        L87:
            U3.q[] r6 = r1.f22053c
            r6 = r6[r3]
            if (r6 != 0) goto L8f
            r6 = r5
            goto L90
        L8f:
            r6 = r2
        L90:
            F3.m.y(r6)
        L93:
            int r3 = r3 + 1
            goto L6e
        L96:
            return r9
    }

    public final void b() {
            r3 = this;
            I3.d0 r0 = r3.f7030m
            if (r0 != 0) goto L1f
            r0 = 0
        L5:
            U3.w r1 = r3.f7032o
            int r2 = r1.f22051a
            if (r0 >= r2) goto L1f
            boolean r1 = r1.b(r0)
            U3.w r2 = r3.f7032o
            U3.q[] r2 = r2.f22053c
            r2 = r2[r0]
            if (r1 == 0) goto L1c
            if (r2 == 0) goto L1c
            r2.disable()
        L1c:
            int r0 = r0 + 1
            goto L5
        L1f:
            return
    }

    public final void c() {
            r3 = this;
            I3.d0 r0 = r3.f7030m
            if (r0 != 0) goto L1f
            r0 = 0
        L5:
            U3.w r1 = r3.f7032o
            int r2 = r1.f22051a
            if (r0 >= r2) goto L1f
            boolean r1 = r1.b(r0)
            U3.w r2 = r3.f7032o
            U3.q[] r2 = r2.f22053c
            r2 = r2[r0]
            if (r1 == 0) goto L1c
            if (r2 == 0) goto L1c
            r2.enable()
        L1c:
            int r0 = r0 + 1
            goto L5
        L1f:
            return
    }

    public final long d() {
            r5 = this;
            boolean r0 = r5.f7023e
            if (r0 != 0) goto L9
            I3.e0 r5 = r5.f7025g
            long r0 = r5.f7046b
            return r0
        L9:
            boolean r0 = r5.f7024f
            r1 = -9223372036854775808
            if (r0 == 0) goto L16
            java.lang.Object r0 = r5.f7019a
            long r3 = r0.getBufferedPositionUs()
            goto L17
        L16:
            r3 = r1
        L17:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            I3.e0 r5 = r5.f7025g
            long r0 = r5.f7050f
            return r0
        L20:
            return r3
    }

    public final long e() {
            r4 = this;
            I3.e0 r0 = r4.f7025g
            long r0 = r0.f7046b
            long r2 = r4.f7033p
            long r0 = r0 + r2
            return r0
    }

    public final void f(float r8, p509z3.M r9, boolean r10) throws I3.C1290k {
            r7 = this;
            r0 = 1
            r7.f7023e = r0
            java.lang.Object r0 = r7.f7019a
            R3.T r0 = r0.getTrackGroups()
            r7.f7031n = r0
            U3.w r2 = r7.j(r8, r9, r10)
            I3.e0 r8 = r7.f7025g
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r0 = r8.f7050f
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            long r3 = r8.f7046b
            if (r9 == 0) goto L2b
            int r8 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r8 < 0) goto L2b
            r8 = 1
            long r0 = r0 - r8
            r8 = 0
            long r3 = java.lang.Math.max(r8, r0)
        L2b:
            androidx.media3.exoplayer.k[] r8 = r7.f7028j
            int r8 = r8.length
            boolean[] r6 = new boolean[r8]
            r5 = 0
            r1 = r7
            long r7 = r1.a(r2, r3, r5, r6)
            long r9 = r1.f7033p
            I3.e0 r0 = r1.f7025g
            long r2 = r0.f7046b
            long r2 = r2 - r7
            long r2 = r2 + r9
            r1.f7033p = r2
            long r9 = r0.f7047c
            I3.e0 r7 = r0.b(r7, r9)
            r1.f7025g = r7
            return
    }

    public final boolean g() {
            r4 = this;
            boolean r0 = r4.f7023e
            if (r0 == 0) goto L16
            boolean r0 = r4.f7024f
            if (r0 == 0) goto L14
            java.lang.Object r4 = r4.f7019a
            long r0 = r4.getBufferedPositionUs()
            r2 = -9223372036854775808
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L16
        L14:
            r4 = 1
            return r4
        L16:
            r4 = 0
            return r4
    }

    public final boolean h() {
            r4 = this;
            boolean r0 = r4.f7023e
            if (r0 == 0) goto L1e
            boolean r0 = r4.g()
            if (r0 != 0) goto L1c
            long r0 = r4.d()
            I3.e0 r4 = r4.f7025g
            long r2 = r4.f7046b
            long r0 = r0 - r2
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 < 0) goto L1e
        L1c:
            r4 = 1
            return r4
        L1e:
            r4 = 0
            return r4
    }

    public final void i() {
            r2 = this;
            r2.b()
            java.lang.Object r0 = r2.f7019a
            boolean r1 = r0 instanceof R3.C1854d     // Catch: java.lang.RuntimeException -> L17
            androidx.media3.exoplayer.h r2 = r2.l
            if (r1 == 0) goto L13
            R3.d r0 = (R3.C1854d) r0     // Catch: java.lang.RuntimeException -> L17
            R3.u r0 = r0.f16711a     // Catch: java.lang.RuntimeException -> L17
            r2.f(r0)     // Catch: java.lang.RuntimeException -> L17
            return
        L13:
            r2.f(r0)     // Catch: java.lang.RuntimeException -> L17
            return
        L17:
            r2 = move-exception
            java.lang.String r0 = "Period release failed."
            C3.C1005x.e(r0, r2)
            return
    }

    public final U3.w j(float r6, p509z3.M r7, boolean r8) throws I3.C1290k {
            r5 = this;
            R3.T r0 = r5.f7031n
            I3.e0 r1 = r5.f7025g
            U3.v r2 = r5.f7029k
            androidx.media3.exoplayer.k[] r5 = r5.f7028j
            R3.v$b r1 = r1.f7045a
            U3.w r7 = r2.e(r5, r0, r1, r7)
            r0 = 0
            r1 = r0
        L10:
            int r2 = r7.f22051a
            U3.q[] r3 = r7.f22053c
            if (r1 >= r2) goto L3c
            boolean r2 = r7.b(r1)
            r4 = 1
            if (r2 == 0) goto L30
            r2 = r3[r1]
            if (r2 != 0) goto L2c
            r2 = r5[r1]
            androidx.media3.exoplayer.a r2 = (androidx.media3.exoplayer.a) r2
            int r2 = r2.f31649b
            r3 = -2
            if (r2 != r3) goto L2b
            goto L2c
        L2b:
            r4 = r0
        L2c:
            F3.m.y(r4)
            goto L39
        L30:
            r2 = r3[r1]
            if (r2 != 0) goto L35
            goto L36
        L35:
            r4 = r0
        L36:
            F3.m.y(r4)
        L39:
            int r1 = r1 + 1
            goto L10
        L3c:
            int r5 = r3.length
        L3d:
            if (r0 >= r5) goto L4c
            r1 = r3[r0]
            if (r1 == 0) goto L49
            r1.onPlaybackSpeed(r6)
            r1.e(r8)
        L49:
            int r0 = r0 + 1
            goto L3d
        L4c:
            return r7
    }

    public final void k() {
            r5 = this;
            java.lang.Object r0 = r5.f7019a
            boolean r1 = r0 instanceof R3.C1854d
            if (r1 == 0) goto L1d
            I3.e0 r5 = r5.f7025g
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r3 = r5.f7049e
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 != 0) goto L15
            r3 = -9223372036854775808
        L15:
            R3.d r0 = (R3.C1854d) r0
            r1 = 0
            r0.f16716f = r1
            r0.f16717g = r3
        L1d:
            return
    }
}
