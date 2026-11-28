package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f65964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f65965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f65966c;

    public c0(java.lang.String r1, boolean r2) {
            r0 = this;
            r0.<init>()
            p283ne.C5538m.e(r1)
            r0.f65964a = r1
            java.lang.String r1 = "com.google.android.gms"
            p283ne.C5538m.e(r1)
            r0.f65965b = r1
            r0.f65966c = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p283ne.c0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            ne.c0 r5 = (p283ne.c0) r5
            java.lang.String r1 = r5.f65964a
            java.lang.String r3 = r4.f65964a
            boolean r1 = p283ne.C5537l.a(r3, r1)
            if (r1 == 0) goto L2e
            java.lang.String r1 = r4.f65965b
            java.lang.String r3 = r5.f65965b
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L2e
            r1 = 0
            boolean r1 = p283ne.C5537l.a(r1, r1)
            if (r1 == 0) goto L2e
            boolean r4 = r4.f65966c
            boolean r5 = r5.f65966c
            if (r4 != r5) goto L2e
            return r0
        L2e:
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 4225(0x1081, float:5.92E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r1 = r4.f65966c
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = r4.f65964a
            java.lang.String r4 = r4.f65965b
            r3 = 0
            java.lang.Object[] r4 = new java.lang.Object[]{r2, r4, r3, r0, r1}
            int r4 = java.util.Arrays.hashCode(r4)
            return r4
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f65964a
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 0
            p283ne.C5538m.h(r0)
            throw r0
    }
}
