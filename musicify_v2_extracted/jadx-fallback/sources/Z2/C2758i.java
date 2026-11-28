package Z2;

/* JADX INFO: renamed from: Z2.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2758i implements X2.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27770a;

    public C2758i(int r1) {
            r0 = this;
            r0.<init>()
            r0.f27770a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Z2.C2758i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z2.i r4 = (Z2.C2758i) r4
            int r3 = r3.f27770a
            int r4 = r4.f27770a
            if (r3 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f27770a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AppWidgetId(appWidgetId="
            r0.<init>(r1)
            int r2 = r2.f27770a
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
