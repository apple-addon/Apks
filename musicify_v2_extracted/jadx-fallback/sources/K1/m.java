package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K1.m f9884c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9886b;

    static {
            K1.m r0 = new K1.m
            r1 = 0
            long r2 = O1.q.k(r1)
            long r4 = O1.q.k(r1)
            r0.<init>(r2, r4)
            K1.m.f9884c = r0
            return
    }

    public m(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f9885a = r1
            r0.f9886b = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof K1.m
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K1.m r8 = (K1.m) r8
            long r3 = r8.f9885a
            long r5 = r7.f9885a
            boolean r1 = O1.p.a(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f9886b
            long r7 = r8.f9886b
            boolean r7 = O1.p.a(r3, r7)
            if (r7 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            O1.r[] r0 = O1.p.f14408b
            long r0 = r3.f9885a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f9886b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextIndent(firstLine="
            r0.<init>(r1)
            long r1 = r3.f9885a
            java.lang.String r1 = O1.p.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", restLine="
            r0.append(r1)
            long r1 = r3.f9886b
            java.lang.String r3 = O1.p.e(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
