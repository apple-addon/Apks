package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p303od.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.Class<?>[] f76798j = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p422ud.w f76799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p342qd.f<?> f76800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.a f76801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p422ud.C6303a f76802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Class<?>[] f76803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f76804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.List<p422ud.p> f76805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p422ud.v f76806i;

    static {
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]
            p422ud.n.f76798j = r0
            return
    }

    public n(p342qd.f r2, p303od.g r3, p422ud.C6303a r4) {
            r1 = this;
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r1.<init>(r3)
            r3 = 0
            r1.f76799b = r3
            r1.f76800c = r2
            if (r2 != 0) goto Lf
            r1.f76801d = r3
            goto L15
        Lf:
            od.a r2 = r2.c()
            r1.f76801d = r2
        L15:
            r1.f76802e = r4
            r1.f76805h = r0
            return
    }

    public n(p422ud.w r3) {
            r2 = this;
            od.g r0 = r3.f76837d
            r2.<init>(r0)
            r2.f76799b = r3
            od.u r0 = r3.f76834a
            r2.f76800c = r0
            od.a r0 = r0.c()
            r2.f76801d = r0
            ud.a r0 = r3.f76838e
            r2.f76802e = r0
            od.a r3 = r3.f76840g
            ud.v r1 = r3.r(r0)
            if (r1 == 0) goto L21
            ud.v r1 = r3.s(r0, r1)
        L21:
            r2.f76806i = r1
            return
    }

    public static p422ud.n d(p342qd.f<?> r2, p303od.g r3, p422ud.C6303a r4) {
            ud.n r0 = new ud.n
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r0.<init>(r2, r3, r4)
            return r0
    }

    public final java.util.List<p422ud.p> a() {
            r2 = this;
            java.util.List<ud.p> r0 = r2.f76805h
            if (r0 != 0) goto L1a
            ud.w r0 = r2.f76799b
            boolean r1 = r0.f76843j
            if (r1 != 0) goto Ld
            r0.f()
        Ld:
            java.util.LinkedHashMap<java.lang.String, ud.x> r0 = r0.f76844k
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Collection r0 = r0.values()
            r1.<init>(r0)
            r2.f76805h = r1
        L1a:
            java.util.List<ud.p> r2 = r2.f76805h
            return r2
    }

    public final p164hd.InterfaceC5015i.d b() {
            r2 = this;
            ud.a r0 = r2.f76802e
            od.a r1 = r2.f76801d
            if (r1 == 0) goto Ld
            hd.i$d r1 = r1.h(r0)
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r1 = 0
        Le:
            java.lang.Class<?> r0 = r0.f76737c
            qd.f<?> r2 = r2.f76800c
            hd.i$d r2 = r2.d(r0)
            if (r2 == 0) goto L20
            if (r1 != 0) goto L1b
            return r2
        L1b:
            hd.i$d r2 = r1.d(r2)
            return r2
        L20:
            return r1
    }

    public final p422ud.g c() {
            r4 = this;
            r0 = 0
            ud.w r4 = r4.f76799b
            if (r4 != 0) goto L6
            goto L38
        L6:
            boolean r1 = r4.f76843j
            if (r1 != 0) goto Ld
            r4.f()
        Ld:
            java.util.LinkedList<ud.g> r1 = r4.f76848p
            if (r1 == 0) goto L38
            int r1 = r1.size()
            r2 = 0
            r3 = 1
            if (r1 > r3) goto L22
            java.util.LinkedList<ud.g> r4 = r4.f76848p
            java.lang.Object r4 = r4.get(r2)
            ud.g r4 = (p422ud.g) r4
            return r4
        L22:
            java.util.LinkedList<ud.g> r1 = r4.f76848p
            java.lang.Object r1 = r1.get(r2)
            java.util.LinkedList<ud.g> r2 = r4.f76848p
            java.lang.Object r2 = r2.get(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "Multiple 'as-value' properties defined (%s vs %s)"
            r4.g(r2, r1)
            throw r0
        L38:
            return r0
    }
}
