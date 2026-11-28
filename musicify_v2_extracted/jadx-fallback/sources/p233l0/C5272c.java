package p233l0;

/* JADX INFO: renamed from: l0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5272c extends p233l0.A0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Nj.InterfaceC1721r0 f63189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p233l0.C0 f63190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Qj.o0 f63191d;

    @Override // E1.E
    public final void a() {
            r6 = this;
            l0.w0 r0 = r6.f62992a
            if (r0 != 0) goto L5
            return
        L5:
            l0.b r1 = new l0.b
            r2 = 0
            r1.<init>(r2, r6, r0, r2)
            boolean r3 = r0.f14366H
            if (r3 != 0) goto L10
            goto L20
        L10:
            Nj.G r3 = r0.f2()
            Nj.I r4 = Nj.I.UNDISPATCHED
            l0.v0 r5 = new l0.v0
            r5.<init>(r0, r1, r2)
            r0 = 1
            Nj.J0 r2 = Nj.C1699g.c(r3, r2, r4, r5, r0)
        L20:
            r6.f63189b = r2
            return
    }

    @Override // E1.E
    public final void b(E1.L r1, E1.B r2, p507z1.Q r3, p024b0.C3041s1 r4, U0.d r5, U0.d r6) {
            r0 = this;
            l0.C0 r0 = r0.f63190c
            if (r0 == 0) goto L27
            l0.z0 r0 = r0.f63022m
            java.lang.Object r4 = r0.f63391c
            monitor-enter(r4)
            r0.f63398j = r1     // Catch: java.lang.Throwable -> L1c
            r0.l = r2     // Catch: java.lang.Throwable -> L1c
            r0.f63399k = r3     // Catch: java.lang.Throwable -> L1c
            r0.f63400m = r5     // Catch: java.lang.Throwable -> L1c
            r0.f63401n = r6     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r0.f63393e     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            boolean r1 = r0.f63392d     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L21
            goto L1e
        L1c:
            r0 = move-exception
            goto L25
        L1e:
            r0.a()     // Catch: java.lang.Throwable -> L1c
        L21:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r4)
            return
        L25:
            monitor-exit(r4)
            throw r0
        L27:
            return
    }

    @Override // E1.E
    public final void c() {
            r2 = this;
            Nj.r0 r0 = r2.f63189b
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r2.f63189b = r1
            Qj.i0 r2 = r2.k()
            if (r2 == 0) goto L15
            Qj.o0 r2 = (Qj.o0) r2
            r2.h()
        L15:
            return
    }

    @Override // E1.E
    public final void d(E1.L r10, E1.L r11) {
            r9 = this;
            r0 = 1
            l0.C0 r9 = r9.f63190c
            if (r9 == 0) goto L119
            E1.L r1 = r9.f63018h
            long r1 = r1.f3072b
            long r3 = r11.f3072b
            boolean r1 = p507z1.W.c(r1, r3)
            r2 = 0
            if (r1 == 0) goto L21
            E1.L r1 = r9.f63018h
            z1.W r1 = r1.f3073c
            z1.W r3 = r11.f3073c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1f
            goto L21
        L1f:
            r1 = r2
            goto L22
        L21:
            r1 = r0
        L22:
            r9.f63018h = r11
            java.util.ArrayList r3 = r9.f63020j
            int r3 = r3.size()
            r4 = r2
        L2b:
            if (r4 >= r3) goto L41
            java.util.ArrayList r5 = r9.f63020j
            java.lang.Object r5 = r5.get(r4)
            java.lang.ref.WeakReference r5 = (java.lang.ref.WeakReference) r5
            java.lang.Object r5 = r5.get()
            l0.F0 r5 = (p233l0.F0) r5
            if (r5 == 0) goto L3f
            r5.f63041g = r11
        L3f:
            int r4 = r4 + r0
            goto L2b
        L41:
            l0.z0 r3 = r9.f63022m
            java.lang.Object r4 = r3.f63391c
            monitor-enter(r4)
            r5 = 0
            r3.f63398j = r5     // Catch: java.lang.Throwable -> L116
            r3.l = r5     // Catch: java.lang.Throwable -> L116
            r3.f63399k = r5     // Catch: java.lang.Throwable -> L116
            r3.f63400m = r5     // Catch: java.lang.Throwable -> L116
            r3.f63401n = r5     // Catch: java.lang.Throwable -> L116
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L116
            monitor-exit(r4)
            boolean r3 = kotlin.jvm.internal.l.c(r10, r11)
            r4 = -1
            if (r3 == 0) goto L89
            if (r1 == 0) goto L119
            l0.t0 r10 = r9.f63012b
            long r0 = r11.f3072b
            int r0 = p507z1.W.g(r0)
            long r1 = r11.f3072b
            int r11 = p507z1.W.f(r1)
            E1.L r1 = r9.f63018h
            z1.W r1 = r1.f3073c
            if (r1 == 0) goto L78
            long r1 = r1.f86329a
            int r1 = p507z1.W.g(r1)
            goto L79
        L78:
            r1 = r4
        L79:
            E1.L r9 = r9.f63018h
            z1.W r9 = r9.f3073c
            if (r9 == 0) goto L85
            long r2 = r9.f86329a
            int r4 = p507z1.W.f(r2)
        L85:
            r10.b(r0, r11, r1, r4)
            return
        L89:
            if (r10 == 0) goto Lb9
            z1.c r1 = r10.f3071a
            java.lang.String r1 = r1.f86347b
            z1.c r3 = r11.f3071a
            java.lang.String r3 = r3.f86347b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 == 0) goto Lad
            long r5 = r10.f3072b
            long r7 = r11.f3072b
            boolean r1 = p507z1.W.c(r5, r7)
            if (r1 == 0) goto Lb9
            z1.W r10 = r10.f3073c
            z1.W r11 = r11.f3073c
            boolean r10 = kotlin.jvm.internal.l.c(r10, r11)
            if (r10 != 0) goto Lb9
        Lad:
            l0.t0 r9 = r9.f63012b
            android.view.inputmethod.InputMethodManager r10 = r9.a()
            android.view.View r9 = r9.f63377a
            r10.restartInput(r9)
            return
        Lb9:
            java.util.ArrayList r10 = r9.f63020j
            int r10 = r10.size()
        Lbf:
            if (r2 >= r10) goto L119
            java.util.ArrayList r11 = r9.f63020j
            java.lang.Object r11 = r11.get(r2)
            java.lang.ref.WeakReference r11 = (java.lang.ref.WeakReference) r11
            java.lang.Object r11 = r11.get()
            l0.F0 r11 = (p233l0.F0) r11
            if (r11 == 0) goto L114
            E1.L r1 = r9.f63018h
            l0.t0 r3 = r9.f63012b
            boolean r5 = r11.f63045k
            if (r5 != 0) goto Lda
            goto L114
        Lda:
            r11.f63041g = r1
            boolean r5 = r11.f63043i
            if (r5 == 0) goto Lef
            int r11 = r11.f63042h
            android.view.inputmethod.ExtractedText r5 = E5.c.c(r1)
            android.view.inputmethod.InputMethodManager r6 = r3.a()
            android.view.View r7 = r3.f63377a
            r6.updateExtractedText(r7, r11, r5)
        Lef:
            z1.W r11 = r1.f3073c
            if (r11 == 0) goto Lfa
            long r5 = r11.f86329a
            int r11 = p507z1.W.g(r5)
            goto Lfb
        Lfa:
            r11 = r4
        Lfb:
            z1.W r5 = r1.f3073c
            if (r5 == 0) goto L106
            long r5 = r5.f86329a
            int r5 = p507z1.W.f(r5)
            goto L107
        L106:
            r5 = r4
        L107:
            long r6 = r1.f3072b
            int r1 = p507z1.W.g(r6)
            int r6 = p507z1.W.f(r6)
            r3.b(r1, r6, r11, r5)
        L114:
            int r2 = r2 + r0
            goto Lbf
        L116:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        L119:
            return
    }

    @Override // E1.E
    public final void g(E1.L r7, E1.C1058q r8, p024b0.C3038r1 r9, Ba.a0 r10) {
            r6 = this;
            l0.a r0 = new l0.a
            r2 = r6
            r1 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            l0.w0 r6 = r2.f62992a
            if (r6 != 0) goto Lf
            return
        Lf:
            l0.b r7 = new l0.b
            r8 = 0
            r7.<init>(r0, r2, r6, r8)
            boolean r9 = r6.f14366H
            if (r9 != 0) goto L1a
            goto L2a
        L1a:
            Nj.G r9 = r6.f2()
            Nj.I r10 = Nj.I.UNDISPATCHED
            l0.v0 r0 = new l0.v0
            r0.<init>(r6, r7, r8)
            r6 = 1
            Nj.J0 r8 = Nj.C1699g.c(r9, r8, r10, r0, r6)
        L2a:
            r2.f63189b = r8
            return
    }

    @Override // E1.E
    public final void h(U0.d r5) {
            r4 = this;
            l0.C0 r4 = r4.f63190c
            if (r4 == 0) goto L39
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r5.f21745a
            int r1 = p347qi.a.b(r1)
            float r2 = r5.f21746b
            int r2 = p347qi.a.b(r2)
            float r3 = r5.f21747c
            int r3 = p347qi.a.b(r3)
            float r5 = r5.f21748d
            int r5 = p347qi.a.b(r5)
            r0.<init>(r1, r2, r3, r5)
            r4.l = r0
            java.util.ArrayList r5 = r4.f63020j
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L39
            android.graphics.Rect r5 = r4.l
            if (r5 == 0) goto L39
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r5)
            android.view.View r4 = r4.f63011a
            r4.requestRectangleOnScreen(r0)
        L39:
            return
    }

    @Override // p233l0.A0
    public final void i() {
            r1 = this;
            Qj.i0 r1 = r1.k()
            if (r1 == 0) goto Ld
            kotlin.Unit r0 = kotlin.Unit.f62964a
            Qj.o0 r1 = (Qj.o0) r1
            r1.a(r0)
        Ld:
            return
    }

    public final Qj.i0<kotlin.Unit> k() {
            r4 = this;
            Qj.o0 r0 = r4.f63191d
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = p192j0.d.f59979a
            if (r0 != 0) goto Lb
            r4 = 0
            return r4
        Lb:
            Pj.a r0 = Pj.a.DROP_LATEST
            r1 = 1
            r2 = 0
            r3 = 2
            Qj.o0 r0 = Qj.q0.b(r1, r2, r0, r3)
            r4.f63191d = r0
            return r0
    }
}
