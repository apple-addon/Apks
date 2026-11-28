package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p478xd.c[] f83802i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p422ud.n f83803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p303od.u f83804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.List<p478xd.c> f83805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p478xd.c[] f83806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p478xd.a f83807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Object f83808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p422ud.g f83809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p498yd.j f83810h;

    static {
            r0 = 0
            xd.c[] r0 = new p478xd.c[r0]
            p478xd.e.f83802i = r0
            return
    }

    public e(p422ud.n r2) {
            r1 = this;
            r1.<init>()
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.f83805c = r0
            r1.f83803a = r2
            return
    }

    public final p478xd.d a() {
            r6 = this;
            java.util.List<xd.c> r0 = r6.f83805c
            if (r0 == 0) goto L42
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            goto L42
        Lb:
            java.util.List<xd.c> r0 = r6.f83805c
            int r1 = r0.size()
            xd.c[] r1 = new p478xd.c[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            xd.c[] r0 = (p478xd.c[]) r0
            od.u r1 = r6.f83804b
            od.n r2 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r1 = r1.g(r2)
            if (r1 == 0) goto L4e
            int r1 = r0.length
            r2 = 0
        L25:
            if (r2 >= r1) goto L4e
            r3 = r0[r2]
            od.u r4 = r6.f83804b
            r3.getClass()
            od.n r5 = p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r4 = r4.g(r5)
            ud.g r3 = r3.f83797h
            java.lang.reflect.Member r3 = r3.j1()
            if (r3 == 0) goto L3f
            Bd.g.c(r3, r4)
        L3f:
            int r2 = r2 + 1
            goto L25
        L42:
            xd.a r0 = r6.f83807e
            if (r0 != 0) goto L4c
            yd.j r0 = r6.f83810h
            if (r0 != 0) goto L4c
            r6 = 0
            return r6
        L4c:
            xd.c[] r0 = p478xd.e.f83802i
        L4e:
            xd.c[] r1 = r6.f83806d
            if (r1 == 0) goto L7d
            int r1 = r1.length
            java.util.List<xd.c> r2 = r6.f83805c
            int r2 = r2.size()
            if (r1 != r2) goto L5c
            goto L7d
        L5c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.util.List<xd.c> r1 = r6.f83805c
            int r1 = r1.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            xd.c[] r6 = r6.f83806d
            int r6 = r6.length
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r6 = new java.lang.Object[]{r1, r6}
            java.lang.String r1 = "Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)"
            java.lang.String r6 = java.lang.String.format(r1, r6)
            r0.<init>(r6)
            throw r0
        L7d:
            xd.a r1 = r6.f83807e
            if (r1 == 0) goto L94
            od.u r2 = r6.f83804b
            od.n r3 = p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r2 = r2.g(r3)
            ud.g r1 = r1.f83779b
            java.lang.reflect.Member r1 = r1.j1()
            if (r1 == 0) goto L94
            Bd.g.c(r1, r2)
        L94:
            ud.g r1 = r6.f83809g
            if (r1 == 0) goto Lb5
            od.u r1 = r6.f83804b
            od.n r2 = p303od.n.CAN_OVERRIDE_ACCESS_MODIFIERS
            boolean r1 = r1.g(r2)
            if (r1 == 0) goto Lb5
            ud.g r1 = r6.f83809g
            od.u r2 = r6.f83804b
            od.n r3 = p303od.n.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r2 = r2.g(r3)
            java.lang.reflect.Member r1 = r1.j1()
            if (r1 == 0) goto Lb5
            Bd.g.c(r1, r2)
        Lb5:
            xd.d r1 = new xd.d
            ud.n r2 = r6.f83803a
            od.g r2 = r2.f67365a
            xd.c[] r3 = r6.f83806d
            r1.<init>(r2, r6, r0, r3)
            return r1
    }
}
