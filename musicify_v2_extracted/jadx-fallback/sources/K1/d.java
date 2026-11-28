package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9860a;

    public /* synthetic */ d(int r1) {
            r0 = this;
            r0.<init>()
            r0.f9860a = r1
            return
    }

    public static java.lang.String a(int r1) {
            r0 = 1
            if (r1 != r0) goto L6
            java.lang.String r1 = "Hyphens.None"
            return r1
        L6:
            r0 = 2
            if (r1 != r0) goto Lc
            java.lang.String r1 = "Hyphens.Auto"
            return r1
        Lc:
            if (r1 != 0) goto L11
            java.lang.String r1 = "Hyphens.Unspecified"
            return r1
        L11:
            java.lang.String r1 = "Invalid"
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof K1.d
            if (r0 != 0) goto L5
            goto Ld
        L5:
            K1.d r2 = (K1.d) r2
            int r2 = r2.f9860a
            int r1 = r1.f9860a
            if (r1 == r2) goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f9860a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            int r0 = r0.f9860a
            java.lang.String r0 = a(r0)
            return r0
    }
}
