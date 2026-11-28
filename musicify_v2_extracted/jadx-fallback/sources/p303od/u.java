package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u extends p342qd.g<p303od.v, p303od.u> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final p282nd.e f67403H = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p282nd.e f67404x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f67405y;

    static {
            nd.e r0 = new nd.e
            r0.<init>()
            p303od.u.f67403H = r0
            return
    }

    public u(p303od.u r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.f67405y = r3
            nd.e r1 = r1.f67404x
            r0.f67404x = r1
            return
    }

    public u(p342qd.a r1, p459wd.h r2, p422ud.C r3, Bd.p r4, p342qd.d r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Class<od.v> r1 = p303od.v.class
            int r1 = p342qd.f.a(r1)
            r0.f67405y = r1
            nd.e r1 = p303od.u.f67403H
            r0.f67404x = r1
            return
    }

    public final p422ud.n i(p303od.g r6) {
            r5 = this;
            qd.a r0 = r5.f74283b
            ud.o r0 = r0.f74269a
            r0.getClass()
            ud.n r1 = p422ud.o.h1(r6)
            if (r1 != 0) goto L6a
            boolean r1 = r6.x1()
            r2 = 0
            if (r1 == 0) goto L53
            boolean r1 = r6 instanceof Ad.a
            if (r1 == 0) goto L19
            goto L53
        L19:
            java.lang.annotation.Annotation[] r1 = Bd.g.f1245a
            java.lang.Class<?> r1 = r6.f67370b
            java.lang.Package r3 = r1.getPackage()
            if (r3 != 0) goto L25
            r3 = r2
            goto L29
        L25:
            java.lang.String r3 = r3.getName()
        L29:
            if (r3 == 0) goto L53
            java.lang.String r4 = "java.lang"
            boolean r4 = r3.startsWith(r4)
            if (r4 != 0) goto L3b
            java.lang.String r4 = "java.util"
            boolean r3 = r3.startsWith(r4)
            if (r3 == 0) goto L53
        L3b:
            java.lang.Class<java.util.Collection> r3 = java.util.Collection.class
            boolean r3 = r3.isAssignableFrom(r1)
            if (r3 != 0) goto L4b
            java.lang.Class<java.util.Map> r3 = java.util.Map.class
            boolean r1 = r3.isAssignableFrom(r1)
            if (r1 == 0) goto L53
        L4b:
            ud.a r1 = p422ud.o.i1(r5, r6, r5)
            ud.n r2 = p422ud.n.d(r5, r6, r1)
        L53:
            if (r2 != 0) goto L64
            ud.a r1 = p422ud.o.i1(r5, r6, r5)
            ud.w r2 = new ud.w
            r2.<init>(r6, r5, r1)
            ud.n r5 = new ud.n
            r5.<init>(r2)
            r2 = r5
        L64:
            Bd.j<od.g, ud.n> r5 = r0.f76811b
            r5.b(r6, r2)
            return r2
        L6a:
            return r1
    }

    public final boolean j(p303od.v r1) {
            r0 = this;
            int r0 = r0.f67405y
            int r1 = r1.e()
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            r0 = 1
            return r0
        Lb:
            r0 = 0
            return r0
    }
}
