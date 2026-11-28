package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ba.l0 f1160c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a<java.lang.Integer> f1162b;

    static {
            Ba.l0 r0 = new Ba.l0
            Ba.k0 r1 = new Ba.k0
            r2 = 0
            r1.<init>(r2)
            r2 = 0
            r0.<init>(r1, r2)
            Ba.l0.f1160c = r0
            return
    }

    public l0(p308oi.a r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f1161a = r2
            r0.f1162b = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ba.l0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ba.l0 r5 = (Ba.l0) r5
            boolean r1 = r5.f1161a
            boolean r3 = r4.f1161a
            if (r3 == r1) goto L13
            return r2
        L13:
            oi.a<java.lang.Integer> r4 = r4.f1162b
            oi.a<java.lang.Integer> r5 = r5.f1162b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            boolean r0 = r1.f1161a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            oi.a<java.lang.Integer> r1 = r1.f1162b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FloatingElementColorScheme(isDark="
            r0.<init>(r1)
            boolean r1 = r2.f1161a
            r0.append(r1)
            java.lang.String r1 = ", calculatedBackgroundColor="
            r0.append(r1)
            oi.a<java.lang.Integer> r2 = r2.f1162b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
