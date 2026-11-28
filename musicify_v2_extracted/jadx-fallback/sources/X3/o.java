package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X3.C2715i f25725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X3.q f25726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f25732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f25733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f25734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f25735k;
    public C3.Q l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f25736m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f25737n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f25738o;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f25739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f25740b;

        public a() {
                r2 = this;
                r2.<init>()
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f25739a = r0
                r2.f25740b = r0
                return
        }
    }

    public o(android.content.Context r1, X3.C2715i r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f25725a = r2
            r0.f25727c = r3
            X3.q r2 = new X3.q
            r2.<init>(r1)
            r0.f25726b = r2
            r1 = 0
            r0.f25729e = r1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f25730f = r1
            r0.f25732h = r1
            r0.f25733i = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f25735k = r1
            C3.Q r1 = C3.InterfaceC0992j.f1768a
            r0.l = r1
            r1 = 1
            r0.f25738o = r1
            return
    }

    public final int a(long r31, long r33, long r35, long r37, boolean r39, boolean r40, X3.o.a r41) throws I3.C1290k {
            r30 = this;
            r0 = r30
            r1 = r31
            r4 = r33
            r8 = r41
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8.f25739a = r6
            r8.f25740b = r6
            boolean r3 = r0.f25728d
            if (r3 == 0) goto L1d
            long r9 = r0.f25730f
            int r3 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r3 != 0) goto L1d
            r0.f25730f = r4
        L1d:
            long r9 = r0.f25732h
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            r13 = 1000(0x3e8, double:4.94E-321)
            r15 = 0
            r16 = -1
            r11 = 1
            if (r3 == 0) goto Lc7
            X3.q r3 = r0.f25726b
            r18 = r6
            long r6 = r3.f25757n
            int r12 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r12 == 0) goto L41
            r3.f25760q = r6
            long r6 = r3.f25758o
            r3.f25761r = r6
            long r6 = r3.f25759p
            r3.f25762s = r6
            long r6 = r3.l
            r3.f25755k = r6
        L41:
            long r6 = r3.f25756m
            r20 = 1
            long r6 = r6 + r20
            r3.f25756m = r6
            long r6 = r1 * r13
            X3.f r12 = r3.f25745a
            r22 = r13
            X3.f$a r13 = r12.f25592a
            r13.b(r6)
            X3.f$a r13 = r12.f25592a
            boolean r13 = r13.a()
            if (r13 == 0) goto L61
            r12.f25594c = r15
        L5e:
            r24 = 0
            goto L9a
        L61:
            long r13 = r12.f25595d
            int r13 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r13 == 0) goto L5e
            boolean r13 = r12.f25594c
            if (r13 == 0) goto L85
            X3.f$a r13 = r12.f25593b
            r24 = 0
            long r9 = r13.f25600d
            int r14 = (r9 > r24 ? 1 : (r9 == r24 ? 0 : -1))
            if (r14 != 0) goto L77
            r9 = r15
            goto L82
        L77:
            long r9 = r9 - r20
            r20 = 15
            long r9 = r9 % r20
            int r9 = (int) r9
            boolean[] r10 = r13.f25603g
            boolean r9 = r10[r9]
        L82:
            if (r9 == 0) goto L93
            goto L87
        L85:
            r24 = 0
        L87:
            X3.f$a r9 = r12.f25593b
            r9.c()
            X3.f$a r9 = r12.f25593b
            long r13 = r12.f25595d
            r9.b(r13)
        L93:
            r12.f25594c = r11
            X3.f$a r9 = r12.f25593b
            r9.b(r6)
        L9a:
            boolean r9 = r12.f25594c
            if (r9 == 0) goto Lb0
            X3.f$a r9 = r12.f25593b
            boolean r9 = r9.a()
            if (r9 == 0) goto Lb0
            X3.f$a r9 = r12.f25592a
            X3.f$a r10 = r12.f25593b
            r12.f25592a = r10
            r12.f25593b = r9
            r12.f25594c = r15
        Lb0:
            r12.f25595d = r6
            X3.f$a r6 = r12.f25592a
            boolean r6 = r6.a()
            if (r6 == 0) goto Lbc
            r6 = r15
            goto Lbf
        Lbc:
            int r6 = r12.f25596e
            int r6 = r6 + r11
        Lbf:
            r12.f25596e = r6
            r3.c()
            r0.f25732h = r1
            goto Lcd
        Lc7:
            r18 = r6
            r22 = r13
            r24 = 0
        Lcd:
            long r6 = r1 - r4
            double r6 = (double) r6
            float r3 = r0.f25735k
            double r9 = (double) r3
            double r6 = r6 / r9
            long r6 = (long) r6
            boolean r3 = r0.f25728d
            if (r3 == 0) goto Le9
            C3.Q r3 = r0.l
            r3.getClass()
            long r9 = android.os.SystemClock.elapsedRealtime()
            long r9 = C3.d0.N(r9)
            long r9 = r9 - r35
            long r6 = r6 - r9
        Le9:
            r8.f25739a = r6
            r9 = 3
            if (r39 == 0) goto Lf4
            if (r40 != 0) goto Lf4
        Lf0:
            r35 = r9
            goto L2cb
        Lf4:
            boolean r3 = r0.f25736m
            r10 = 5
            if (r3 != 0) goto L11b
            boolean r3 = r0.f25738o
            if (r3 == 0) goto L11b
            X3.i r1 = r0.f25725a
            r2 = r6
            r7 = 1
            r6 = r40
            boolean r1 = r1.L0(r2, r4, r6, r7)
            if (r1 == 0) goto L10b
            goto L2b9
        L10b:
            boolean r1 = r0.f25728d
            if (r1 == 0) goto L118
            long r1 = r8.f25739a
            r3 = 30000(0x7530, double:1.4822E-319)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L118
            goto Lf0
        L118:
            r0.f25737n = r11
            return r10
        L11b:
            boolean r3 = r0.f25738o
            if (r3 != 0) goto L121
            r0.f25737n = r11
        L121:
            long r3 = r0.f25733i
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            r12 = -30000(0xffffffffffff8ad0, double:NaN)
            r14 = 2
            if (r3 == 0) goto L134
            boolean r3 = r0.f25734j
            if (r3 != 0) goto L134
            r35 = r9
            r36 = r10
        L132:
            r3 = r15
            goto L187
        L134:
            int r3 = r0.f25729e
            if (r3 == 0) goto L181
            if (r3 == r11) goto L17c
            if (r3 == r14) goto L173
            if (r3 != r9) goto L16d
            C3.Q r3 = r0.l
            r3.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            long r3 = C3.d0.N(r3)
            r35 = r9
            r36 = r10
            long r9 = r0.f25731g
            long r3 = r3 - r9
            boolean r5 = r0.f25728d
            if (r5 == 0) goto L132
            long r9 = r0.f25730f
            int r5 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r5 == 0) goto L132
            int r5 = (r9 > r33 ? 1 : (r9 == r33 ? 0 : -1))
            if (r5 == 0) goto L132
            int r5 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r5 >= 0) goto L132
            r5 = 100000(0x186a0, double:4.94066E-319)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L132
        L16b:
            r3 = r11
            goto L187
        L16d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L173:
            r35 = r9
            r36 = r10
            int r3 = (r33 > r37 ? 1 : (r33 == r37 ? 0 : -1))
            if (r3 < 0) goto L132
            goto L16b
        L17c:
            r35 = r9
            r36 = r10
            goto L16b
        L181:
            r35 = r9
            r36 = r10
            boolean r3 = r0.f25728d
        L187:
            if (r3 == 0) goto L18a
            return r15
        L18a:
            boolean r3 = r0.f25728d
            if (r3 == 0) goto L2d6
            long r3 = r0.f25730f
            int r3 = (r33 > r3 ? 1 : (r33 == r3 ? 0 : -1))
            if (r3 != 0) goto L196
            goto L2d6
        L196:
            C3.Q r3 = r0.l
            r3.getClass()
            long r3 = java.lang.System.nanoTime()
            X3.q r5 = r0.f25726b
            long r6 = r8.f25739a
            long r6 = r6 * r22
            long r6 = r6 + r3
            long r9 = r5.f25760q
            int r9 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r9 == 0) goto L211
            X3.f r9 = r5.f25745a
            X3.f$a r9 = r9.f25592a
            boolean r9 = r9.a()
            if (r9 == 0) goto L1eb
            X3.f r9 = r5.f25745a
            X3.f$a r10 = r9.f25592a
            boolean r10 = r10.a()
            if (r10 == 0) goto L1d7
            X3.f$a r9 = r9.f25592a
            r10 = r11
            r16 = r12
            long r11 = r9.f25601e
            int r13 = (r11 > r24 ? 1 : (r11 == r24 ? 0 : -1))
            r37 = r10
            if (r13 != 0) goto L1d0
            r10 = r24
            goto L1dd
        L1d0:
            r20 = r11
            long r10 = r9.f25602f
            long r10 = r10 / r20
            goto L1dd
        L1d7:
            r37 = r11
            r16 = r12
            r10 = r18
        L1dd:
            long r12 = r5.f25756m
            r39 = r14
            long r14 = r5.f25760q
            long r12 = r12 - r14
            long r12 = r12 * r10
            float r10 = (float) r12
            float r11 = r5.f25753i
        L1e8:
            float r10 = r10 / r11
            long r10 = (long) r10
            goto L1fb
        L1eb:
            r37 = r11
            r16 = r12
            r39 = r14
            long r10 = r5.f25762s
            long r10 = r1 - r10
            long r10 = r10 * r22
            float r10 = (float) r10
            float r11 = r5.f25753i
            goto L1e8
        L1fb:
            long r12 = r5.f25761r
            long r12 = r12 + r10
            long r10 = r6 - r12
            long r10 = java.lang.Math.abs(r10)
            r14 = 20000000(0x1312d00, double:9.881313E-317)
            int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r10 > 0) goto L20d
            r6 = r12
            goto L217
        L20d:
            r5.b()
            goto L217
        L211:
            r37 = r11
            r16 = r12
            r39 = r14
        L217:
            long r10 = r5.f25756m
            r5.f25757n = r10
            r5.f25758o = r6
            r5.f25759p = r1
            X3.q$a r1 = r5.f25747c
            if (r1 != 0) goto L225
            goto L298
        L225:
            long r1 = r1.f25765c
            X3.q$a r10 = r5.f25747c
            long r10 = r10.f25766d
            int r12 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r12 == 0) goto L298
            int r12 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r12 != 0) goto L235
            goto L298
        L235:
            long r12 = r6 - r1
            long r12 = r12 / r10
            long r12 = r12 * r10
            long r12 = r12 + r1
            int r1 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r1 > 0) goto L241
            long r1 = r12 - r10
            goto L248
        L241:
            long r1 = r12 + r10
            r28 = r12
            r12 = r1
            r1 = r28
        L248:
            long r14 = r12 - r6
            long r6 = r6 - r1
            long r20 = r14 - r6
            long r20 = java.lang.Math.abs(r20)
            r26 = 2
            long r26 = r10 / r26
            int r26 = (r20 > r26 ? 1 : (r20 == r26 ? 0 : -1))
            if (r26 >= 0) goto L27d
            r26 = 4
            r31 = r10
            long r9 = r31 / r26
            int r11 = (r20 > r9 ? 1 : (r20 == r9 ? 0 : -1))
            if (r11 >= 0) goto L276
            r20 = r1
            long r1 = r5.f25755k
            int r11 = (r1 > r24 ? 1 : (r1 == r24 ? 0 : -1))
            if (r11 == 0) goto L26e
            r5.l = r1
            goto L285
        L26e:
            int r1 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r1 >= 0) goto L273
            long r9 = -r9
        L273:
            r5.l = r9
            goto L285
        L276:
            r20 = r1
            r1 = r24
            r5.l = r1
            goto L285
        L27d:
            r20 = r1
            r31 = r10
            long r1 = r5.f25755k
            r5.l = r1
        L285:
            long r1 = r5.l
            long r14 = r14 + r1
            int r1 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r1 >= 0) goto L28d
            goto L28f
        L28d:
            r12 = r20
        L28f:
            r1 = 80
            long r10 = r31 * r1
            r1 = 100
            long r10 = r10 / r1
            long r6 = r12 - r10
        L298:
            r8.f25740b = r6
            long r6 = r6 - r3
            long r1 = r6 / r22
            r8.f25739a = r1
            long r3 = r0.f25733i
            int r3 = (r3 > r18 ? 1 : (r3 == r18 ? 0 : -1))
            if (r3 == 0) goto L2ac
            boolean r3 = r0.f25734j
            if (r3 != 0) goto L2ac
            r6 = r37
            goto L2ad
        L2ac:
            r6 = 0
        L2ad:
            X3.i r0 = r0.f25725a
            r3 = r33
            r5 = r40
            boolean r0 = r0.L0(r1, r3, r5, r6)
            if (r0 == 0) goto L2bb
        L2b9:
            r0 = 4
            return r0
        L2bb:
            long r0 = r8.f25739a
            int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r2 >= 0) goto L2c6
            if (r40 != 0) goto L2c6
            r15 = r37
            goto L2c7
        L2c6:
            r15 = 0
        L2c7:
            if (r15 == 0) goto L2cd
            if (r6 == 0) goto L2cc
        L2cb:
            return r35
        L2cc:
            return r39
        L2cd:
            r2 = 50000(0xc350, double:2.47033E-319)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2d5
            goto L2d6
        L2d5:
            return r37
        L2d6:
            return r36
    }

    public final boolean b(boolean r9) {
            r8 = this;
            r0 = 1
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r9 == 0) goto L1c
            int r9 = r8.f25729e
            r3 = 3
            if (r9 == r3) goto L19
            boolean r9 = r8.f25737n
            if (r9 == 0) goto L1c
            boolean r9 = r8.f25736m
            if (r9 == 0) goto L19
            boolean r9 = r8.f25738o
            if (r9 != 0) goto L1c
        L19:
            r8.f25733i = r1
            return r0
        L1c:
            long r3 = r8.f25733i
            int r9 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r3 = 0
            if (r9 != 0) goto L24
            return r3
        L24:
            C3.Q r9 = r8.l
            r9.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r6 = r8.f25733i
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L34
            return r0
        L34:
            r8.f25733i = r1
            return r3
    }

    public final void c(boolean r5) {
            r4 = this;
            r4.f25734j = r5
            long r0 = r4.f25727c
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto L15
            C3.Q r5 = r4.l
            r5.getClass()
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 + r0
            goto L1a
        L15:
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L1a:
            r4.f25733i = r2
            return
    }

    public final void d() {
            r4 = this;
            r0 = 1
            r4.f25728d = r0
            C3.Q r1 = r4.l
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r1 = C3.d0.N(r1)
            r4.f25731g = r1
            X3.q r4 = r4.f25726b
            r4.f25748d = r0
            r4.b()
            java.lang.String r0 = "display"
            android.content.Context r1 = r4.f25746b
            java.lang.Object r0 = r1.getSystemService(r0)
            android.hardware.display.DisplayManager r0 = (android.hardware.display.DisplayManager) r0
            if (r0 != 0) goto L26
            goto L42
        L26:
            android.view.Choreographer r1 = android.view.Choreographer.getInstance()     // Catch: java.lang.RuntimeException -> L3c
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r2 < r3) goto L36
            X3.q$c r2 = new X3.q$c
            r2.<init>(r1, r0)
            goto L43
        L36:
            X3.q$b r2 = new X3.q$b
            r2.<init>(r1, r0)
            goto L43
        L3c:
            r0 = move-exception
            java.lang.String r1 = "Vsync sampling disabled due to platform error"
            C3.C1005x.h(r1, r0)
        L42:
            r2 = 0
        L43:
            r4.f25747c = r2
            if (r2 == 0) goto L4a
            r2.a()
        L4a:
            r0 = 0
            r4.d(r0)
            return
    }

    public final void e(int r2) {
            r1 = this;
            r0 = 1
            if (r2 == 0) goto L1b
            if (r2 == r0) goto L17
            r0 = 2
            if (r2 != r0) goto L11
            int r2 = r1.f25729e
            int r2 = java.lang.Math.min(r2, r0)
            r1.f25729e = r2
            goto L1d
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L17:
            r2 = 0
            r1.f25729e = r2
            goto L1d
        L1b:
            r1.f25729e = r0
        L1d:
            X3.q r1 = r1.f25726b
            r1.b()
            return
    }

    public final void f(float r4) {
            r3 = this;
            X3.q r3 = r3.f25726b
            r3.f25750f = r4
            X3.f r4 = r3.f25745a
            X3.f$a r0 = r4.f25592a
            r0.c()
            X3.f$a r0 = r4.f25593b
            r0.c()
            r0 = 0
            r4.f25594c = r0
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4.f25595d = r1
            r4.f25596e = r0
            r3.c()
            return
    }

    public final void g(android.view.Surface r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            r3.f25736m = r2
            r3.f25737n = r0
            X3.q r0 = r3.f25726b
            android.view.Surface r2 = r0.f25749e
            if (r2 != r4) goto L12
            goto L1a
        L12:
            r0.a()
            r0.f25749e = r4
            r0.d(r1)
        L1a:
            int r4 = r3.f25729e
            int r4 = java.lang.Math.min(r4, r1)
            r3.f25729e = r4
            return
    }

    public final void h(float r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = r1
        L9:
            F3.m.n(r0)
            float r0 = r2.f25735k
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L13
            return
        L13:
            r2.f25735k = r3
            X3.q r2 = r2.f25726b
            r2.f25753i = r3
            r2.d(r1)
            return
    }
}
