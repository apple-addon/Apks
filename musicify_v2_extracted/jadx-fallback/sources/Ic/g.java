package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g<T> implements Ic.m<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List f7588b;

    public g(java.util.ArrayList r2) {
            r1 = this;
            r1.<init>()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto Lc
            r1.f7588b = r2
            return
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "MultiTransformation must contain at least one Transformation"
            r1.<init>(r2)
            throw r1
    }

    @java.lang.SafeVarargs
    public g(Ic.m<T>... r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.length
            if (r0 == 0) goto Lf
            java.util.List r2 = java.util.Arrays.asList(r2)
            java.util.List r2 = (java.util.List) r2
            r1.f7588b = r2
            return
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "MultiTransformation must contain at least one Transformation"
            r1.<init>(r2)
            throw r1
    }

    @Override // Ic.m
    public final Kc.v<T> a(android.content.Context r4, Kc.v<T> r5, int r6, int r7) {
            r3 = this;
            java.util.List r3 = r3.f7588b
            java.util.Iterator r3 = r3.iterator()
            r0 = r5
        L7:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2a
            java.lang.Object r1 = r3.next()
            Ic.m r1 = (Ic.m) r1
            Kc.v r1 = r1.a(r4, r0, r6, r7)
            if (r0 == 0) goto L28
            boolean r2 = r0.equals(r5)
            if (r2 != 0) goto L28
            boolean r2 = r0.equals(r1)
            if (r2 != 0) goto L28
            r0.b()
        L28:
            r0 = r1
            goto L7
        L2a:
            return r0
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r2) {
            r1 = this;
            java.util.List r1 = r1.f7588b
            java.util.Iterator r1 = r1.iterator()
        L6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L16
            java.lang.Object r0 = r1.next()
            Ic.m r0 = (Ic.m) r0
            r0.b(r2)
            goto L6
        L16:
            return
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ic.g
            if (r0 == 0) goto Lf
            Ic.g r2 = (Ic.g) r2
            java.util.List r1 = r1.f7588b
            java.util.List r2 = r2.f7588b
            boolean r1 = r1.equals(r2)
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r0 = this;
            java.util.List r0 = r0.f7588b
            int r0 = r0.hashCode()
            return r0
    }
}
