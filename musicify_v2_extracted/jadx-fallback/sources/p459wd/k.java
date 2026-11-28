package p459wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p459wd.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.u f82319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.AbstractMap f82320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.HashMap f82321e;

    public k(p303od.u r2, p303od.g r3, java.util.AbstractMap r4, java.util.HashMap r5) {
            r1 = this;
            qd.a r0 = r2.f74283b
            Ad.n r0 = r0.f74271c
            r1.<init>(r3, r0)
            r1.f82319c = r2
            r1.f82320d = r4
            r1.f82321e = r5
            return
    }

    @Override // p440vd.b
    public final java.lang.String a(java.lang.Object r1) {
            r0 = this;
            java.lang.Class r1 = r1.getClass()
            java.lang.String r0 = r0.c(r1)
            return r0
    }

    @Override // p440vd.b
    public final java.lang.String b(java.lang.Class r1, java.lang.Object r2) {
            r0 = this;
            if (r2 != 0) goto L7
            java.lang.String r0 = r0.c(r1)
            return r0
        L7:
            java.lang.Class r1 = r2.getClass()
            java.lang.String r0 = r0.c(r1)
            return r0
    }

    public final java.lang.String c(java.lang.Class<?> r6) {
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            Ad.n r1 = r5.f82317a
            Ad.m r2 = Ad.n.f464d
            od.g r6 = r1.b(r0, r6, r2)
            java.lang.Class<?> r6 = r6.f67370b
            java.lang.String r0 = r6.getName()
            java.util.AbstractMap r1 = r5.f82320d
            monitor-enter(r1)
            java.util.AbstractMap r2 = r5.f82320d     // Catch: java.lang.Throwable -> L43
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L43
            if (r2 != 0) goto L60
            od.u r3 = r5.f82319c     // Catch: java.lang.Throwable -> L43
            r3.getClass()     // Catch: java.lang.Throwable -> L43
            od.n r4 = p303od.n.USE_ANNOTATIONS     // Catch: java.lang.Throwable -> L43
            boolean r3 = r3.g(r4)     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L45
            od.u r2 = r5.f82319c     // Catch: java.lang.Throwable -> L43
            od.g r3 = r2.b(r6)     // Catch: java.lang.Throwable -> L43
            ud.n r2 = r2.f(r3)     // Catch: java.lang.Throwable -> L43
            od.u r3 = r5.f82319c     // Catch: java.lang.Throwable -> L43
            od.a r3 = r3.c()     // Catch: java.lang.Throwable -> L43
            ud.a r2 = r2.f76802e     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = r3.L(r2)     // Catch: java.lang.Throwable -> L43
            goto L45
        L43:
            r5 = move-exception
            goto L62
        L45:
            if (r2 != 0) goto L5b
            java.lang.String r6 = r6.getName()     // Catch: java.lang.Throwable -> L43
            r2 = 46
            int r2 = r6.lastIndexOf(r2)     // Catch: java.lang.Throwable -> L43
            if (r2 >= 0) goto L54
            goto L5a
        L54:
            int r2 = r2 + 1
            java.lang.String r6 = r6.substring(r2)     // Catch: java.lang.Throwable -> L43
        L5a:
            r2 = r6
        L5b:
            java.util.AbstractMap r5 = r5.f82320d     // Catch: java.lang.Throwable -> L43
            r5.put(r0, r2)     // Catch: java.lang.Throwable -> L43
        L60:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            return r2
        L62:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L43
            throw r5
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.Class<wd.k> r0 = p459wd.k.class
            java.lang.String r0 = r0.getName()
            java.util.HashMap r1 = r1.f82321e
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            java.lang.String r0 = "[%s; id-to-type=%s]"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }
}
