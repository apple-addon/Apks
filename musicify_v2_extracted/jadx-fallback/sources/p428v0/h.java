package p428v0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends O0.i.c implements p291o1.InterfaceC5565h, p291o1.r, p291o1.A {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final Q.k f77117L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final boolean f77118M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final float f77119Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final V0.C f77120T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p308oi.a<p428v0.b> f77121U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public p428v0.k f77122V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f77123W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public long f77124X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f77125Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final F.H<Q.m> f77126Z;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material.ripple.RippleNode$onAttach$1", f = "Ripple.kt", l = {364}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f77127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f77128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p428v0.h f77129c;

        /* JADX INFO: renamed from: v0.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0843a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p428v0.h f77130a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f77131b;

            public C0843a(p428v0.h r1, Nj.G r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f77130a = r1
                    r0.f77131b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    r7 = this;
                    Q.j r8 = (Q.j) r8
                    boolean r9 = r8 instanceof Q.m
                    v0.h r0 = r7.f77130a
                    if (r9 == 0) goto L1a
                    boolean r7 = r0.f77125Y
                    if (r7 == 0) goto L13
                    Q.m r8 = (Q.m) r8
                    r0.r2(r8)
                    goto Lf6
                L13:
                    F.H<Q.m> r7 = r0.f77126Z
                    r7.g(r8)
                    goto Lf6
                L1a:
                    v0.k r9 = r0.f77122V
                    if (r9 != 0) goto L2c
                    v0.k r9 = new v0.k
                    boolean r1 = r0.f77118M
                    oi.a<v0.b> r2 = r0.f77121U
                    r9.<init>(r2, r1)
                    p291o1.C5583s.a(r0)
                    r0.f77122V = r9
                L2c:
                    boolean r0 = r8 instanceof Q.g
                    java.util.ArrayList r1 = r9.f77142d
                    if (r0 == 0) goto L36
                    r1.add(r8)
                    goto L75
                L36:
                    boolean r0 = r8 instanceof Q.h
                    if (r0 == 0) goto L42
                    Q.h r8 = (Q.h) r8
                    Q.g r8 = r8.f15569a
                    r1.remove(r8)
                    goto L75
                L42:
                    boolean r0 = r8 instanceof Q.d
                    if (r0 == 0) goto L4a
                    r1.add(r8)
                    goto L75
                L4a:
                    boolean r0 = r8 instanceof Q.e
                    if (r0 == 0) goto L56
                    Q.e r8 = (Q.e) r8
                    Q.d r8 = r8.f15563a
                    r1.remove(r8)
                    goto L75
                L56:
                    boolean r0 = r8 instanceof Q.b
                    if (r0 == 0) goto L5e
                    r1.add(r8)
                    goto L75
                L5e:
                    boolean r0 = r8 instanceof Q.c
                    if (r0 == 0) goto L6a
                    Q.c r8 = (Q.c) r8
                    Q.b r8 = r8.f15562a
                    r1.remove(r8)
                    goto L75
                L6a:
                    boolean r0 = r8 instanceof Q.a
                    if (r0 == 0) goto Lf6
                    Q.a r8 = (Q.a) r8
                    Q.b r8 = r8.f15561a
                    r1.remove(r8)
                L75:
                    java.lang.Object r8 = p042bi.v.m0(r1)
                    Q.j r8 = (Q.j) r8
                    Q.j r0 = r9.f77143e
                    boolean r0 = kotlin.jvm.internal.l.c(r0, r8)
                    if (r0 != 0) goto Lf6
                    r0 = 3
                    r1 = 2
                    r2 = 0
                    Nj.G r7 = r7.f77131b
                    if (r8 == 0) goto Lcf
                    oi.a<v0.b> r3 = r9.f77140b
                    java.lang.Object r3 = r3.invoke()
                    v0.b r3 = (p428v0.b) r3
                    boolean r4 = r8 instanceof Q.g
                    if (r4 == 0) goto L99
                    float r3 = r3.f77101c
                    goto La8
                L99:
                    boolean r5 = r8 instanceof Q.d
                    if (r5 == 0) goto La0
                    float r3 = r3.f77100b
                    goto La8
                La0:
                    boolean r5 = r8 instanceof Q.b
                    if (r5 == 0) goto La7
                    float r3 = r3.f77099a
                    goto La8
                La7:
                    r3 = 0
                La8:
                    I.R0<java.lang.Float> r5 = p428v0.g.f77116a
                    if (r4 == 0) goto Lad
                    goto Lc6
                Lad:
                    boolean r4 = r8 instanceof Q.d
                    r6 = 45
                    if (r4 == 0) goto Lbb
                    I.R0 r5 = new I.R0
                    I.C r4 = I.D.f6597d
                    r5.<init>(r6, r4, r1)
                    goto Lc6
                Lbb:
                    boolean r4 = r8 instanceof Q.b
                    if (r4 == 0) goto Lc6
                    I.R0 r5 = new I.R0
                    I.C r4 = I.D.f6597d
                    r5.<init>(r6, r4, r1)
                Lc6:
                    v0.i r1 = new v0.i
                    r1.<init>(r9, r3, r5, r2)
                    Nj.C1699g.c(r7, r2, r2, r1, r0)
                    goto Lf4
                Lcf:
                    Q.j r3 = r9.f77143e
                    I.R0<java.lang.Float> r4 = p428v0.g.f77116a
                    boolean r4 = r3 instanceof Q.g
                    I.R0<java.lang.Float> r5 = p428v0.g.f77116a
                    if (r4 == 0) goto Lda
                    goto Lec
                Lda:
                    boolean r4 = r3 instanceof Q.d
                    if (r4 == 0) goto Ldf
                    goto Lec
                Ldf:
                    boolean r3 = r3 instanceof Q.b
                    if (r3 == 0) goto Lec
                    I.R0 r5 = new I.R0
                    I.C r3 = I.D.f6597d
                    r4 = 150(0x96, float:2.1E-43)
                    r5.<init>(r4, r3, r1)
                Lec:
                    v0.j r1 = new v0.j
                    r1.<init>(r9, r5, r2)
                    Nj.C1699g.c(r7, r2, r2, r1, r0)
                Lf4:
                    r9.f77143e = r8
                Lf6:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public a(p428v0.h r1, kotlin.coroutines.Continuation<? super v0.h.a> r2) {
                r0 = this;
                r0.f77129c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                v0.h$a r0 = new v0.h$a
                v0.h r1 = r1.f77129c
                r0.<init>(r1, r3)
                r0.f77128b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                v0.h$a r0 = (v0.h.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f77127a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L35
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f77128b
                Nj.G r6 = (Nj.G) r6
                v0.h r1 = r5.f77129c
                Q.k r3 = r1.f77117L
                Qj.o0 r3 = r3.c()
                v0.h$a$a r4 = new v0.h$a$a
                r4.<init>(r1, r6)
                r5.f77127a = r2
                r3.getClass()
                fi.a r5 = Qj.o0.l(r3, r4, r5)
                if (r5 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public h(Q.k r1, boolean r2, float r3, V0.C r4, p308oi.a r5) {
            r0 = this;
            r0.<init>()
            r0.f77117L = r1
            r0.f77118M = r2
            r0.f77119Q = r3
            r0.f77120T = r4
            r0.f77121U = r5
            r1 = 0
            r0.f77124X = r1
            F.H r1 = new F.H
            r2 = 0
            r1.<init>(r2)
            r0.f77126Z = r1
            return
    }

    @Override // p291o1.A
    public final void f(long r7) {
            r6 = this;
            r0 = 1
            r6.f77125Y = r0
            o1.E r1 = p291o1.C5571k.g(r6)
            O1.c r1 = r1.f66481b0
            long r7 = O1.m.c(r7)
            r6.f77124X = r7
            float r7 = r6.f77119Q
            boolean r8 = java.lang.Float.isNaN(r7)
            if (r8 == 0) goto L4a
            long r7 = r6.f77124X
            float r2 = p428v0.c.f77103a
            float r2 = U0.f.d(r7)
            float r7 = U0.f.b(r7)
            int r8 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r8
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r7 = (long) r7
            r4 = 32
            long r2 = r2 << r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r4
            long r7 = r7 | r2
            float r7 = U0.c.c(r7)
            r8 = 1073741824(0x40000000, float:2.0)
            float r7 = r7 / r8
            boolean r8 = r6.f77118M
            if (r8 == 0) goto L4e
            float r8 = p428v0.c.f77103a
            float r8 = r1.A1(r8)
            float r7 = r7 + r8
            goto L4e
        L4a:
            float r7 = r1.A1(r7)
        L4e:
            r6.f77123W = r7
            F.H<Q.m> r7 = r6.f77126Z
            java.lang.Object[] r8 = r7.f3526a
            int r1 = r7.f3527b
            r2 = 0
        L57:
            if (r2 >= r1) goto L62
            r3 = r8[r2]
            Q.m r3 = (Q.m) r3
            r6.r2(r3)
            int r2 = r2 + r0
            goto L57
        L62:
            r7.j()
            return
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p291o1.r
    public final void i(p291o1.H r20) {
            r19 = this;
            r0 = r19
            r20.Z1()
            v0.k r1 = r0.f77122V
            r2 = r20
            X0.a r12 = r2.f66522a
            if (r1 == 0) goto L77
            float r5 = r0.f77123W
            V0.C r3 = r0.f77120T
            long r3 = r3.a()
            I.c<java.lang.Float, I.o> r6 = r1.f77141c
            java.lang.Object r6 = r6.d()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r7 = 0
            int r7 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r7 <= 0) goto L77
            long r3 = V0.C2558y.b(r3, r6)
            boolean r1 = r1.f77139a
            if (r1 == 0) goto L6b
            long r6 = r12.c()
            float r16 = U0.f.d(r6)
            long r6 = r12.c()
            float r17 = U0.f.b(r6)
            X0.a$b r1 = r12.f25367b
            long r6 = r1.d()
            V0.x r8 = r1.a()
            r8.save()
            X0.b r13 = r1.f25374a     // Catch: java.lang.Throwable -> L65
            r18 = 1
            r14 = 0
            r15 = 0
            r13.g(r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L65
            r9 = 0
            r10 = 0
            r11 = 124(0x7c, float:1.74E-43)
            r13 = r6
            r6 = 0
            r8 = 0
            X0.e.k1(r2, r3, r5, r6, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L63
            H.C1151a.i(r1, r13)
            goto L77
        L63:
            r0 = move-exception
            goto L67
        L65:
            r0 = move-exception
            r13 = r6
        L67:
            H.C1151a.i(r1, r13)
            throw r0
        L6b:
            r8 = 0
            r11 = 124(0x7c, float:1.74E-43)
            r6 = 0
            r9 = 0
            r10 = 0
            r2 = r20
            X0.e.k1(r2, r3, r5, r6, r8, r9, r10, r11)
        L77:
            v0.a r0 = (p428v0.a) r0
            X0.a$b r1 = r12.f25367b
            V0.x r1 = r1.a()
            v0.f r2 = r0.f77098b0
            if (r2 == 0) goto La5
            long r3 = r0.f77124X
            float r5 = r0.f77123W
            int r5 = p347qi.a.b(r5)
            V0.C r6 = r0.f77120T
            long r6 = r6.a()
            oi.a<v0.b> r0 = r0.f77121U
            java.lang.Object r0 = r0.invoke()
            v0.b r0 = (p428v0.b) r0
            float r8 = r0.f77102d
            r2.e(r3, r5, r6, r8)
            android.graphics.Canvas r0 = V0.C2537c.b(r1)
            r2.draw(r0)
        La5:
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r3 = this;
            Nj.G r0 = r3.f2()
            v0.h$a r1 = new v0.h$a
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    public final void r2(Q.m r12) {
            r11 = this;
            boolean r0 = r12 instanceof Q.m.b
            if (r0 == 0) goto L120
            r2 = r12
            Q.m$b r2 = (Q.m.b) r2
            long r4 = r11.f77124X
            float r12 = r11.f77123W
            v0.a r11 = (p428v0.a) r11
            v0.d r0 = r11.f77097a0
            r1 = 0
            if (r0 == 0) goto L13
            goto L73
        L13:
            z0.E1 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29976f
            java.lang.Object r0 = p291o1.C5567i.a(r11, r0)
            android.view.View r0 = (android.view.View) r0
        L1b:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 != 0) goto L49
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.ViewParent r3 = r3.getParent()
            boolean r6 = r3 instanceof android.view.View
            if (r6 == 0) goto L2c
            r0 = r3
            goto L1b
        L2c:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Couldn't find a valid parent for "
            r11.<init>(r12)
            r11.append(r0)
            java.lang.String r12 = ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L49:
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r3 = r0.getChildCount()
            r6 = r1
        L50:
            if (r6 >= r3) goto L61
            android.view.View r7 = r0.getChildAt(r6)
            boolean r8 = r7 instanceof p428v0.d
            if (r8 == 0) goto L5e
            v0.d r7 = (p428v0.d) r7
            r0 = r7
            goto L6e
        L5e:
            int r6 = r6 + 1
            goto L50
        L61:
            v0.d r3 = new v0.d
            android.content.Context r6 = r0.getContext()
            r3.<init>(r6)
            r0.addView(r3)
            r0 = r3
        L6e:
            r11.f77097a0 = r0
            kotlin.jvm.internal.l.d(r0)
        L73:
            ee.h r3 = r0.f77107d
            java.lang.Object r6 = r3.f57256a
            java.util.LinkedHashMap r6 = (java.util.LinkedHashMap) r6
            java.lang.Object r6 = r6.get(r11)
            v0.f r6 = (p428v0.f) r6
            if (r6 == 0) goto L84
        L81:
            r1 = r6
            goto Lfa
        L84:
            java.util.ArrayList r6 = r0.f77106c
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.l.g(r6, r7)
            boolean r7 = r6.isEmpty()
            if (r7 == 0) goto L93
            r6 = 0
            goto L97
        L93:
            java.lang.Object r6 = r6.remove(r1)
        L97:
            v0.f r6 = (p428v0.f) r6
            java.lang.Object r7 = r3.f57257b
            java.util.LinkedHashMap r7 = (java.util.LinkedHashMap) r7
            java.lang.Object r3 = r3.f57256a
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            if (r6 != 0) goto Lf3
            int r6 = r0.f77108e
            java.util.ArrayList r8 = r0.f77105b
            int r9 = p042bi.o.s(r8)
            if (r6 <= r9) goto Lbd
            v0.f r6 = new v0.f
            android.content.Context r9 = r0.getContext()
            r6.<init>(r9)
            r0.addView(r6)
            r8.add(r6)
            goto Le4
        Lbd:
            int r6 = r0.f77108e
            java.lang.Object r6 = r8.get(r6)
            v0.f r6 = (p428v0.f) r6
            java.lang.Object r8 = r7.get(r6)
            v0.e r8 = (p428v0.e) r8
            if (r8 == 0) goto Le4
            r8.n1()
            java.lang.Object r9 = r3.get(r8)
            v0.f r9 = (p428v0.f) r9
            if (r9 == 0) goto Lde
            java.lang.Object r9 = r7.remove(r9)
            v0.e r9 = (p428v0.e) r9
        Lde:
            r3.remove(r8)
            r6.c()
        Le4:
            int r8 = r0.f77108e
            int r9 = r0.f77104a
            int r9 = r9 + (-1)
            if (r8 >= r9) goto Lf1
            int r8 = r8 + 1
            r0.f77108e = r8
            goto Lf3
        Lf1:
            r0.f77108e = r1
        Lf3:
            r3.put(r11, r6)
            r7.put(r6, r11)
            goto L81
        Lfa:
            int r6 = p347qi.a.b(r12)
            V0.C r12 = r11.f77120T
            long r7 = r12.a()
            oi.a<v0.b> r12 = r11.f77121U
            java.lang.Object r12 = r12.invoke()
            v0.b r12 = (p428v0.b) r12
            float r9 = r12.f77102d
            Sa.t r10 = new Sa.t
            r12 = 9
            r10.<init>(r11, r12)
            boolean r3 = r11.f77118M
            r1.b(r2, r3, r4, r6, r7, r9, r10)
            r11.f77098b0 = r1
            p291o1.C5583s.a(r11)
            return
        L120:
            boolean r0 = r12 instanceof Q.m.c
            if (r0 == 0) goto L132
            Q.m$c r12 = (Q.m.c) r12
            Q.m$b r12 = r12.f15578a
            v0.a r11 = (p428v0.a) r11
            v0.f r11 = r11.f77098b0
            if (r11 == 0) goto L143
            r11.d()
            return
        L132:
            boolean r0 = r12 instanceof Q.m.a
            if (r0 == 0) goto L143
            Q.m$a r12 = (Q.m.a) r12
            Q.m$b r12 = r12.f15576a
            v0.a r11 = (p428v0.a) r11
            v0.f r11 = r11.f77098b0
            if (r11 == 0) goto L143
            r11.d()
        L143:
            return
    }
}
