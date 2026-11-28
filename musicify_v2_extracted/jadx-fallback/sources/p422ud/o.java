package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p082de.AbstractC4927f implements java.io.Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p422ud.n f76807c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p422ud.n f76808d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p422ud.n f76809e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p422ud.n f76810f = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bd.j<p303od.g, p422ud.n> f76811b;

    static {
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            Ad.k r1 = Ad.k.J1(r0)
            ud.a r2 = new ud.a
            r2.<init>(r0)
            r0 = 0
            ud.n r1 = p422ud.n.d(r0, r1, r2)
            p422ud.o.f76807c = r1
            java.lang.Class r1 = java.lang.Boolean.TYPE
            Ad.k r2 = Ad.k.J1(r1)
            ud.a r3 = new ud.a
            r3.<init>(r1)
            ud.n r1 = p422ud.n.d(r0, r2, r3)
            p422ud.o.f76808d = r1
            java.lang.Class r1 = java.lang.Integer.TYPE
            Ad.k r2 = Ad.k.J1(r1)
            ud.a r3 = new ud.a
            r3.<init>(r1)
            ud.n r1 = p422ud.n.d(r0, r2, r3)
            p422ud.o.f76809e = r1
            java.lang.Class r1 = java.lang.Long.TYPE
            Ad.k r2 = Ad.k.J1(r1)
            ud.a r3 = new ud.a
            r3.<init>(r1)
            ud.n r0 = p422ud.n.d(r0, r2, r3)
            p422ud.o.f76810f = r0
            return
    }

    public o() {
            r3 = this;
            r0 = 0
            r1 = 28
            r3.<init>(r0, r1)
            Bd.j r0 = new Bd.j
            r1 = 16
            r2 = 64
            r0.<init>(r1, r2)
            r3.f76811b = r0
            return
    }

    public static p422ud.n h1(p303od.g r1) {
            java.lang.Class<?> r1 = r1.f67370b
            boolean r0 = r1.isPrimitive()
            if (r0 == 0) goto L1d
            java.lang.Class r0 = java.lang.Boolean.TYPE
            if (r1 != r0) goto Lf
            ud.n r1 = p422ud.o.f76808d
            return r1
        Lf:
            java.lang.Class r0 = java.lang.Integer.TYPE
            if (r1 != r0) goto L16
            ud.n r1 = p422ud.o.f76809e
            return r1
        L16:
            java.lang.Class r0 = java.lang.Long.TYPE
            if (r1 != r0) goto L24
            ud.n r1 = p422ud.o.f76810f
            return r1
        L1d:
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r1 != r0) goto L24
            ud.n r1 = p422ud.o.f76807c
            return r1
        L24:
            r1 = 0
            return r1
    }

    public static p422ud.C6303a i1(p342qd.f r12, p303od.g r13, p342qd.f r14) {
            r13.getClass()
            boolean r0 = r13 instanceof Ad.a
            if (r0 == 0) goto L18
            if (r12 == 0) goto L10
            qd.g r12 = (p342qd.g) r12
            ud.C r12 = r12.f74286d
            r12.getClass()
        L10:
            ud.a r12 = new ud.a
            java.lang.Class<?> r13 = r13.f67370b
            r12.<init>(r13)
            return r12
        L18:
            ud.b r0 = new ud.b
            r0.<init>(r12, r13, r14)
            java.lang.annotation.Annotation[] r1 = Bd.g.f1245a
            r1 = 0
            boolean r1 = r13.v1(r1)
            if (r1 != 0) goto L3c
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            boolean r1 = r13.v1(r1)
            if (r1 == 0) goto L2f
            goto L3c
        L2f:
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 8
            r1.<init>(r2)
            r2 = 0
            Bd.g.b(r13, r1, r2)
        L3a:
            r5 = r1
            goto L3f
        L3c:
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            goto L3a
        L3f:
            ud.a r2 = new ud.a
            Bd.a r7 = r0.c(r5)
            qd.a r12 = r12.f74283b
            Ad.n r11 = r12.f74271c
            Ad.m r8 = r0.f76752c
            od.a r9 = r0.f76750a
            java.lang.Class<?> r4 = r0.f76753d
            r6 = 0
            r3 = r13
            r10 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r2
    }
}
