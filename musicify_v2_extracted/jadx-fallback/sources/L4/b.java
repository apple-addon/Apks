package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final L4.b f11570g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Typeface f11576f;

    static {
            L4.b r0 = new L4.b
            r5 = -1
            r6 = 0
            r1 = -1
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            L4.b.f11570g = r0
            return
    }

    public b(int r1, int r2, int r3, int r4, int r5, android.graphics.Typeface r6) {
            r0 = this;
            r0.<init>()
            r0.f11571a = r1
            r0.f11572b = r2
            r0.f11573c = r3
            r0.f11574d = r4
            r0.f11575e = r5
            r0.f11576f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3b
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<L4.b> r3 = L4.b.class
            if (r3 == r2) goto L10
            goto L3b
        L10:
            L4.b r5 = (L4.b) r5
            int r2 = r4.f11571a
            int r3 = r5.f11571a
            if (r2 != r3) goto L3b
            int r2 = r4.f11572b
            int r3 = r5.f11572b
            if (r2 != r3) goto L3b
            int r2 = r4.f11573c
            int r3 = r5.f11573c
            if (r2 != r3) goto L3b
            int r2 = r4.f11574d
            int r3 = r5.f11574d
            if (r2 != r3) goto L3b
            int r2 = r4.f11575e
            int r3 = r5.f11575e
            if (r2 != r3) goto L3b
            android.graphics.Typeface r4 = r4.f11576f
            android.graphics.Typeface r5 = r5.f11576f
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L3b
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r7 = this;
            int r0 = r7.f11571a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r7.f11572b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            int r0 = r7.f11573c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r0 = r7.f11574d
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r0 = r7.f11575e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            android.graphics.Typeface r6 = r7.f11576f
            java.lang.Object[] r7 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6}
            int r7 = java.util.Objects.hash(r7)
            return r7
    }
}
