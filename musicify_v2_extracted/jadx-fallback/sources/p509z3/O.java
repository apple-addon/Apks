package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f86555c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f86556d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p509z3.N f86557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uf.E<java.lang.Integer> f86558b;

    static {
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.O.f86555c = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.O.f86556d = r0
            return
    }

    public O(p509z3.N r3, java.util.List<java.lang.Integer> r4) {
            r2 = this;
            r2.<init>()
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L2a
            java.lang.Object r0 = java.util.Collections.min(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 < 0) goto L24
            java.lang.Object r0 = java.util.Collections.max(r4)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r1 = r3.f86550a
            if (r0 >= r1) goto L24
            goto L2a
        L24:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            r2.<init>()
            throw r2
        L2a:
            r2.f86557a = r3
            Uf.E r3 = Uf.E.y(r4)
            r2.f86558b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L27
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.O> r3 = p509z3.O.class
            if (r3 == r2) goto L10
            goto L27
        L10:
            z3.O r5 = (p509z3.O) r5
            z3.N r2 = r4.f86557a
            z3.N r3 = r5.f86557a
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L27
            Uf.E<java.lang.Integer> r4 = r4.f86558b
            Uf.E<java.lang.Integer> r5 = r5.f86558b
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            z3.N r0 = r1.f86557a
            int r0 = r0.hashCode()
            Uf.E<java.lang.Integer> r1 = r1.f86558b
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            int r1 = r1 + r0
            return r1
    }
}
