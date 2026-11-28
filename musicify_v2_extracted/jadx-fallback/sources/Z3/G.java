package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Z3.G f27979c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27981b;

    static {
            Z3.G r0 = new Z3.G
            r1 = 0
            r0.<init>(r1, r1)
            Z3.G.f27979c = r0
            return
    }

    public G(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f27980a = r1
            r0.f27981b = r3
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L23
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<Z3.G> r3 = Z3.G.class
            if (r3 == r2) goto L10
            goto L23
        L10:
            Z3.G r7 = (Z3.G) r7
            long r2 = r6.f27980a
            long r4 = r7.f27980a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L23
            long r2 = r6.f27981b
            long r6 = r7.f27981b
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 != 0) goto L23
            return r0
        L23:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            long r0 = r3.f27980a
            int r0 = (int) r0
            int r0 = r0 * 31
            long r1 = r3.f27981b
            int r3 = (int) r1
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[timeUs="
            r0.<init>(r1)
            long r1 = r3.f27980a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f27981b
            java.lang.String r3 = "]"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
