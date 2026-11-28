package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s extends p303od.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Class<? extends java.lang.annotation.Annotation>[] f76818c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Class<? extends java.lang.annotation.Annotation>[] f76819d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p402td.a f76820e = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient Bd.j<java.lang.Class<?>, java.lang.Boolean> f76821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f76822b;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76823a = null;

        static {
                pd.e$a[] r0 = pd.e.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ud.s.a.f76823a = r0
                pd.e$a r1 = pd.e.a.ALWAYS     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = ud.s.a.f76823a     // Catch: java.lang.NoSuchFieldError -> L1d
                pd.e$a r1 = pd.e.a.NON_NULL     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = ud.s.a.f76823a     // Catch: java.lang.NoSuchFieldError -> L28
                pd.e$a r1 = pd.e.a.NON_DEFAULT     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = ud.s.a.f76823a     // Catch: java.lang.NoSuchFieldError -> L33
                pd.e$a r1 = pd.e.a.NON_EMPTY     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = ud.s.a.f76823a     // Catch: java.lang.NoSuchFieldError -> L3e
                pd.e$a r1 = pd.e.a.DEFAULT_INCLUSION     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                return
        }
    }

    static {
            java.lang.Class<hd.f> r6 = p164hd.InterfaceC5012f.class
            java.lang.Class<hd.q> r7 = p164hd.q.class
            java.lang.Class<pd.e> r0 = p323pd.e.class
            java.lang.Class<hd.E> r1 = p164hd.E.class
            java.lang.Class<hd.i> r2 = p164hd.InterfaceC5015i.class
            java.lang.Class<hd.A> r3 = p164hd.A.class
            java.lang.Class<hd.v> r4 = p164hd.v.class
            java.lang.Class<hd.C> r5 = p164hd.C.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2, r3, r4, r5, r6, r7}
            p422ud.s.f76818c = r0
            java.lang.Class<hd.q> r7 = p164hd.q.class
            java.lang.Class<hd.r> r8 = p164hd.r.class
            java.lang.Class<pd.c> r1 = p323pd.c.class
            java.lang.Class<hd.E> r2 = p164hd.E.class
            java.lang.Class<hd.i> r3 = p164hd.InterfaceC5015i.class
            java.lang.Class<hd.A> r4 = p164hd.A.class
            java.lang.Class<hd.C> r5 = p164hd.C.class
            java.lang.Class<hd.f> r6 = p164hd.InterfaceC5012f.class
            java.lang.Class[] r0 = new java.lang.Class[]{r1, r2, r3, r4, r5, r6, r7, r8}
            p422ud.s.f76819d = r0
            td.a r0 = p402td.a.f76243a     // Catch: java.lang.Throwable -> L2f
            goto L30
        L2f:
            r0 = 0
        L30:
            p422ud.s.f76820e = r0
            return
    }

    public static p440vd.c c0(p342qd.f r3, p082de.AbstractC4927f r4, p303od.g r5) {
            java.lang.Class<hd.A> r5 = p164hd.A.class
            java.lang.annotation.Annotation r5 = r4.P0(r5)
            hd.A r5 = (p164hd.A) r5
            java.lang.Class<pd.g> r0 = p323pd.g.class
            java.lang.annotation.Annotation r0 = r4.P0(r0)
            pd.g r0 = (p323pd.g) r0
            r1 = 0
            if (r0 == 0) goto L2a
            if (r5 != 0) goto L16
            goto L2c
        L16:
            java.lang.Class r0 = r0.value()
            r3.e()
            od.n r2 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r2 = r3.g(r2)
            java.lang.Object r0 = Bd.g.e(r0, r2)
            vd.c r0 = (p440vd.c) r0
            goto L54
        L2a:
            if (r5 != 0) goto L2d
        L2c:
            return r1
        L2d:
            hd.A$b r0 = r5.use()
            hd.A$b r2 = hd.A.b.NONE
            if (r0 != r2) goto L4f
            wd.i r3 = new wd.i
            r3.<init>()
            if (r2 == 0) goto L47
            r3.f82311a = r2
            r3.f82314d = r1
            java.lang.String r4 = r2.a()
            r3.f82313c = r4
            return r3
        L47:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "idType cannot be null"
            r3.<init>(r4)
            throw r3
        L4f:
            wd.i r0 = new wd.i
            r0.<init>()
        L54:
            java.lang.Class<pd.f> r2 = p323pd.f.class
            java.lang.annotation.Annotation r2 = r4.P0(r2)
            pd.f r2 = (p323pd.f) r2
            if (r2 != 0) goto L5f
            goto L73
        L5f:
            java.lang.Class r1 = r2.value()
            r3.e()
            od.n r2 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r3 = r3.g(r2)
            java.lang.Object r3 = Bd.g.e(r1, r3)
            r1 = r3
            vd.b r1 = (p440vd.b) r1
        L73:
            hd.A$b r3 = r5.use()
            wd.i r3 = r0.b(r3, r1)
            hd.A$a r0 = r5.include()
            hd.A$a r1 = hd.A.a.EXTERNAL_PROPERTY
            if (r0 != r1) goto L89
            boolean r4 = r4 instanceof p422ud.C6303a
            if (r4 == 0) goto L89
            hd.A$a r0 = hd.A.a.PROPERTY
        L89:
            if (r0 == 0) goto Lb1
            r3.f82312b = r0
            java.lang.String r4 = r5.property()
            if (r4 == 0) goto L99
            int r0 = r4.length()
            if (r0 != 0) goto L9f
        L99:
            hd.A$b r4 = r3.f82311a
            java.lang.String r4 = r4.a()
        L9f:
            r3.f82313c = r4
            java.lang.Class r4 = r5.defaultImpl()
            java.lang.Class<hd.A$c> r0 = hd.A.c.class
            if (r4 == r0) goto Lad
            boolean r4 = r4.isAnnotation()
        Lad:
            r5.visible()
            return r3
        Lb1:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "includeAs cannot be null"
            r3.<init>(r4)
            throw r3
    }

    public static boolean d0(java.lang.Class r1, java.lang.Class r2) {
            boolean r0 = r1.isPrimitive()
            if (r0 == 0) goto Ld
            java.lang.Class r2 = Bd.g.p(r2)
            if (r1 != r2) goto L1b
            goto L19
        Ld:
            boolean r0 = r2.isPrimitive()
            if (r0 == 0) goto L1b
            java.lang.Class r1 = Bd.g.p(r1)
            if (r2 != r1) goto L1b
        L19:
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    @Override // p303od.a
    public final p440vd.c<?> A(p342qd.f<?> r1, p422ud.g r2, p303od.g r3) {
            r0 = this;
            boolean r0 = r3.x1()
            if (r0 != 0) goto L12
            boolean r0 = r3.Y0()
            if (r0 == 0) goto Ld
            goto L12
        Ld:
            vd.c r0 = c0(r1, r2, r3)
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final p303od.a.C0790a B(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.q> r0 = p164hd.q.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.q r0 = (p164hd.q) r0
            if (r0 == 0) goto L15
            r0.value()
            od.a$a r0 = new od.a$a
            od.a$a$a r1 = p303od.a.C0790a.EnumC0791a.MANAGED_REFERENCE
            r0.<init>(r1)
            return r0
        L15:
            java.lang.Class<hd.f> r0 = p164hd.InterfaceC5012f.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.f r0 = (p164hd.InterfaceC5012f) r0
            if (r0 == 0) goto L2a
            r0.value()
            od.a$a r0 = new od.a$a
            od.a$a$a r1 = p303od.a.C0790a.EnumC0791a.BACK_REFERENCE
            r0.<init>(r1)
            return r0
        L2a:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final p303od.r C(p422ud.C6303a r3) {
            r2 = this;
            Bd.a r2 = r3.f76744k
            java.lang.Class<hd.w> r3 = p164hd.w.class
            java.lang.annotation.Annotation r2 = r2.a(r3)
            hd.w r2 = (p164hd.w) r2
            r3 = 0
            if (r2 != 0) goto Le
            return r3
        Le:
            java.lang.String r0 = r2.namespace()
            if (r0 == 0) goto L1b
            int r1 = r0.length()
            if (r1 != 0) goto L1b
            goto L1c
        L1b:
            r3 = r0
        L1c:
            java.lang.String r2 = r2.value()
            od.r r2 = p303od.r.b(r2, r3)
            return r2
    }

    @Override // p303od.a
    public final java.lang.Object D(p422ud.g r2) {
            r1 = this;
            java.lang.Class<pd.e> r1 = p323pd.e.class
            java.lang.annotation.Annotation r1 = r2.P0(r1)
            pd.e r1 = (p323pd.e) r1
            r2 = 0
            if (r1 != 0) goto Lc
            return r2
        Lc:
            java.lang.Class r1 = r1.contentConverter()
            if (r1 == 0) goto L18
            boolean r0 = Bd.g.l(r1)
            if (r0 == 0) goto L19
        L18:
            r1 = r2
        L19:
            if (r1 == 0) goto L21
            java.lang.Class<Bd.h$a> r0 = Bd.h.a.class
            if (r1 != r0) goto L20
            goto L21
        L20:
            return r1
        L21:
            return r2
    }

    @Override // p303od.a
    public final java.lang.Object E(p082de.AbstractC4927f r2) {
            r1 = this;
            java.lang.Class<pd.e> r1 = p323pd.e.class
            java.lang.annotation.Annotation r1 = r2.P0(r1)
            pd.e r1 = (p323pd.e) r1
            r2 = 0
            if (r1 != 0) goto Lc
            return r2
        Lc:
            java.lang.Class r1 = r1.converter()
            if (r1 == 0) goto L18
            boolean r0 = Bd.g.l(r1)
            if (r0 == 0) goto L19
        L18:
            r1 = r2
        L19:
            if (r1 == 0) goto L21
            java.lang.Class<Bd.h$a> r0 = Bd.h.a.class
            if (r1 != r0) goto L20
            goto L21
        L20:
            return r1
        L21:
            return r2
    }

    @Override // p303od.a
    public final java.lang.String[] F(p422ud.C6303a r1) {
            r0 = this;
            Bd.a r0 = r1.f76744k
            java.lang.Class<hd.u> r1 = p164hd.u.class
            java.lang.annotation.Annotation r0 = r0.a(r1)
            hd.u r0 = (p164hd.u) r0
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            java.lang.String[] r0 = r0.value()
            return r0
    }

    @Override // p303od.a
    public final java.lang.Boolean G(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<hd.u> r0 = p164hd.u.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.u r0 = (p164hd.u) r0
            if (r0 == 0) goto L13
            boolean r0 = r0.alphabetic()
            if (r0 == 0) goto L13
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final pd.e.b H(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<pd.e> r0 = p323pd.e.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            pd.e r0 = (p323pd.e) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            pd.e$b r0 = r0.typing()
            return r0
    }

    @Override // p303od.a
    public final java.lang.Object I(p082de.AbstractC4927f r2) {
            r1 = this;
            java.lang.Class<pd.e> r1 = p323pd.e.class
            java.lang.annotation.Annotation r1 = r2.P0(r1)
            pd.e r1 = (p323pd.e) r1
            if (r1 == 0) goto L13
            java.lang.Class r1 = r1.using()
            java.lang.Class<od.l$a> r0 = od.l.a.class
            if (r1 == r0) goto L13
            return r1
        L13:
            java.lang.Class<hd.v> r1 = p164hd.v.class
            java.lang.annotation.Annotation r1 = r2.P0(r1)
            hd.v r1 = (p164hd.v) r1
            if (r1 == 0) goto L2e
            boolean r1 = r1.value()
            if (r1 == 0) goto L2e
            java.lang.Class r1 = r2.T0()
            zd.F r2 = new zd.F
            r0 = 0
            r2.<init>(r0, r1)
            return r2
        L2e:
            r1 = 0
            return r1
    }

    @Override // p303od.a
    public final hd.x.a J(p422ud.g r3) {
            r2 = this;
            java.lang.Class<hd.x> r2 = p164hd.x.class
            java.lang.annotation.Annotation r2 = r3.P0(r2)
            hd.x r2 = (p164hd.x) r2
            hd.x$a r3 = hd.x.a.f59221c
            if (r2 != 0) goto Ld
            return r3
        Ld:
            hd.F r0 = r2.nulls()
            hd.F r2 = r2.contentNulls()
            if (r0 != 0) goto L19
            hd.F r0 = p164hd.F.DEFAULT
        L19:
            if (r2 != 0) goto L1d
            hd.F r2 = p164hd.F.DEFAULT
        L1d:
            hd.F r1 = p164hd.F.DEFAULT
            if (r0 != r1) goto L24
            if (r2 != r1) goto L24
            return r3
        L24:
            hd.x$a r3 = new hd.x$a
            r3.<init>(r0, r2)
            return r3
    }

    @Override // p303od.a
    public final java.util.List<p440vd.a> K(p082de.AbstractC4927f r6) {
            r5 = this;
            java.lang.Class<hd.y> r5 = p164hd.y.class
            java.lang.annotation.Annotation r5 = r6.P0(r5)
            hd.y r5 = (p164hd.y) r5
            if (r5 != 0) goto Lc
            r5 = 0
            return r5
        Lc:
            hd.y$a[] r5 = r5.value()
            java.util.ArrayList r6 = new java.util.ArrayList
            int r0 = r5.length
            r6.<init>(r0)
            int r0 = r5.length
            r1 = 0
        L18:
            if (r1 >= r0) goto L2f
            r2 = r5[r1]
            vd.a r3 = new vd.a
            java.lang.Class r4 = r2.value()
            java.lang.String r2 = r2.name()
            r3.<init>(r4, r2)
            r6.add(r3)
            int r1 = r1 + 1
            goto L18
        L2f:
            return r6
    }

    @Override // p303od.a
    public final java.lang.String L(p422ud.C6303a r1) {
            r0 = this;
            Bd.a r0 = r1.f76744k
            java.lang.Class<hd.B> r1 = p164hd.B.class
            java.lang.annotation.Annotation r0 = r0.a(r1)
            hd.B r0 = (p164hd.B) r0
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            java.lang.String r0 = r0.value()
            return r0
    }

    @Override // p303od.a
    public final p440vd.c M(p303od.g r1, p303od.u r2, p422ud.C6303a r3) {
            r0 = this;
            vd.c r0 = c0(r2, r3, r1)
            return r0
    }

    @Override // p303od.a
    public final Bd.n N(p422ud.g r5) {
            r4 = this;
            java.lang.Class<hd.C> r4 = p164hd.C.class
            java.lang.annotation.Annotation r4 = r5.P0(r4)
            hd.C r4 = (p164hd.C) r4
            if (r4 == 0) goto L4a
            boolean r5 = r4.enabled()
            if (r5 != 0) goto L11
            goto L4a
        L11:
            java.lang.String r5 = r4.prefix()
            java.lang.String r4 = r4.suffix()
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L25
            int r2 = r5.length()
            if (r2 <= 0) goto L25
            r2 = r1
            goto L26
        L25:
            r2 = r0
        L26:
            if (r4 == 0) goto L2f
            int r3 = r4.length()
            if (r3 <= 0) goto L2f
            r0 = r1
        L2f:
            if (r2 == 0) goto L3f
            if (r0 == 0) goto L39
            Bd.k r0 = new Bd.k
            r0.<init>(r5, r4)
            return r0
        L39:
            Bd.l r4 = new Bd.l
            r4.<init>(r5)
            return r4
        L3f:
            if (r0 == 0) goto L47
            Bd.m r5 = new Bd.m
            r5.<init>(r4)
            return r5
        L47:
            Bd.n$b r4 = Bd.n.f1263a
            return r4
        L4a:
            r4 = 0
            return r4
    }

    @Override // p303od.a
    public final java.lang.Class<?>[] O(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<hd.E> r0 = p164hd.E.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.E r0 = (p164hd.E) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            java.lang.Class[] r0 = r0.value()
            return r0
    }

    @Override // p303od.a
    public final java.lang.Boolean P(p422ud.h r1) {
            r0 = this;
            java.lang.Class<hd.c> r0 = p164hd.InterfaceC5009c.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.c r0 = (p164hd.InterfaceC5009c) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            boolean r0 = r0.enabled()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p303od.a
    @java.lang.Deprecated
    public final boolean Q(p422ud.h r1) {
            r0 = this;
            java.lang.Class<hd.c> r0 = p164hd.InterfaceC5009c.class
            boolean r0 = r1.l1(r0)
            return r0
    }

    @Override // p303od.a
    public final java.lang.Boolean R(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.d> r0 = p164hd.InterfaceC5010d.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.d r0 = (p164hd.InterfaceC5010d) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            boolean r0 = r0.enabled()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p303od.a
    public final java.lang.Boolean S(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.D> r0 = p164hd.D.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.D r0 = (p164hd.D) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            boolean r0 = r0.value()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p303od.a
    @java.lang.Deprecated
    public final boolean T(p422ud.h r1) {
            r0 = this;
            java.lang.Class<hd.D> r0 = p164hd.D.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.D r0 = (p164hd.D) r0
            if (r0 == 0) goto L12
            boolean r0 = r0.value()
            if (r0 == 0) goto L12
            r0 = 1
            return r0
        L12:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    @java.lang.Deprecated
    public final boolean U(p082de.AbstractC4927f r2) {
            r1 = this;
            java.lang.Class<hd.g> r0 = p164hd.InterfaceC5013g.class
            java.lang.annotation.Annotation r0 = r2.P0(r0)
            hd.g r0 = (p164hd.InterfaceC5013g) r0
            if (r0 == 0) goto L14
            hd.g$a r1 = r0.mode()
            hd.g$a r2 = p164hd.InterfaceC5013g.a.DISABLED
            if (r1 == r2) goto L2b
            r1 = 1
            return r1
        L14:
            boolean r1 = r1.f76822b
            if (r1 == 0) goto L2b
            boolean r1 = r2 instanceof p422ud.C6305c
            if (r1 == 0) goto L2b
            td.a r1 = p422ud.s.f76820e
            if (r1 == 0) goto L2b
            java.lang.Boolean r1 = r1.d(r2)
            if (r1 == 0) goto L2b
            boolean r1 = r1.booleanValue()
            return r1
        L2b:
            r1 = 0
            return r1
    }

    @Override // p303od.a
    public final boolean V(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.m> r0 = p164hd.m.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.m r0 = (p164hd.m) r0
            if (r0 == 0) goto Lf
            boolean r0 = r0.value()
            return r0
        Lf:
            td.a r0 = p422ud.s.f76820e
            if (r0 == 0) goto L1e
            java.lang.Boolean r0 = r0.b(r1)
            if (r0 == 0) goto L1e
            boolean r0 = r0.booleanValue()
            return r0
        L1e:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final java.lang.Boolean W(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.s> r0 = p164hd.s.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.s r0 = (p164hd.s) r0
            if (r0 == 0) goto L13
            boolean r0 = r0.required()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final boolean X(java.lang.annotation.Annotation r2) {
            r1 = this;
            java.lang.Class r2 = r2.annotationType()
            Bd.j<java.lang.Class<?>, java.lang.Boolean> r0 = r1.f76821a
            java.util.concurrent.ConcurrentHashMap<K, V> r0 = r0.f1257b
            java.lang.Object r0 = r0.get(r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 != 0) goto L24
            java.lang.Class<hd.a> r0 = p164hd.InterfaceC5007a.class
            java.lang.annotation.Annotation r0 = r2.getAnnotation(r0)
            if (r0 == 0) goto L1a
            r0 = 1
            goto L1b
        L1a:
            r0 = 0
        L1b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            Bd.j<java.lang.Class<?>, java.lang.Boolean> r1 = r1.f76821a
            r1.b(r2, r0)
        L24:
            boolean r1 = r0.booleanValue()
            return r1
    }

    @Override // p303od.a
    public final java.lang.Boolean Y(p422ud.C6303a r1) {
            r0 = this;
            Bd.a r0 = r1.f76744k
            java.lang.Class<hd.o> r1 = p164hd.o.class
            java.lang.annotation.Annotation r0 = r0.a(r1)
            hd.o r0 = (p164hd.o) r0
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            boolean r0 = r0.value()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p303od.a
    public final java.lang.Boolean Z(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.z> r0 = p164hd.z.class
            boolean r0 = r1.l1(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p303od.a
    public final void a(p342qd.f r18, p422ud.C6303a r19, java.util.ArrayList r20) {
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            Bd.a r3 = r1.f76744k
            java.lang.Class<pd.b> r4 = p323pd.b.class
            java.lang.annotation.Annotation r3 = r3.a(r4)
            pd.b r3 = (p323pd.b) r3
            if (r3 != 0) goto L14
            goto Lf5
        L14:
            boolean r4 = r3.prepend()
            pd.b$a[] r5 = r3.attrs()
            int r6 = r5.length
            r8 = 0
            r9 = r8
            r10 = 0
        L20:
            java.lang.Class<?> r11 = r1.f76737c
            if (r9 >= r6) goto L8f
            if (r10 != 0) goto L2c
            java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
            od.g r10 = r0.b(r10)
        L2c:
            r12 = r5[r9]
            boolean r13 = r12.required()
            if (r13 == 0) goto L37
            od.q r13 = p303od.q.f67388h
            goto L39
        L37:
            od.q r13 = p303od.q.f67389j
        L39:
            java.lang.String r14 = r12.value()
            java.lang.String r15 = r12.propName()
            r17 = 0
            java.lang.String r7 = r12.propNamespace()
            boolean r16 = r15.isEmpty()
            if (r16 == 0) goto L50
            od.r r7 = p303od.r.f67398d
            goto L62
        L50:
            if (r7 == 0) goto L5e
            boolean r16 = r7.isEmpty()
            if (r16 == 0) goto L59
            goto L5e
        L59:
            od.r r7 = p303od.r.b(r15, r7)
            goto L62
        L5e:
            od.r r7 = p303od.r.a(r15)
        L62:
            java.lang.String r15 = r7.f67400a
            int r15 = r15.length()
            if (r15 <= 0) goto L6b
            goto L6f
        L6b:
            od.r r7 = p303od.r.a(r14)
        L6f:
            ud.E r15 = new ud.E
            r15.<init>(r1, r11, r14, r10)
            hd.p$a r11 = r12.include()
            Bd.q r7 = Bd.q.z(r0, r15, r7, r13, r11)
            yd.a r11 = new yd.a
            Bd.a r12 = r1.f76744k
            r11.<init>(r14, r7, r12, r10)
            if (r4 == 0) goto L89
            r2.add(r9, r11)
            goto L8c
        L89:
            r2.add(r11)
        L8c:
            int r9 = r9 + 1
            goto L20
        L8f:
            r17 = 0
            pd.b$b[] r2 = r3.props()
            int r3 = r2.length
            if (r3 <= 0) goto Lf5
            r2 = r2[r8]
            boolean r3 = r2.required()
            if (r3 == 0) goto La3
            od.q r3 = p303od.q.f67388h
            goto La5
        La3:
            od.q r3 = p303od.q.f67389j
        La5:
            java.lang.String r4 = r2.name()
            java.lang.String r5 = r2.namespace()
            boolean r6 = r4.isEmpty()
            if (r6 != 0) goto Lc6
            if (r5 == 0) goto Lc1
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto Lbc
            goto Lc1
        Lbc:
            od.r r4 = p303od.r.b(r4, r5)
            goto Lc8
        Lc1:
            od.r r4 = p303od.r.a(r4)
            goto Lc8
        Lc6:
            od.r r4 = p303od.r.f67398d
        Lc8:
            java.lang.Class r5 = r2.type()
            od.g r5 = r0.b(r5)
            ud.E r6 = new ud.E
            java.lang.String r7 = r4.f67400a
            r6.<init>(r1, r11, r7, r5)
            hd.p$a r1 = r2.include()
            Bd.q.z(r0, r6, r4, r3, r1)
            java.lang.Class r1 = r2.value()
            r0.e()
            od.n r2 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r0 = r0.g(r2)
            java.lang.Object r0 = Bd.g.e(r1, r0)
            xd.n r0 = (p478xd.n) r0
            r0.m()
            throw r17
        Lf5:
            return
    }

    @Override // p303od.a
    public final p303od.g a0(p342qd.f<?> r6, p082de.AbstractC4927f r7, p303od.g r8) throws p303od.i {
            r5 = this;
            qd.a r5 = r6.f74283b
            Ad.n r5 = r5.f74271c
            java.lang.Class<pd.e> r6 = p323pd.e.class
            java.lang.annotation.Annotation r6 = r7.P0(r6)
            pd.e r6 = (p323pd.e) r6
            r0 = 0
            if (r6 != 0) goto L11
        Lf:
            r1 = r0
            goto L1e
        L11:
            java.lang.Class r1 = r6.as()
            if (r1 == 0) goto Lf
            boolean r2 = Bd.g.l(r1)
            if (r2 == 0) goto L1e
            goto Lf
        L1e:
            if (r1 == 0) goto L83
            boolean r2 = r8.v1(r1)
            if (r2 == 0) goto L2b
            od.g r8 = r8.E1()
            goto L83
        L2b:
            java.lang.Class<?> r2 = r8.f67370b
            boolean r3 = r1.isAssignableFrom(r2)     // Catch: java.lang.IllegalArgumentException -> L46
            if (r3 == 0) goto L3b
            r5.getClass()     // Catch: java.lang.IllegalArgumentException -> L46
            od.g r8 = Ad.n.f(r1, r8)     // Catch: java.lang.IllegalArgumentException -> L46
            goto L83
        L3b:
            boolean r3 = r2.isAssignableFrom(r1)     // Catch: java.lang.IllegalArgumentException -> L46
            if (r3 == 0) goto L48
            od.g r8 = r5.g(r1, r8)     // Catch: java.lang.IllegalArgumentException -> L46
            goto L83
        L46:
            r5 = move-exception
            goto L67
        L48:
            boolean r2 = d0(r2, r1)     // Catch: java.lang.IllegalArgumentException -> L46
            if (r2 == 0) goto L53
            od.g r8 = r8.E1()     // Catch: java.lang.IllegalArgumentException -> L46
            goto L83
        L53:
            od.i r5 = new od.i     // Catch: java.lang.IllegalArgumentException -> L46
            java.lang.String r6 = "Cannot refine serialization type %s into %s; types not related"
            java.lang.String r2 = r1.getName()     // Catch: java.lang.IllegalArgumentException -> L46
            java.lang.Object[] r2 = new java.lang.Object[]{r8, r2}     // Catch: java.lang.IllegalArgumentException -> L46
            java.lang.String r6 = java.lang.String.format(r6, r2)     // Catch: java.lang.IllegalArgumentException -> L46
            r5.<init>(r0, r6)     // Catch: java.lang.IllegalArgumentException -> L46
            throw r5     // Catch: java.lang.IllegalArgumentException -> L46
        L67:
            od.i r6 = new od.i
            java.lang.String r1 = r1.getName()
            java.lang.String r7 = r7.getName()
            java.lang.String r2 = r5.getMessage()
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r1, r7, r2}
            java.lang.String r8 = "Failed to widen type %s with annotation (value %s), from '%s': %s"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            r6.<init>(r0, r7, r5)
            throw r6
        L83:
            boolean r1 = r8.z1()
            if (r1 == 0) goto L109
            od.g r1 = r8.o1()
            if (r6 != 0) goto L91
        L8f:
            r2 = r0
            goto L9e
        L91:
            java.lang.Class r2 = r6.keyAs()
            if (r2 == 0) goto L8f
            boolean r3 = Bd.g.l(r2)
            if (r3 == 0) goto L9e
            goto L8f
        L9e:
            if (r2 == 0) goto L109
            boolean r3 = r1.v1(r2)
            if (r3 == 0) goto Lab
            od.g r1 = r1.E1()
            goto Ld2
        Lab:
            java.lang.Class<?> r3 = r1.f67370b
            boolean r4 = r2.isAssignableFrom(r3)     // Catch: java.lang.IllegalArgumentException -> Lc6
            if (r4 == 0) goto Lbb
            r5.getClass()     // Catch: java.lang.IllegalArgumentException -> Lc6
            od.g r1 = Ad.n.f(r2, r1)     // Catch: java.lang.IllegalArgumentException -> Lc6
            goto Ld2
        Lbb:
            boolean r4 = r3.isAssignableFrom(r2)     // Catch: java.lang.IllegalArgumentException -> Lc6
            if (r4 == 0) goto Lc8
            od.g r1 = r5.g(r2, r1)     // Catch: java.lang.IllegalArgumentException -> Lc6
            goto Ld2
        Lc6:
            r5 = move-exception
            goto Led
        Lc8:
            boolean r3 = d0(r3, r2)     // Catch: java.lang.IllegalArgumentException -> Lc6
            if (r3 == 0) goto Ld9
            od.g r1 = r1.E1()     // Catch: java.lang.IllegalArgumentException -> Lc6
        Ld2:
            Ad.f r8 = (Ad.f) r8
            Ad.f r8 = r8.K1(r1)
            goto L109
        Ld9:
            od.i r5 = new od.i     // Catch: java.lang.IllegalArgumentException -> Lc6
            java.lang.String r6 = "Cannot refine serialization key type %s into %s; types not related"
            java.lang.String r3 = r2.getName()     // Catch: java.lang.IllegalArgumentException -> Lc6
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3}     // Catch: java.lang.IllegalArgumentException -> Lc6
            java.lang.String r6 = java.lang.String.format(r6, r1)     // Catch: java.lang.IllegalArgumentException -> Lc6
            r5.<init>(r0, r6)     // Catch: java.lang.IllegalArgumentException -> Lc6
            throw r5     // Catch: java.lang.IllegalArgumentException -> Lc6
        Led:
            od.i r6 = new od.i
            java.lang.String r1 = r2.getName()
            java.lang.String r7 = r7.getName()
            java.lang.String r2 = r5.getMessage()
            java.lang.Object[] r7 = new java.lang.Object[]{r8, r1, r7, r2}
            java.lang.String r8 = "Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            r6.<init>(r0, r7, r5)
            throw r6
        L109:
            od.g r1 = r8.l1()
            if (r1 == 0) goto L189
            if (r6 != 0) goto L113
        L111:
            r6 = r0
            goto L120
        L113:
            java.lang.Class r6 = r6.contentAs()
            if (r6 == 0) goto L111
            boolean r2 = Bd.g.l(r6)
            if (r2 == 0) goto L120
            goto L111
        L120:
            if (r6 == 0) goto L189
            boolean r2 = r1.v1(r6)
            if (r2 == 0) goto L12d
            od.g r5 = r1.E1()
            goto L154
        L12d:
            java.lang.Class<?> r2 = r1.f67370b
            boolean r3 = r6.isAssignableFrom(r2)     // Catch: java.lang.IllegalArgumentException -> L148
            if (r3 == 0) goto L13d
            r5.getClass()     // Catch: java.lang.IllegalArgumentException -> L148
            od.g r5 = Ad.n.f(r6, r1)     // Catch: java.lang.IllegalArgumentException -> L148
            goto L154
        L13d:
            boolean r3 = r2.isAssignableFrom(r6)     // Catch: java.lang.IllegalArgumentException -> L148
            if (r3 == 0) goto L14a
            od.g r5 = r5.g(r6, r1)     // Catch: java.lang.IllegalArgumentException -> L148
            goto L154
        L148:
            r5 = move-exception
            goto L16d
        L14a:
            boolean r5 = d0(r2, r6)     // Catch: java.lang.IllegalArgumentException -> L148
            if (r5 == 0) goto L159
            od.g r5 = r1.E1()     // Catch: java.lang.IllegalArgumentException -> L148
        L154:
            od.g r5 = r8.B1(r5)
            return r5
        L159:
            od.i r5 = new od.i     // Catch: java.lang.IllegalArgumentException -> L148
            java.lang.String r2 = "Cannot refine serialization content type %s into %s; types not related"
            java.lang.String r3 = r6.getName()     // Catch: java.lang.IllegalArgumentException -> L148
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3}     // Catch: java.lang.IllegalArgumentException -> L148
            java.lang.String r1 = java.lang.String.format(r2, r1)     // Catch: java.lang.IllegalArgumentException -> L148
            r5.<init>(r0, r1)     // Catch: java.lang.IllegalArgumentException -> L148
            throw r5     // Catch: java.lang.IllegalArgumentException -> L148
        L16d:
            od.i r1 = new od.i
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = r7.getName()
            java.lang.String r2 = r5.getMessage()
            java.lang.Object[] r6 = new java.lang.Object[]{r8, r6, r7, r2}
            java.lang.String r7 = "Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s"
            java.lang.String r6 = java.lang.String.format(r7, r6)
            r1.<init>(r0, r6, r5)
            throw r1
        L189:
            return r8
    }

    @Override // p303od.a
    public final p422ud.F<?> b(p422ud.C6303a r10, p422ud.F<?> r11) {
            r9 = this;
            Bd.a r9 = r10.f76744k
            java.lang.Class<hd.e> r10 = p164hd.InterfaceC5011e.class
            java.lang.annotation.Annotation r9 = r9.a(r10)
            hd.e r9 = (p164hd.InterfaceC5011e) r9
            if (r9 != 0) goto Ld
            return r11
        Ld:
            ud.F$a r11 = (ud.F.a) r11
            r11.getClass()
            hd.e$b r10 = r9.getterVisibility()
            hd.e$b r0 = p164hd.InterfaceC5011e.b.DEFAULT
            hd.e$b r1 = r11.f76729a
            if (r10 != r0) goto L1e
            r3 = r1
            goto L1f
        L1e:
            r3 = r10
        L1f:
            hd.e$b r10 = r9.isGetterVisibility()
            hd.e$b r2 = r11.f76730b
            if (r10 != r0) goto L29
            r4 = r2
            goto L2a
        L29:
            r4 = r10
        L2a:
            hd.e$b r10 = r9.setterVisibility()
            hd.e$b r5 = r11.f76731c
            if (r10 != r0) goto L33
            r10 = r5
        L33:
            hd.e$b r6 = r9.creatorVisibility()
            hd.e$b r7 = r11.f76732d
            if (r6 != r0) goto L3c
            r6 = r7
        L3c:
            hd.e$b r9 = r9.fieldVisibility()
            hd.e$b r8 = r11.f76733e
            if (r9 != r0) goto L45
            r9 = r8
        L45:
            if (r3 != r1) goto L50
            if (r4 != r2) goto L50
            if (r10 != r5) goto L50
            if (r6 != r7) goto L50
            if (r9 != r8) goto L50
            return r11
        L50:
            ud.F$a r2 = new ud.F$a
            r7 = r9
            r5 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    @Override // p303od.a
    public final p422ud.h b0(p422ud.h r5, p422ud.h r6) {
            r4 = this;
            java.lang.Class[] r4 = r5.r1()
            int r0 = r4.length
            r1 = 0
            r2 = 0
            if (r0 > 0) goto Lb
            r4 = r2
            goto Ld
        Lb:
            r4 = r4[r1]
        Ld:
            java.lang.Class[] r0 = r6.r1()
            int r3 = r0.length
            if (r3 > 0) goto L16
            r0 = r2
            goto L18
        L16:
            r0 = r0[r1]
        L18:
            boolean r1 = r4.isPrimitive()
            if (r1 == 0) goto L25
            boolean r1 = r0.isPrimitive()
            if (r1 != 0) goto L2c
            goto L32
        L25:
            boolean r1 = r0.isPrimitive()
            if (r1 == 0) goto L2c
            goto L35
        L2c:
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            if (r4 != r1) goto L33
            if (r0 == r1) goto L36
        L32:
            return r5
        L33:
            if (r0 != r1) goto L36
        L35:
            return r6
        L36:
            return r2
    }

    @Override // p303od.a
    public final java.lang.Object c(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<pd.e> r0 = p323pd.e.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            pd.e r0 = (p323pd.e) r0
            if (r0 == 0) goto L13
            java.lang.Class r0 = r0.contentUsing()
            java.lang.Class<od.l$a> r1 = od.l.a.class
            if (r0 == r1) goto L13
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final p164hd.InterfaceC5013g.a d(p303od.u r2, p082de.AbstractC4927f r3) {
            r1 = this;
            java.lang.Class<hd.g> r0 = p164hd.InterfaceC5013g.class
            java.lang.annotation.Annotation r0 = r3.P0(r0)
            hd.g r0 = (p164hd.InterfaceC5013g) r0
            if (r0 == 0) goto Lf
            hd.g$a r1 = r0.mode()
            return r1
        Lf:
            boolean r1 = r1.f76822b
            if (r1 == 0) goto L32
            od.n r1 = p303od.n.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES
            boolean r1 = r2.g(r1)
            if (r1 == 0) goto L32
            boolean r1 = r3 instanceof p422ud.C6305c
            if (r1 == 0) goto L32
            td.a r1 = p422ud.s.f76820e
            if (r1 == 0) goto L32
            java.lang.Boolean r1 = r1.d(r3)
            if (r1 == 0) goto L32
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L32
            hd.g$a r1 = p164hd.InterfaceC5013g.a.PROPERTIES
            return r1
        L32:
            r1 = 0
            return r1
    }

    @Override // p303od.a
    @java.lang.Deprecated
    public final p164hd.InterfaceC5013g.a e(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<hd.g> r0 = p164hd.InterfaceC5013g.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.g r0 = (p164hd.InterfaceC5013g) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            hd.g$a r0 = r0.mode()
            return r0
    }

    @Override // p303od.a
    public final java.lang.String[] f(java.lang.Class<?> r7, java.lang.Enum<?>[] r8, java.lang.String[] r9) {
            r6 = this;
            java.lang.annotation.Annotation[] r6 = Bd.g.f1245a
            java.lang.reflect.Field[] r6 = r7.getDeclaredFields()
            int r7 = r6.length
            r0 = 0
            r1 = 0
            r2 = r0
        La:
            if (r2 >= r7) goto L3c
            r3 = r6[r2]
            boolean r4 = r3.isEnumConstant()
            if (r4 != 0) goto L15
            goto L39
        L15:
            java.lang.Class<hd.s> r4 = p164hd.s.class
            java.lang.annotation.Annotation r4 = r3.getAnnotation(r4)
            hd.s r4 = (p164hd.s) r4
            if (r4 != 0) goto L20
            goto L39
        L20:
            java.lang.String r4 = r4.value()
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L2b
            goto L39
        L2b:
            if (r1 != 0) goto L32
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
        L32:
            java.lang.String r3 = r3.getName()
            r1.put(r3, r4)
        L39:
            int r2 = r2 + 1
            goto La
        L3c:
            if (r1 == 0) goto L54
            int r6 = r8.length
        L3f:
            if (r0 >= r6) goto L54
            r7 = r8[r0]
            java.lang.String r7 = r7.name()
            java.lang.Object r7 = r1.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L51
            r9[r0] = r7
        L51:
            int r0 = r0 + 1
            goto L3f
        L54:
            return r9
    }

    @Override // p303od.a
    public final java.lang.Object g(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<hd.h> r0 = p164hd.InterfaceC5014h.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.h r0 = (p164hd.InterfaceC5014h) r0
            if (r0 == 0) goto L15
            java.lang.String r0 = r0.value()
            int r1 = r0.length()
            if (r1 <= 0) goto L15
            return r0
        L15:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final p164hd.InterfaceC5015i.d h(p082de.AbstractC4927f r14) {
            r13 = this;
            java.lang.Class<hd.i> r13 = p164hd.InterfaceC5015i.class
            java.lang.annotation.Annotation r13 = r14.P0(r13)
            hd.i r13 = (p164hd.InterfaceC5015i) r13
            r14 = 0
            if (r13 != 0) goto Lc
            return r14
        Lc:
            hd.i$d r0 = new hd.i$d
            java.lang.String r1 = r13.pattern()
            hd.i$c r2 = r13.shape()
            java.lang.String r3 = r13.locale()
            java.lang.String r4 = r13.timezone()
            hd.i$a[] r5 = r13.with()
            hd.i$a[] r6 = r13.without()
            int r7 = r5.length
            r8 = 0
            r9 = r8
            r10 = r9
        L2a:
            r11 = 1
            if (r9 >= r7) goto L38
            r12 = r5[r9]
            int r12 = r12.ordinal()
            int r11 = r11 << r12
            r10 = r10 | r11
            int r9 = r9 + 1
            goto L2a
        L38:
            int r5 = r6.length
            r7 = r8
        L3a:
            if (r8 >= r5) goto L48
            r9 = r6[r8]
            int r9 = r9.ordinal()
            int r9 = r11 << r9
            r7 = r7 | r9
            int r8 = r8 + 1
            goto L3a
        L48:
            hd.i$b r5 = new hd.i$b
            r5.<init>(r10, r7)
            hd.J r13 = r13.lenient()
            r13.getClass()
            hd.J r6 = p164hd.J.DEFAULT
            if (r13 != r6) goto L5a
        L58:
            r6 = r14
            goto L64
        L5a:
            hd.J r14 = p164hd.J.TRUE
            if (r13 != r14) goto L61
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            goto L58
        L61:
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            goto L58
        L64:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p303od.a
    public final java.lang.String i(p422ud.g r2) {
            r1 = this;
            boolean r1 = r2 instanceof p422ud.k
            r0 = 0
            if (r1 == 0) goto L16
            ud.k r2 = (p422ud.k) r2
            ud.l r1 = r2.f76783d
            if (r1 == 0) goto L16
            td.a r1 = p422ud.s.f76820e
            if (r1 == 0) goto L16
            od.r r1 = r1.a(r2)
            if (r1 == 0) goto L16
            goto L17
        L16:
            r1 = r0
        L17:
            if (r1 != 0) goto L1a
            return r0
        L1a:
            java.lang.String r1 = r1.f67400a
            return r1
    }

    @Override // p303od.a
    public final p164hd.InterfaceC5008b.a j(p422ud.g r5) {
            r4 = this;
            java.lang.Class<hd.b> r4 = p164hd.InterfaceC5008b.class
            java.lang.annotation.Annotation r4 = r5.P0(r4)
            hd.b r4 = (p164hd.InterfaceC5008b) r4
            r0 = 0
            if (r4 != 0) goto Lc
            return r0
        Lc:
            java.lang.String r1 = r4.value()
            hd.J r4 = r4.useInput()
            r4.getClass()
            hd.J r2 = p164hd.J.DEFAULT
            if (r4 != r2) goto L1d
            r4 = r0
            goto L26
        L1d:
            hd.J r2 = p164hd.J.TRUE
            if (r4 != r2) goto L24
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            goto L26
        L24:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
        L26:
            java.lang.String r2 = ""
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L2f
            r1 = r0
        L2f:
            if (r1 != 0) goto L36
            if (r4 != 0) goto L36
            hd.b$a r4 = p164hd.InterfaceC5008b.a.f59194c
            goto L3c
        L36:
            hd.b$a r2 = new hd.b$a
            r2.<init>(r4, r1)
            r4 = r2
        L3c:
            java.lang.Object r1 = r4.f59195a
            if (r1 == 0) goto L41
            goto L76
        L41:
            boolean r2 = r5 instanceof p422ud.h
            if (r2 != 0) goto L4e
            java.lang.Class r5 = r5.T0()
            java.lang.String r5 = r5.getName()
            goto L70
        L4e:
            r2 = r5
            ud.h r2 = (p422ud.h) r2
            java.lang.Class[] r3 = r2.r1()
            int r3 = r3.length
            if (r3 != 0) goto L61
            java.lang.Class r5 = r5.T0()
            java.lang.String r5 = r5.getName()
            goto L70
        L61:
            java.lang.Class[] r5 = r2.r1()
            int r2 = r5.length
            if (r2 > 0) goto L69
            goto L6c
        L69:
            r0 = 0
            r0 = r5[r0]
        L6c:
            java.lang.String r5 = r0.getName()
        L70:
            boolean r0 = r5.equals(r1)
            if (r0 == 0) goto L77
        L76:
            return r4
        L77:
            hd.b$a r0 = new hd.b$a
            java.lang.Boolean r4 = r4.f59196b
            r0.<init>(r4, r5)
            return r0
    }

    @Override // p303od.a
    @java.lang.Deprecated
    public final java.lang.Object k(p422ud.g r1) {
            r0 = this;
            hd.b$a r0 = r0.j(r1)
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            java.lang.Object r0 = r0.f59195a
            return r0
    }

    @Override // p303od.a
    public final java.lang.Object l(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<pd.e> r0 = p323pd.e.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            pd.e r0 = (p323pd.e) r0
            if (r0 == 0) goto L13
            java.lang.Class r0 = r0.keyUsing()
            java.lang.Class<od.l$a> r1 = od.l.a.class
            if (r0 == r1) goto L13
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final java.lang.Boolean m(p422ud.g r2) {
            r1 = this;
            java.lang.Class<hd.r> r1 = p164hd.r.class
            java.lang.annotation.Annotation r1 = r2.P0(r1)
            hd.r r1 = (p164hd.r) r1
            r2 = 0
            if (r1 != 0) goto Lc
            return r2
        Lc:
            hd.J r1 = r1.value()
            r1.getClass()
            hd.J r0 = p164hd.J.DEFAULT
            if (r1 != r0) goto L18
            return r2
        L18:
            hd.J r2 = p164hd.J.TRUE
            if (r1 != r2) goto L1f
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        L1f:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            return r1
    }

    @Override // p303od.a
    public final p303od.r n(p422ud.g r2) {
            r1 = this;
            java.lang.Class<hd.x> r1 = p164hd.x.class
            java.lang.annotation.Annotation r1 = r2.P0(r1)
            hd.x r1 = (p164hd.x) r1
            if (r1 == 0) goto L1b
            java.lang.String r1 = r1.value()
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L16
            r1 = 1
            goto L1c
        L16:
            od.r r1 = p303od.r.a(r1)
            return r1
        L1b:
            r1 = 0
        L1c:
            java.lang.Class<hd.s> r0 = p164hd.s.class
            java.lang.annotation.Annotation r0 = r2.P0(r0)
            hd.s r0 = (p164hd.s) r0
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.value()
            od.r r1 = p303od.r.a(r1)
            return r1
        L2f:
            if (r1 != 0) goto L3c
            java.lang.Class<? extends java.lang.annotation.Annotation>[] r1 = p422ud.s.f76819d
            boolean r1 = r2.m1(r1)
            if (r1 == 0) goto L3a
            goto L3c
        L3a:
            r1 = 0
            return r1
        L3c:
            od.r r1 = p303od.r.f67398d
            return r1
    }

    @Override // p303od.a
    public final p303od.r o(p422ud.g r2) {
            r1 = this;
            java.lang.Class<hd.j> r1 = p164hd.InterfaceC5016j.class
            java.lang.annotation.Annotation r1 = r2.P0(r1)
            hd.j r1 = (p164hd.InterfaceC5016j) r1
            if (r1 == 0) goto L1b
            java.lang.String r1 = r1.value()
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L19
            od.r r1 = p303od.r.a(r1)
            return r1
        L19:
            r1 = 1
            goto L1c
        L1b:
            r1 = 0
        L1c:
            java.lang.Class<hd.s> r0 = p164hd.s.class
            java.lang.annotation.Annotation r0 = r2.P0(r0)
            hd.s r0 = (p164hd.s) r0
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.value()
            od.r r1 = p303od.r.a(r1)
            return r1
        L2f:
            if (r1 != 0) goto L3c
            java.lang.Class<? extends java.lang.annotation.Annotation>[] r1 = p422ud.s.f76818c
            boolean r1 = r2.m1(r1)
            if (r1 == 0) goto L3a
            goto L3c
        L3a:
            r1 = 0
            return r1
        L3c:
            od.r r1 = p303od.r.f67398d
            return r1
    }

    @Override // p303od.a
    public final java.lang.Object p(p422ud.C6303a r1) {
            r0 = this;
            Bd.a r0 = r1.f76744k
            java.lang.Class<pd.d> r1 = p323pd.d.class
            java.lang.annotation.Annotation r0 = r0.a(r1)
            pd.d r0 = (p323pd.d) r0
            if (r0 != 0) goto Le
            r0 = 0
            return r0
        Le:
            java.lang.Class r0 = r0.value()
            return r0
    }

    @Override // p303od.a
    public final java.lang.Object q(p422ud.g r1) {
            r0 = this;
            java.lang.Class<pd.e> r0 = p323pd.e.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            pd.e r0 = (p323pd.e) r0
            if (r0 == 0) goto L13
            java.lang.Class r0 = r0.nullsUsing()
            java.lang.Class<od.l$a> r1 = od.l.a.class
            if (r0 == r1) goto L13
            return r0
        L13:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final p422ud.v r(p082de.AbstractC4927f r7) {
            r6 = this;
            java.lang.Class<hd.k> r6 = p164hd.InterfaceC5017k.class
            java.lang.annotation.Annotation r6 = r7.P0(r6)
            hd.k r6 = (p164hd.InterfaceC5017k) r6
            if (r6 == 0) goto L2e
            java.lang.Class r7 = r6.generator()
            java.lang.Class<hd.H> r0 = p164hd.H.class
            if (r7 != r0) goto L13
            goto L2e
        L13:
            java.lang.String r7 = r6.property()
            od.r r1 = p303od.r.a(r7)
            ud.v r0 = new ud.v
            java.lang.Class r2 = r6.scope()
            java.lang.Class r3 = r6.generator()
            java.lang.Class r5 = r6.resolver()
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L2e:
            r6 = 0
            return r6
    }

    public java.lang.Object readResolve() {
            r2 = this;
            Bd.j<java.lang.Class<?>, java.lang.Boolean> r0 = r2.f76821a
            if (r0 != 0) goto Ld
            Bd.j r0 = new Bd.j
            r1 = 48
            r0.<init>(r1, r1)
            r2.f76821a = r0
        Ld:
            return r2
    }

    @Override // p303od.a
    public final p422ud.v s(p082de.AbstractC4927f r7, p422ud.v r8) {
            r6 = this;
            java.lang.Class<hd.l> r6 = p164hd.InterfaceC5018l.class
            java.lang.annotation.Annotation r6 = r7.P0(r6)
            hd.l r6 = (p164hd.InterfaceC5018l) r6
            if (r6 != 0) goto Lb
            return r8
        Lb:
            if (r8 != 0) goto Lf
            ud.v r8 = p422ud.v.f76828f
        Lf:
            boolean r4 = r6.alwaysAsId()
            boolean r6 = r8.f76833e
            if (r6 != r4) goto L18
            return r8
        L18:
            ud.v r0 = new ud.v
            java.lang.Class<? extends hd.G<?>> r3 = r8.f76830b
            java.lang.Class<java.lang.Object> r5 = r8.f76831c
            od.r r1 = r8.f76829a
            java.lang.Class<?> r2 = r8.f76832d
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p303od.a
    public final hd.s.a t(p082de.AbstractC4927f r1) {
            r0 = this;
            java.lang.Class<hd.s> r0 = p164hd.s.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.s r0 = (p164hd.s) r0
            if (r0 == 0) goto Lf
            hd.s$a r0 = r0.access()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    @Override // p303od.a
    public final p440vd.c<?> u(p342qd.f<?> r1, p422ud.g r2, p303od.g r3) {
            r0 = this;
            od.g r0 = r3.l1()
            if (r0 == 0) goto Lb
            vd.c r0 = c0(r1, r2, r3)
            return r0
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Must call method with a container or reference type (got "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = ")"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // p303od.a
    public final java.lang.String v(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.s> r0 = p164hd.s.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.s r0 = (p164hd.s) r0
            if (r0 != 0) goto Lb
            goto L15
        Lb:
            java.lang.String r0 = r0.defaultValue()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L16
        L15:
            r0 = 0
        L16:
            return r0
    }

    @Override // p303od.a
    public final java.lang.String w(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.t> r0 = p164hd.t.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.t r0 = (p164hd.t) r0
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            java.lang.String r0 = r0.value()
            return r0
    }

    @Override // p303od.a
    public final hd.n.a x(p082de.AbstractC4927f r7) {
            r6 = this;
            java.lang.Class<hd.n> r6 = p164hd.n.class
            java.lang.annotation.Annotation r6 = r7.P0(r6)
            hd.n r6 = (p164hd.n) r6
            if (r6 != 0) goto Ld
            hd.n$a r6 = hd.n.a.f59210f
            return r6
        Ld:
            hd.n$a r7 = hd.n.a.f59210f
            java.lang.String[] r7 = r6.value()
            r5 = 0
            if (r7 == 0) goto L2e
            int r0 = r7.length
            if (r0 != 0) goto L1a
            goto L2e
        L1a:
            java.util.HashSet r0 = new java.util.HashSet
            int r1 = r7.length
            r0.<init>(r1)
            int r1 = r7.length
            r2 = r5
        L22:
            if (r2 >= r1) goto L2c
            r3 = r7[r2]
            r0.add(r3)
            int r2 = r2 + 1
            goto L22
        L2c:
            r1 = r0
            goto L31
        L2e:
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            goto L2c
        L31:
            boolean r2 = r6.ignoreUnknown()
            boolean r3 = r6.allowGetters()
            boolean r4 = r6.allowSetters()
            boolean r6 = hd.n.a.a(r1, r2, r3, r4, r5)
            if (r6 == 0) goto L46
            hd.n$a r6 = hd.n.a.f59210f
            return r6
        L46:
            hd.n$a r0 = new hd.n$a
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p303od.a
    public final hd.p.b y(p082de.AbstractC4927f r6) {
            r5 = this;
            java.lang.Class<hd.p> r5 = p164hd.p.class
            java.lang.annotation.Annotation r5 = r6.P0(r5)
            hd.p r5 = (p164hd.p) r5
            if (r5 != 0) goto Ld
            hd.p$b r5 = hd.p.b.f59216e
            goto L36
        Ld:
            hd.p$b r0 = hd.p.b.f59216e
            hd.p$a r1 = r5.value()
            hd.p$a r2 = r5.content()
            hd.p$a r3 = hd.p.a.USE_DEFAULTS
            if (r1 != r3) goto L1f
            if (r2 != r3) goto L1f
            r5 = r0
            goto L36
        L1f:
            java.lang.Class r0 = r5.valueFilter()
            r3 = 0
            java.lang.Class<java.lang.Void> r4 = java.lang.Void.class
            if (r0 != r4) goto L29
            r0 = r3
        L29:
            java.lang.Class r5 = r5.contentFilter()
            if (r5 != r4) goto L30
            goto L31
        L30:
            r3 = r5
        L31:
            hd.p$b r5 = new hd.p$b
            r5.<init>(r1, r2, r0, r3)
        L36:
            hd.p$a r0 = r5.f59217a
            hd.p$a r1 = hd.p.a.USE_DEFAULTS
            if (r0 != r1) goto L7a
            java.lang.Class<pd.e> r0 = p323pd.e.class
            java.lang.annotation.Annotation r6 = r6.P0(r0)
            pd.e r6 = (p323pd.e) r6
            if (r6 == 0) goto L7a
            int[] r0 = ud.s.a.f76823a
            pd.e$a r6 = r6.include()
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 1
            if (r6 == r0) goto L74
            r0 = 2
            if (r6 == r0) goto L6d
            r0 = 3
            if (r6 == r0) goto L66
            r0 = 4
            if (r6 == r0) goto L5f
            goto L7a
        L5f:
            hd.p$a r6 = hd.p.a.NON_EMPTY
            hd.p$b r5 = r5.b(r6)
            return r5
        L66:
            hd.p$a r6 = hd.p.a.NON_DEFAULT
            hd.p$b r5 = r5.b(r6)
            return r5
        L6d:
            hd.p$a r6 = hd.p.a.NON_NULL
            hd.p$b r5 = r5.b(r6)
            return r5
        L74:
            hd.p$a r6 = hd.p.a.ALWAYS
            hd.p$b r5 = r5.b(r6)
        L7a:
            return r5
    }

    @Override // p303od.a
    public final java.lang.Integer z(p422ud.g r1) {
            r0 = this;
            java.lang.Class<hd.s> r0 = p164hd.s.class
            java.lang.annotation.Annotation r0 = r1.P0(r0)
            hd.s r0 = (p164hd.s) r0
            if (r0 == 0) goto L16
            int r0 = r0.index()
            r1 = -1
            if (r0 == r1) goto L16
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L16:
            r0 = 0
            return r0
    }
}
