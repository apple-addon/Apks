package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p422ud.v f76828f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.r f76829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class<? extends p164hd.G<?>> f76830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Class<java.lang.Object> f76831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Class<?> f76832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f76833e;

    static {
            ud.v r0 = new ud.v
            od.r r1 = p303od.r.f67399e
            r4 = 0
            r5 = 0
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            p422ud.v.f76828f = r0
            return
    }

    public v(p303od.r r1, java.lang.Class<?> r2, java.lang.Class<? extends p164hd.G<?>> r3, boolean r4, java.lang.Class<java.lang.Object> r5) {
            r0 = this;
            r0.<init>()
            r0.f76829a = r1
            r0.f76832d = r2
            r0.f76830b = r3
            r0.f76833e = r4
            if (r5 != 0) goto Lf
            java.lang.Class<hd.L> r5 = p164hd.L.class
        Lf:
            r0.f76831c = r5
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ObjectIdInfo: propName="
            r0.<init>(r1)
            od.r r1 = r2.f76829a
            r0.append(r1)
            java.lang.String r1 = ", scope="
            r0.append(r1)
            java.lang.Class<?> r1 = r2.f76832d
            java.lang.String r1 = Bd.g.o(r1)
            r0.append(r1)
            java.lang.String r1 = ", generatorType="
            r0.append(r1)
            java.lang.Class<? extends hd.G<?>> r1 = r2.f76830b
            java.lang.String r1 = Bd.g.o(r1)
            r0.append(r1)
            java.lang.String r1 = ", alwaysAsId="
            r0.append(r1)
            boolean r2 = r2.f76833e
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
