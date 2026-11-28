package K;

/* JADX INFO: renamed from: K.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1542k implements K.X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O1.c f9711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K.C1535g0 f9713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f9714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p291o1.AbstractC5575m f9719i;

    public C1542k(android.content.Context r3, O1.c r4, long r5, S.T0 r7) {
            r2 = this;
            r2.<init>()
            r2.f9711a = r4
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f9712b = r0
            K.g0 r4 = new K.g0
            int r5 = F3.m.L(r5)
            r4.<init>(r3, r5)
            r2.f9713c = r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            z0.v0 r5 = p506z0.C7004v0.f86196a
            z0.C0 r6 = new z0.C0
            r6.<init>(r3, r5)
            r2.f9714d = r6
            r3 = 1
            r2.f9715e = r3
            r5 = 0
            r2.f9717g = r5
            r5 = -1
            r2.f9718h = r5
            K.j r3 = new K.j
            r3.<init>(r2)
            i1.T r3 = p173i1.M.a(r3)
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 31
            if (r5 < r6) goto L42
            K.u1 r5 = new K.u1
            r5.<init>(r3, r2, r4)
            goto L47
        L42:
            K.p0 r5 = new K.p0
            r5.<init>(r3, r2, r4, r7)
        L47:
            r2.f9719i = r5
            return
    }

    public final void a() {
            r5 = this;
            K.g0 r0 = r5.f9713c
            android.widget.EdgeEffect r1 = r0.f9680d
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L11
            r1.onRelease()
            boolean r1 = r1.isFinished()
            r1 = r1 ^ r2
            goto L12
        L11:
            r1 = r3
        L12:
            android.widget.EdgeEffect r4 = r0.f9681e
            if (r4 == 0) goto L25
            r4.onRelease()
            boolean r4 = r4.isFinished()
            if (r4 == 0) goto L24
            if (r1 == 0) goto L22
            goto L24
        L22:
            r1 = r3
            goto L25
        L24:
            r1 = r2
        L25:
            android.widget.EdgeEffect r4 = r0.f9682f
            if (r4 == 0) goto L38
            r4.onRelease()
            boolean r4 = r4.isFinished()
            if (r4 == 0) goto L37
            if (r1 == 0) goto L35
            goto L37
        L35:
            r1 = r3
            goto L38
        L37:
            r1 = r2
        L38:
            android.widget.EdgeEffect r0 = r0.f9683g
            if (r0 == 0) goto L4a
            r0.onRelease()
            boolean r0 = r0.isFinished()
            if (r0 == 0) goto L49
            if (r1 == 0) goto L48
            goto L49
        L48:
            r2 = r3
        L49:
            r1 = r2
        L4a:
            if (r1 == 0) goto L4f
            r5.c()
        L4f:
            return
    }

    public final long b() {
            r8 = this;
            long r0 = r8.f9712b
            r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r2 = r2 & r0
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L12
            goto L18
        L12:
            long r0 = r8.f9717g
            long r0 = J2.a.g(r0)
        L18:
            r2 = 32
            long r3 = r0 >> r2
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            long r4 = r8.f9717g
            long r4 = r4 >> r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r3 = r3 / r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r6 = r8.f9717g
            long r6 = r6 & r4
            int r8 = (int) r6
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r0 = r0 / r8
            int r8 = java.lang.Float.floatToRawIntBits(r3)
            long r6 = (long) r8
            int r8 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r8
            long r2 = r6 << r2
            long r0 = r0 & r4
            long r0 = r0 | r2
            return r0
    }

    public final void c() {
            r1 = this;
            boolean r0 = r1.f9715e
            if (r0 == 0) goto Lb
            z0.C0 r1 = r1.f9714d
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1.setValue(r0)
        Lb:
            return
    }

    public final float d(long r9) {
            r8 = this;
            long r0 = r8.b()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r1
            int r9 = (int) r9
            float r10 = java.lang.Float.intBitsToFloat(r9)
            long r3 = r8.f9717g
            long r3 = r3 & r1
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r10 = r10 / r3
            K.g0 r3 = r8.f9713c
            android.widget.EdgeEffect r3 = r3.b()
            float r10 = -r10
            r4 = 1
            float r4 = (float) r4
            float r4 = r4 - r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r0 < r5) goto L35
            float r10 = K.C1561u.c(r3, r10, r4)
            goto L38
        L35:
            r3.onPull(r10, r4)
        L38:
            float r10 = -r10
            long r6 = r8.f9717g
            long r1 = r1 & r6
            int r8 = (int) r1
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r8 = r8 * r10
            r10 = 0
            if (r0 < r5) goto L4a
            float r0 = K.C1561u.b(r3)
            goto L4b
        L4a:
            r0 = r10
        L4b:
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 != 0) goto L50
            return r8
        L50:
            float r8 = java.lang.Float.intBitsToFloat(r9)
            return r8
    }

    public final float e(long r8) {
            r7 = this;
            long r0 = r7.b()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 32
            long r8 = r8 >> r1
            int r8 = (int) r8
            float r9 = java.lang.Float.intBitsToFloat(r8)
            long r2 = r7.f9717g
            long r2 = r2 >> r1
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r9 = r9 / r2
            K.g0 r2 = r7.f9713c
            android.widget.EdgeEffect r2 = r2.c()
            r3 = 1
            float r3 = (float) r3
            float r3 = r3 - r0
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r0 < r4) goto L34
            float r9 = K.C1561u.c(r2, r9, r3)
            goto L37
        L34:
            r2.onPull(r9, r3)
        L37:
            long r5 = r7.f9717g
            long r5 = r5 >> r1
            int r7 = (int) r5
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 * r9
            r9 = 0
            if (r0 < r4) goto L48
            float r0 = K.C1561u.b(r2)
            goto L49
        L48:
            r0 = r9
        L49:
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 != 0) goto L4e
            return r7
        L4e:
            float r7 = java.lang.Float.intBitsToFloat(r8)
            return r7
    }

    public final float f(long r8) {
            r7 = this;
            long r0 = r7.b()
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 32
            long r8 = r8 >> r1
            int r8 = (int) r8
            float r9 = java.lang.Float.intBitsToFloat(r8)
            long r2 = r7.f9717g
            long r2 = r2 >> r1
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r9 = r9 / r2
            K.g0 r2 = r7.f9713c
            android.widget.EdgeEffect r2 = r2.d()
            float r9 = -r9
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 < r4) goto L32
            float r9 = K.C1561u.c(r2, r9, r0)
            goto L35
        L32:
            r2.onPull(r9, r0)
        L35:
            float r9 = -r9
            long r5 = r7.f9717g
            long r0 = r5 >> r1
            int r7 = (int) r0
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 * r9
            r9 = 0
            if (r3 < r4) goto L48
            float r0 = K.C1561u.b(r2)
            goto L49
        L48:
            r0 = r9
        L49:
            int r9 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r9 != 0) goto L4e
            return r7
        L4e:
            float r7 = java.lang.Float.intBitsToFloat(r8)
            return r7
    }

    @Override // K.X0
    public final p291o1.InterfaceC5569j g() {
            r0 = this;
            o1.m r0 = r0.f9719i
            return r0
    }

    @Override // K.X0
    public final long h(long r20, int r22, O.g1 r23) {
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            r4 = r23
            long r5 = r0.f9717g
            boolean r5 = U0.f.e(r5)
            if (r5 == 0) goto L27
            r4.getClass()
            java.lang.Object r0 = r4.f14005b
            O.m1 r0 = (O.m1) r0
            O.O0 r3 = r0.f14100k
            int r4 = r0.f14099j
            long r0 = r0.c(r3, r1, r4)
            U0.c r2 = new U0.c
            r2.<init>(r0)
            long r0 = r2.f21743a
            return r0
        L27:
            boolean r5 = r0.f9716f
            r6 = 0
            r8 = 1
            K.g0 r9 = r0.f9713c
            if (r5 != 0) goto L5e
            android.widget.EdgeEffect r5 = r9.f9682f
            boolean r5 = K.C1535g0.g(r5)
            if (r5 == 0) goto L3b
            r0.e(r6)
        L3b:
            android.widget.EdgeEffect r5 = r9.f9683g
            boolean r5 = K.C1535g0.g(r5)
            if (r5 == 0) goto L46
            r0.f(r6)
        L46:
            android.widget.EdgeEffect r5 = r9.f9680d
            boolean r5 = K.C1535g0.g(r5)
            if (r5 == 0) goto L51
            r0.k(r6)
        L51:
            android.widget.EdgeEffect r5 = r9.f9681e
            boolean r5 = K.C1535g0.g(r5)
            if (r5 == 0) goto L5c
            r0.d(r6)
        L5c:
            r0.f9716f = r8
        L5e:
            int r5 = K.C1559t.f9799a
            r5 = 2
            if (r3 != r5) goto L66
            r5 = 1082130432(0x40800000, float:4.0)
            goto L68
        L66:
            r5 = 1065353216(0x3f800000, float:1.0)
        L68:
            long r10 = U0.c.g(r1, r5)
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r14 = r1 & r12
            int r14 = (int) r14
            float r15 = java.lang.Float.intBitsToFloat(r14)
            r16 = 0
            int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r15 != 0) goto L84
            r17 = r12
        L80:
            r12 = r16
            goto Lf2
        L84:
            android.widget.EdgeEffect r15 = r9.f9680d
            boolean r15 = K.C1535g0.g(r15)
            if (r15 == 0) goto Lbc
            float r15 = java.lang.Float.intBitsToFloat(r14)
            int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r15 >= 0) goto Lbc
            float r15 = r0.k(r10)
            r17 = r12
            android.widget.EdgeEffect r12 = r9.f9680d
            boolean r12 = K.C1535g0.g(r12)
            if (r12 != 0) goto La9
            android.widget.EdgeEffect r12 = r9.e()
            r12.finish()
        La9:
            long r12 = r10 & r17
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r12 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r12 != 0) goto Lb9
            float r12 = java.lang.Float.intBitsToFloat(r14)
            goto Lf2
        Lb9:
            float r12 = r15 / r5
            goto Lf2
        Lbc:
            r17 = r12
            android.widget.EdgeEffect r12 = r9.f9681e
            boolean r12 = K.C1535g0.g(r12)
            if (r12 == 0) goto L80
            float r12 = java.lang.Float.intBitsToFloat(r14)
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r12 <= 0) goto L80
            float r12 = r0.d(r10)
            android.widget.EdgeEffect r13 = r9.f9681e
            boolean r13 = K.C1535g0.g(r13)
            if (r13 != 0) goto Le1
            android.widget.EdgeEffect r13 = r9.b()
            r13.finish()
        Le1:
            long r6 = r10 & r17
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            int r6 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r6 != 0) goto Lf1
            float r12 = java.lang.Float.intBitsToFloat(r14)
            goto Lf2
        Lf1:
            float r12 = r12 / r5
        Lf2:
            r13 = 32
            long r6 = r1 >> r13
            int r6 = (int) r6
            float r7 = java.lang.Float.intBitsToFloat(r6)
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 != 0) goto L102
        Lff:
            r5 = r16
            goto L168
        L102:
            android.widget.EdgeEffect r7 = r9.f9682f
            boolean r7 = K.C1535g0.g(r7)
            if (r7 == 0) goto L137
            float r7 = java.lang.Float.intBitsToFloat(r6)
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 >= 0) goto L137
            float r7 = r0.e(r10)
            android.widget.EdgeEffect r15 = r9.f9682f
            boolean r15 = K.C1535g0.g(r15)
            if (r15 != 0) goto L125
            android.widget.EdgeEffect r15 = r9.c()
            r15.finish()
        L125:
            long r10 = r10 >> r13
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r10 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r10 != 0) goto L134
            float r5 = java.lang.Float.intBitsToFloat(r6)
            goto L168
        L134:
            float r5 = r7 / r5
            goto L168
        L137:
            android.widget.EdgeEffect r7 = r9.f9683g
            boolean r7 = K.C1535g0.g(r7)
            if (r7 == 0) goto Lff
            float r7 = java.lang.Float.intBitsToFloat(r6)
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 <= 0) goto Lff
            float r7 = r0.f(r10)
            android.widget.EdgeEffect r15 = r9.f9683g
            boolean r15 = K.C1535g0.g(r15)
            if (r15 != 0) goto L15a
            android.widget.EdgeEffect r15 = r9.d()
            r15.finish()
        L15a:
            long r10 = r10 >> r13
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            int r10 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r10 != 0) goto L134
            float r5 = java.lang.Float.intBitsToFloat(r6)
        L168:
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r10 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r12)
            r12 = r13
            r7 = r14
            long r13 = (long) r5
            long r10 = r10 << r12
            long r13 = r13 & r17
            long r10 = r10 | r13
            r13 = 0
            boolean r5 = U0.c.b(r10, r13)
            if (r5 != 0) goto L183
            r0.c()
        L183:
            long r1 = U0.c.e(r1, r10)
            r4.getClass()
            java.lang.Object r4 = r4.f14005b
            O.m1 r4 = (O.m1) r4
            O.O0 r5 = r4.f14100k
            int r13 = r4.f14099j
            long r4 = r4.c(r5, r1, r13)
            U0.c r13 = new U0.c
            r13.<init>(r4)
            long r4 = r13.f21743a
            long r13 = U0.c.e(r1, r4)
            r15 = r12
            r20 = r13
            long r12 = r1 >> r15
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r12 != 0) goto L1bb
            long r12 = r1 & r17
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r12 != 0) goto L1bb
            goto L1f5
        L1bb:
            long r12 = r4 >> r15
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r12 != 0) goto L1d2
            long r12 = r4 & r17
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            int r12 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r12 != 0) goto L1d2
            goto L1f5
        L1d2:
            android.widget.EdgeEffect r12 = r9.f9682f
            boolean r12 = K.C1535g0.g(r12)
            if (r12 != 0) goto L1f2
            android.widget.EdgeEffect r12 = r9.f9680d
            boolean r12 = K.C1535g0.g(r12)
            if (r12 != 0) goto L1f2
            android.widget.EdgeEffect r12 = r9.f9683g
            boolean r12 = K.C1535g0.g(r12)
            if (r12 != 0) goto L1f2
            android.widget.EdgeEffect r12 = r9.f9681e
            boolean r12 = K.C1535g0.g(r12)
            if (r12 == 0) goto L1f5
        L1f2:
            r0.a()
        L1f5:
            if (r3 != r8) goto L249
            long r13 = r20 >> r15
            int r3 = (int) r13
            float r13 = java.lang.Float.intBitsToFloat(r3)
            r14 = 1056964608(0x3f000000, float:0.5)
            int r13 = (r13 > r14 ? 1 : (r13 == r14 ? 0 : -1))
            r15 = -1090519040(0xffffffffbf000000, float:-0.5)
            if (r13 <= 0) goto L211
            r12 = r20
            r0.e(r12)
        L20b:
            r3 = r8
            r20 = r14
            r21 = r15
            goto L224
        L211:
            r12 = r20
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 >= 0) goto L21f
            r0.f(r12)
            goto L20b
        L21f:
            r20 = r14
            r21 = r15
            r3 = 0
        L224:
            long r14 = r12 & r17
            int r14 = (int) r14
            float r15 = java.lang.Float.intBitsToFloat(r14)
            int r15 = (r15 > r20 ? 1 : (r15 == r20 ? 0 : -1))
            if (r15 <= 0) goto L234
            r0.k(r12)
        L232:
            r12 = r8
            goto L241
        L234:
            float r14 = java.lang.Float.intBitsToFloat(r14)
            int r14 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            if (r14 >= 0) goto L240
            r0.d(r12)
            goto L232
        L240:
            r12 = 0
        L241:
            if (r3 != 0) goto L245
            if (r12 == 0) goto L249
        L245:
            r3 = r8
        L246:
            r13 = 0
            goto L24b
        L249:
            r3 = 0
            goto L246
        L24b:
            boolean r1 = U0.c.b(r1, r13)
            if (r1 != 0) goto L35a
            android.widget.EdgeEffect r1 = r9.f9682f
            boolean r1 = K.C1535g0.f(r1)
            if (r1 == 0) goto L28c
            float r1 = java.lang.Float.intBitsToFloat(r6)
            int r1 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r1 >= 0) goto L28c
            android.widget.EdgeEffect r1 = r9.c()
            float r2 = java.lang.Float.intBitsToFloat(r6)
            boolean r12 = r1 instanceof K.C1551o0
            if (r12 == 0) goto L282
            K.o0 r1 = (K.C1551o0) r1
            float r12 = r1.f9752b
            float r12 = r12 + r2
            r1.f9752b = r12
            float r2 = java.lang.Math.abs(r12)
            float r12 = r1.f9751a
            int r2 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r2 <= 0) goto L285
            r1.onRelease()
            goto L285
        L282:
            r1.onRelease()
        L285:
            android.widget.EdgeEffect r1 = r9.f9682f
            boolean r1 = K.C1535g0.f(r1)
            goto L28d
        L28c:
            r1 = 0
        L28d:
            android.widget.EdgeEffect r2 = r9.f9683g
            boolean r2 = K.C1535g0.f(r2)
            if (r2 == 0) goto L2cf
            float r2 = java.lang.Float.intBitsToFloat(r6)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 <= 0) goto L2cf
            android.widget.EdgeEffect r2 = r9.d()
            float r6 = java.lang.Float.intBitsToFloat(r6)
            boolean r12 = r2 instanceof K.C1551o0
            if (r12 == 0) goto L2be
            K.o0 r2 = (K.C1551o0) r2
            float r12 = r2.f9752b
            float r12 = r12 + r6
            r2.f9752b = r12
            float r6 = java.lang.Math.abs(r12)
            float r12 = r2.f9751a
            int r6 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r6 <= 0) goto L2c1
            r2.onRelease()
            goto L2c1
        L2be:
            r2.onRelease()
        L2c1:
            if (r1 != 0) goto L2ce
            android.widget.EdgeEffect r1 = r9.f9683g
            boolean r1 = K.C1535g0.f(r1)
            if (r1 == 0) goto L2cc
            goto L2ce
        L2cc:
            r1 = 0
            goto L2cf
        L2ce:
            r1 = r8
        L2cf:
            android.widget.EdgeEffect r2 = r9.f9680d
            boolean r2 = K.C1535g0.f(r2)
            if (r2 == 0) goto L311
            float r2 = java.lang.Float.intBitsToFloat(r7)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 >= 0) goto L311
            android.widget.EdgeEffect r2 = r9.e()
            float r6 = java.lang.Float.intBitsToFloat(r7)
            boolean r12 = r2 instanceof K.C1551o0
            if (r12 == 0) goto L300
            K.o0 r2 = (K.C1551o0) r2
            float r12 = r2.f9752b
            float r12 = r12 + r6
            r2.f9752b = r12
            float r6 = java.lang.Math.abs(r12)
            float r12 = r2.f9751a
            int r6 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r6 <= 0) goto L303
            r2.onRelease()
            goto L303
        L300:
            r2.onRelease()
        L303:
            if (r1 != 0) goto L310
            android.widget.EdgeEffect r1 = r9.f9680d
            boolean r1 = K.C1535g0.f(r1)
            if (r1 == 0) goto L30e
            goto L310
        L30e:
            r1 = 0
            goto L311
        L310:
            r1 = r8
        L311:
            android.widget.EdgeEffect r2 = r9.f9681e
            boolean r2 = K.C1535g0.f(r2)
            if (r2 == 0) goto L353
            float r2 = java.lang.Float.intBitsToFloat(r7)
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 <= 0) goto L353
            android.widget.EdgeEffect r2 = r9.b()
            float r6 = java.lang.Float.intBitsToFloat(r7)
            boolean r7 = r2 instanceof K.C1551o0
            if (r7 == 0) goto L342
            K.o0 r2 = (K.C1551o0) r2
            float r7 = r2.f9752b
            float r7 = r7 + r6
            r2.f9752b = r7
            float r6 = java.lang.Math.abs(r7)
            float r7 = r2.f9751a
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L345
            r2.onRelease()
            goto L345
        L342:
            r2.onRelease()
        L345:
            if (r1 != 0) goto L352
            android.widget.EdgeEffect r1 = r9.f9681e
            boolean r1 = K.C1535g0.f(r1)
            if (r1 == 0) goto L350
            goto L352
        L350:
            r1 = 0
            goto L353
        L352:
            r1 = r8
        L353:
            if (r1 != 0) goto L359
            if (r3 == 0) goto L358
            goto L359
        L358:
            r8 = 0
        L359:
            r3 = r8
        L35a:
            if (r3 == 0) goto L35f
            r0.c()
        L35f:
            long r0 = U0.c.f(r10, r4)
            return r0
    }

    @Override // K.X0
    public final boolean i() {
            r4 = this;
            K.g0 r4 = r4.f9713c
            android.widget.EdgeEffect r0 = r4.f9680d
            r1 = 31
            r2 = 0
            if (r0 == 0) goto L17
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r1) goto L12
            float r0 = K.C1561u.b(r0)
            goto L13
        L12:
            r0 = r2
        L13:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4e
        L17:
            android.widget.EdgeEffect r0 = r4.f9681e
            if (r0 == 0) goto L29
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r1) goto L24
            float r0 = K.C1561u.b(r0)
            goto L25
        L24:
            r0 = r2
        L25:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4e
        L29:
            android.widget.EdgeEffect r0 = r4.f9682f
            if (r0 == 0) goto L3b
            int r3 = android.os.Build.VERSION.SDK_INT
            if (r3 < r1) goto L36
            float r0 = K.C1561u.b(r0)
            goto L37
        L36:
            r0 = r2
        L37:
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4e
        L3b:
            android.widget.EdgeEffect r4 = r4.f9683g
            if (r4 == 0) goto L50
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L48
            float r4 = K.C1561u.b(r4)
            goto L49
        L48:
            r4 = r2
        L49:
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L4e
            goto L50
        L4e:
            r4 = 1
            return r4
        L50:
            r4 = 0
            return r4
    }

    @Override // K.X0
    public final java.lang.Object j(long r18, O.k1 r20, p150gi.c r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r3 = r20
            r4 = r21
            boolean r5 = r4 instanceof K.C1538i
            if (r5 == 0) goto L1b
            r5 = r4
            K.i r5 = (K.C1538i) r5
            int r6 = r5.f9699d
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1b
            int r6 = r6 - r7
            r5.f9699d = r6
            goto L20
        L1b:
            K.i r5 = new K.i
            r5.<init>(r0, r4)
        L20:
            java.lang.Object r4 = r5.f9697b
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r7 = r5.f9699d
            r8 = 2
            r9 = 1
            r10 = 0
            K.g0 r11 = r0.f9713c
            if (r7 == 0) goto L44
            if (r7 == r9) goto L40
            if (r7 != r8) goto L38
            long r1 = r5.f9696a
            p020ai.r.b(r4)
            goto L13d
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            p020ai.r.b(r4)
            goto L67
        L44:
            p020ai.r.b(r4)
            long r12 = r0.f9717g
            boolean r4 = U0.f.e(r12)
            if (r4 == 0) goto L6a
            r5.f9699d = r9
            r3.getClass()
            O.k1 r0 = new O.k1
            O.m1 r3 = r3.f14075d
            r0.<init>(r3, r5)
            r0.f14074c = r1
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            if (r0 != r6) goto L67
            goto L13c
        L67:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L6a:
            android.widget.EdgeEffect r4 = r11.f9682f
            boolean r4 = K.C1535g0.g(r4)
            r7 = 32
            O1.c r9 = r0.f9711a
            if (r4 == 0) goto L93
            float r4 = O1.s.b(r1)
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L93
            android.widget.EdgeEffect r4 = r11.c()
            float r12 = O1.s.b(r1)
            long r13 = r0.f9717g
            long r13 = r13 >> r7
            int r7 = (int) r13
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r4 = K.C1531e0.a(r4, r12, r7, r9)
            goto Lbb
        L93:
            android.widget.EdgeEffect r4 = r11.f9683g
            boolean r4 = K.C1535g0.g(r4)
            if (r4 == 0) goto Lba
            float r4 = O1.s.b(r1)
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 <= 0) goto Lba
            android.widget.EdgeEffect r4 = r11.d()
            float r12 = O1.s.b(r1)
            float r12 = -r12
            long r13 = r0.f9717g
            long r13 = r13 >> r7
            int r7 = (int) r13
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r4 = K.C1531e0.a(r4, r12, r7, r9)
            float r4 = -r4
            goto Lbb
        Lba:
            r4 = r10
        Lbb:
            android.widget.EdgeEffect r7 = r11.f9680d
            boolean r7 = K.C1535g0.g(r7)
            if (r7 == 0) goto Le5
            float r7 = O1.s.c(r1)
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 >= 0) goto Le5
            android.widget.EdgeEffect r7 = r11.e()
            float r14 = O1.s.c(r1)
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r0.f9717g
            long r12 = r12 & r15
            int r12 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r7 = K.C1531e0.a(r7, r14, r12, r9)
            goto L112
        Le5:
            r15 = 4294967295(0xffffffff, double:2.1219957905E-314)
            android.widget.EdgeEffect r7 = r11.f9681e
            boolean r7 = K.C1535g0.g(r7)
            if (r7 == 0) goto L111
            float r7 = O1.s.c(r1)
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 <= 0) goto L111
            android.widget.EdgeEffect r7 = r11.b()
            float r12 = O1.s.c(r1)
            float r12 = -r12
            long r13 = r0.f9717g
            long r13 = r13 & r15
            int r13 = (int) r13
            float r13 = java.lang.Float.intBitsToFloat(r13)
            float r7 = K.C1531e0.a(r7, r12, r13, r9)
            float r7 = -r7
            goto L112
        L111:
            r7 = r10
        L112:
            long r12 = Ji.e.b(r4, r7)
            r14 = 0
            int r4 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r4 != 0) goto L11d
            goto L120
        L11d:
            r0.c()
        L120:
            long r1 = O1.s.d(r1, r12)
            r5.f9696a = r1
            r5.f9699d = r8
            r3.getClass()
            O.k1 r4 = new O.k1
            O.m1 r3 = r3.f14075d
            r4.<init>(r3, r5)
            r4.f14074c = r1
            kotlin.Unit r3 = kotlin.Unit.f62964a
            java.lang.Object r4 = r4.invokeSuspend(r3)
            if (r4 != r6) goto L13d
        L13c:
            return r6
        L13d:
            O1.s r4 = (O1.s) r4
            long r3 = r4.f14413a
            long r1 = O1.s.d(r1, r3)
            r3 = 0
            r0.f9716f = r3
            float r3 = O1.s.b(r1)
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            r4 = 31
            if (r3 <= 0) goto L170
            android.widget.EdgeEffect r3 = r11.c()
            float r5 = O1.s.b(r1)
            int r5 = p347qi.a.b(r5)
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r4) goto L166
            r3.onAbsorb(r5)
            goto L196
        L166:
            boolean r6 = r3.isFinished()
            if (r6 == 0) goto L196
            r3.onAbsorb(r5)
            goto L196
        L170:
            float r3 = O1.s.b(r1)
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L196
            android.widget.EdgeEffect r3 = r11.d()
            float r5 = O1.s.b(r1)
            int r5 = p347qi.a.b(r5)
            int r5 = -r5
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r4) goto L18d
            r3.onAbsorb(r5)
            goto L196
        L18d:
            boolean r6 = r3.isFinished()
            if (r6 == 0) goto L196
            r3.onAbsorb(r5)
        L196:
            float r3 = O1.s.c(r1)
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 <= 0) goto L1bc
            android.widget.EdgeEffect r3 = r11.e()
            float r1 = O1.s.c(r1)
            int r1 = p347qi.a.b(r1)
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r4) goto L1b2
            r3.onAbsorb(r1)
            goto L1e2
        L1b2:
            boolean r2 = r3.isFinished()
            if (r2 == 0) goto L1e2
            r3.onAbsorb(r1)
            goto L1e2
        L1bc:
            float r3 = O1.s.c(r1)
            int r3 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r3 >= 0) goto L1e2
            android.widget.EdgeEffect r3 = r11.b()
            float r1 = O1.s.c(r1)
            int r1 = p347qi.a.b(r1)
            int r1 = -r1
            int r2 = android.os.Build.VERSION.SDK_INT
            if (r2 < r4) goto L1d9
            r3.onAbsorb(r1)
            goto L1e2
        L1d9:
            boolean r2 = r3.isFinished()
            if (r2 == 0) goto L1e2
            r3.onAbsorb(r1)
        L1e2:
            r0.a()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public final float k(long r9) {
            r8 = this;
            long r0 = r8.b()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r1
            int r9 = (int) r9
            float r10 = java.lang.Float.intBitsToFloat(r9)
            long r3 = r8.f9717g
            long r3 = r3 & r1
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r10 = r10 / r3
            K.g0 r3 = r8.f9713c
            android.widget.EdgeEffect r3 = r3.e()
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 31
            if (r4 < r5) goto L31
            float r10 = K.C1561u.c(r3, r10, r0)
            goto L34
        L31:
            r3.onPull(r10, r0)
        L34:
            long r6 = r8.f9717g
            long r0 = r6 & r1
            int r8 = (int) r0
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r8 = r8 * r10
            r10 = 0
            if (r4 < r5) goto L46
            float r0 = K.C1561u.b(r3)
            goto L47
        L46:
            r0 = r10
        L47:
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r10 != 0) goto L4c
            return r8
        L4c:
            float r8 = java.lang.Float.intBitsToFloat(r9)
            return r8
    }

    public final void l(long r11) {
            r10 = this;
            long r0 = r10.f9717g
            r2 = 0
            boolean r0 = U0.f.a(r0, r2)
            long r1 = r10.f9717g
            boolean r1 = U0.f.a(r11, r1)
            r10.f9717g = r11
            if (r1 != 0) goto L9d
            r2 = 32
            long r3 = r11 >> r2
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            int r3 = p347qi.a.b(r3)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r4
            int r11 = (int) r11
            float r11 = java.lang.Float.intBitsToFloat(r11)
            int r11 = p347qi.a.b(r11)
            long r6 = (long) r3
            long r6 = r6 << r2
            long r11 = (long) r11
            long r11 = r11 & r4
            long r11 = r11 | r6
            K.g0 r3 = r10.f9713c
            r3.f9679c = r11
            android.widget.EdgeEffect r6 = r3.f9680d
            if (r6 == 0) goto L44
            long r7 = r11 >> r2
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r6.setSize(r7, r8)
        L44:
            android.widget.EdgeEffect r6 = r3.f9681e
            if (r6 == 0) goto L51
            long r7 = r11 >> r2
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r6.setSize(r7, r8)
        L51:
            android.widget.EdgeEffect r6 = r3.f9682f
            if (r6 == 0) goto L5e
            long r7 = r11 & r4
            int r7 = (int) r7
            long r8 = r11 >> r2
            int r8 = (int) r8
            r6.setSize(r7, r8)
        L5e:
            android.widget.EdgeEffect r6 = r3.f9683g
            if (r6 == 0) goto L6b
            long r7 = r11 & r4
            int r7 = (int) r7
            long r8 = r11 >> r2
            int r8 = (int) r8
            r6.setSize(r7, r8)
        L6b:
            android.widget.EdgeEffect r6 = r3.f9684h
            if (r6 == 0) goto L78
            long r7 = r11 >> r2
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r6.setSize(r7, r8)
        L78:
            android.widget.EdgeEffect r6 = r3.f9685i
            if (r6 == 0) goto L85
            long r7 = r11 >> r2
            int r7 = (int) r7
            long r8 = r11 & r4
            int r8 = (int) r8
            r6.setSize(r7, r8)
        L85:
            android.widget.EdgeEffect r6 = r3.f9686j
            if (r6 == 0) goto L92
            long r7 = r11 & r4
            int r7 = (int) r7
            long r8 = r11 >> r2
            int r8 = (int) r8
            r6.setSize(r7, r8)
        L92:
            android.widget.EdgeEffect r3 = r3.f9687k
            if (r3 == 0) goto L9d
            long r4 = r4 & r11
            int r4 = (int) r4
            long r11 = r11 >> r2
            int r11 = (int) r11
            r3.setSize(r4, r11)
        L9d:
            if (r0 != 0) goto La4
            if (r1 != 0) goto La4
            r10.a()
        La4:
            return
    }
}
