package p252m1;

/* JADX INFO: renamed from: m1.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC5470t extends x2.U.b implements java.lang.Runnable, p468x2.InterfaceC6773q, android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f65002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f65003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p468x2.V f65004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.K f65005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p506z0.A0 f65006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F.H<p506z0.InterfaceC7000t0<android.graphics.Rect>> f65007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M0.q<p252m1.A0> f65008h;

    public RunnableC5470t() {
            r4 = this;
            r0 = 1
            r4.<init>(r0)
            F.K r0 = new F.K
            r1 = 9
            r0.<init>(r1)
            m1.U0$a r1 = p252m1.U0.f64917a
            r1.getClass()
            m1.V0 r1 = m1.U0.a.f64919b
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "caption bar"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64920c
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "display cutout"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64921d
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "ime"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64922e
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "mandatory system gestures"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64923f
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "navigation bars"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64924g
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "status bars"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64925h
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "system gestures"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64926i
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "tappable element"
            r2.<init>(r3)
            r0.m(r1, r2)
            m1.V0 r1 = m1.U0.a.f64927j
            m1.X0 r2 = new m1.X0
            java.lang.String r3 = "waterfall"
            r2.<init>(r3)
            r0.m(r1, r2)
            r4.f65005e = r0
            z0.A0 r0 = new z0.A0
            r1 = 0
            r0.<init>(r1)
            r4.f65006f = r0
            F.H r0 = new F.H
            r1 = 4
            r0.<init>(r1)
            r4.f65007g = r0
            M0.q r0 = new M0.q
            r0.<init>()
            r4.f65008h = r0
            return
    }

    @Override // x2.U.b
    public final void a(p468x2.U r6) {
            r5 = this;
            r0 = 0
            r5.f65002b = r0
            x2.U$c r6 = r6.f82808a
            android.view.WindowInsetsAnimation r6 = r6.f82812a
            int r6 = r6.getTypeMask()
            int r1 = r5.f65003c
            int r2 = ~r6
            r1 = r1 & r2
            r5.f65003c = r1
            r1 = 0
            r5.f65004d = r1
            F.B r1 = p252m1.W0.f64935a
            java.lang.Object r6 = r1.b(r6)
            m1.U0 r6 = (p252m1.U0) r6
            if (r6 == 0) goto L76
            F.K r1 = r5.f65005e
            java.lang.Object r6 = r1.d(r6)
            kotlin.jvm.internal.l.d(r6)
            m1.X0 r6 = (p252m1.X0) r6
            z0.z0 r1 = r6.f64940c
            r2 = 0
            r1.o(r2)
            z0.z0 r1 = r6.f64942e
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.o(r3)
            z0.B0 r1 = r6.f64941d
            r3 = 0
            r1.r(r3)
            z0.z0 r1 = r6.f64940c
            r1.o(r2)
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r2 = r6.f64939b
            r2.setValue(r1)
            r1 = -1
            r6.f64947j = r1
            r6.f64948k = r1
            z0.A0 r5 = r5.f65006f
            int r6 = r5.p()
            r1 = 1
            int r6 = r6 + r1
            r5.f(r6)
            java.lang.Object r5 = M0.n.f11908c
            monitor-enter(r5)
            M0.a r6 = M0.n.f11915j     // Catch: java.lang.Throwable -> L6b
            F.L<M0.w> r6 = r6.f11869h     // Catch: java.lang.Throwable -> L6b
            if (r6 == 0) goto L6d
            boolean r6 = r6.c()     // Catch: java.lang.Throwable -> L6b
            if (r6 != r1) goto L6d
            r0 = r1
            goto L6d
        L6b:
            r6 = move-exception
            goto L74
        L6d:
            monitor-exit(r5)
            if (r0 == 0) goto L76
            M0.n.a()
            return
        L74:
            monitor-exit(r5)
            throw r6
        L76:
            return
    }

    @Override // x2.U.b
    public final void b() {
            r1 = this;
            r0 = 1
            r1.f65002b = r0
            return
    }

    @Override // x2.U.b
    public final p468x2.V c(p468x2.V r7, java.util.List<p468x2.U> r8) {
            r6 = this;
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L8:
            if (r1 >= r0) goto L63
            java.lang.Object r2 = r8.get(r1)
            x2.U r2 = (p468x2.U) r2
            x2.U$c r3 = r2.f82808a
            android.view.WindowInsetsAnimation r3 = r3.f82812a
            int r3 = r3.getTypeMask()
            F.B r4 = p252m1.W0.f64935a
            java.lang.Object r3 = r4.b(r3)
            m1.U0 r3 = (p252m1.U0) r3
            if (r3 == 0) goto L60
            F.K r4 = r6.f65005e
            java.lang.Object r3 = r4.d(r3)
            kotlin.jvm.internal.l.d(r3)
            m1.X0 r3 = (p252m1.X0) r3
            z0.C0 r4 = r3.f64939b
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L60
            x2.U$c r4 = r2.f82808a
            android.view.WindowInsetsAnimation r4 = r4.f82812a
            float r4 = r4.getInterpolatedFraction()
            z0.z0 r5 = r3.f64940c
            r5.o(r4)
            x2.U$c r2 = r2.f82808a
            android.view.WindowInsetsAnimation r4 = r2.f82812a
            float r4 = r4.getAlpha()
            z0.z0 r5 = r3.f64942e
            r5.o(r4)
            android.view.WindowInsetsAnimation r2 = r2.f82812a
            long r4 = r2.getDurationMillis()
            z0.B0 r2 = r3.f64941d
            r2.r(r4)
        L60:
            int r1 = r1 + 1
            goto L8
        L63:
            r6.e(r7)
            return r7
    }

    @Override // x2.U.b
    public final x2.U.a d(p468x2.U r9, x2.U.a r10) {
            r8 = this;
            x2.V r0 = r8.f65004d
            r1 = 0
            r8.f65002b = r1
            r2 = 0
            r8.f65004d = r2
            x2.U$c r2 = r9.f82808a
            android.view.WindowInsetsAnimation r2 = r2.f82812a
            long r2 = r2.getDurationMillis()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto Lb7
            if (r0 == 0) goto Lb7
            x2.U$c r2 = r9.f82808a
            android.view.WindowInsetsAnimation r2 = r2.f82812a
            int r2 = r2.getTypeMask()
            int r3 = r8.f65003c
            r3 = r3 | r2
            r8.f65003c = r3
            F.B r3 = p252m1.W0.f64935a
            java.lang.Object r3 = r3.b(r2)
            m1.U0 r3 = (p252m1.U0) r3
            if (r3 == 0) goto Lb7
            F.K r4 = r8.f65005e
            java.lang.Object r3 = r4.d(r3)
            kotlin.jvm.internal.l.d(r3)
            m1.X0 r3 = (p252m1.X0) r3
            x2.V$k r0 = r0.f82818a
            n2.b r0 = r0.g(r2)
            int r2 = r0.f65670a
            long r4 = (long) r2
            r2 = 48
            long r4 = r4 << r2
            int r2 = r0.f65671b
            long r6 = (long) r2
            r2 = 32
            long r6 = r6 << r2
            long r4 = r4 | r6
            int r2 = r0.f65672c
            long r6 = (long) r2
            r2 = 16
            long r6 = r6 << r2
            long r4 = r4 | r6
            int r0 = r0.f65673d
            long r6 = (long) r0
            long r4 = r4 | r6
            long r6 = r3.f64945h
            boolean r0 = p252m1.P0.a(r4, r6)
            if (r0 != 0) goto Lb7
            r3.f64947j = r6
            r3.f64948k = r4
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r2 = r3.f64939b
            r2.setValue(r0)
            x2.U$c r0 = r9.f82808a
            android.view.WindowInsetsAnimation r0 = r0.f82812a
            float r0 = r0.getInterpolatedFraction()
            z0.z0 r2 = r3.f64940c
            r2.o(r0)
            x2.U$c r9 = r9.f82808a
            android.view.WindowInsetsAnimation r0 = r9.f82812a
            float r0 = r0.getAlpha()
            z0.z0 r2 = r3.f64942e
            r2.o(r0)
            android.view.WindowInsetsAnimation r9 = r9.f82812a
            long r4 = r9.getDurationMillis()
            z0.B0 r9 = r3.f64941d
            r9.r(r4)
            z0.A0 r8 = r8.f65006f
            int r9 = r8.p()
            r0 = 1
            int r9 = r9 + r0
            r8.f(r9)
            java.lang.Object r8 = M0.n.f11908c
            monitor-enter(r8)
            M0.a r9 = M0.n.f11915j     // Catch: java.lang.Throwable -> Lac
            F.L<M0.w> r9 = r9.f11869h     // Catch: java.lang.Throwable -> Lac
            if (r9 == 0) goto Lae
            boolean r9 = r9.c()     // Catch: java.lang.Throwable -> Lac
            if (r9 != r0) goto Lae
            r1 = r0
            goto Lae
        Lac:
            r9 = move-exception
            goto Lb5
        Lae:
            monitor-exit(r8)
            if (r1 == 0) goto Lb7
            M0.n.a()
            return r10
        Lb5:
            monitor-exit(r8)
            throw r9
        Lb7:
            return r10
    }

    public final void e(p468x2.V r28) {
            r27 = this;
            r0 = r27
            r1 = r28
            F.B r2 = p252m1.W0.f64935a
            int[] r3 = r2.f3640b
            java.lang.Object[] r4 = r2.f3641c
            long[] r2 = r2.f3639a
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L11c
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 16
            r17 = 32
        L18:
            r7 = r2[r13]
            r18 = r13
            long r12 = ~r7
            r19 = 7
            long r12 = r12 << r19
            long r12 = r12 & r7
            r19 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r19
            int r12 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            if (r12 == 0) goto L107
            int r13 = r18 - r5
            int r12 = ~r13
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r9 = 0
            r19 = 48
        L39:
            if (r9 >= r12) goto Lfa
            r20 = 255(0xff, double:1.26E-321)
            long r20 = r7 & r20
            r22 = 128(0x80, double:6.3E-322)
            int r20 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r20 >= 0) goto Le4
            int r20 = r18 << 3
            int r20 = r20 + r9
            r21 = 1
            r6 = r3[r20]
            r20 = r4[r20]
            r13 = r20
            m1.U0 r13 = (p252m1.U0) r13
            x2.V$k r10 = r1.f82818a
            n2.b r10 = r10.g(r6)
            int r11 = r10.f65670a
            r24 = r2
            r20 = r3
            long r2 = (long) r11
            long r2 = r2 << r19
            int r11 = r10.f65671b
            r25 = r2
            long r2 = (long) r11
            long r2 = r2 << r17
            long r2 = r25 | r2
            int r11 = r10.f65672c
            r25 = r2
            long r2 = (long) r11
            long r2 = r2 << r16
            long r2 = r25 | r2
            int r10 = r10.f65673d
            long r10 = (long) r10
            long r2 = r2 | r10
            F.K r10 = r0.f65005e
            java.lang.Object r10 = r10.d(r13)
            kotlin.jvm.internal.l.d(r10)
            m1.X0 r10 = (p252m1.X0) r10
            r25 = r7
            long r7 = r10.f64945h
            boolean r7 = p252m1.P0.a(r2, r7)
            if (r7 != 0) goto L9a
            r10.f64945h = r2
            r7 = 0
            boolean r2 = p252m1.P0.a(r2, r7)
            r14 = r21
            if (r2 != 0) goto L9a
            r15 = r14
        L9a:
            r2 = 8
            if (r6 == r2) goto Ld1
            x2.V$k r2 = r1.f82818a
            n2.b r2 = r2.h(r6)
            int r3 = r2.f65670a
            long r7 = (long) r3
            long r7 = r7 << r19
            int r3 = r2.f65671b
            r11 = r4
            long r3 = (long) r3
            long r3 = r3 << r17
            long r3 = r3 | r7
            int r7 = r2.f65672c
            long r7 = (long) r7
            long r7 = r7 << r16
            long r3 = r3 | r7
            int r2 = r2.f65673d
            long r7 = (long) r2
            long r2 = r3 | r7
            long r7 = r10.f64946i
            boolean r4 = p252m1.P0.a(r7, r2)
            if (r4 != 0) goto Ld2
            r10.f64946i = r2
            r7 = 0
            boolean r2 = p252m1.P0.a(r2, r7)
            r14 = r21
            if (r2 != 0) goto Ld2
            r15 = r14
            goto Ld2
        Ld1:
            r11 = r4
        Ld2:
            x2.V$k r2 = r1.f82818a
            boolean r2 = r2.q(r6)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            z0.C0 r3 = r10.f64938a
            r3.setValue(r2)
            r2 = 8
            goto Lee
        Le4:
            r24 = r2
            r20 = r3
            r11 = r4
            r25 = r7
            r21 = 1
            r2 = r13
        Lee:
            long r7 = r25 >> r2
            int r9 = r9 + 1
            r13 = r2
            r4 = r11
            r3 = r20
            r2 = r24
            goto L39
        Lfa:
            r24 = r2
            r20 = r3
            r11 = r4
            r2 = r13
            r21 = 1
            if (r12 != r2) goto L126
        L104:
            r12 = r18
            goto L111
        L107:
            r24 = r2
            r20 = r3
            r11 = r4
            r19 = 48
            r21 = 1
            goto L104
        L111:
            if (r12 == r5) goto L126
            int r13 = r12 + 1
            r4 = r11
            r3 = r20
            r2 = r24
            goto L18
        L11c:
            r16 = 16
            r17 = 32
            r19 = 48
            r21 = 1
            r14 = 0
            r15 = 0
        L126:
            x2.V$k r1 = r1.f82818a
            x2.e r1 = r1.f()
            if (r1 != 0) goto L131
            r7 = 0
            goto L152
        L131:
            android.view.DisplayCutout r2 = r1.f82863a
            android.graphics.Insets r2 = r2.getWaterfallInsets()
            n2.b r2 = p272n2.b.b(r2)
            int r3 = r2.f65670a
            long r3 = (long) r3
            long r3 = r3 << r19
            int r5 = r2.f65671b
            long r5 = (long) r5
            long r5 = r5 << r17
            long r3 = r3 | r5
            int r5 = r2.f65672c
            long r5 = (long) r5
            long r5 = r5 << r16
            long r3 = r3 | r5
            int r2 = r2.f65673d
            long r5 = (long) r2
            long r2 = r3 | r5
            r7 = r2
        L152:
            F.K r2 = r0.f65005e
            m1.U0$a r3 = p252m1.U0.f64917a
            r3.getClass()
            m1.V0 r3 = m1.U0.a.f64927j
            java.lang.Object r2 = r2.d(r3)
            kotlin.jvm.internal.l.d(r2)
            m1.X0 r2 = (p252m1.X0) r2
            r3 = 0
            boolean r5 = p252m1.P0.a(r7, r3)
            r3 = r5 ^ 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            z0.C0 r4 = r2.f64938a
            r4.setValue(r3)
            long r3 = r2.f64945h
            boolean r3 = p252m1.P0.a(r3, r7)
            if (r3 != 0) goto L18c
            r2.f64945h = r7
            r2.f64946i = r7
            r3 = 0
            boolean r2 = p252m1.P0.a(r7, r3)
            r14 = r21
            if (r2 != 0) goto L18c
            r15 = r14
        L18c:
            if (r1 != 0) goto L1a0
            F.H<z0.t0<android.graphics.Rect>> r1 = r0.f65007g
            int r2 = r1.f3527b
            if (r2 <= 0) goto L23b
            r1.j()
            M0.q<m1.A0> r1 = r0.f65008h
            r1.clear()
            r14 = r21
            goto L23b
        L1a0:
            android.view.DisplayCutout r1 = r1.f82863a
            java.util.List r1 = r1.getBoundingRects()
            int r2 = r1.size()
            F.H<z0.t0<android.graphics.Rect>> r3 = r0.f65007g
            int r4 = r3.f3527b
            if (r2 >= r4) goto L1cd
            int r2 = r1.size()
            F.H<z0.t0<android.graphics.Rect>> r4 = r0.f65007g
            int r4 = r4.f3527b
            r3.m(r2, r4)
            M0.q<m1.A0> r2 = r0.f65008h
            int r3 = r1.size()
            M0.q<m1.A0> r4 = r0.f65008h
            int r4 = r4.size()
            r2.f(r3, r4)
            r14 = r21
            goto L209
        L1cd:
            int r2 = r1.size()
            F.H<z0.t0<android.graphics.Rect>> r3 = r0.f65007g
            int r3 = r3.f3527b
            int r2 = r2 - r3
            r3 = 0
        L1d7:
            if (r3 >= r2) goto L209
            F.H<z0.t0<android.graphics.Rect>> r4 = r0.f65007g
            int r5 = r4.f3527b
            java.lang.Object r5 = r1.get(r5)
            z0.C0 r5 = C4.f.h(r5)
            r4.g(r5)
            M0.q<m1.A0> r4 = r0.f65008h
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "display cutout rect "
            r5.<init>(r6)
            F.H<z0.t0<android.graphics.Rect>> r6 = r0.f65007g
            int r6 = r6.f3527b
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            m1.B0 r6 = new m1.B0
            r6.<init>(r5)
            r4.add(r6)
            int r3 = r3 + 1
            r14 = r21
            goto L1d7
        L209:
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            int r3 = r2.size()
            r4 = 0
        L211:
            if (r4 >= r3) goto L233
            java.lang.Object r5 = r1.get(r4)
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            F.H<z0.t0<android.graphics.Rect>> r6 = r0.f65007g
            java.lang.Object r6 = r6.b(r4)
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            java.lang.Object r7 = r6.getValue()
            boolean r7 = kotlin.jvm.internal.l.c(r7, r5)
            if (r7 != 0) goto L230
            r6.setValue(r5)
            r14 = r21
        L230:
            int r4 = r4 + 1
            goto L211
        L233:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L23b
            r15 = r21
        L23b:
            if (r15 != 0) goto L245
            z0.A0 r1 = r0.f65006f
            int r1 = r1.p()
            if (r1 == 0) goto L272
        L245:
            if (r14 == 0) goto L272
            z0.A0 r0 = r0.f65006f
            int r1 = r0.p()
            int r1 = r1 + 1
            r0.f(r1)
            java.lang.Object r1 = M0.n.f11908c
            monitor-enter(r1)
            M0.a r0 = M0.n.f11915j     // Catch: java.lang.Throwable -> L267
            F.L<M0.w> r0 = r0.f11869h     // Catch: java.lang.Throwable -> L267
            if (r0 == 0) goto L265
            boolean r0 = r0.c()     // Catch: java.lang.Throwable -> L267
            r2 = r21
            if (r0 != r2) goto L265
            r6 = r2
            goto L269
        L265:
            r6 = 0
            goto L269
        L267:
            r0 = move-exception
            goto L270
        L269:
            monitor-exit(r1)
            if (r6 == 0) goto L272
            M0.n.a()
            return
        L270:
            monitor-exit(r1)
            throw r0
        L272:
            return
    }

    @Override // p468x2.InterfaceC6773q
    public final p468x2.V f(android.view.View r3, p468x2.V r4) {
            r2 = this;
            boolean r0 = r2.f65002b
            if (r0 == 0) goto L10
            r2.f65004d = r4
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 != r1) goto L17
            r3.post(r2)
            return r4
        L10:
            int r3 = r2.f65003c
            if (r3 != 0) goto L17
            r2.e(r4)
        L17:
            return r4
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r3) {
            r2 = this;
            android.view.ViewParent r0 = r3.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto Lb
            android.view.View r0 = (android.view.View) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 != 0) goto Lf
            goto L10
        Lf:
            r3 = r0
        L10:
            java.util.WeakHashMap<android.view.View, x2.Q> r0 = p468x2.E.f82782a
            x2.E.d.m(r3, r2)
            p468x2.E.m(r3, r2)
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r3) {
            r2 = this;
            android.view.ViewParent r2 = r3.getParent()
            boolean r0 = r2 instanceof android.view.View
            r1 = 0
            if (r0 == 0) goto Lc
            android.view.View r2 = (android.view.View) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 != 0) goto L10
            goto L11
        L10:
            r3 = r2
        L11:
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            x2.E.d.m(r3, r1)
            r3.setWindowInsetsAnimationCallback(r1)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            boolean r0 = r1.f65002b
            if (r0 == 0) goto L13
            r0 = 0
            r1.f65003c = r0
            r1.f65002b = r0
            x2.V r0 = r1.f65004d
            if (r0 == 0) goto L13
            r1.e(r0)
            r0 = 0
            r1.f65004d = r0
        L13:
            return
    }
}
