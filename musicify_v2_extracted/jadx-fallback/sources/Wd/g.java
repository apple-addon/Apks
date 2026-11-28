package Wd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public final class g implements ke.a.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Wd.g f25002c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f25003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f25004b;

    static {
            Wd.f r0 = new Wd.f
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.f25000a = r1
            Wd.g r1 = new Wd.g
            r1.<init>(r0)
            Wd.g.f25002c = r1
            return
    }

    public g(Wd.f r2) {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = r2.f25000a
            boolean r0 = r0.booleanValue()
            r1.f25003a = r0
            java.lang.String r2 = r2.f25001b
            r1.f25004b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Wd.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Wd.g r5 = (Wd.g) r5
            r5.getClass()
            r1 = 0
            boolean r1 = p283ne.C5537l.a(r1, r1)
            if (r1 == 0) goto L27
            boolean r1 = r4.f25003a
            boolean r3 = r5.f25003a
            if (r1 != r3) goto L27
            java.lang.String r4 = r4.f25004b
            java.lang.String r5 = r5.f25004b
            boolean r4 = p283ne.C5537l.a(r4, r5)
            if (r4 == 0) goto L27
            return r0
        L27:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.f25003a
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r2 = r2.f25004b
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r0, r2}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }
}
