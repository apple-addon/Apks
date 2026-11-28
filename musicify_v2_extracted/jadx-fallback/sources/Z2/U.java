package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U implements X2.s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27685a;

    public U(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f27685a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L3
            goto L12
        L3:
            boolean r0 = r2 instanceof Z2.U
            if (r0 != 0) goto L8
            goto L10
        L8:
            Z2.U r2 = (Z2.U) r2
            boolean r1 = r1.f27685a
            boolean r2 = r2.f27685a
            if (r1 == r2) goto L12
        L10:
            r1 = 0
            return r1
        L12:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            boolean r0 = r0.f27685a
            int r0 = java.lang.Boolean.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EnabledModifier(enabled="
            r0.<init>(r1)
            boolean r2 = r2.f27685a
            r1 = 41
            java.lang.String r2 = I8.a.a(r0, r2, r1)
            return r2
    }
}
