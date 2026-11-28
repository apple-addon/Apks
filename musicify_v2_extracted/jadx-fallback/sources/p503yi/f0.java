package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements p445vi.q, p503yi.A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85732d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ei.g0 f85733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yi.j0.a f85734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p503yi.g0 f85735c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85736a = null;

        static {
                uj.p0[] r0 = p426uj.p0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                uj.p0 r1 = p426uj.p0.INVARIANT     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                uj.p0 r1 = p426uj.p0.IN_VARIANCE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                uj.p0 r1 = p426uj.p0.OUT_VARIANCE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                yi.f0.a.f85736a = r0
                return
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<yi.f0> r1 = p503yi.f0.class
            java.lang.String r2 = "upperBounds"
            java.lang.String r3 = "getUpperBounds()Ljava/util/List;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r1.g(r0)
            r1 = 1
            vi.l[] r1 = new p445vi.l[r1]
            r1[r4] = r0
            p503yi.f0.f85732d = r1
            return
    }

    public f0(p503yi.g0 r4, Ei.g0 r5) {
            r3 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>()
            r3.f85733a = r5
            Ri.f r0 = new Ri.f
            r1 = 1
            r0.<init>(r3, r1)
            r1 = 0
            yi.j0$a r0 = p503yi.j0.a(r1, r0)
            r3.f85734b = r0
            if (r4 != 0) goto Lc0
            Ei.k r4 = r5.d()
            java.lang.String r5 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            boolean r0 = r4 instanceof Ei.InterfaceC1072e
            if (r0 == 0) goto L2d
            Ei.e r4 = (Ei.InterfaceC1072e) r4
            yi.y r4 = a(r4)
            goto L81
        L2d:
            boolean r0 = r4 instanceof Ei.InterfaceC1069b
            if (r0 == 0) goto Lac
            r0 = r4
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            Ei.k r0 = r0.d()
            kotlin.jvm.internal.l.f(r0, r5)
            boolean r5 = r0 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L46
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            yi.y r5 = a(r0)
            goto L76
        L46:
            boolean r5 = r4 instanceof p388sj.p
            if (r5 == 0) goto L4e
            r5 = r4
            sj.p r5 = (p388sj.p) r5
            goto L4f
        L4e:
            r5 = r1
        L4f:
            if (r5 == 0) goto L98
            sj.o r0 = r5.J()
            boolean r2 = r0 instanceof Wi.p
            if (r2 == 0) goto L5c
            Wi.p r0 = (Wi.p) r0
            goto L5d
        L5c:
            r0 = r1
        L5d:
            if (r0 == 0) goto L62
            Wi.u r0 = r0.f25135d
            goto L63
        L62:
            r0 = r1
        L63:
            boolean r2 = r0 instanceof Ji.f
            if (r2 == 0) goto L6a
            r1 = r0
            Ji.f r1 = (Ji.f) r1
        L6a:
            if (r1 == 0) goto L84
            java.lang.Class<?> r0 = r1.f9412a
            if (r0 == 0) goto L84
            vi.d r5 = p287ni.a.k(r0)
            yi.y r5 = (p503yi.C6951y) r5
        L76:
            L4.h r0 = new L4.h
            r0.<init>(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            java.lang.Object r4 = r4.D0(r0, r5)
        L81:
            yi.g0 r4 = (p503yi.g0) r4
            goto Lc0
        L84:
            yi.h0 r3 = new yi.h0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Container of deserialized member is not resolved: "
            r4.<init>(r0)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L98:
            yi.h0 r3 = new yi.h0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Non-class callable descriptor must be deserialized: "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
        Lac:
            yi.h0 r3 = new yi.h0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Unknown type parameter container: "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r3.<init>(r4)
            throw r3
        Lc0:
            r3.f85735c = r4
            return
    }

    public static p503yi.C6951y a(Ei.InterfaceC1072e r3) {
            java.lang.Class r0 = p503yi.p0.k(r3)
            if (r0 == 0) goto Lb
            vi.d r0 = p287ni.a.k(r0)
            goto Lc
        Lb:
            r0 = 0
        Lc:
            yi.y r0 = (p503yi.C6951y) r0
            if (r0 == 0) goto L11
            return r0
        L11:
            yi.h0 r0 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Type parameter container is not resolved: "
            r1.<init>(r2)
            Ei.k r3 = r3.d()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p503yi.f0
            if (r0 == 0) goto L20
            yi.f0 r3 = (p503yi.f0) r3
            yi.g0 r0 = r3.f85735c
            yi.g0 r1 = r2.f85735c
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L20
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = r3.getName()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L20
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    @Override // p503yi.A
    public final Ei.InterfaceC1075h getDescriptor() {
            r0 = this;
            Ei.g0 r0 = r0.f85733a
            return r0
    }

    @Override // p445vi.q
    public final java.lang.String getName() {
            r1 = this;
            Ei.g0 r1 = r1.f85733a
            dj.f r1 = r1.getName()
            java.lang.String r1 = r1.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p445vi.q
    public final java.util.List<p445vi.p> getUpperBounds() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p503yi.f0.f85732d
            r1 = 0
            r0 = r0[r1]
            yi.j0$a r2 = r2.f85734b
            java.lang.Object r2 = r2.invoke()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.util.List r2 = (java.util.List) r2
            return r2
    }

    public final int hashCode() {
            r1 = this;
            yi.g0 r0 = r1.f85735c
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.getName()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Ei.g0 r1 = r6.f85733a
            uj.p0 r1 = r1.B()
            int[] r2 = yi.f0.a.f85736a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == r4) goto L28
            if (r1 == r3) goto L25
            if (r1 != r2) goto L1f
            vi.s r1 = p445vi.s.OUT
            goto L2a
        L1f:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L25:
            vi.s r1 = p445vi.s.IN
            goto L2a
        L28:
            vi.s r1 = p445vi.s.INVARIANT
        L2a:
            int[] r5 = kotlin.jvm.internal.K.f62972a
            int r1 = r1.ordinal()
            r1 = r5[r1]
            if (r1 == r4) goto L4a
            if (r1 == r3) goto L44
            if (r1 != r2) goto L3e
            java.lang.String r1 = "out "
            r0.append(r1)
            goto L4c
        L3e:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L44:
            java.lang.String r1 = "in "
            r0.append(r1)
            goto L4c
        L4a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
        L4c:
            java.lang.String r6 = r6.getName()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            return r6
    }
}
