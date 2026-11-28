package Y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Y0.i f26541y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y0.h f26542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O1.c f26543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O1.n f26544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.l<? super X0.e, kotlin.Unit> f26545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Y0.b f26546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.graphics.Outline f26547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f26549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f26550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f26551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V0.U f26552k;
    public V0.C2545k l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public V0.C2545k f26553m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26554n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public X0.a f26555o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public V0.C2543i f26556p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f26557q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Y0.a f26558r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26559s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f26560t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f26561u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f26562v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public android.graphics.RectF f26563x;

    static {
            java.lang.String r0 = android.os.Build.FINGERPRINT
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "robolectric"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L18
            Y0.j r0 = Y0.j.f26589a
            goto L1a
        L18:
            Y0.k r0 = Y0.k.f26590a
        L1a:
            Y0.e.f26541y = r0
            return
    }

    public e(Y0.h r6) {
            r5 = this;
            r5.<init>()
            r5.f26542a = r6
            O1.d r0 = X0.d.f25378a
            r5.f26543b = r0
            O1.n r0 = O1.n.Ltr
            r5.f26544c = r0
            Y0.c r0 = Y0.c.f26537a
            r5.f26545d = r0
            Y0.b r0 = new Y0.b
            r1 = 0
            r0.<init>(r5, r1)
            r5.f26546e = r0
            r0 = 1
            r5.f26548g = r0
            r0 = 0
            r5.f26549h = r0
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r5.f26550i = r2
            Y0.a r4 = new Y0.a
            r4.<init>()
            r5.f26558r = r4
            r4 = 0
            r6.d(r4)
            r5.f26560t = r0
            r5.f26561u = r0
            r5.f26562v = r2
            return
    }

    public final void a() {
            r17 = this;
            r0 = r17
            boolean r1 = r0.f26548g
            r2 = 0
            if (r1 == 0) goto Lf4
            boolean r1 = r0.w
            Y0.h r3 = r0.f26542a
            if (r1 != 0) goto L20
            float r4 = r3.f26578n
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L15
            goto L20
        L15:
            r3.d(r2)
            r1 = 0
            r4 = 0
            r3.e(r1, r4)
            goto Lf4
        L20:
            V0.k r4 = r0.l
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r7 = 32
            if (r4 == 0) goto L88
            android.graphics.RectF r1 = r0.f26563x
            if (r1 != 0) goto L36
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f26563x = r1
        L36:
            android.graphics.Path r8 = r4.f23283a
            r8.computeBounds(r1, r2)
            android.graphics.Outline r9 = r0.f26547f
            if (r9 != 0) goto L46
            android.graphics.Outline r9 = new android.graphics.Outline
            r9.<init>()
            r0.f26547f = r9
        L46:
            r9.setPath(r8)
            boolean r8 = r9.canClip()
            r8 = r8 ^ 1
            r0.f26554n = r8
            r0.l = r4
            float r4 = r3.f26573h
            r9.setAlpha(r4)
            float r4 = r1.width()
            int r4 = java.lang.Math.round(r4)
            float r1 = r1.height()
            int r1 = java.lang.Math.round(r1)
            long r10 = (long) r4
            long r7 = r10 << r7
            long r10 = (long) r1
            long r4 = r10 & r5
            long r4 = r4 | r7
            r3.e(r9, r4)
            boolean r1 = r0.f26554n
            if (r1 == 0) goto L82
            boolean r1 = r0.w
            if (r1 == 0) goto L82
            r3.d(r2)
            r3.c()
            goto Lf4
        L82:
            boolean r1 = r0.w
            r3.d(r1)
            goto Lf4
        L88:
            r3.d(r1)
            android.graphics.Outline r1 = r0.f26547f
            if (r1 != 0) goto L96
            android.graphics.Outline r1 = new android.graphics.Outline
            r1.<init>()
            r0.f26547f = r1
        L96:
            r8 = r1
            long r9 = r0.f26561u
            long r9 = O1.m.c(r9)
            long r11 = r0.f26549h
            long r13 = r0.f26550i
            r15 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r1 != 0) goto Lac
            r14 = r9
            goto Lad
        Lac:
            r14 = r13
        Lad:
            long r9 = r11 >> r7
            int r1 = (int) r9
            float r4 = java.lang.Float.intBitsToFloat(r1)
            int r9 = java.lang.Math.round(r4)
            long r10 = r11 & r5
            int r4 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r4)
            int r10 = java.lang.Math.round(r10)
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r11 = r14 >> r7
            int r7 = (int) r11
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 + r1
            int r11 = java.lang.Math.round(r7)
            float r1 = java.lang.Float.intBitsToFloat(r4)
            long r4 = r14 & r5
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = r4 + r1
            int r12 = java.lang.Math.round(r4)
            float r13 = r0.f26551j
            r8.setRoundRect(r9, r10, r11, r12, r13)
            float r1 = r3.f26573h
            r8.setAlpha(r1)
            long r4 = O1.m.a(r14)
            r3.e(r8, r4)
        Lf4:
            r0.f26548g = r2
            return
    }

    public final void b() {
            r15 = this;
            boolean r0 = r15.f26559s
            if (r0 == 0) goto L65
            int r0 = r15.f26557q
            if (r0 != 0) goto L65
            Y0.a r0 = r15.f26558r
            Y0.e r1 = r0.f26530a
            if (r1 == 0) goto L14
            r1.f()
            r1 = 0
            r0.f26530a = r1
        L14:
            F.L<Y0.e> r0 = r0.f26532c
            if (r0 == 0) goto L60
            java.lang.Object[] r1 = r0.f3555b
            long[] r2 = r0.f3554a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L5d
            r4 = 0
            r5 = r4
        L23:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L58
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L3d:
            if (r10 >= r8) goto L56
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L52
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            Y0.e r11 = (Y0.e) r11
            r11.f()
        L52:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L3d
        L56:
            if (r8 != r9) goto L5d
        L58:
            if (r5 == r3) goto L5d
            int r5 = r5 + 1
            goto L23
        L5d:
            r0.e()
        L60:
            Y0.h r15 = r15.f26542a
            r15.c()
        L65:
            return
    }

    public final void c(V0.InterfaceC2557x r22, Y0.e r23) {
            r21 = this;
            r1 = r21
            r2 = r22
            r3 = r23
            boolean r0 = r1.f26559s
            if (r0 == 0) goto Lc
            goto L203
        Lc:
            r1.a()
            Y0.h r4 = r1.f26542a
            android.graphics.RenderNode r5 = r4.f26568c
            boolean r0 = r5.hasDisplayList()
            if (r0 != 0) goto L55
            O1.c r0 = r1.f26543b     // Catch: java.lang.Throwable -> L55
            O1.n r6 = r1.f26544c     // Catch: java.lang.Throwable -> L55
            Y0.b r7 = r1.f26546e     // Catch: java.lang.Throwable -> L55
            X0.a r8 = r4.f26567b     // Catch: java.lang.Throwable -> L55
            android.graphics.RenderNode r9 = r4.f26568c     // Catch: java.lang.Throwable -> L55
            android.graphics.RecordingCanvas r10 = r9.beginRecording()     // Catch: java.lang.Throwable -> L55
            lh.f r11 = r4.f26566a     // Catch: java.lang.Throwable -> L50
            java.lang.Object r12 = r11.f64508a     // Catch: java.lang.Throwable -> L50
            V0.b r12 = (V0.C2536b) r12     // Catch: java.lang.Throwable -> L50
            android.graphics.Canvas r13 = r12.f23214a     // Catch: java.lang.Throwable -> L50
            r12.f23214a = r10     // Catch: java.lang.Throwable -> L50
            X0.a$b r10 = r8.f25367b     // Catch: java.lang.Throwable -> L50
            r10.f(r0)     // Catch: java.lang.Throwable -> L50
            r10.g(r6)     // Catch: java.lang.Throwable -> L50
            r10.f25375b = r1     // Catch: java.lang.Throwable -> L50
            long r14 = r4.f26569d     // Catch: java.lang.Throwable -> L50
            r10.h(r14)     // Catch: java.lang.Throwable -> L50
            r10.e(r12)     // Catch: java.lang.Throwable -> L50
            r7.invoke(r8)     // Catch: java.lang.Throwable -> L50
            java.lang.Object r0 = r11.f64508a     // Catch: java.lang.Throwable -> L50
            V0.b r0 = (V0.C2536b) r0     // Catch: java.lang.Throwable -> L50
            r0.f23214a = r13     // Catch: java.lang.Throwable -> L50
            r9.endRecording()     // Catch: java.lang.Throwable -> L55
            goto L55
        L50:
            r0 = move-exception
            r9.endRecording()     // Catch: java.lang.Throwable -> L55
            throw r0     // Catch: java.lang.Throwable -> L55
        L55:
            float r0 = r4.f26578n
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L5e
            r0 = 1
            goto L5f
        L5e:
            r0 = 0
        L5f:
            if (r0 == 0) goto L64
            r2.i()
        L64:
            android.graphics.Canvas r8 = V0.C2537c.b(r2)
            boolean r14 = r8.isHardwareAccelerated()
            if (r14 != 0) goto Ld8
            long r9 = r1.f26560t
            r11 = 32
            long r12 = r9 >> r11
            int r12 = (int) r12
            float r12 = (float) r12
            r16 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r16
            int r9 = (int) r9
            float r10 = (float) r9
            r9 = r8
            long r7 = r1.f26561u
            r19 = r7
            long r6 = r19 >> r11
            int r6 = (int) r6
            float r6 = (float) r6
            float r11 = r12 + r6
            long r6 = r19 & r16
            int r6 = (int) r6
            float r6 = (float) r6
            float r6 = r6 + r10
            float r7 = r4.f26573h
            int r8 = r4.f26574i
            r13 = 1065353216(0x3f800000, float:1.0)
            int r13 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r13 < 0) goto La8
            r13 = 3
            if (r8 != r13) goto La8
            int r13 = r4.f26588y
            r15 = 1
            if (r13 != r15) goto La2
            goto La8
        La2:
            r9.save()
            r8 = r9
            r9 = r12
            goto Lc4
        La8:
            V0.i r13 = r1.f26556p
            if (r13 != 0) goto Lb2
            V0.i r13 = V0.C2544j.a()
            r1.f26556p = r13
        Lb2:
            r13.r(r7)
            r13.e(r8)
            r7 = 0
            r13.l(r7)
            android.graphics.Paint r13 = r13.f23273a
            r8 = r9
            r9 = r12
            r12 = r6
            r8.saveLayer(r9, r10, r11, r12, r13)
        Lc4:
            r8.translate(r9, r10)
            android.graphics.Matrix r6 = r4.f26571f
            if (r6 != 0) goto Ld2
            android.graphics.Matrix r6 = new android.graphics.Matrix
            r6.<init>()
            r4.f26571f = r6
        Ld2:
            r5.getMatrix(r6)
            r8.concat(r6)
        Ld8:
            if (r14 != 0) goto Le0
            boolean r4 = r1.w
            if (r4 == 0) goto Le0
            r15 = 1
            goto Le1
        Le0:
            r15 = 0
        Le1:
            if (r15 == 0) goto L127
            r2.save()
            V0.U r4 = r1.e()
            boolean r6 = r4 instanceof V0.U.b
            if (r6 == 0) goto Lf6
            V0.U$b r4 = (V0.U.b) r4
            U0.d r4 = r4.f23206a
            r2.r(r4)
            goto L127
        Lf6:
            boolean r6 = r4 instanceof V0.U.c
            if (r6 == 0) goto L114
            V0.k r6 = r1.f26553m
            if (r6 == 0) goto L102
            r6.t()
            goto L108
        L102:
            V0.k r6 = V0.C2547m.a()
            r1.f26553m = r6
        L108:
            V0.U$c r4 = (V0.U.c) r4
            U0.e r4 = r4.f23207a
            V0.X.F(r6, r4)
            r7 = 1
            r2.j(r6, r7)
            goto L127
        L114:
            r7 = 1
            boolean r6 = r4 instanceof V0.U.a
            if (r6 == 0) goto L121
            V0.U$a r4 = (V0.U.a) r4
            V0.k r4 = r4.f23205a
            r2.j(r4, r7)
            goto L127
        L121:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L127:
            if (r3 == 0) goto L179
            Y0.a r3 = r3.f26558r
            boolean r4 = r3.f26534e
            if (r4 != 0) goto L134
            java.lang.String r4 = "Only add dependencies during a tracking"
            V0.Q.a(r4)
        L134:
            F.L<Y0.e> r4 = r3.f26532c
            if (r4 == 0) goto L13c
            r4.d(r1)
            goto L157
        L13c:
            Y0.e r4 = r3.f26530a
            if (r4 == 0) goto L155
            F.L r4 = F.Y.a()
            Y0.e r6 = r3.f26530a
            kotlin.jvm.internal.l.d(r6)
            r4.d(r6)
            r4.d(r1)
            r3.f26532c = r4
            r7 = 0
            r3.f26530a = r7
            goto L157
        L155:
            r3.f26530a = r1
        L157:
            F.L<Y0.e> r4 = r3.f26533d
            if (r4 == 0) goto L164
            boolean r3 = r4.l(r1)
            r18 = 1
            r7 = r3 ^ 1
            goto L171
        L164:
            r18 = 1
            Y0.e r4 = r3.f26531b
            if (r4 == r1) goto L16d
            r7 = r18
            goto L171
        L16d:
            r7 = 0
            r3.f26531b = r7
            r7 = 0
        L171:
            if (r7 == 0) goto L179
            int r3 = r1.f26557q
            int r3 = r3 + 1
            r1.f26557q = r3
        L179:
            android.graphics.Canvas r3 = V0.C2537c.b(r2)
            boolean r3 = r3.isHardwareAccelerated()
            if (r3 != 0) goto L1e9
            X0.a r3 = r1.f26555o
            if (r3 != 0) goto L18e
            X0.a r3 = new X0.a
            r3.<init>()
            r1.f26555o = r3
        L18e:
            O1.c r4 = r1.f26543b
            O1.n r5 = r1.f26544c
            long r6 = r1.f26561u
            long r6 = O1.m.c(r6)
            X0.a$b r9 = r3.f25367b
            O1.c r10 = r9.b()
            O1.n r11 = r9.c()
            V0.x r12 = r9.a()
            r16 = r14
            long r13 = r9.d()
            r17 = r8
            Y0.e r8 = r9.f25375b
            r9.f(r4)
            r9.g(r5)
            r9.e(r2)
            r9.h(r6)
            r9.f25375b = r1
            r2.save()
            r1.d(r3)     // Catch: java.lang.Throwable -> L1d6
            r2.g()
            r9.f(r10)
            r9.g(r11)
            r9.e(r12)
            r9.h(r13)
            r9.f25375b = r8
            goto L1f4
        L1d6:
            r0 = move-exception
            r2.g()
            r9.f(r10)
            r9.g(r11)
            r9.e(r12)
            r9.h(r13)
            r9.f25375b = r8
            throw r0
        L1e9:
            r17 = r8
            r16 = r14
            android.graphics.Canvas r1 = V0.C2537c.b(r2)
            r1.drawRenderNode(r5)
        L1f4:
            if (r15 == 0) goto L1f9
            r2.g()
        L1f9:
            if (r0 == 0) goto L1fe
            r2.p()
        L1fe:
            if (r16 != 0) goto L203
            r17.restore()
        L203:
            return
    }

    public final void d(X0.e r14) {
            r13 = this;
            Y0.a r0 = r13.f26558r
            Y0.e r1 = r0.f26530a
            r0.f26531b = r1
            F.L<Y0.e> r1 = r0.f26532c
            if (r1 == 0) goto L20
            boolean r2 = r1.c()
            if (r2 == 0) goto L20
            F.L<Y0.e> r2 = r0.f26533d
            if (r2 != 0) goto L1a
            F.L r2 = F.Y.a()
            r0.f26533d = r2
        L1a:
            r2.j(r1)
            r1.e()
        L20:
            r1 = 1
            r0.f26534e = r1
            oi.l<? super X0.e, kotlin.Unit> r13 = r13.f26545d
            r13.invoke(r14)
            r13 = 0
            r0.f26534e = r13
            Y0.e r14 = r0.f26531b
            if (r14 == 0) goto L32
            r14.f()
        L32:
            F.L<Y0.e> r14 = r0.f26533d
            if (r14 == 0) goto L83
            boolean r0 = r14.c()
            if (r0 == 0) goto L83
            java.lang.Object[] r0 = r14.f3555b
            long[] r1 = r14.f3554a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L80
            r3 = r13
        L46:
            r4 = r1[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L7b
            int r6 = r3 - r2
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r13
        L60:
            if (r8 >= r6) goto L79
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L75
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            Y0.e r9 = (Y0.e) r9
            r9.f()
        L75:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L60
        L79:
            if (r6 != r7) goto L80
        L7b:
            if (r3 == r2) goto L80
            int r3 = r3 + 1
            goto L46
        L80:
            r14.e()
        L83:
            return
    }

    public final V0.U e() {
            r14 = this;
            V0.U r0 = r14.f26552k
            V0.k r1 = r14.l
            if (r0 == 0) goto L7
            return r0
        L7:
            if (r1 == 0) goto L11
            V0.U$a r0 = new V0.U$a
            r0.<init>(r1)
            r14.f26552k = r0
            return r0
        L11:
            long r0 = r14.f26561u
            long r0 = O1.m.c(r0)
            long r2 = r14.f26549h
            long r4 = r14.f26550i
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 != 0) goto L25
            goto L26
        L25:
            r0 = r4
        L26:
            r4 = 32
            long r5 = r2 >> r4
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r7
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r9 = r0 >> r4
            int r3 = (int) r9
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r3 = r3 + r6
            long r0 = r0 & r7
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r9 = r0 + r2
            float r0 = r14.f26551j
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L6c
            V0.U$c r1 = new V0.U$c
            int r5 = java.lang.Float.floatToRawIntBits(r0)
            long r10 = (long) r5
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r12 = (long) r0
            long r4 = r10 << r4
            long r7 = r7 & r12
            long r10 = r4 | r7
            r7 = r2
            r8 = r3
            U0.e r0 = Ei.N.b(r6, r7, r8, r9, r10)
            r1.<init>(r0)
            goto L78
        L6c:
            r7 = r2
            r8 = r3
            V0.U$b r1 = new V0.U$b
            U0.d r0 = new U0.d
            r0.<init>(r6, r7, r8, r9)
            r1.<init>(r0)
        L78:
            r14.f26552k = r1
            return r1
    }

    public final void f() {
            r1 = this;
            int r0 = r1.f26557q
            int r0 = r0 + (-1)
            r1.f26557q = r0
            r1.b()
            return
    }

    public final void g(O1.c r10, O1.n r11, long r12, p308oi.l<? super X0.e, kotlin.Unit> r14) {
            r9 = this;
            long r0 = r9.f26561u
            boolean r0 = O1.l.b(r0, r12)
            Y0.h r1 = r9.f26542a
            if (r0 != 0) goto L3d
            r9.f26561u = r12
            long r2 = r9.f26560t
            r0 = 32
            long r4 = r2 >> r0
            int r4 = (int) r4
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r5
            int r2 = (int) r2
            long r7 = r12 >> r0
            int r0 = (int) r7
            int r0 = r0 + r4
            long r5 = r5 & r12
            int r3 = (int) r5
            int r3 = r3 + r2
            android.graphics.RenderNode r5 = r1.f26568c
            r5.setPosition(r4, r2, r0, r3)
            long r12 = O1.m.c(r12)
            r1.f26569d = r12
            long r12 = r9.f26550i
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L3d
            r12 = 1
            r9.f26548g = r12
            r9.a()
        L3d:
            r9.f26543b = r10
            r9.f26544c = r11
            r9.f26545d = r14
            Y0.b r12 = r9.f26546e
            X0.a r13 = r1.f26567b
            android.graphics.RenderNode r14 = r1.f26568c
            android.graphics.RecordingCanvas r0 = r14.beginRecording()
            lh.f r2 = r1.f26566a     // Catch: java.lang.Throwable -> L76
            java.lang.Object r3 = r2.f64508a     // Catch: java.lang.Throwable -> L76
            V0.b r3 = (V0.C2536b) r3     // Catch: java.lang.Throwable -> L76
            android.graphics.Canvas r4 = r3.f23214a     // Catch: java.lang.Throwable -> L76
            r3.f23214a = r0     // Catch: java.lang.Throwable -> L76
            X0.a$b r0 = r13.f25367b     // Catch: java.lang.Throwable -> L76
            r0.f(r10)     // Catch: java.lang.Throwable -> L76
            r0.g(r11)     // Catch: java.lang.Throwable -> L76
            r0.f25375b = r9     // Catch: java.lang.Throwable -> L76
            long r9 = r1.f26569d     // Catch: java.lang.Throwable -> L76
            r0.h(r9)     // Catch: java.lang.Throwable -> L76
            r0.e(r3)     // Catch: java.lang.Throwable -> L76
            r12.invoke(r13)     // Catch: java.lang.Throwable -> L76
            java.lang.Object r9 = r2.f64508a     // Catch: java.lang.Throwable -> L76
            V0.b r9 = (V0.C2536b) r9     // Catch: java.lang.Throwable -> L76
            r9.f23214a = r4     // Catch: java.lang.Throwable -> L76
            r14.endRecording()
            return
        L76:
            r9 = move-exception
            r14.endRecording()
            throw r9
    }

    public final void h(float r2) {
            r1 = this;
            Y0.h r1 = r1.f26542a
            float r0 = r1.f26573h
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L9
            return
        L9:
            r1.f26573h = r2
            android.graphics.RenderNode r1 = r1.f26568c
            r1.setAlpha(r2)
            return
    }

    public final void i(boolean r2) {
            r1 = this;
            boolean r0 = r1.w
            if (r0 == r2) goto Lc
            r1.w = r2
            r2 = 1
            r1.f26548g = r2
            r1.a()
        Lc:
            return
    }

    public final void j(V0.b0 r3) {
            r2 = this;
            Y0.h r2 = r2.f26542a
            V0.b0 r0 = r2.f26587x
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L25
            r2.f26587x = r3
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L25
            if (r3 == 0) goto L1f
            android.graphics.RenderEffect r0 = r3.f23217a
            if (r0 != 0) goto L20
            android.graphics.RenderEffect r0 = r3.a()
            r3.f23217a = r0
            goto L20
        L1f:
            r0 = 0
        L20:
            android.graphics.RenderNode r2 = r2.f26568c
            Y0.l.a(r2, r0)
        L25:
            return
    }

    public final void k(long r3, long r5, float r7) {
            r2 = this;
            long r0 = r2.f26549h
            boolean r0 = U0.c.b(r0, r3)
            if (r0 == 0) goto L1c
            long r0 = r2.f26550i
            boolean r0 = U0.f.a(r0, r5)
            if (r0 == 0) goto L1c
            float r0 = r2.f26551j
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto L1c
            V0.k r0 = r2.l
            if (r0 == 0) goto L1b
            goto L1c
        L1b:
            return
        L1c:
            r0 = 0
            r2.f26552k = r0
            r2.l = r0
            r0 = 1
            r2.f26548g = r0
            r0 = 0
            r2.f26554n = r0
            r2.f26549h = r3
            r2.f26550i = r5
            r2.f26551j = r7
            r2.a()
            return
    }

    public final java.lang.Object l(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof Y0.d
            if (r0 == 0) goto L13
            r0 = r5
            Y0.d r0 = (Y0.d) r0
            int r1 = r0.f26540c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26540c = r1
            goto L18
        L13:
            Y0.d r0 = new Y0.d
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f26538a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f26540c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L3d
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            r0.f26540c = r3
            Y0.i r5 = Y0.e.f26541y
            java.lang.Object r5 = r5.a(r4, r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            V0.g r4 = new V0.g
            r4.<init>(r5)
            return r4
    }
}
