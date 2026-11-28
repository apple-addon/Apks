package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends p422ud.g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Class<?> f76725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.g f76726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f76727f;

    public E(p422ud.C6303a r2, java.lang.Class r3, java.lang.String r4, p303od.g r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            r1.f76725d = r3
            r1.f76726e = r5
            r1.f76727f = r4
            return
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.Class<?> T0() {
            r0 = this;
            od.g r0 = r0.f76726e
            java.lang.Class<?> r0 = r0.f67370b
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p303od.g V0() {
            r0 = this;
            od.g r0 = r0.f76726e
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            java.lang.Class<ud.E> r1 = p422ud.E.class
            boolean r1 = Bd.g.k(r1, r5)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            ud.E r5 = (p422ud.E) r5
            java.lang.Class<?> r1 = r5.f76725d
            java.lang.Class<?> r3 = r4.f76725d
            if (r1 != r3) goto L21
            java.lang.String r5 = r5.f76727f
            java.lang.String r4 = r4.f76727f
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.f76727f
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Class<?> h1() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f76725d
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f76727f
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.reflect.Member j1() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Object k1(java.lang.Object r3) throws java.lang.IllegalArgumentException {
            r2 = this;
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot get virtual property '"
            r0.<init>(r1)
            java.lang.String r2 = r2.f76727f
            java.lang.String r1 = "'"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            r3.<init>(r2)
            throw r3
    }

    @Override // p422ud.g
    public final p082de.AbstractC4927f n1(L4.h r1) {
            r0 = this;
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[virtual "
            r0.<init>(r1)
            java.lang.String r2 = r2.i1()
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
