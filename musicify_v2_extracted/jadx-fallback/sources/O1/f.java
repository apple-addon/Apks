package O1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class f implements java.lang.Comparable<O1.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f14397a;

    public /* synthetic */ f(float r1) {
            r0 = this;
            r0.<init>()
            r0.f14397a = r1
            return
    }

    public static int a(float r1, float r2) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto L12
            boolean r0 = java.lang.Float.isNaN(r2)
            if (r0 == 0) goto Ld
            goto L12
        Ld:
            int r1 = java.lang.Float.compare(r1, r2)
            return r1
        L12:
            r1 = 0
            return r1
    }

    public static final boolean e(float r0, float r1) {
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    public static java.lang.String g(float r1) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 == 0) goto L9
            java.lang.String r1 = "Dp.Unspecified"
            return r1
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = ".dp"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // java.lang.Comparable
    public final int compareTo(O1.f r1) {
            r0 = this;
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            float r0 = r0.f14397a
            int r0 = a(r0, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof O1.f
            if (r0 != 0) goto L5
            goto L11
        L5:
            O1.f r2 = (O1.f) r2
            float r2 = r2.f14397a
            float r1 = r1.f14397a
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            float r0 = r0.f14397a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            float r0 = r0.f14397a
            java.lang.String r0 = g(r0)
            return r0
    }
}
