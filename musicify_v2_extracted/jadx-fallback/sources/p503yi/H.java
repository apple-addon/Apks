package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends p503yi.AbstractC6943p<java.lang.Object> implements kotlin.jvm.internal.InterfaceC5265i<java.lang.Object>, p445vi.g<java.lang.Object>, p308oi.a, p308oi.l, p308oi.b, p308oi.c, p308oi.d, p308oi.e, p308oi.f, p308oi.g, p308oi.h, p308oi.i, p308oi.j, p308oi.k, p308oi.p, p308oi.m, p308oi.n, p308oi.o, p308oi.q, p308oi.r, p308oi.s, p308oi.t, p308oi.u, p308oi.v, p308oi.w {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85655y = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p503yi.E f85656g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f85657h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Object f85658j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final yi.j0.a f85659k;
    public final java.lang.Object l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.Object f85660x;

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<yi.H> r1 = p503yi.H.class
            java.lang.String r2 = "descriptor"
            java.lang.String r3 = "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            p503yi.H.f85655y = r1
            return
    }

    public H(p503yi.E r8, Ei.InterfaceC1088v r9) {
            r7 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r9, r0)
            dj.f r0 = r9.getName()
            java.lang.String r3 = r0.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            yi.j r0 = p503yi.n0.c(r9)
            java.lang.String r4 = r0.a()
            java.lang.Object r6 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            r1 = r7
            r2 = r8
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public H(p503yi.E r1, java.lang.String r2, java.lang.String r3, Ei.InterfaceC1088v r4, java.lang.Object r5) {
            r0 = this;
            r0.<init>()
            r0.f85656g = r1
            r0.f85657h = r3
            r0.f85658j = r5
            yi.F r1 = new yi.F
            r1.<init>(r0, r2)
            yi.j0$a r1 = p503yi.j0.a(r4, r1)
            r0.f85659k = r1
            ai.m r1 = p020ai.m.PUBLICATION
            yi.G r2 = new yi.G
            r2.<init>(r0)
            ai.k r2 = p020ai.l.a(r1, r2)
            r0.l = r2
            uj.b0 r2 = new uj.b0
            r3 = 1
            r2.<init>(r0, r3)
            ai.k r1 = p020ai.l.a(r1, r2)
            r0.f85660x = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            yi.H r4 = p503yi.p0.b(r4)
            r0 = 0
            if (r4 != 0) goto L8
            return r0
        L8:
            yi.E r1 = r3.f85656g
            yi.E r2 = r4.f85656g
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L36
            java.lang.String r1 = r3.getName()
            java.lang.String r2 = r4.getName()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L36
            java.lang.String r1 = r3.f85657h
            java.lang.String r2 = r4.f85657h
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L36
            java.lang.Object r3 = r3.f85658j
            java.lang.Object r4 = r4.f85658j
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L36
            r3 = 1
            return r3
        L36:
            return r0
    }

    @Override // kotlin.jvm.internal.InterfaceC5265i
    public final int getArity() {
            r0 = this;
            zi.h r0 = r0.n()
            int r0 = Gj.r.f(r0)
            return r0
    }

    @Override // p445vi.c
    public final java.lang.String getName() {
            r1 = this;
            Ei.v r1 = r1.x()
            dj.f r1 = r1.getName()
            java.lang.String r1 = r1.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final int hashCode() {
            r2 = this;
            yi.E r0 = r2.f85656g
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.getName()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r2 = r2.f85657h
            int r2 = r2.hashCode()
            int r2 = r2 + r1
            return r2
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object r1 = r1.call(r0)
            return r1
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p308oi.r
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4) {
            r0 = this;
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p445vi.g
    public final boolean isExternal() {
            r0 = this;
            Ei.v r0 = r0.x()
            boolean r0 = r0.isExternal()
            return r0
    }

    @Override // p445vi.g
    public final boolean isInfix() {
            r0 = this;
            Ei.v r0 = r0.x()
            boolean r0 = r0.isInfix()
            return r0
    }

    @Override // p445vi.g
    public final boolean isInline() {
            r0 = this;
            Ei.v r0 = r0.x()
            boolean r0 = r0.isInline()
            return r0
    }

    @Override // p445vi.g
    public final boolean isOperator() {
            r0 = this;
            Ei.v r0 = r0.x()
            boolean r0 = r0.isOperator()
            return r0
    }

    @Override // p445vi.c
    public final boolean isSuspend() {
            r0 = this;
            Ei.v r0 = r0.x()
            boolean r0 = r0.isSuspend()
            return r0
    }

    @Override // p308oi.v
    public final java.lang.Object j(java.lang.String r9, java.lang.Boolean r10, N.d r11, java.lang.Object r12, java.lang.Object r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r8 = this;
            O0.i$a r0 = O0.i.a.f14365a
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            java.lang.Object[] r9 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
            java.lang.Object r8 = r8.call(r9)
            return r8
    }

    @Override // p308oi.s
    public final java.lang.Object k(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r0 = this;
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2, r3, r4, r5}
            java.lang.Object r0 = r0.call(r1)
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final p523zi.h<?> n() {
            r0 = this;
            java.lang.Object r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            zi.h r0 = (p523zi.h) r0
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final p503yi.E o() {
            r0 = this;
            yi.E r0 = r0.f85656g
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final p523zi.h<?> p() {
            r0 = this;
            java.lang.Object r0 = r0.f85660x
            java.lang.Object r0 = r0.getValue()
            zi.h r0 = (p523zi.h) r0
            return r0
    }

    @Override // p503yi.AbstractC6943p
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1069b r() {
            r0 = this;
            Ei.v r0 = r0.x()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            fj.q r0 = p503yi.m0.f85768a
            Ei.v r1 = r1.x()
            java.lang.String r1 = p503yi.m0.b(r1)
            return r1
    }

    @Override // p503yi.AbstractC6943p
    public final boolean u() {
            r1 = this;
            java.lang.Object r1 = r1.f85658j
            java.lang.Object r0 = kotlin.jvm.internal.AbstractC5259c.NO_RECEIVER
            if (r1 == r0) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    public final p523zi.i<java.lang.reflect.Constructor<?>> v(java.lang.reflect.Constructor<?> r7, Ei.InterfaceC1088v r8, boolean r9) {
            r6 = this;
            java.lang.Object r0 = r6.f85658j
            java.lang.String r1 = "getGenericParameterTypes(...)"
            java.lang.String r2 = "getDeclaringClass(...)"
            java.lang.String r3 = "constructor"
            r4 = 0
            if (r9 != 0) goto Lb3
            boolean r9 = r8 instanceof Ei.InterfaceC1071d
            if (r9 == 0) goto L12
            Ei.d r8 = (Ei.InterfaceC1071d) r8
            goto L13
        L12:
            r8 = r4
        L13:
            if (r8 != 0) goto L17
            goto Lb3
        L17:
            Ei.r r9 = r8.getVisibility()
            boolean r9 = Ei.C1084q.e(r9)
            if (r9 == 0) goto L23
            goto Lb3
        L23:
            Ei.e r9 = r8.b0()
            java.lang.String r5 = "getConstructedClass(...)"
            kotlin.jvm.internal.l.f(r9, r5)
            boolean r9 = p151gj.j.f(r9)
            if (r9 == 0) goto L34
            goto Lb3
        L34:
            Ei.e r9 = r8.b0()
            boolean r9 = p151gj.h.q(r9)
            if (r9 == 0) goto L40
            goto Lb3
        L40:
            java.util.List r8 = r8.g()
            java.lang.String r9 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r9 = r8 instanceof java.util.Collection
            if (r9 == 0) goto L59
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L59
            goto Lb3
        L59:
            java.util.Iterator r8 = r8.iterator()
        L5d:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto Lb3
            java.lang.Object r9 = r8.next()
            Ei.n0 r9 = (Ei.n0) r9
            uj.z r9 = r9.getType()
            java.lang.String r5 = "getType(...)"
            kotlin.jvm.internal.l.f(r9, r5)
            boolean r9 = M5.C1643c.f(r9)
            if (r9 == 0) goto L5d
            boolean r8 = r6.u()
            if (r8 == 0) goto L8c
            zi.i$a r8 = new zi.i$a
            Ei.v r6 = r6.x()
            java.lang.Object r6 = Fd.d.c(r0, r6)
            r8.<init>(r7, r6)
            return r8
        L8c:
            zi.i$b r6 = new zi.i$b
            kotlin.jvm.internal.l.g(r7, r3)
            java.lang.Class r8 = r7.getDeclaringClass()
            kotlin.jvm.internal.l.f(r8, r2)
            java.lang.reflect.Type[] r9 = r7.getGenericParameterTypes()
            kotlin.jvm.internal.l.f(r9, r1)
            int r0 = r9.length
            r1 = 0
            r2 = 1
            if (r0 > r2) goto La7
            java.lang.reflect.Type[] r9 = new java.lang.reflect.Type[r1]
            goto Lad
        La7:
            int r0 = r9.length
            int r0 = r0 - r2
            java.lang.Object[] r9 = p242la.C5335f0.n(r9, r1, r0)
        Lad:
            java.lang.reflect.Type[] r9 = (java.lang.reflect.Type[]) r9
            r6.<init>(r7, r8, r4, r9)
            return r6
        Lb3:
            boolean r8 = r6.u()
            if (r8 == 0) goto Lc7
            zi.i$c r8 = new zi.i$c
            Ei.v r6 = r6.x()
            java.lang.Object r6 = Fd.d.c(r0, r6)
            r8.<init>(r7, r6)
            return r8
        Lc7:
            zi.i$d r6 = new zi.i$d
            kotlin.jvm.internal.l.g(r7, r3)
            java.lang.Class r8 = r7.getDeclaringClass()
            kotlin.jvm.internal.l.f(r8, r2)
            java.lang.Class r9 = r7.getDeclaringClass()
            java.lang.Class r0 = r9.getDeclaringClass()
            if (r0 == 0) goto Le8
            int r9 = r9.getModifiers()
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)
            if (r9 != 0) goto Le8
            r4 = r0
        Le8:
            java.lang.reflect.Type[] r9 = r7.getGenericParameterTypes()
            kotlin.jvm.internal.l.f(r9, r1)
            r6.<init>(r7, r8, r4, r9)
            return r6
    }

    public final zi.i.g w(java.lang.reflect.Method r6, boolean r7) {
            r5 = this;
            boolean r0 = r5.u()
            if (r0 == 0) goto L45
            zi.i$g$c r0 = new zi.i$g$c
            Ei.v r1 = r5.x()
            Ei.X r1 = r1.L()
            java.lang.Object r2 = r5.f85658j
            if (r1 == 0) goto L39
            uj.z r1 = r1.getType()
            if (r1 == 0) goto L39
            boolean r1 = p151gj.j.c(r1)
            r3 = 1
            if (r1 != r3) goto L39
            java.lang.Class[] r1 = r6.getParameterTypes()
            java.lang.String r4 = "getParameterTypes(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            java.lang.Object r1 = p042bi.n.S(r1)
            java.lang.Class r1 = (java.lang.Class) r1
            if (r1 == 0) goto L39
            boolean r1 = r1.isInterface()
            if (r1 != r3) goto L39
            goto L41
        L39:
            Ei.v r5 = r5.x()
            java.lang.Object r2 = Fd.d.c(r2, r5)
        L41:
            r0.<init>(r6, r7, r2)
            return r0
        L45:
            zi.i$g$g r5 = new zi.i$g$g
            r5.<init>(r6)
            return r5
    }

    public final Ei.InterfaceC1088v x() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p503yi.H.f85655y
            r1 = 0
            r0 = r0[r1]
            yi.j0$a r2 = r2.f85659k
            java.lang.Object r2 = r2.invoke()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            Ei.v r2 = (Ei.InterfaceC1088v) r2
            return r2
    }
}
