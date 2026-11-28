package hk;

/* JADX INFO: renamed from: hk.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5020b extends Ei.q0 implements gk.k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gk.AbstractC5005c f59334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f59335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final gk.i f59336f;

    public AbstractC5020b(gk.AbstractC5005c r1, gk.l r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f59334d = r1
            r0.f59335e = r3
            gk.i r1 = r1.f58900a
            r0.f59336f = r1
            return
    }

    @Override // gk.k
    public final gk.l A() {
            r0 = this;
            gk.l r0 = r0.y()
            return r0
    }

    public final java.lang.String D(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "currentTag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r1.w()
            r0.append(r1)
            r1 = 46
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public final void E(gk.B r3, java.lang.String r4, java.lang.String r5) {
            r2 = this;
            r0 = 0
            java.lang.String r1 = "i"
            boolean r0 = Gj.w.E(r4, r1, r0)
            if (r0 == 0) goto L10
            java.lang.String r0 = "an "
        Lb:
            java.lang.String r4 = r0.concat(r4)
            goto L13
        L10:
            java.lang.String r0 = "a "
            goto Lb
        L13:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to parse literal '"
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = "' as "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = " value at element: "
            r0.append(r3)
            java.lang.String r3 = r2.D(r5)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            gk.l r2 = r2.y()
            java.lang.String r2 = r2.toString()
            r4 = -1
            hk.u r2 = O1.q.e(r3, r2, r4)
            throw r2
    }

    @Override // ek.c, ek.a, ek.d
    public final p082de.AbstractC4927f a() {
            r0 = this;
            gk.c r0 = r0.f59334d
            ik.c r0 = r0.f58901b
            return r0
    }

    @Override // ek.c
    public final <T> T a0(p044bk.b<? extends T> r8) {
            r7 = this;
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r8 instanceof fk.AbstractC4957b
            if (r0 == 0) goto La8
            gk.c r0 = r7.f59334d
            gk.i r1 = r0.f58900a
            r1 = r8
            fk.b r1 = (fk.AbstractC4957b) r1
            dk.e r2 = r1.getDescriptor()
            java.lang.String r2 = hk.S.c(r2, r0)
            gk.l r3 = r7.y()
            dk.e r1 = r1.getDescriptor()
            java.lang.String r1 = r1.h()
            boolean r4 = r3 instanceof gk.y
            r5 = -1
            if (r4 == 0) goto L5d
            gk.y r3 = (gk.y) r3
            java.lang.Object r1 = r3.get(r2)
            gk.l r1 = (gk.l) r1
            r4 = 0
            if (r1 == 0) goto L41
            gk.B r1 = gk.m.l(r1)
            boolean r6 = r1 instanceof gk.w
            if (r6 == 0) goto L3d
            goto L41
        L3d:
            java.lang.String r4 = r1.d()
        L41:
            fk.b r8 = (fk.AbstractC4957b) r8     // Catch: p044bk.i -> L4c
            bk.b r7 = D0.n.d(r8, r7, r4)     // Catch: p044bk.i -> L4c
            java.lang.Object r7 = F2.a.m(r0, r2, r3, r7)
            return r7
        L4c:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()
            kotlin.jvm.internal.l.d(r7)
            java.lang.String r8 = r3.toString()
            hk.u r7 = O1.q.e(r7, r8, r5)
            throw r7
        L5d:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected "
            r8.<init>(r0)
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.y> r2 = gk.y.class
            vi.d r2 = r0.b(r2)
            java.lang.String r2 = r2.i()
            r8.append(r2)
            java.lang.String r2 = ", but had "
            r8.append(r2)
            java.lang.Class r2 = r3.getClass()
            vi.d r0 = r0.b(r2)
            java.lang.String r0 = r0.i()
            r8.append(r0)
            java.lang.String r0 = " as the serialized body of "
            r8.append(r0)
            r8.append(r1)
            java.lang.String r0 = " at element: "
            r8.append(r0)
            java.lang.String r7 = r7.w()
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = r3.toString()
            hk.u r7 = O1.q.e(r7, r8, r5)
            throw r7
        La8:
            java.lang.Object r7 = r8.deserialize(r7)
            return r7
    }

    public void c(p088dk.e r1) {
            r0 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // Ei.q0
    public final boolean d(java.lang.Object r5) {
            r4 = this;
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "boolean"
            gk.l r1 = r4.x(r5)
            boolean r2 = r1 instanceof gk.B
            if (r2 == 0) goto L27
            gk.B r1 = (gk.B) r1
            r2 = 0
            java.lang.Boolean r3 = gk.m.f(r1)     // Catch: java.lang.IllegalArgumentException -> L23
            if (r3 == 0) goto L1f
            boolean r4 = r3.booleanValue()
            return r4
        L1f:
            r4.E(r1, r0, r5)     // Catch: java.lang.IllegalArgumentException -> L23
            throw r2     // Catch: java.lang.IllegalArgumentException -> L23
        L23:
            r4.E(r1, r0, r5)
            throw r2
        L27:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r0.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r0.append(r3)
            java.lang.String r3 = ", but had "
            r0.append(r3)
            java.lang.Class r3 = r1.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r0.append(r2)
            java.lang.String r2 = " as the serialized body of boolean at element: "
            r0.append(r2)
            java.lang.String r4 = r4.D(r5)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.String r5 = r1.toString()
            r0 = -1
            hk.u r4 = O1.q.e(r4, r5, r0)
            throw r4
    }

    @Override // ek.c
    public ek.a e(p088dk.e r12) {
            r11 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r12, r0)
            gk.l r0 = r11.y()
            dk.i r1 = r12.getKind()
            dk.j$b r2 = dk.j.b.f56977a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            java.lang.String r3 = " at element: "
            java.lang.String r4 = " as the serialized body of "
            java.lang.String r5 = ", but had "
            java.lang.String r6 = "Expected "
            r7 = -1
            gk.c r8 = r11.f59334d
            if (r2 != 0) goto Lf7
            boolean r2 = r1 instanceof p088dk.c
            if (r2 == 0) goto L26
            goto Lf7
        L26:
            dk.j$c r2 = dk.j.c.f56978a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            java.lang.Class<gk.y> r2 = gk.y.class
            if (r1 == 0) goto La2
            r1 = 0
            dk.e r1 = r12.g(r1)
            ik.c r9 = r8.f58901b
            dk.e r1 = hk.b0.a(r1, r9)
            dk.i r9 = r1.getKind()
            boolean r10 = r9 instanceof p088dk.d
            if (r10 != 0) goto L51
            dk.i$b r10 = dk.i.b.f56975a
            boolean r9 = kotlin.jvm.internal.l.c(r9, r10)
            if (r9 == 0) goto L4c
            goto L51
        L4c:
            hk.w r11 = O1.q.c(r1)
            throw r11
        L51:
            hk.M r1 = new hk.M
            java.lang.String r12 = r12.h()
            boolean r9 = r0 instanceof gk.y
            if (r9 == 0) goto L61
            gk.y r0 = (gk.y) r0
            r1.<init>(r8, r0)
            return r1
        L61:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r6.b(r2)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            r1.append(r5)
            java.lang.Class r2 = r0.getClass()
            vi.d r2 = r6.b(r2)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            r1.append(r4)
            r1.append(r12)
            r1.append(r3)
            java.lang.String r11 = r11.w()
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r12 = r0.toString()
            hk.u r11 = O1.q.e(r11, r12, r7)
            throw r11
        La2:
            hk.I r1 = new hk.I
            java.lang.String r12 = r12.h()
            boolean r9 = r0 instanceof gk.y
            if (r9 == 0) goto Lb6
            gk.y r0 = (gk.y) r0
            r12 = 8
            java.lang.String r11 = r11.f59335e
            r1.<init>(r8, r0, r11, r12)
            return r1
        Lb6:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            kotlin.jvm.internal.H r6 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r6.b(r2)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            r1.append(r5)
            java.lang.Class r2 = r0.getClass()
            vi.d r2 = r6.b(r2)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            r1.append(r4)
            r1.append(r12)
            r1.append(r3)
            java.lang.String r11 = r11.w()
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r12 = r0.toString()
            hk.u r11 = O1.q.e(r11, r12, r7)
            throw r11
        Lf7:
            hk.K r1 = new hk.K
            java.lang.String r12 = r12.h()
            boolean r2 = r0 instanceof gk.C5006d
            if (r2 == 0) goto L107
            gk.d r0 = (gk.C5006d) r0
            r1.<init>(r8, r0)
            return r1
        L107:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.d> r6 = gk.C5006d.class
            vi.d r6 = r2.b(r6)
            java.lang.String r6 = r6.i()
            r1.append(r6)
            r1.append(r5)
            java.lang.Class r5 = r0.getClass()
            vi.d r2 = r2.b(r5)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            r1.append(r4)
            r1.append(r12)
            r1.append(r3)
            java.lang.String r11 = r11.w()
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.String r12 = r0.toString()
            hk.u r11 = O1.q.e(r11, r12, r7)
            throw r11
    }

    @Override // Ei.q0
    public final byte f(java.lang.Object r8) {
            r7 = this;
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "byte"
            gk.l r1 = r7.x(r8)
            boolean r2 = r1 instanceof gk.B
            if (r2 == 0) goto L3b
            gk.B r1 = (gk.B) r1
            r2 = 0
            long r3 = gk.m.o(r1)     // Catch: java.lang.IllegalArgumentException -> L37
            r5 = -128(0xffffffffffffff80, double:NaN)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 > 0) goto L2b
            r5 = 127(0x7f, double:6.27E-322)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 > 0) goto L2b
            int r3 = (int) r3     // Catch: java.lang.IllegalArgumentException -> L37
            byte r3 = (byte) r3     // Catch: java.lang.IllegalArgumentException -> L37
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L37
            goto L2c
        L2b:
            r3 = r2
        L2c:
            if (r3 == 0) goto L33
            byte r7 = r3.byteValue()
            return r7
        L33:
            r7.E(r1, r0, r8)     // Catch: java.lang.IllegalArgumentException -> L37
            throw r2     // Catch: java.lang.IllegalArgumentException -> L37
        L37:
            r7.E(r1, r0, r8)
            throw r2
        L3b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r0.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r0.append(r3)
            java.lang.String r3 = ", but had "
            r0.append(r3)
            java.lang.Class r3 = r1.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r0.append(r2)
            java.lang.String r2 = " as the serialized body of byte at element: "
            r0.append(r2)
            java.lang.String r7 = r7.D(r8)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r8 = r1.toString()
            r0 = -1
            hk.u r7 = O1.q.e(r7, r8, r0)
            throw r7
    }

    @Override // gk.k
    public final gk.AbstractC5005c g() {
            r0 = this;
            gk.c r0 = r0.f59334d
            return r0
    }

    @Override // Ei.q0
    public final char h(java.lang.Object r5) {
            r4 = this;
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r5, r0)
            gk.l r0 = r4.x(r5)
            boolean r1 = r0 instanceof gk.B
            if (r1 == 0) goto L40
            gk.B r0 = (gk.B) r0
            java.lang.String r1 = r0.d()     // Catch: java.lang.IllegalArgumentException -> L39
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r1, r2)     // Catch: java.lang.IllegalArgumentException -> L39
            int r2 = r1.length()     // Catch: java.lang.IllegalArgumentException -> L39
            if (r2 == 0) goto L31
            r3 = 1
            if (r2 != r3) goto L29
            r2 = 0
            char r4 = r1.charAt(r2)     // Catch: java.lang.IllegalArgumentException -> L39
            return r4
        L29:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> L39
            java.lang.String r2 = "Char sequence has more than one element."
            r1.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L39
            throw r1     // Catch: java.lang.IllegalArgumentException -> L39
        L31:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException     // Catch: java.lang.IllegalArgumentException -> L39
            java.lang.String r2 = "Char sequence is empty."
            r1.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L39
            throw r1     // Catch: java.lang.IllegalArgumentException -> L39
        L39:
            java.lang.String r1 = "char"
            r4.E(r0, r1, r5)
            r4 = 0
            throw r4
        L40:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r1.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r1.append(r3)
            java.lang.String r3 = ", but had "
            r1.append(r3)
            java.lang.Class r3 = r0.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            java.lang.String r2 = " as the serialized body of char at element: "
            r1.append(r2)
            java.lang.String r4 = r4.D(r5)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r5 = r0.toString()
            r0 = -1
            hk.u r4 = O1.q.e(r4, r5, r0)
            throw r4
    }

    @Override // Ei.q0
    public final double i(java.lang.Object r6) {
            r5 = this;
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r6, r0)
            gk.l r0 = r5.x(r6)
            boolean r1 = r0 instanceof gk.B
            r2 = -1
            if (r1 == 0) goto L53
            gk.B r0 = (gk.B) r0
            fk.F r1 = gk.m.f58931a     // Catch: java.lang.IllegalArgumentException -> L4c
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.IllegalArgumentException -> L4c
            java.lang.String r1 = r0.d()     // Catch: java.lang.IllegalArgumentException -> L4c
            double r0 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.IllegalArgumentException -> L4c
            gk.c r3 = r5.f59334d
            gk.i r3 = r3.f58900a
            boolean r3 = java.lang.Double.isInfinite(r0)
            if (r3 != 0) goto L32
            boolean r3 = java.lang.Double.isNaN(r0)
            if (r3 != 0) goto L32
            return r0
        L32:
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            gk.l r5 = r5.y()
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = "output"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r5 = O1.q.u(r0, r6, r5)
            hk.u r5 = O1.q.d(r2, r5)
            throw r5
        L4c:
            java.lang.String r1 = "double"
            r5.E(r0, r1, r6)
            r5 = 0
            throw r5
        L53:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected "
            r1.<init>(r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r4 = gk.B.class
            vi.d r4 = r3.b(r4)
            java.lang.String r4 = r4.i()
            r1.append(r4)
            java.lang.String r4 = ", but had "
            r1.append(r4)
            java.lang.Class r4 = r0.getClass()
            vi.d r3 = r3.b(r4)
            java.lang.String r3 = r3.i()
            r1.append(r3)
            java.lang.String r3 = " as the serialized body of double at element: "
            r1.append(r3)
            java.lang.String r5 = r5.D(r6)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r6 = r0.toString()
            hk.u r5 = O1.q.e(r5, r6, r2)
            throw r5
    }

    @Override // Ei.q0
    public final int j(java.lang.Object r5, p088dk.e r6) {
            r4 = this;
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r6, r0)
            gk.l r0 = r4.x(r5)
            java.lang.String r1 = r6.h()
            boolean r2 = r0 instanceof gk.B
            if (r2 == 0) goto L27
            gk.B r0 = (gk.B) r0
            java.lang.String r5 = r0.d()
            gk.c r4 = r4.f59334d
            java.lang.String r0 = ""
            int r4 = hk.B.b(r6, r4, r5, r0)
            return r4
        L27:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r6.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r6.append(r3)
            java.lang.String r3 = ", but had "
            r6.append(r3)
            java.lang.Class r3 = r0.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r6.append(r2)
            java.lang.String r2 = " as the serialized body of "
            java.lang.String r3 = " at element: "
            T1.a.a(r6, r2, r1, r3)
            java.lang.String r4 = r4.D(r5)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            java.lang.String r5 = r0.toString()
            r6 = -1
            hk.u r4 = O1.q.e(r4, r5, r6)
            throw r4
    }

    @Override // Ei.q0
    public final float k(java.lang.Object r6) {
            r5 = this;
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r6, r0)
            gk.l r0 = r5.x(r6)
            boolean r1 = r0 instanceof gk.B
            r2 = -1
            if (r1 == 0) goto L53
            gk.B r0 = (gk.B) r0
            fk.F r1 = gk.m.f58931a     // Catch: java.lang.IllegalArgumentException -> L4c
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.IllegalArgumentException -> L4c
            java.lang.String r1 = r0.d()     // Catch: java.lang.IllegalArgumentException -> L4c
            float r0 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.IllegalArgumentException -> L4c
            gk.c r1 = r5.f59334d
            gk.i r1 = r1.f58900a
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L32
            boolean r1 = java.lang.Float.isNaN(r0)
            if (r1 != 0) goto L32
            return r0
        L32:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            gk.l r5 = r5.y()
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = "output"
            kotlin.jvm.internal.l.g(r5, r1)
            java.lang.String r5 = O1.q.u(r0, r6, r5)
            hk.u r5 = O1.q.d(r2, r5)
            throw r5
        L4c:
            java.lang.String r1 = "float"
            r5.E(r0, r1, r6)
            r5 = 0
            throw r5
        L53:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected "
            r1.<init>(r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r4 = gk.B.class
            vi.d r4 = r3.b(r4)
            java.lang.String r4 = r4.i()
            r1.append(r4)
            java.lang.String r4 = ", but had "
            r1.append(r4)
            java.lang.Class r4 = r0.getClass()
            vi.d r3 = r3.b(r4)
            java.lang.String r3 = r3.i()
            r1.append(r3)
            java.lang.String r3 = " as the serialized body of float at element: "
            r1.append(r3)
            java.lang.String r5 = r5.D(r6)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r6 = r0.toString()
            hk.u r5 = O1.q.e(r5, r6, r2)
            throw r5
    }

    @Override // Ei.q0
    public final ek.c l(java.lang.Object r5, p088dk.e r6) {
            r4 = this;
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "inlineDescriptor"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = hk.W.a(r6)
            if (r0 == 0) goto L81
            gk.l r0 = r4.x(r5)
            java.lang.String r6 = r6.h()
            boolean r1 = r0 instanceof gk.B
            if (r1 == 0) goto L3b
            gk.B r0 = (gk.B) r0
            java.lang.String r5 = r0.d()
            java.lang.String r6 = "json"
            gk.c r4 = r4.f59334d
            kotlin.jvm.internal.l.g(r4, r6)
            java.lang.String r6 = "source"
            kotlin.jvm.internal.l.g(r5, r6)
            hk.X r6 = new hk.X
            r6.<init>(r5)
            hk.t r5 = new hk.t
            r5.<init>(r6, r4)
            return r5
        L3b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r1.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r1.append(r3)
            java.lang.String r3 = ", but had "
            r1.append(r3)
            java.lang.Class r3 = r0.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            java.lang.String r2 = " as the serialized body of "
            java.lang.String r3 = " at element: "
            T1.a.a(r1, r2, r6, r3)
            java.lang.String r4 = r4.D(r5)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r5 = r0.toString()
            r6 = -1
            hk.u r4 = O1.q.e(r4, r5, r6)
            throw r4
        L81:
            java.io.Serializable r6 = r4.f3470c
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            r6.add(r5)
            return r4
    }

    @Override // Ei.q0
    public final int m(java.lang.Object r8) {
            r7 = this;
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "int"
            gk.l r1 = r7.x(r8)
            boolean r2 = r1 instanceof gk.B
            if (r2 == 0) goto L3c
            gk.B r1 = (gk.B) r1
            r2 = 0
            long r3 = gk.m.o(r1)     // Catch: java.lang.IllegalArgumentException -> L38
            r5 = -2147483648(0xffffffff80000000, double:NaN)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 > 0) goto L2c
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 > 0) goto L2c
            int r3 = (int) r3     // Catch: java.lang.IllegalArgumentException -> L38
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L38
            goto L2d
        L2c:
            r3 = r2
        L2d:
            if (r3 == 0) goto L34
            int r7 = r3.intValue()
            return r7
        L34:
            r7.E(r1, r0, r8)     // Catch: java.lang.IllegalArgumentException -> L38
            throw r2     // Catch: java.lang.IllegalArgumentException -> L38
        L38:
            r7.E(r1, r0, r8)
            throw r2
        L3c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r0.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r0.append(r3)
            java.lang.String r3 = ", but had "
            r0.append(r3)
            java.lang.Class r3 = r1.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r0.append(r2)
            java.lang.String r2 = " as the serialized body of int at element: "
            r0.append(r2)
            java.lang.String r7 = r7.D(r8)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r8 = r1.toString()
            r0 = -1
            hk.u r7 = O1.q.e(r7, r8, r0)
            throw r7
    }

    @Override // Ei.q0
    public final long n(java.lang.Object r5) {
            r4 = this;
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r5, r0)
            gk.l r0 = r4.x(r5)
            boolean r1 = r0 instanceof gk.B
            if (r1 == 0) goto L1d
            gk.B r0 = (gk.B) r0
            long r4 = gk.m.o(r0)     // Catch: java.lang.IllegalArgumentException -> L16
            return r4
        L16:
            java.lang.String r1 = "long"
            r4.E(r0, r1, r5)
            r4 = 0
            throw r4
        L1d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r1.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r1.append(r3)
            java.lang.String r3 = ", but had "
            r1.append(r3)
            java.lang.Class r3 = r0.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r1.append(r2)
            java.lang.String r2 = " as the serialized body of long at element: "
            r1.append(r2)
            java.lang.String r4 = r4.D(r5)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r5 = r0.toString()
            r0 = -1
            hk.u r4 = O1.q.e(r4, r5, r0)
            throw r4
    }

    @Override // Ei.q0
    public final short o(java.lang.Object r8) {
            r7 = this;
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "short"
            gk.l r1 = r7.x(r8)
            boolean r2 = r1 instanceof gk.B
            if (r2 == 0) goto L3b
            gk.B r1 = (gk.B) r1
            r2 = 0
            long r3 = gk.m.o(r1)     // Catch: java.lang.IllegalArgumentException -> L37
            r5 = -32768(0xffffffffffff8000, double:NaN)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 > 0) goto L2b
            r5 = 32767(0x7fff, double:1.6189E-319)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 > 0) goto L2b
            int r3 = (int) r3     // Catch: java.lang.IllegalArgumentException -> L37
            short r3 = (short) r3     // Catch: java.lang.IllegalArgumentException -> L37
            java.lang.Short r3 = java.lang.Short.valueOf(r3)     // Catch: java.lang.IllegalArgumentException -> L37
            goto L2c
        L2b:
            r3 = r2
        L2c:
            if (r3 == 0) goto L33
            short r7 = r3.shortValue()
            return r7
        L33:
            r7.E(r1, r0, r8)     // Catch: java.lang.IllegalArgumentException -> L37
            throw r2     // Catch: java.lang.IllegalArgumentException -> L37
        L37:
            r7.E(r1, r0, r8)
            throw r2
        L3b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r0.<init>(r2)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r3 = gk.B.class
            vi.d r3 = r2.b(r3)
            java.lang.String r3 = r3.i()
            r0.append(r3)
            java.lang.String r3 = ", but had "
            r0.append(r3)
            java.lang.Class r3 = r1.getClass()
            vi.d r2 = r2.b(r3)
            java.lang.String r2 = r2.i()
            r0.append(r2)
            java.lang.String r2 = " as the serialized body of short at element: "
            r0.append(r2)
            java.lang.String r7 = r7.D(r8)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r8 = r1.toString()
            r0 = -1
            hk.u r7 = O1.q.e(r7, r8, r0)
            throw r7
    }

    @Override // Ei.q0
    public final java.lang.String q(java.lang.Object r6) {
            r5 = this;
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r6, r0)
            gk.l r0 = r5.x(r6)
            boolean r1 = r0 instanceof gk.B
            r2 = -1
            if (r1 == 0) goto L6d
            gk.B r0 = (gk.B) r0
            boolean r1 = r0 instanceof gk.t
            if (r1 == 0) goto L4d
            gk.t r0 = (gk.t) r0
            boolean r1 = r0.f58935a
            if (r1 != 0) goto L4a
            gk.c r1 = r5.f59334d
            gk.i r1 = r1.f58900a
            boolean r1 = r1.f58923c
            if (r1 == 0) goto L25
            goto L4a
        L25:
            java.lang.String r0 = "String literal for key '"
            java.lang.String r1 = "' should be quoted at element: "
            java.lang.StringBuilder r0 = H.C1151a.h(r0, r6, r1)
            java.lang.String r6 = r5.D(r6)
            r0.append(r6)
            java.lang.String r6 = ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON."
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            gk.l r5 = r5.y()
            java.lang.String r5 = r5.toString()
            hk.u r5 = O1.q.e(r6, r5, r2)
            throw r5
        L4a:
            java.lang.String r5 = r0.f58937c
            return r5
        L4d:
            java.lang.String r0 = "Expected string value for a non-null key '"
            java.lang.String r1 = "', got null literal instead at element: "
            java.lang.StringBuilder r0 = H.C1151a.h(r0, r6, r1)
            java.lang.String r6 = r5.D(r6)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            gk.l r5 = r5.y()
            java.lang.String r5 = r5.toString()
            hk.u r5 = O1.q.e(r6, r5, r2)
            throw r5
        L6d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Expected "
            r1.<init>(r3)
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<gk.B> r4 = gk.B.class
            vi.d r4 = r3.b(r4)
            java.lang.String r4 = r4.i()
            r1.append(r4)
            java.lang.String r4 = ", but had "
            r1.append(r4)
            java.lang.Class r4 = r0.getClass()
            vi.d r3 = r3.b(r4)
            java.lang.String r3 = r3.i()
            r1.append(r3)
            java.lang.String r3 = " as the serialized body of string at element: "
            r1.append(r3)
            java.lang.String r5 = r5.D(r6)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r6 = r0.toString()
            hk.u r5 = O1.q.e(r5, r6, r2)
            throw r5
    }

    @Override // Ei.q0, ek.c
    public final ek.c s0(p088dk.e r4) {
            r3 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.io.Serializable r0 = r3.f3470c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = p042bi.v.m0(r0)
            if (r0 == 0) goto L14
            ek.c r3 = super.s0(r4)
            return r3
        L14:
            hk.D r0 = new hk.D
            gk.l r1 = r3.z()
            java.lang.String r2 = r3.f59335e
            gk.c r3 = r3.f59334d
            r0.<init>(r3, r1, r2)
            ek.c r3 = r0.s0(r4)
            return r3
    }

    @Override // ek.c
    public boolean t0() {
            r0 = this;
            gk.l r0 = r0.y()
            boolean r0 = r0 instanceof gk.w
            r0 = r0 ^ 1
            return r0
    }

    public abstract gk.l x(java.lang.String r1);

    public final gk.l y() {
            r1 = this;
            java.io.Serializable r0 = r1.f3470c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = p042bi.v.m0(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L14
            gk.l r0 = r1.x(r0)
            if (r0 != 0) goto L13
            goto L14
        L13:
            return r0
        L14:
            gk.l r1 = r1.z()
            return r1
    }

    public abstract gk.l z();
}
