package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final od.c.a f83778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p422ud.g f83779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p303od.l<java.lang.Object> f83780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p518zd.C7078t f83781d;

    public a(od.c.a r1, p422ud.g r2, p303od.l r3) {
            r0 = this;
            r0.<init>()
            r0.f83779b = r2
            r0.f83778a = r1
            r0.f83780c = r3
            boolean r1 = r3 instanceof p518zd.C7078t
            if (r1 == 0) goto L11
            zd.t r3 = (p518zd.C7078t) r3
            r0.f83781d = r3
        L11:
            return
    }

    public final void a(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.lang.Exception {
            r2 = this;
            ud.g r0 = r2.f83779b
            java.lang.Object r3 = r0.k1(r3)
            if (r3 != 0) goto L9
            return
        L9:
            boolean r1 = r3 instanceof java.util.Map
            if (r1 == 0) goto L1d
            zd.t r0 = r2.f83781d
            if (r0 == 0) goto L17
            java.util.Map r3 = (java.util.Map) r3
            r0.s(r3, r4, r5)
            return
        L17:
            od.l<java.lang.Object> r2 = r2.f83780c
            r2.f(r3, r4, r5)
            return
        L1d:
            java.lang.String r2 = r0.getName()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Value returned by 'any-getter' "
            r4.<init>(r0)
            r4.append(r2)
            java.lang.String r2 = "() not java.util.Map but "
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            r5.u(r2)
            r2 = 0
            throw r2
    }
}
