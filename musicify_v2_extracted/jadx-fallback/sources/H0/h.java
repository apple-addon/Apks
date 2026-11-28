package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p308oi.p, p308oi.q, p308oi.r, p308oi.s, p308oi.t, p308oi.u, p308oi.v, p308oi.w, p308oi.b, p308oi.c, p308oi.e, p308oi.f, p308oi.g, p308oi.h, p308oi.i, p308oi.j, p308oi.k, p308oi.m, p308oi.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object f5942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p506z0.Q0 f5943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.ArrayList f5944e;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a extends kotlin.jvm.internal.C5257a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r1, java.lang.Integer r2) {
                r0 = this;
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.f62973a
                H0.h r0 = (H0.h) r0
                r0.f(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public h(int r1, java.lang.Object r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f5940a = r1
            r0.f5941b = r3
            r0.f5942c = r2
            return
    }

    public final java.lang.Object a(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, p506z0.InterfaceC6988n r12, int r13) {
            r8 = this;
            int r0 = r8.f5940a
            z0.q r6 = r12.i(r0)
            r8.g(r6)
            boolean r0 = r6.O(r8)
            r2 = 3
            if (r0 == 0) goto L16
            r0 = 2
            int r0 = H0.i.a(r0, r2)
            goto L1b
        L16:
            r0 = 1
            int r0 = H0.i.a(r0, r2)
        L1b:
            r0 = r0 | r13
            java.lang.Object r2 = r8.f5942c
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r2, r3)
            r3 = 5
            kotlin.jvm.internal.J.d(r3, r2)
            oi.s r2 = (p308oi.s) r2
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r3 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r7 = r2.k(r3, r4, r5, r6, r7)
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L46
            H0.e r0 = new H0.e
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L46:
            return r7
    }

    public final java.lang.Object b(java.lang.Object r4, java.lang.Object r5, p506z0.InterfaceC6988n r6, int r7) {
            r3 = this;
            int r0 = r3.f5940a
            z0.q r6 = r6.i(r0)
            r3.g(r6)
            boolean r0 = r6.O(r3)
            r1 = 2
            if (r0 == 0) goto L15
            int r0 = H0.i.a(r1, r1)
            goto L1a
        L15:
            r0 = 1
            int r0 = H0.i.a(r0, r1)
        L1a:
            r0 = r0 | r7
            java.lang.Object r1 = r3.f5942c
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r1, r2)
            r2 = 4
            kotlin.jvm.internal.J.d(r2, r1)
            oi.r r1 = (p308oi.r) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r4, r5, r6, r0)
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L3d
            H0.d r1 = new H0.d
            r1.<init>(r3, r4, r5, r7)
            r6.f85921d = r1
        L3d:
            return r0
    }

    public final java.lang.Object c(java.lang.Object r4, p506z0.InterfaceC6988n r5, int r6) {
            r3 = this;
            int r0 = r3.f5940a
            z0.q r5 = r5.i(r0)
            r3.g(r5)
            boolean r0 = r5.O(r3)
            r1 = 1
            if (r0 == 0) goto L16
            r0 = 2
            int r0 = H0.i.a(r0, r1)
            goto L1a
        L16:
            int r0 = H0.i.a(r1, r1)
        L1a:
            r0 = r0 | r6
            java.lang.Object r1 = r3.f5942c
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r1, r2)
            r2 = 3
            kotlin.jvm.internal.J.d(r2, r1)
            oi.q r1 = (p308oi.q) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r4, r5, r0)
            z0.S0 r5 = r5.a0()
            if (r5 == 0) goto L3d
            H0.f r1 = new H0.f
            r1.<init>(r3, r4, r6)
            r5.f85921d = r1
        L3d:
            return r0
    }

    public final java.lang.Object d(java.lang.String r11, java.lang.Boolean r12, N.d r13, java.lang.Object r14, java.lang.Object r15, p506z0.InterfaceC6988n r16, int r17) {
            r10 = this;
            int r0 = r10.f5940a
            r2 = r16
            z0.q r8 = r2.i(r0)
            r10.g(r8)
            boolean r0 = r8.O(r10)
            r2 = 6
            if (r0 == 0) goto L18
            r0 = 2
            int r0 = H0.i.a(r0, r2)
            goto L1d
        L18:
            r0 = 1
            int r0 = H0.i.a(r0, r2)
        L1d:
            r0 = r17 | r0
            java.lang.Object r2 = r10.f5942c
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r2, r3)
            r3 = 8
            kotlin.jvm.internal.J.d(r3, r2)
            oi.v r2 = (p308oi.v) r2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            java.lang.Object r9 = r2.j(r3, r4, r5, r6, r7, r8, r9)
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L4f
            H0.g r0 = new H0.g
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f85921d = r0
        L4f:
            return r9
    }

    public final java.lang.Object f(p506z0.InterfaceC6988n r8, int r9) {
            r7 = this;
            int r0 = r7.f5940a
            z0.q r8 = r8.i(r0)
            r7.g(r8)
            boolean r0 = r8.O(r7)
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L16
            int r0 = H0.i.a(r1, r2)
            goto L1b
        L16:
            r0 = 1
            int r0 = H0.i.a(r0, r2)
        L1b:
            r9 = r9 | r0
            java.lang.Object r0 = r7.f5942c
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>"
            kotlin.jvm.internal.l.e(r0, r2)
            kotlin.jvm.internal.J.d(r1, r0)
            oi.p r0 = (p308oi.p) r0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Object r9 = r0.invoke(r8, r9)
            z0.S0 r8 = r8.a0()
            if (r8 == 0) goto L47
            H0.h$a r0 = new H0.h$a
            java.lang.String r5 = "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;"
            r6 = 8
            r1 = 2
            java.lang.Class<H0.h> r3 = H0.h.class
            java.lang.String r4 = "invoke"
            r2 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.f85921d = r0
        L47:
            return r9
    }

    public final void g(p506z0.InterfaceC6988n r4) {
            r3 = this;
            boolean r0 = r3.f5941b
            if (r0 == 0) goto L44
            z0.S0 r0 = r4.w()
            if (r0 == 0) goto L44
            r4.o(r0)
            z0.Q0 r4 = r3.f5943d
            boolean r4 = H0.i.d(r4, r0)
            if (r4 == 0) goto L18
            r3.f5943d = r0
            return
        L18:
            java.util.ArrayList r4 = r3.f5944e
            if (r4 != 0) goto L27
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f5944e = r4
            r4.add(r0)
            return
        L27:
            int r3 = r4.size()
            r1 = 0
        L2c:
            if (r1 >= r3) goto L41
            java.lang.Object r2 = r4.get(r1)
            z0.Q0 r2 = (p506z0.Q0) r2
            boolean r2 = H0.i.d(r2, r0)
            if (r2 == 0) goto L3e
            r4.set(r1, r0)
            return
        L3e:
            int r1 = r1 + 1
            goto L2c
        L41:
            r4.add(r0)
        L44:
            return
    }

    public final void h(p020ai.InterfaceC2826f r3) {
            r2 = this;
            java.lang.Object r0 = r2.f5942c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 != 0) goto L3b
            java.lang.Object r0 = r2.f5942c
            r1 = 0
            if (r0 != 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = r1
        L10:
            r2.f5942c = r3
            if (r0 != 0) goto L3b
            boolean r3 = r2.f5941b
            if (r3 == 0) goto L3b
            z0.Q0 r3 = r2.f5943d
            if (r3 == 0) goto L22
            r3.invalidate()
            r3 = 0
            r2.f5943d = r3
        L22:
            java.util.ArrayList r2 = r2.f5944e
            if (r2 == 0) goto L3b
            int r3 = r2.size()
        L2a:
            if (r1 >= r3) goto L38
            java.lang.Object r0 = r2.get(r1)
            z0.Q0 r0 = (p506z0.Q0) r0
            r0.invalidate()
            int r1 = r1 + 1
            goto L2a
        L38:
            r2.clear()
        L3b:
            return
    }

    @Override // p308oi.p
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.f(r1, r2)
            return r0
    }

    @Override // p308oi.q
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.Object r0 = r0.c(r1, r2, r3)
            return r0
    }

    @Override // p308oi.r
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r0 = r0.b(r1, r2, r3, r4)
            return r0
    }

    @Override // p308oi.v
    public final /* bridge */ /* synthetic */ java.lang.Object j(java.lang.String r1, java.lang.Boolean r2, N.d r3, java.lang.Object r4, java.lang.Object r5, p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
            r0 = this;
            int r7 = r7.intValue()
            java.lang.Object r0 = r0.d(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p308oi.s
    public final /* bridge */ /* synthetic */ java.lang.Object k(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r0 = this;
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            java.lang.Object r0 = r0.a(r1, r2, r3, r4, r5)
            return r0
    }
}
