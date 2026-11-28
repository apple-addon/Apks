package Ga;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5244a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5245a;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public f() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public f(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f5244a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Ga.f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ga.f r4 = (Ga.f) r4
            boolean r3 = r3.f5244a
            boolean r4 = r4.f5244a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            boolean r0 = r0.f5244a
            int r0 = java.lang.Boolean.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewControllerCmd(isStrictlyLibrary="
            r0.<init>(r1)
            boolean r2 = r2.f5244a
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
