package p518zd;

/* JADX INFO: renamed from: zd.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7077s extends p518zd.U<java.lang.Object> implements p478xd.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p422ud.g f87419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f87420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.c f87421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f87422f;

    /* JADX INFO: renamed from: zd.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p440vd.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p440vd.d f87423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f87424b;

        public a(p440vd.d r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.f87423a = r1
                r0.f87424b = r2
                return
        }

        @Override // p440vd.d
        public final p440vd.d a(p303od.c r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // p440vd.d
        public final java.lang.String b() {
                r0 = this;
                vd.d r0 = r0.f87423a
                java.lang.String r0 = r0.b()
                return r0
        }

        @Override // p440vd.d
        public final hd.A.a c() {
                r0 = this;
                vd.d r0 = r0.f87423a
                hd.A$a r0 = r0.c()
                return r0
        }

        @Override // p440vd.d
        public final p264md.a e(com.fasterxml.jackson.core.f r2, p264md.a r3) throws java.io.IOException {
                r1 = this;
                java.lang.Object r0 = r1.f87424b
                r3.f65459a = r0
                vd.d r1 = r1.f87423a
                md.a r1 = r1.e(r2, r3)
                return r1
        }

        @Override // p440vd.d
        public final p264md.a f(com.fasterxml.jackson.core.f r1, p264md.a r2) throws java.io.IOException {
                r0 = this;
                vd.d r0 = r0.f87423a
                md.a r0 = r0.f(r1, r2)
                return r0
        }
    }

    public C7077s(p422ud.g r2, p303od.l<?> r3) {
            r1 = this;
            od.g r0 = r2.V0()
            r1.<init>(r0)
            r1.f87419c = r2
            r1.f87420d = r3
            r2 = 0
            r1.f87421e = r2
            r2 = 1
            r1.f87422f = r2
            return
    }

    public C7077s(p518zd.C7077s r2, p303od.c r3, p303od.l<?> r4, boolean r5) {
            r1 = this;
            java.lang.Class<T> r0 = r2.f87388a
            if (r0 != 0) goto L6
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
        L6:
            r1.<init>(r0)
            ud.g r2 = r2.f87419c
            r1.f87419c = r2
            r1.f87420d = r4
            r1.f87421e = r3
            r1.f87422f = r5
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r7, p303od.c r8) throws p303od.i {
            r6 = this;
            boolean r0 = r6.f87422f
            od.c r1 = r6.f87421e
            od.l<java.lang.Object> r2 = r6.f87420d
            if (r2 != 0) goto L60
            ud.g r3 = r6.f87419c
            od.g r3 = r3.V0()
            od.n r4 = p303od.n.USE_STATIC_TYPING
            od.u r5 = r7.f67407a
            boolean r4 = r5.g(r4)
            if (r4 != 0) goto L24
            java.lang.Class<?> r4 = r3.f67370b
            int r4 = r4.getModifiers()
            boolean r4 = java.lang.reflect.Modifier.isFinal(r4)
            if (r4 == 0) goto L68
        L24:
            od.l r7 = r7.k(r3, r8)
            java.lang.Class<?> r3 = r3.f67370b
            boolean r4 = r3.isPrimitive()
            r5 = 0
            if (r4 == 0) goto L3e
            java.lang.Class r4 = java.lang.Integer.TYPE
            if (r3 == r4) goto L4f
            java.lang.Class r4 = java.lang.Boolean.TYPE
            if (r3 == r4) goto L4f
            java.lang.Class r4 = java.lang.Double.TYPE
            if (r3 == r4) goto L4f
            goto L53
        L3e:
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            if (r3 == r4) goto L4f
            java.lang.Class<java.lang.Integer> r4 = java.lang.Integer.class
            if (r3 == r4) goto L4f
            java.lang.Class<java.lang.Boolean> r4 = java.lang.Boolean.class
            if (r3 == r4) goto L4f
            java.lang.Class<java.lang.Double> r4 = java.lang.Double.class
            if (r3 == r4) goto L4f
            goto L53
        L4f:
            boolean r5 = Bd.g.m(r7)
        L53:
            if (r1 != r8) goto L5a
            if (r2 != r7) goto L5a
            if (r5 != r0) goto L5a
            goto L68
        L5a:
            zd.s r0 = new zd.s
            r0.<init>(r6, r8, r7, r5)
            return r0
        L60:
            od.l r7 = r7.q(r2, r8)
            if (r1 != r8) goto L69
            if (r2 != r7) goto L69
        L68:
            return r6
        L69:
            zd.s r1 = new zd.s
            r1.<init>(r6, r8, r7, r0)
            return r1
    }

    @Override // p303od.l
    public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            ud.g r0 = r3.f87419c
            java.lang.Object r1 = r0.k1(r4)     // Catch: java.lang.Exception -> Lc
            if (r1 != 0) goto Le
            r6.h(r5)     // Catch: java.lang.Exception -> Lc
            return
        Lc:
            r3 = move-exception
            goto L20
        Le:
            od.l<java.lang.Object> r2 = r3.f87420d     // Catch: java.lang.Exception -> Lc
            if (r2 != 0) goto L1c
            java.lang.Class r2 = r1.getClass()     // Catch: java.lang.Exception -> Lc
            od.c r3 = r3.f87421e     // Catch: java.lang.Exception -> Lc
            od.l r2 = r6.l(r2, r3)     // Catch: java.lang.Exception -> Lc
        L1c:
            r2.f(r1, r5, r6)     // Catch: java.lang.Exception -> Lc
            return
        L20:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = r0.getName()
            r5.append(r0)
            java.lang.String r0 = "()"
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            p518zd.U.n(r6, r3, r4, r5)
            r3 = 0
            throw r3
    }

    @Override // p303od.l
    public final void g(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6, p440vd.d r7) throws java.io.IOException {
            r3 = this;
            ud.g r0 = r3.f87419c
            java.lang.Object r1 = r0.k1(r4)     // Catch: java.lang.Exception -> Lc
            if (r1 != 0) goto Le
            r6.h(r5)     // Catch: java.lang.Exception -> Lc
            return
        Lc:
            r3 = move-exception
            goto L3b
        Le:
            od.l<java.lang.Object> r2 = r3.f87420d     // Catch: java.lang.Exception -> Lc
            if (r2 != 0) goto L1d
            java.lang.Class r2 = r1.getClass()     // Catch: java.lang.Exception -> Lc
            od.c r3 = r3.f87421e     // Catch: java.lang.Exception -> Lc
            od.l r2 = r6.m(r2, r3)     // Catch: java.lang.Exception -> Lc
            goto L32
        L1d:
            boolean r3 = r3.f87422f     // Catch: java.lang.Exception -> Lc
            if (r3 == 0) goto L32
            com.fasterxml.jackson.core.k r3 = com.fasterxml.jackson.core.k.VALUE_STRING     // Catch: java.lang.Exception -> Lc
            md.a r3 = r7.d(r4, r3)     // Catch: java.lang.Exception -> Lc
            md.a r3 = r7.e(r5, r3)     // Catch: java.lang.Exception -> Lc
            r2.f(r1, r5, r6)     // Catch: java.lang.Exception -> Lc
            r7.f(r5, r3)     // Catch: java.lang.Exception -> Lc
            return
        L32:
            zd.s$a r3 = new zd.s$a     // Catch: java.lang.Exception -> Lc
            r3.<init>(r7, r4)     // Catch: java.lang.Exception -> Lc
            r2.g(r1, r5, r6, r3)     // Catch: java.lang.Exception -> Lc
            return
        L3b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = r0.getName()
            r5.append(r7)
            java.lang.String r7 = "()"
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            p518zd.U.n(r6, r3, r4, r5)
            r3 = 0
            throw r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "(@JsonValue serializer for method "
            r0.<init>(r1)
            ud.g r2 = r2.f87419c
            java.lang.Class r1 = r2.h1()
            r0.append(r1)
            java.lang.String r1 = "#"
            r0.append(r1)
            java.lang.String r2 = r2.getName()
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
