package G5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f5052a;

    public n(java.util.List<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f5052a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r2 = 1
            return r2
        L4:
            if (r3 == 0) goto L1e
            java.lang.Class r0 = r3.getClass()
            java.lang.Class<G5.n> r1 = G5.n.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L13
            goto L1e
        L13:
            G5.n r3 = (G5.n) r3
            java.lang.Object r2 = r2.f5052a
            java.lang.Object r3 = r3.f5052a
            boolean r2 = r2.equals(r3)
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Object r0 = r0.f5052a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.Object r6 = r6.f5052a
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.String r3 = "] }"
            r4 = 0
            java.lang.String r1 = ", "
            java.lang.String r2 = "WindowLayoutInfo{ DisplayFeatures["
            r5 = 56
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
