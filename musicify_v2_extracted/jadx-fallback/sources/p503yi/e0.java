package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements kotlin.jvm.internal.m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f85725e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p426uj.AbstractC6333z f85726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yi.j0.a<java.lang.reflect.Type> f85727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yi.j0.a f85728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final yi.j0.a f85729d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85730a = null;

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
                yi.e0.a.f85730a = r0
                return
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<yi.e0> r1 = p503yi.e0.class
            java.lang.String r2 = "classifier"
            java.lang.String r3 = "getClassifier()Lkotlin/reflect/KClassifier;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "arguments"
            java.lang.String r5 = "getArguments()Ljava/util/List;"
            vi.n r1 = H4.a.c(r1, r3, r5, r4, r2)
            r2 = 2
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r1
            p503yi.e0.f85725e = r2
            return
    }

    public e0(p426uj.AbstractC6333z r3, p308oi.a<? extends java.lang.reflect.Type> r4) {
            r2 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f85726a = r3
            boolean r3 = r4 instanceof yi.j0.a
            r0 = 0
            if (r3 == 0) goto L13
            r3 = r4
            yi.j0$a r3 = (yi.j0.a) r3
            goto L14
        L13:
            r3 = r0
        L14:
            if (r3 != 0) goto L1e
            if (r4 == 0) goto L1d
            yi.j0$a r3 = p503yi.j0.a(r0, r4)
            goto L1e
        L1d:
            r3 = r0
        L1e:
            r2.f85727b = r3
            sj.g r3 = new sj.g
            r1 = 1
            r3.<init>(r2, r1)
            yi.j0$a r3 = p503yi.j0.a(r0, r3)
            r2.f85728c = r3
            yi.c0 r3 = new yi.c0
            r3.<init>(r2, r4)
            yi.j0$a r3 = p503yi.j0.a(r0, r3)
            r2.f85729d = r3
            return
    }

    @Override // p445vi.p
    public final p445vi.e a() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p503yi.e0.f85725e
            r1 = 0
            r0 = r0[r1]
            yi.j0$a r2 = r2.f85728c
            java.lang.Object r2 = r2.invoke()
            vi.e r2 = (p445vi.e) r2
            return r2
    }

    @Override // kotlin.jvm.internal.m
    public final java.lang.reflect.Type b() {
            r0 = this;
            yi.j0$a<java.lang.reflect.Type> r0 = r0.f85727b
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r0.invoke()
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
            return r0
        Lb:
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p503yi.e0
            if (r0 == 0) goto L2e
            yi.e0 r3 = (p503yi.e0) r3
            uj.z r0 = r3.f85726a
            uj.z r1 = r2.f85726a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L2e
            vi.e r0 = r2.a()
            vi.e r1 = r3.a()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2e
            java.util.List r2 = r2.getArguments()
            java.util.List r3 = r3.getArguments()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2e
            r2 = 1
            return r2
        L2e:
            r2 = 0
            return r2
    }

    public final p445vi.e g(p426uj.AbstractC6333z r4) {
            r3 = this;
            uj.Y r0 = r4.n0()
            Ei.h r0 = r0.d()
            boolean r1 = r0 instanceof Ei.InterfaceC1072e
            r2 = 0
            if (r1 == 0) goto L85
            Ei.e r0 = (Ei.InterfaceC1072e) r0
            java.lang.Class r0 = p503yi.p0.k(r0)
            if (r0 != 0) goto L17
            goto L95
        L17:
            boolean r1 = r0.isArray()
            if (r1 == 0) goto L67
            java.util.List r4 = r4.y()
            java.lang.Object r4 = p042bi.v.B0(r4)
            uj.d0 r4 = (p426uj.d0) r4
            if (r4 == 0) goto L61
            uj.z r4 = r4.getType()
            if (r4 != 0) goto L30
            goto L61
        L30:
            vi.e r4 = r3.g(r4)
            if (r4 == 0) goto L4d
            yi.y r3 = new yi.y
            vi.d r4 = Gj.p.f(r4)
            java.lang.Class r4 = p287ni.a.h(r4)
            r0 = 0
            java.lang.Object r4 = java.lang.reflect.Array.newInstance(r4, r0)
            java.lang.Class r4 = r4.getClass()
            r3.<init>(r4)
            return r3
        L4d:
            yi.h0 r4 = new yi.h0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot determine classifier for array element type: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
        L61:
            yi.y r3 = new yi.y
            r3.<init>(r0)
            return r3
        L67:
            boolean r3 = p426uj.m0.e(r4)
            if (r3 != 0) goto L7f
            yi.y r3 = new yi.y
            java.util.Map<java.lang.Class<? extends java.lang.Object>, java.lang.Class<? extends java.lang.Object>> r4 = Ki.C1633f.f11241b
            java.lang.Object r4 = r4.get(r0)
            java.lang.Class r4 = (java.lang.Class) r4
            if (r4 != 0) goto L7a
            goto L7b
        L7a:
            r0 = r4
        L7b:
            r3.<init>(r0)
            return r3
        L7f:
            yi.y r3 = new yi.y
            r3.<init>(r0)
            return r3
        L85:
            boolean r3 = r0 instanceof Ei.g0
            if (r3 == 0) goto L91
            yi.f0 r3 = new yi.f0
            Ei.g0 r0 = (Ei.g0) r0
            r3.<init>(r2, r0)
            return r3
        L91:
            boolean r3 = r0 instanceof Ei.f0
            if (r3 != 0) goto L96
        L95:
            return r2
        L96:
            ai.o r3 = new ai.o
            java.lang.String r4 = "An operation is not implemented: Type alias classifiers are not yet supported"
            r3.<init>(r4)
            throw r3
    }

    @Override // p445vi.p
    public final java.util.List<p445vi.r> getArguments() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = p503yi.e0.f85725e
            r1 = 1
            r0 = r0[r1]
            yi.j0$a r2 = r2.f85729d
            java.lang.Object r2 = r2.invoke()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.util.List r2 = (java.util.List) r2
            return r2
    }

    public final int hashCode() {
            r2 = this;
            uj.z r0 = r2.f85726a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            vi.e r1 = r2.a()
            if (r1 == 0) goto L13
            int r1 = r1.hashCode()
            goto L14
        L13:
            r1 = 0
        L14:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.List r2 = r2.getArguments()
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r1 = this;
            fj.q r0 = p503yi.m0.f85768a
            uj.z r1 = r1.f85726a
            java.lang.String r1 = p503yi.m0.d(r1)
            return r1
    }
}
