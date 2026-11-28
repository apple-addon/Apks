package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p422ud.g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p422ud.l f76783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.g f76784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f76785f;

    public k(p422ud.l r1, p303od.g r2, p422ud.D r3, L4.h r4, int r5) {
            r0 = this;
            r0.<init>(r3, r4)
            r0.f76783d = r1
            r0.f76784e = r2
            r0.f76785f = r5
            return
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.Class<?> T0() {
            r0 = this;
            od.g r0 = r0.f76784e
            java.lang.Class<?> r0 = r0.f67370b
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p303od.g V0() {
            r0 = this;
            od.g r0 = r0.f76784e
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            java.lang.Class<ud.k> r1 = p422ud.k.class
            boolean r1 = Bd.g.k(r1, r5)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            ud.k r5 = (p422ud.k) r5
            ud.l r1 = r5.f76783d
            ud.l r3 = r4.f76783d
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L21
            int r5 = r5.f76785f
            int r4 = r4.f76785f
            if (r5 != r4) goto L21
            return r0
        L21:
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Class<?> h1() {
            r0 = this;
            ud.l r0 = r0.f76783d
            java.lang.Class r0 = r0.h1()
            return r0
    }

    public final int hashCode() {
            r1 = this;
            ud.l r0 = r1.f76783d
            int r0 = r0.hashCode()
            int r1 = r1.f76785f
            int r0 = r0 + r1
            return r0
    }

    @Override // p422ud.g
    public final java.lang.reflect.Member j1() {
            r0 = this;
            ud.l r0 = r0.f76783d
            java.lang.reflect.Member r0 = r0.j1()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Object k1(java.lang.Object r2) throws java.lang.UnsupportedOperationException {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            ud.l r1 = r1.f76783d
            java.lang.Class r1 = r1.h1()
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "Cannot call getValue() on constructor parameter of "
            java.lang.String r1 = r0.concat(r1)
            r2.<init>(r1)
            throw r2
    }

    @Override // p422ud.g
    public final p082de.AbstractC4927f n1(L4.h r3) {
            r2 = this;
            L4.h r0 = r2.f76771c
            if (r3 != r0) goto L5
            return r2
        L5:
            ud.l r0 = r2.f76783d
            L4.h[] r1 = r0.f76786d
            int r2 = r2.f76785f
            r1[r2] = r3
            ud.k r2 = r0.o1(r2)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[parameter #"
            r0.<init>(r1)
            int r1 = r2.f76785f
            r0.append(r1)
            java.lang.String r1 = ", annotations: "
            r0.append(r1)
            L4.h r2 = r2.f76771c
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
