package hk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends p082de.AbstractC4927f implements gk.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gk.AbstractC5005c f59306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hk.a0 f59307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hk.AbstractC5019a f59308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ik.c f59309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public hk.U.a f59311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final gk.i f59312h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final hk.C5039v f59313j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f59314a;
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59315a = null;

        static {
                hk.a0[] r0 = hk.a0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                hk.a0 r1 = hk.a0.LIST     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                hk.a0 r1 = hk.a0.MAP     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                hk.a0 r1 = hk.a0.POLY_OBJ     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                hk.a0 r1 = hk.a0.OBJ     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                hk.U.b.f59315a = r0
                return
        }
    }

    public U(gk.AbstractC5005c r2, hk.a0 r3, hk.AbstractC5019a r4, p088dk.e r5, hk.U.a r6) {
            r1 = this;
            java.lang.String r0 = "json"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "mode"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 15
            r1.<init>(r0)
            r1.f59306b = r2
            r1.f59307c = r3
            r1.f59308d = r4
            ik.c r3 = r2.f58901b
            r1.f59309e = r3
            r3 = -1
            r1.f59310f = r3
            r1.f59311g = r6
            gk.i r2 = r2.f58900a
            r1.f59312h = r2
            boolean r2 = r2.f58925e
            if (r2 == 0) goto L2d
            r2 = 0
            goto L32
        L2d:
            hk.v r2 = new hk.v
            r2.<init>(r5)
        L32:
            r1.f59313j = r2
            return
    }

    @Override // gk.k
    public final gk.l A() {
            r2 = this;
            hk.Q r0 = new hk.Q
            gk.c r1 = r2.f59306b
            gk.i r1 = r1.f58900a
            hk.a r2 = r2.f59308d
            r0.<init>(r1, r2)
            gk.l r2 = r0.b()
            return r2
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final byte A0() {
            r5 = this;
            hk.a r5 = r5.f59308d
            long r0 = r5.i()
            int r2 = (int) r0
            byte r2 = (byte) r2
            long r3 = (long) r2
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto Le
            return r2
        Le:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse byte for input '"
            r2.<init>(r3)
            r2.append(r0)
            r0 = 39
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1 = 0
            r2 = 0
            r3 = 6
            hk.AbstractC5019a.r(r5, r0, r1, r2, r3)
            throw r2
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final int B() {
            r5 = this;
            hk.a r5 = r5.f59308d
            long r0 = r5.i()
            int r2 = (int) r0
            long r3 = (long) r2
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto Ld
            return r2
        Ld:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse int for input '"
            r2.<init>(r3)
            r2.append(r0)
            r0 = 39
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1 = 0
            r2 = 0
            r3 = 6
            hk.AbstractC5019a.r(r5, r0, r1, r2, r3)
            throw r2
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final long I() {
            r2 = this;
            hk.a r2 = r2.f59308d
            long r0 = r2.i()
            return r0
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final int O(p088dk.e r4) {
            r3 = this;
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = r3.p0()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " at path "
            r1.<init>(r2)
            hk.a r2 = r3.f59308d
            hk.C r2 = r2.f59331b
            java.lang.String r2 = r2.a()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            gk.c r3 = r3.f59306b
            int r3 = hk.B.b(r4, r3, r0, r1)
            return r3
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final short U() {
            r5 = this;
            hk.a r5 = r5.f59308d
            long r0 = r5.i()
            int r2 = (int) r0
            short r2 = (short) r2
            long r3 = (long) r2
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto Le
            return r2
        Le:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse short for input '"
            r2.<init>(r3)
            r2.append(r0)
            r0 = 39
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1 = 0
            r2 = 0
            r3 = 6
            hk.AbstractC5019a.r(r5, r0, r1, r2, r3)
            throw r2
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final float V() {
            r4 = this;
            hk.a r0 = r4.f59308d
            java.lang.String r1 = r0.l()
            r2 = 0
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.IllegalArgumentException -> L24
            gk.c r4 = r4.f59306b
            gk.i r4 = r4.f58900a
            boolean r4 = java.lang.Float.isInfinite(r1)
            if (r4 != 0) goto L1c
            boolean r4 = java.lang.Float.isNaN(r1)
            if (r4 != 0) goto L1c
            return r1
        L1c:
            java.lang.Float r4 = java.lang.Float.valueOf(r1)
            O1.q.t(r0, r4)
            throw r2
        L24:
            java.lang.String r4 = "Failed to parse type 'float' for input '"
            r3 = 39
            java.lang.String r4 = J3.J.c(r3, r4, r1)
            r1 = 6
            r3 = 0
            hk.AbstractC5019a.r(r0, r4, r3, r2, r1)
            throw r2
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final double X() {
            r5 = this;
            hk.a r0 = r5.f59308d
            java.lang.String r1 = r0.l()
            r2 = 0
            double r3 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.IllegalArgumentException -> L24
            gk.c r5 = r5.f59306b
            gk.i r5 = r5.f58900a
            boolean r5 = java.lang.Double.isInfinite(r3)
            if (r5 != 0) goto L1c
            boolean r5 = java.lang.Double.isNaN(r3)
            if (r5 != 0) goto L1c
            return r3
        L1c:
            java.lang.Double r5 = java.lang.Double.valueOf(r3)
            O1.q.t(r0, r5)
            throw r2
        L24:
            java.lang.String r5 = "Failed to parse type 'double' for input '"
            r3 = 39
            java.lang.String r5 = J3.J.c(r3, r5, r1)
            r1 = 6
            r3 = 0
            hk.AbstractC5019a.r(r0, r5, r3, r2, r1)
            throw r2
    }

    @Override // ek.c, ek.a, ek.d
    public final p082de.AbstractC4927f a() {
            r0 = this;
            ik.c r0 = r0.f59309e
            return r0
    }

    @Override // ek.c
    public final <T> T a0(p044bk.b<? extends T> r11) {
            r10 = this;
            gk.c r0 = r10.f59306b
            hk.a r1 = r10.f59308d
            hk.C r2 = r1.f59331b
            java.lang.String r3 = "Expected "
            java.lang.String r4 = "deserializer"
            kotlin.jvm.internal.l.g(r11, r4)
            r4 = 0
            boolean r5 = r11 instanceof fk.AbstractC4957b     // Catch: p044bk.d -> L67
            if (r5 == 0) goto L10e
            gk.i r5 = r0.f58900a     // Catch: p044bk.d -> L67
            r5 = r11
            fk.b r5 = (fk.AbstractC4957b) r5     // Catch: p044bk.d -> L67
            dk.e r5 = r5.getDescriptor()     // Catch: p044bk.d -> L67
            java.lang.String r5 = hk.S.c(r5, r0)     // Catch: p044bk.d -> L67
            gk.i r6 = r10.f59312h     // Catch: p044bk.d -> L67
            boolean r6 = r6.f58923c     // Catch: p044bk.d -> L67
            java.lang.String r6 = r1.v(r5, r6)     // Catch: p044bk.d -> L67
            r7 = 0
            if (r6 != 0) goto Ld4
            boolean r1 = r11 instanceof fk.AbstractC4957b     // Catch: p044bk.d -> L67
            if (r1 == 0) goto Lcf
            gk.i r1 = r0.f58900a     // Catch: p044bk.d -> L67
            r1 = r11
            fk.b r1 = (fk.AbstractC4957b) r1     // Catch: p044bk.d -> L67
            dk.e r1 = r1.getDescriptor()     // Catch: p044bk.d -> L67
            java.lang.String r1 = hk.S.c(r1, r0)     // Catch: p044bk.d -> L67
            gk.l r5 = r10.A()     // Catch: p044bk.d -> L67
            r6 = r11
            fk.b r6 = (fk.AbstractC4957b) r6     // Catch: p044bk.d -> L67
            dk.e r6 = r6.getDescriptor()     // Catch: p044bk.d -> L67
            java.lang.String r6 = r6.h()     // Catch: p044bk.d -> L67
            boolean r8 = r5 instanceof gk.y     // Catch: p044bk.d -> L67
            r9 = -1
            if (r8 == 0) goto L86
            gk.y r5 = (gk.y) r5     // Catch: p044bk.d -> L67
            java.lang.Object r3 = r5.get(r1)     // Catch: p044bk.d -> L67
            gk.l r3 = (gk.l) r3     // Catch: p044bk.d -> L67
            if (r3 == 0) goto L6a
            gk.B r3 = gk.m.l(r3)     // Catch: p044bk.d -> L67
            boolean r6 = r3 instanceof gk.w     // Catch: p044bk.d -> L67
            if (r6 == 0) goto L62
            goto L6a
        L62:
            java.lang.String r7 = r3.d()     // Catch: p044bk.d -> L67
            goto L6a
        L67:
            r10 = move-exception
            goto L113
        L6a:
            fk.b r11 = (fk.AbstractC4957b) r11     // Catch: p044bk.i -> L75
            bk.b r10 = D0.n.d(r11, r10, r7)     // Catch: p044bk.i -> L75
            java.lang.Object r10 = F2.a.m(r0, r1, r5, r10)     // Catch: p044bk.d -> L67
            return r10
        L75:
            r10 = move-exception
            java.lang.String r10 = r10.getMessage()     // Catch: p044bk.d -> L67
            kotlin.jvm.internal.l.d(r10)     // Catch: p044bk.d -> L67
            java.lang.String r11 = r5.toString()     // Catch: p044bk.d -> L67
            hk.u r10 = O1.q.e(r10, r11, r9)     // Catch: p044bk.d -> L67
            throw r10     // Catch: p044bk.d -> L67
        L86:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: p044bk.d -> L67
            r10.<init>(r3)     // Catch: p044bk.d -> L67
            java.lang.Class<gk.y> r11 = gk.y.class
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a     // Catch: p044bk.d -> L67
            vi.d r11 = r0.b(r11)     // Catch: p044bk.d -> L67
            java.lang.String r11 = r11.i()     // Catch: p044bk.d -> L67
            r10.append(r11)     // Catch: p044bk.d -> L67
            java.lang.String r11 = ", but had "
            r10.append(r11)     // Catch: p044bk.d -> L67
            java.lang.Class r11 = r5.getClass()     // Catch: p044bk.d -> L67
            vi.d r11 = r0.b(r11)     // Catch: p044bk.d -> L67
            java.lang.String r11 = r11.i()     // Catch: p044bk.d -> L67
            r10.append(r11)     // Catch: p044bk.d -> L67
            java.lang.String r11 = " as the serialized body of "
            r10.append(r11)     // Catch: p044bk.d -> L67
            r10.append(r6)     // Catch: p044bk.d -> L67
            java.lang.String r11 = " at element: "
            r10.append(r11)     // Catch: p044bk.d -> L67
            java.lang.String r11 = r2.a()     // Catch: p044bk.d -> L67
            r10.append(r11)     // Catch: p044bk.d -> L67
            java.lang.String r10 = r10.toString()     // Catch: p044bk.d -> L67
            java.lang.String r11 = r5.toString()     // Catch: p044bk.d -> L67
            hk.u r10 = O1.q.e(r10, r11, r9)     // Catch: p044bk.d -> L67
            throw r10     // Catch: p044bk.d -> L67
        Lcf:
            java.lang.Object r10 = r11.deserialize(r10)     // Catch: p044bk.d -> L67
            return r10
        Ld4:
            fk.b r11 = (fk.AbstractC4957b) r11     // Catch: p044bk.i -> Le8
            bk.b r11 = D0.n.d(r11, r10, r6)     // Catch: p044bk.i -> Le8
            hk.U$a r0 = new hk.U$a     // Catch: p044bk.d -> L67
            r0.<init>()     // Catch: p044bk.d -> L67
            r0.f59314a = r5     // Catch: p044bk.d -> L67
            r10.f59311g = r0     // Catch: p044bk.d -> L67
            java.lang.Object r10 = r11.deserialize(r10)     // Catch: p044bk.d -> L67
            return r10
        Le8:
            r10 = move-exception
            java.lang.String r11 = r10.getMessage()     // Catch: p044bk.d -> L67
            kotlin.jvm.internal.l.d(r11)     // Catch: p044bk.d -> L67
            r0 = 10
            java.lang.String r11 = Gj.A.h0(r11, r0)     // Catch: p044bk.d -> L67
            java.lang.String r3 = "."
            java.lang.String r11 = Gj.A.W(r11, r3)     // Catch: p044bk.d -> L67
            java.lang.String r10 = r10.getMessage()     // Catch: p044bk.d -> L67
            kotlin.jvm.internal.l.d(r10)     // Catch: p044bk.d -> L67
            java.lang.String r3 = ""
            java.lang.String r10 = Gj.A.d0(r0, r10, r3)     // Catch: p044bk.d -> L67
            r0 = 2
            hk.AbstractC5019a.r(r1, r11, r4, r10, r0)     // Catch: p044bk.d -> L67
            throw r7     // Catch: p044bk.d -> L67
        L10e:
            java.lang.Object r10 = r11.deserialize(r10)     // Catch: p044bk.d -> L67
            return r10
        L113:
            java.lang.String r11 = r10.getMessage()
            kotlin.jvm.internal.l.d(r11)
            java.lang.String r0 = "at path"
            boolean r11 = Gj.A.F(r11, r0, r4)
            if (r11 == 0) goto L123
            throw r10
        L123:
            bk.d r11 = new bk.d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r10.getMessage()
            r0.append(r1)
            java.lang.String r1 = " at path: "
            r0.append(r1)
            java.lang.String r1 = r2.a()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.util.ArrayList r1 = r10.f36346a
            r11.<init>(r1, r0, r10)
            throw r11
    }

    @Override // p082de.AbstractC4927f, ek.a, ek.b
    public final void c(p088dk.e r5) {
            r4 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.d()
            r1 = -1
            gk.c r2 = r4.f59306b
            if (r0 != 0) goto L1a
            boolean r0 = hk.B.c(r5, r2)
            if (r0 == 0) goto L1a
        L14:
            int r0 = r4.v0(r5)
            if (r0 != r1) goto L14
        L1a:
            hk.a r5 = r4.f59308d
            boolean r0 = r5.B()
            if (r0 != 0) goto L41
            hk.a0 r4 = r4.f59307c
            char r4 = r4.end
            r5.h(r4)
            hk.C r4 = r5.f59331b
            int r5 = r4.f59267c
            int[] r0 = r4.f59266b
            r2 = r0[r5]
            r3 = -2
            if (r2 != r3) goto L39
            r0[r5] = r1
            int r5 = r5 + r1
            r4.f59267c = r5
        L39:
            int r5 = r4.f59267c
            if (r5 == r1) goto L40
            int r5 = r5 + r1
            r4.f59267c = r5
        L40:
            return
        L41:
            gk.i r4 = r2.f58900a
            java.lang.String r4 = ""
            O1.q.l(r5, r4)
            r4 = 0
            throw r4
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final boolean d0() {
            r10 = this;
            hk.a r10 = r10.f59308d
            int r0 = r10.z()
            java.lang.CharSequence r1 = r10.t()
            int r1 = r1.length()
            java.lang.String r2 = "EOF"
            r3 = 6
            r4 = 0
            r5 = 0
            if (r0 == r1) goto La3
            java.lang.CharSequence r1 = r10.t()
            char r1 = r1.charAt(r0)
            r6 = 1
            r7 = 34
            if (r1 != r7) goto L26
            int r0 = r0 + 1
            r1 = r6
            goto L27
        L26:
            r1 = r4
        L27:
            int r0 = r10.y(r0)
            java.lang.CharSequence r8 = r10.t()
            int r8 = r8.length()
            if (r0 >= r8) goto L9f
            r8 = -1
            if (r0 == r8) goto L9f
            java.lang.CharSequence r8 = r10.t()
            int r9 = r0 + 1
            char r0 = r8.charAt(r0)
            r0 = r0 | 32
            r8 = 102(0x66, float:1.43E-43)
            if (r0 == r8) goto L6e
            r8 = 116(0x74, float:1.63E-43)
            if (r0 != r8) goto L53
            java.lang.String r0 = "rue"
            r10.d(r9, r0)
            r0 = r6
            goto L74
        L53:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected valid boolean literal prefix, but had '"
            r0.<init>(r1)
            java.lang.String r1 = r10.l()
            r0.append(r1)
            r1 = 39
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            hk.AbstractC5019a.r(r10, r0, r4, r5, r3)
            throw r5
        L6e:
            java.lang.String r0 = "alse"
            r10.d(r9, r0)
            r0 = r4
        L74:
            if (r1 == 0) goto L9e
            int r1 = r10.f59330a
            java.lang.CharSequence r8 = r10.t()
            int r8 = r8.length()
            if (r1 == r8) goto L9a
            java.lang.CharSequence r1 = r10.t()
            int r2 = r10.f59330a
            char r1 = r1.charAt(r2)
            if (r1 != r7) goto L94
            int r1 = r10.f59330a
            int r1 = r1 + r6
            r10.f59330a = r1
            return r0
        L94:
            java.lang.String r0 = "Expected closing quotation mark"
            hk.AbstractC5019a.r(r10, r0, r4, r5, r3)
            throw r5
        L9a:
            hk.AbstractC5019a.r(r10, r2, r4, r5, r3)
            throw r5
        L9e:
            return r0
        L9f:
            hk.AbstractC5019a.r(r10, r2, r4, r5, r3)
            throw r5
        La3:
            hk.AbstractC5019a.r(r10, r2, r4, r5, r3)
            throw r5
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final ek.a e(p088dk.e r10) {
            r9 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r10, r0)
            gk.c r0 = r9.f59306b
            hk.a0 r3 = hk.b0.b(r10, r0)
            hk.a r4 = r9.f59308d
            hk.C r1 = r4.f59331b
            int r2 = r1.f59267c
            r5 = 1
            int r2 = r2 + r5
            r1.f59267c = r2
            java.lang.Object[] r6 = r1.f59265a
            int r7 = r6.length
            if (r2 != r7) goto L32
            int r7 = r2 * 2
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r7)
            java.lang.String r8 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r6, r8)
            r1.f59265a = r6
            int[] r6 = r1.f59266b
            int[] r6 = java.util.Arrays.copyOf(r6, r7)
            kotlin.jvm.internal.l.f(r6, r8)
            r1.f59266b = r6
        L32:
            java.lang.Object[] r1 = r1.f59265a
            r1[r2] = r10
            char r1 = r3.begin
            r4.h(r1)
            byte r1 = r4.w()
            r2 = 4
            if (r1 == r2) goto L73
            int[] r1 = hk.U.b.f59315a
            int r2 = r3.ordinal()
            r1 = r1[r2]
            if (r1 == r5) goto L68
            r2 = 2
            if (r1 == r2) goto L68
            r2 = 3
            if (r1 == r2) goto L68
            hk.a0 r1 = r9.f59307c
            if (r1 != r3) goto L5d
            gk.i r0 = r0.f58900a
            boolean r0 = r0.f58925e
            if (r0 == 0) goto L5d
            return r9
        L5d:
            hk.U r1 = new hk.U
            hk.U$a r6 = r9.f59311g
            gk.c r2 = r9.f59306b
            r5 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L68:
            r5 = r10
            hk.U r1 = new hk.U
            hk.U$a r6 = r9.f59311g
            gk.c r2 = r9.f59306b
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        L73:
            java.lang.String r9 = "Unexpected leading comma"
            r10 = 6
            r0 = 0
            r1 = 0
            hk.AbstractC5019a.r(r4, r9, r0, r1, r10)
            throw r1
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final char e0() {
            r4 = this;
            hk.a r4 = r4.f59308d
            java.lang.String r0 = r4.l()
            int r1 = r0.length()
            r2 = 1
            r3 = 0
            if (r1 != r2) goto L13
            char r4 = r0.charAt(r3)
            return r4
        L13:
            java.lang.String r1 = "Expected single char, but got '"
            r2 = 39
            java.lang.String r0 = J3.J.c(r2, r1, r0)
            r1 = 6
            r2 = 0
            hk.AbstractC5019a.r(r4, r0, r3, r2, r1)
            throw r2
    }

    @Override // gk.k
    public final gk.AbstractC5005c g() {
            r0 = this;
            gk.c r0 = r0.f59306b
            return r0
    }

    @Override // p082de.AbstractC4927f, ek.a
    public final <T> T i0(p088dk.e r8, int r9, p044bk.b<? extends T> r10, T r11) {
            r7 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "deserializer"
            kotlin.jvm.internal.l.g(r10, r0)
            hk.a0 r0 = hk.a0.MAP
            hk.a0 r1 = r7.f59307c
            r2 = 1
            if (r1 != r0) goto L17
            r0 = r9 & 1
            if (r0 != 0) goto L17
            r0 = r2
            goto L18
        L17:
            r0 = 0
        L18:
            hk.a r1 = r7.f59308d
            r3 = -2
            hk.C r1 = r1.f59331b
            if (r0 == 0) goto L2d
            int[] r4 = r1.f59266b
            int r5 = r1.f59267c
            r4 = r4[r5]
            if (r4 != r3) goto L2d
            java.lang.Object[] r4 = r1.f59265a
            hk.C$a r6 = hk.C.a.f59268a
            r4[r5] = r6
        L2d:
            java.lang.Object r7 = super.i0(r8, r9, r10, r11)
            if (r0 == 0) goto L65
            int[] r8 = r1.f59266b
            int r9 = r1.f59267c
            r8 = r8[r9]
            if (r8 == r3) goto L5b
            int r9 = r9 + r2
            r1.f59267c = r9
            java.lang.Object[] r8 = r1.f59265a
            int r10 = r8.length
            if (r9 != r10) goto L5b
            int r9 = r9 * 2
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r9)
            java.lang.String r10 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r8, r10)
            r1.f59265a = r8
            int[] r8 = r1.f59266b
            int[] r8 = java.util.Arrays.copyOf(r8, r9)
            kotlin.jvm.internal.l.f(r8, r10)
            r1.f59266b = r8
        L5b:
            java.lang.Object[] r8 = r1.f59265a
            int r9 = r1.f59267c
            r8[r9] = r7
            int[] r8 = r1.f59266b
            r8[r9] = r3
        L65:
            return r7
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final java.lang.String p0() {
            r1 = this;
            gk.i r0 = r1.f59312h
            hk.a r1 = r1.f59308d
            boolean r0 = r0.f58923c
            if (r0 == 0) goto Ld
            java.lang.String r1 = r1.m()
            return r1
        Ld:
            java.lang.String r1 = r1.j()
            return r1
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final ek.c s0(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = hk.W.a(r2)
            if (r2 == 0) goto L15
            hk.t r2 = new hk.t
            hk.a r0 = r1.f59308d
            gk.c r1 = r1.f59306b
            r2.<init>(r0, r1)
            return r2
        L15:
            return r1
    }

    @Override // p082de.AbstractC4927f, ek.c
    public final boolean t0() {
            r2 = this;
            r0 = 0
            hk.v r1 = r2.f59313j
            if (r1 == 0) goto L8
            boolean r1 = r1.f59375b
            goto L9
        L8:
            r1 = r0
        L9:
            if (r1 != 0) goto L15
            hk.a r2 = r2.f59308d
            r1 = 1
            boolean r2 = r2.C(r1)
            if (r2 != 0) goto L15
            return r1
        L15:
            return r0
    }

    @Override // ek.a
    public final int v0(p088dk.e r23) {
            r22 = this;
            r0 = r22
            r1 = r23
            java.lang.String r2 = "descriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            int[] r2 = hk.U.b.f59315a
            hk.a0 r3 = r0.f59307c
            int r4 = r3.ordinal()
            r2 = r2[r4]
            hk.a r4 = r0.f59308d
            java.lang.String r5 = "object"
            r6 = 1
            r7 = -1
            r8 = 2
            r9 = 4
            r10 = 0
            r11 = 0
            r12 = 58
            gk.c r13 = r0.f59306b
            hk.C r14 = r4.f59331b
            if (r2 == r8) goto L2a0
            r8 = 6
            if (r2 == r9) goto L51
            boolean r1 = r4.B()
            boolean r2 = r4.c()
            if (r2 == 0) goto L45
            int r2 = r0.f59310f
            if (r2 == r7) goto L3f
            if (r1 == 0) goto L39
            goto L3f
        L39:
            java.lang.String r0 = "Expected end of the array or comma"
            hk.AbstractC5019a.r(r4, r0, r10, r11, r8)
            throw r11
        L3f:
            int r7 = r2 + 1
            r0.f59310f = r7
            goto L2e9
        L45:
            if (r1 != 0) goto L49
            goto L2e9
        L49:
            gk.i r0 = r13.f58900a
            java.lang.String r0 = "array"
            O1.q.l(r4, r0)
            throw r11
        L51:
            boolean r2 = r4.B()
        L55:
            boolean r9 = r4.c()
            r16 = 1
            hk.v r8 = r0.f59313j
            if (r9 == 0) goto L228
            gk.i r2 = r0.f59312h
            boolean r9 = r2.f58923c
            if (r9 == 0) goto L6e
            java.lang.String r18 = r4.m()
        L69:
            r19 = r7
            r7 = r18
            goto L73
        L6e:
            java.lang.String r18 = r4.e()
            goto L69
        L73:
            r4.h(r12)
            int r12 = hk.B.a(r1, r13, r7)
            r11 = -3
            if (r12 == r11) goto L105
            boolean r2 = r2.f58927g
            if (r2 == 0) goto Le1
            boolean r2 = r1.i(r12)
            dk.e r15 = r1.g(r12)
            if (r2 == 0) goto L9a
            boolean r21 = r15.b()
            if (r21 != 0) goto L9a
            boolean r21 = r4.C(r6)
            if (r21 == 0) goto L9a
            r21 = r6
            goto Ldb
        L9a:
            r21 = r6
            dk.i r6 = r15.getKind()
            dk.i$b r11 = dk.i.b.f56975a
            boolean r6 = kotlin.jvm.internal.l.c(r6, r11)
            if (r6 == 0) goto Le3
            boolean r6 = r15.b()
            if (r6 == 0) goto Lb5
            boolean r6 = r4.C(r10)
            if (r6 == 0) goto Lb5
            goto Le3
        Lb5:
            java.lang.String r6 = r4.x(r9)
            if (r6 != 0) goto Lbc
            goto Le3
        Lbc:
            int r6 = hk.B.a(r15, r13, r6)
            gk.i r11 = r13.f58900a
            boolean r11 = r11.f58925e
            if (r11 != 0) goto Ld0
            boolean r11 = r15.b()
            if (r11 == 0) goto Ld0
            r11 = r21
        Lce:
            r15 = -3
            goto Ld2
        Ld0:
            r11 = r10
            goto Lce
        Ld2:
            if (r6 != r15) goto Le3
            if (r2 != 0) goto Ld8
            if (r11 == 0) goto Le3
        Ld8:
            r4.j()
        Ldb:
            boolean r2 = r4.B()
            r6 = r10
            goto L108
        Le1:
            r21 = r6
        Le3:
            if (r8 == 0) goto Lf2
            fk.v r0 = r8.f59374a
            r1 = 64
            if (r12 >= r1) goto Lf5
            long r1 = r0.f58363c
            long r4 = r16 << r12
            long r1 = r1 | r4
            r0.f58363c = r1
        Lf2:
            r7 = r12
            goto L2e9
        Lf5:
            int r1 = r12 >>> 6
            int r1 = r1 + (-1)
            r2 = r12 & 63
            long[] r0 = r0.f58364d
            r4 = r0[r1]
            long r6 = r16 << r2
            long r4 = r4 | r6
            r0[r1] = r4
            goto Lf2
        L105:
            r21 = r6
            r2 = r10
        L108:
            if (r6 == 0) goto L224
            boolean r2 = hk.B.c(r1, r13)
            if (r2 != 0) goto L16e
            hk.U$a r2 = r0.f59311g
            if (r2 == 0) goto L120
            java.lang.String r6 = r2.f59314a
            boolean r6 = kotlin.jvm.internal.l.c(r6, r7)
            if (r6 == 0) goto L120
            r6 = 0
            r2.f59314a = r6
            goto L16e
        L120:
            int r0 = r14.f59267c
            int[] r1 = r14.f59266b
            r2 = r1[r0]
            r3 = -2
            if (r2 != r3) goto L12f
            r1[r0] = r19
            int r0 = r0 + (-1)
            r14.f59267c = r0
        L12f:
            int r0 = r14.f59267c
            r1 = r19
            if (r0 == r1) goto L138
            int r0 = r0 + r1
            r14.f59267c = r0
        L138:
            int r0 = r4.f59330a
            java.lang.String r0 = r4.A(r10, r0)
            r1 = 6
            int r0 = Gj.A.S(r0, r7, r10, r1)
            hk.u r1 = new hk.u
            java.lang.String r2 = "Encountered an unknown key '"
            java.lang.String r3 = "' at offset "
            java.lang.String r5 = " at path: "
            java.lang.StringBuilder r2 = J3.G.c(r2, r0, r7, r3, r5)
            java.lang.String r3 = r14.a()
            r2.append(r3)
            java.lang.String r3 = "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: "
            r2.append(r3)
            java.lang.CharSequence r3 = r4.t()
            java.lang.CharSequence r0 = O1.q.o(r0, r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L16e:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            byte r2 = r4.w()
            r7 = 8
            if (r2 == r7) goto L184
            r8 = 6
            if (r2 == r8) goto L184
            r4.l()
            r11 = 6
            goto L218
        L184:
            byte r2 = r4.w()
            r8 = r21
            if (r2 != r8) goto L198
            if (r9 == 0) goto L192
            r4.l()
            goto L195
        L192:
            r4.e()
        L195:
            r21 = 1
            goto L184
        L198:
            if (r2 == r7) goto L207
            r8 = 6
            if (r2 != r8) goto L19f
            r11 = r8
            goto L208
        L19f:
            r8 = 9
            if (r2 != r8) goto L1cd
            java.lang.Object r2 = p042bi.v.l0(r6)
            java.lang.Number r2 = (java.lang.Number) r2
            byte r2 = r2.byteValue()
            if (r2 != r7) goto L1b4
            p042bi.s.M(r6)
        L1b2:
            r11 = 6
            goto L20f
        L1b4:
            int r0 = r4.f59330a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "found ] instead of } at path: "
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            java.lang.CharSequence r2 = r4.t()
            hk.u r0 = O1.q.e(r1, r2, r0)
            throw r0
        L1cd:
            r8 = 7
            if (r2 != r8) goto L1fa
            java.lang.Object r2 = p042bi.v.l0(r6)
            java.lang.Number r2 = (java.lang.Number) r2
            byte r2 = r2.byteValue()
            r8 = 6
            if (r2 != r8) goto L1e1
            p042bi.s.M(r6)
            goto L1b2
        L1e1:
            int r0 = r4.f59330a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "found } instead of ] at path: "
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            java.lang.CharSequence r2 = r4.t()
            hk.u r0 = O1.q.e(r1, r2, r0)
            throw r0
        L1fa:
            r8 = 10
            if (r2 == r8) goto L1ff
            goto L1b2
        L1ff:
            java.lang.String r0 = "Unexpected end of input due to malformed JSON during ignoring unknown keys"
            r6 = 0
            r11 = 6
            hk.AbstractC5019a.r(r4, r0, r10, r6, r11)
            throw r6
        L207:
            r11 = 6
        L208:
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            r6.add(r2)
        L20f:
            r4.f()
            int r2 = r6.size()
            if (r2 != 0) goto L195
        L218:
            boolean r2 = r4.B()
            r8 = r11
            r6 = 1
            r7 = -1
        L21f:
            r11 = 0
            r12 = 58
            goto L55
        L224:
            r6 = 1
            r7 = -1
            r8 = 6
            goto L21f
        L228:
            if (r2 != 0) goto L298
            if (r8 == 0) goto L296
            fk.v r0 = r8.f59374a
            dk.e r1 = r0.f58361a
            int r2 = r1.d()
        L234:
            long r4 = r0.f58363c
            r6 = -1
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            hk.v$a r9 = r0.f58362b
            if (r8 == 0) goto L25d
            long r4 = ~r4
            int r4 = java.lang.Long.numberOfTrailingZeros(r4)
            long r5 = r0.f58363c
            long r7 = r16 << r4
            long r5 = r5 | r7
            r0.f58363c = r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.Object r5 = r9.invoke(r1, r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L234
            r7 = r4
            goto L2e9
        L25d:
            r4 = 64
            if (r2 <= r4) goto L296
            long[] r0 = r0.f58364d
            int r2 = r0.length
        L264:
            if (r10 >= r2) goto L296
            int r4 = r10 + 1
            int r5 = r4 * 64
            r11 = r0[r10]
        L26c:
            int r8 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r8 == 0) goto L290
            long r6 = ~r11
            int r6 = java.lang.Long.numberOfTrailingZeros(r6)
            long r7 = r16 << r6
            long r11 = r11 | r7
            int r6 = r6 + r5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Object r7 = r9.invoke(r1, r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L28d
            r0[r10] = r11
            r7 = r6
            goto L2e9
        L28d:
            r6 = -1
            goto L26c
        L290:
            r0[r10] = r11
            r10 = r4
            r6 = -1
            goto L264
        L296:
            r7 = -1
            goto L2e9
        L298:
            gk.i r0 = r13.f58900a
            O1.q.l(r4, r5)
            r20 = 0
            throw r20
        L2a0:
            int r1 = r0.f59310f
            int r2 = r1 % 2
            if (r2 == 0) goto L2a8
            r8 = 1
            goto L2a9
        L2a8:
            r8 = r10
        L2a9:
            if (r8 == 0) goto L2b3
            r2 = -1
            if (r1 == r2) goto L2b9
            boolean r10 = r4.B()
            goto L2b9
        L2b3:
            r1 = 58
            r2 = -1
            r4.h(r1)
        L2b9:
            boolean r1 = r4.c()
            if (r1 == 0) goto L2e6
            if (r8 == 0) goto L2dd
            int r1 = r0.f59310f
            if (r1 != r2) goto L2d1
            int r1 = r4.f59330a
            if (r10 != 0) goto L2ca
            goto L2dd
        L2ca:
            java.lang.String r0 = "Unexpected leading comma"
            r6 = 0
            hk.AbstractC5019a.r(r4, r0, r1, r6, r9)
            throw r6
        L2d1:
            r6 = 0
            int r1 = r4.f59330a
            if (r10 == 0) goto L2d7
            goto L2dd
        L2d7:
            java.lang.String r0 = "Expected comma after the key-value pair"
            hk.AbstractC5019a.r(r4, r0, r1, r6, r9)
            throw r6
        L2dd:
            int r1 = r0.f59310f
            r21 = 1
            int r7 = r1 + 1
            r0.f59310f = r7
            goto L2e9
        L2e6:
            if (r10 != 0) goto L2f4
            r7 = r2
        L2e9:
            hk.a0 r0 = hk.a0.MAP
            if (r3 == r0) goto L2f3
            int[] r0 = r14.f59266b
            int r1 = r14.f59267c
            r0[r1] = r7
        L2f3:
            return r7
        L2f4:
            gk.i r0 = r13.f58900a
            O1.q.l(r4, r5)
            r20 = 0
            throw r20
    }
}
