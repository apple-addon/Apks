package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f58582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.List<java.lang.Integer> f58583b;

    static {
            g3.s r0 = new g3.s
            r1 = 0
            r2 = 3
            r0.<init>(r1, r2)
            return
    }

    public s() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public s(float r1, int r2) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 0
            float r1 = (float) r1
        L6:
            bi.x r2 = p042bi.x.f36258a
            r0.<init>(r1, r2)
            return
    }

    public s(float r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f58582a = r1
            r0.f58583b = r2
            return
    }

    public final p135g3.s a(p135g3.s r4) {
            r3 = this;
            g3.s r0 = new g3.s
            float r1 = r4.f58582a
            float r2 = r3.f58582a
            float r2 = r2 + r1
            java.util.List<java.lang.Integer> r3 = r3.f58583b
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List<java.lang.Integer> r4 = r4.f58583b
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r3 = p042bi.v.u0(r4, r3)
            r0.<init>(r2, r3)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof p135g3.s
            if (r0 != 0) goto L8
            goto L1f
        L8:
            g3.s r3 = (p135g3.s) r3
            float r0 = r3.f58582a
            float r1 = r2.f58582a
            boolean r0 = O1.f.e(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            java.util.List<java.lang.Integer> r2 = r2.f58583b
            java.util.List<java.lang.Integer> r3 = r3.f58583b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f58582a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            java.util.List<java.lang.Integer> r1 = r1.f58583b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PaddingDimension(dp="
            r0.<init>(r1)
            float r1 = r3.f58582a
            java.lang.String r2 = ", resourceIds="
            J3.C1358q.e(r1, r2, r0)
            java.util.List<java.lang.Integer> r3 = r3.f58583b
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
