package hk;

/* JADX INFO: renamed from: hk.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5023e extends I.Q0 implements gk.p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gk.AbstractC5005c f59343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<gk.l, kotlin.Unit> f59344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gk.i f59345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f59346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f59347f;

    public AbstractC5023e(gk.AbstractC5005c r2, p308oi.l r3) {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            r1.f59343b = r2
            r1.f59344c = r3
            gk.i r2 = r2.f58900a
            r1.f59345d = r2
            return
    }

    public abstract gk.l C();

    @Override // gk.p
    public final void E(gk.l r2) {
            r1 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = r1.f59346e
            if (r0 == 0) goto L15
            boolean r0 = r2 instanceof gk.y
            if (r0 == 0) goto Le
            goto L15
        Le:
            java.lang.String r1 = r1.f59347f
            hk.S.d(r2, r1)
            r1 = 0
            throw r1
        L15:
            gk.n r0 = gk.n.f58932a
            r1.P(r0, r2)
            return
    }

    public abstract void F(gk.l r1, java.lang.String r2);

    @Override // I.Q0, ek.d
    public final ek.d H(p088dk.e r3) {
            r2 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r0 = r2.f6668a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = p042bi.v.m0(r0)
            if (r0 == 0) goto L1e
            java.lang.String r0 = r2.f59346e
            if (r0 == 0) goto L19
            java.lang.String r0 = r3.h()
            r2.f59347f = r0
        L19:
            ek.d r2 = super.H(r3)
            return r2
        L1e:
            hk.E r0 = new hk.E
            gk.c r1 = r2.f59343b
            oi.l<gk.l, kotlin.Unit> r2 = r2.f59344c
            r0.<init>(r1, r2)
            ek.d r2 = r0.H(r3)
            return r2
    }

    @Override // ek.d
    public final <T> void P(p044bk.j<? super T> r5, T r6) {
            r4 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r0 = r4.f6668a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = p042bi.v.m0(r0)
            gk.c r1 = r4.f59343b
            if (r0 != 0) goto L36
            dk.e r0 = r5.getDescriptor()
            ik.c r2 = r1.f58901b
            dk.e r0 = hk.b0.a(r0, r2)
            dk.i r2 = r0.getKind()
            boolean r2 = r2 instanceof p088dk.d
            if (r2 != 0) goto L2b
            dk.i r0 = r0.getKind()
            dk.i$b r2 = dk.i.b.f56975a
            if (r0 != r2) goto L36
        L2b:
            hk.E r0 = new hk.E
            oi.l<gk.l, kotlin.Unit> r4 = r4.f59344c
            r0.<init>(r1, r4)
            r0.P(r5, r6)
            return
        L36:
            gk.i r0 = r1.f58900a
            boolean r2 = r5 instanceof fk.AbstractC4957b
            if (r2 == 0) goto L43
            gk.a r0 = r0.f58930j
            gk.a r3 = gk.EnumC5003a.NONE
            if (r0 == r3) goto L7d
            goto L6e
        L43:
            gk.a r0 = r0.f58930j
            int[] r3 = hk.S.a.f59301a
            int r0 = r0.ordinal()
            r0 = r3[r0]
            r3 = 1
            if (r0 == r3) goto L7d
            r3 = 2
            if (r0 == r3) goto L7d
            r3 = 3
            if (r0 != r3) goto L77
            dk.e r0 = r5.getDescriptor()
            dk.i r0 = r0.getKind()
            dk.j$a r3 = dk.j.a.f56976a
            boolean r3 = kotlin.jvm.internal.l.c(r0, r3)
            if (r3 != 0) goto L6e
            dk.j$d r3 = dk.j.d.f56979a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r3)
            if (r0 == 0) goto L7d
        L6e:
            dk.e r0 = r5.getDescriptor()
            java.lang.String r0 = hk.S.c(r0, r1)
            goto L7e
        L77:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L7d:
            r0 = 0
        L7e:
            if (r2 == 0) goto Lbc
            r1 = r5
            fk.b r1 = (fk.AbstractC4957b) r1
            if (r6 == 0) goto L9b
            bk.j r1 = D0.n.e(r1, r4, r6)
            if (r0 == 0) goto L99
            hk.S.a(r5, r1, r0)
            dk.e r5 = r1.getDescriptor()
            dk.i r5 = r5.getKind()
            hk.S.b(r5)
        L99:
            r5 = r1
            goto Lbc
        L9b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Value for serializer "
            r4.<init>(r5)
            dk.e r5 = r1.getDescriptor()
            r4.append(r5)
            java.lang.String r5 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        Lbc:
            if (r0 == 0) goto Lca
            dk.e r1 = r5.getDescriptor()
            java.lang.String r1 = r1.h()
            r4.f59346e = r0
            r4.f59347f = r1
        Lca:
            r5.serialize(r4, r6)
            return
    }

    @Override // ek.d
    public final p082de.AbstractC4927f a() {
            r0 = this;
            gk.c r0 = r0.f59343b
            ik.c r0 = r0.f58901b
            return r0
    }

    @Override // I.Q0
    public java.lang.String b(p088dk.e r2, int r3) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "json"
            gk.c r1 = r1.f59343b
            kotlin.jvm.internal.l.g(r1, r0)
            hk.B.d(r2, r1)
            java.lang.String r1 = r2.e(r3)
            return r1
    }

    @Override // ek.d
    public final void b0() {
            r2 = this;
            java.lang.Object r0 = r2.f6668a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = p042bi.v.m0(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L14
            oi.l<gk.l, kotlin.Unit> r2 = r2.f59344c
            gk.w r0 = gk.w.INSTANCE
            r2.invoke(r0)
            return
        L14:
            gk.w r1 = gk.w.INSTANCE
            r2.F(r1, r0)
            return
    }

    @Override // I.Q0
    public final void d(java.lang.Object r2, boolean r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            gk.B r3 = gk.m.a(r3)
            r1.F(r3, r2)
            return
    }

    @Override // ek.d
    /* JADX INFO: renamed from: e */
    public final ek.b mo562e(p088dk.e r6) {
            r5 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r0 = r5.f6668a
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = p042bi.v.m0(r0)
            if (r0 != 0) goto L12
            oi.l<gk.l, kotlin.Unit> r0 = r5.f59344c
            goto L19
        L12:
            Aa.a r0 = new Aa.a
            r1 = 13
            r0.<init>(r5, r1)
        L19:
            dk.i r1 = r6.getKind()
            dk.j$b r2 = dk.j.b.f56977a
            boolean r2 = kotlin.jvm.internal.l.c(r1, r2)
            gk.c r3 = r5.f59343b
            if (r2 != 0) goto L69
            boolean r2 = r1 instanceof p088dk.c
            if (r2 == 0) goto L2c
            goto L69
        L2c:
            dk.j$c r2 = dk.j.c.f56978a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L63
            r1 = 0
            dk.e r1 = r6.g(r1)
            ik.c r2 = r3.f58901b
            dk.e r1 = hk.b0.a(r1, r2)
            dk.i r2 = r1.getKind()
            boolean r4 = r2 instanceof p088dk.d
            if (r4 != 0) goto L55
            dk.i$b r4 = dk.i.b.f56975a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L50
            goto L55
        L50:
            hk.w r5 = O1.q.c(r1)
            throw r5
        L55:
            hk.N r1 = new hk.N
            java.lang.String r2 = "nodeConsumer"
            kotlin.jvm.internal.l.g(r0, r2)
            r1.<init>(r3, r0)
            r0 = 1
            r1.f59287j = r0
            goto L6e
        L63:
            hk.J r1 = new hk.J
            r1.<init>(r3, r0)
            goto L6e
        L69:
            hk.L r1 = new hk.L
            r1.<init>(r3, r0)
        L6e:
            java.lang.String r0 = r5.f59346e
            if (r0 == 0) goto La8
            boolean r2 = r1 instanceof hk.N
            if (r2 == 0) goto L94
            r2 = r1
            hk.N r2 = (hk.N) r2
            java.lang.String r3 = "key"
            gk.B r0 = gk.m.c(r0)
            r2.F(r0, r3)
            java.lang.String r0 = r5.f59347f
            if (r0 != 0) goto L8a
            java.lang.String r0 = r6.h()
        L8a:
            gk.B r6 = gk.m.c(r0)
            java.lang.String r0 = "value"
            r2.F(r6, r0)
            goto La3
        L94:
            java.lang.String r2 = r5.f59347f
            if (r2 != 0) goto L9c
            java.lang.String r2 = r6.h()
        L9c:
            gk.B r6 = gk.m.c(r2)
            r1.F(r6, r0)
        La3:
            r6 = 0
            r5.f59346e = r6
            r5.f59347f = r6
        La8:
            return r1
    }

    @Override // I.Q0
    public final void f(byte r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            gk.B r2 = gk.m.b(r2)
            r1.F(r2, r3)
            return
    }

    @Override // gk.p
    public final gk.AbstractC5005c g() {
            r0 = this;
            gk.c r0 = r0.f59343b
            return r0
    }

    @Override // I.Q0
    public final void h(java.lang.Object r2, char r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r3 = java.lang.String.valueOf(r3)
            gk.B r3 = gk.m.c(r3)
            r1.F(r3, r2)
            return
    }

    @Override // I.Q0
    public final void i(java.lang.Object r2, double r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Double r0 = java.lang.Double.valueOf(r3)
            gk.B r0 = gk.m.b(r0)
            r1.F(r0, r2)
            gk.i r0 = r1.f59345d
            r0.getClass()
            boolean r0 = java.lang.Double.isInfinite(r3)
            if (r0 != 0) goto L24
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 != 0) goto L24
            return
        L24:
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            gk.l r1 = r1.C()
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "output"
            kotlin.jvm.internal.l.g(r1, r4)
            hk.w r4 = new hk.w
            java.lang.String r1 = O1.q.u(r3, r2, r1)
            r4.<init>(r1)
            throw r4
    }

    @Override // I.Q0
    public final void j(java.lang.Object r2, p088dk.e r3, int r4) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "enumDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = r3.e(r4)
            gk.B r3 = gk.m.c(r3)
            r1.F(r3, r2)
            return
    }

    @Override // I.Q0
    public final void k(java.lang.Object r2, float r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            gk.B r0 = gk.m.b(r0)
            r1.F(r0, r2)
            gk.i r0 = r1.f59345d
            r0.getClass()
            boolean r0 = java.lang.Float.isInfinite(r3)
            if (r0 != 0) goto L24
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 != 0) goto L24
            return
        L24:
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            gk.l r1 = r1.C()
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "output"
            kotlin.jvm.internal.l.g(r1, r0)
            hk.w r0 = new hk.w
            java.lang.String r1 = O1.q.u(r3, r2, r1)
            r0.<init>(r1)
            throw r0
    }

    @Override // I.Q0
    public final ek.d l(java.lang.Object r2, p088dk.e r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "inlineDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = hk.W.a(r3)
            if (r0 == 0) goto L18
            hk.d r3 = new hk.d
            r3.<init>(r1, r2)
            return r3
        L18:
            boolean r0 = r3.isInline()
            if (r0 == 0) goto L2c
            fk.F r0 = gk.m.f58931a
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2c
            hk.c r0 = new hk.c
            r0.<init>(r1, r2, r3)
            return r0
        L2c:
            java.lang.Object r3 = r1.f6668a
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r2)
            return r1
    }

    @Override // I.Q0
    public final void m(int r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            gk.B r2 = gk.m.b(r2)
            r1.F(r2, r3)
            return
    }

    @Override // ek.d
    public final void m0() {
            r0 = this;
            return
    }

    @Override // I.Q0
    public final void n(long r2, java.lang.Object r4) {
            r1 = this;
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            gk.B r2 = gk.m.b(r2)
            r1.F(r2, r4)
            return
    }

    @Override // I.Q0
    public final void o(java.lang.Object r2, short r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Short r3 = java.lang.Short.valueOf(r3)
            gk.B r3 = gk.m.b(r3)
            r1.F(r3, r2)
            return
    }

    @Override // I.Q0
    public final void p(java.lang.Object r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            gk.B r3 = gk.m.c(r3)
            r1.F(r3, r2)
            return
    }

    @Override // I.Q0
    public final void q(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.l r2 = r1.C()
            oi.l<gk.l, kotlin.Unit> r1 = r1.f59344c
            r1.invoke(r2)
            return
    }

    @Override // ek.b
    public final boolean u0(p088dk.e r2) {
            r1 = this;
            java.lang.String r0 = "descriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            gk.i r1 = r1.f59345d
            boolean r1 = r1.f58921a
            return r1
    }
}
