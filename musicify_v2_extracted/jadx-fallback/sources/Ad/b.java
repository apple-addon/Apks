package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements java.lang.Comparable<Ad.b>, java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Class<?> f424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f425c;

    public b() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f424b = r0
            r1.f423a = r0
            r0 = 0
            r1.f425c = r0
            return
    }

    @Override // java.lang.Comparable
    public final int compareTo(Ad.b r1) {
            r0 = this;
            Ad.b r1 = (Ad.b) r1
            java.lang.String r0 = r0.f423a
            java.lang.String r1 = r1.f423a
            int r0 = r0.compareTo(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<Ad.b> r3 = Ad.b.class
            if (r2 == r3) goto L11
            return r1
        L11:
            Ad.b r5 = (Ad.b) r5
            java.lang.Class<?> r5 = r5.f424b
            java.lang.Class<?> r4 = r4.f424b
            if (r5 != r4) goto L1a
            return r0
        L1a:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f425c
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f423a
            return r0
    }
}
