package K1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9874a;

    public /* synthetic */ h(int r1) {
            r0 = this;
            r0.<init>()
            r0.f9874a = r1
            return
    }

    public static java.lang.String a(int r1) {
            r0 = 1
            if (r1 != r0) goto L6
            java.lang.String r1 = "Left"
            return r1
        L6:
            r0 = 2
            if (r1 != r0) goto Lc
            java.lang.String r1 = "Right"
            return r1
        Lc:
            r0 = 3
            if (r1 != r0) goto L12
            java.lang.String r1 = "Center"
            return r1
        L12:
            r0 = 4
            if (r1 != r0) goto L18
            java.lang.String r1 = "Justify"
            return r1
        L18:
            r0 = 5
            if (r1 != r0) goto L1e
            java.lang.String r1 = "Start"
            return r1
        L1e:
            r0 = 6
            if (r1 != r0) goto L24
            java.lang.String r1 = "End"
            return r1
        L24:
            if (r1 != 0) goto L29
            java.lang.String r1 = "Unspecified"
            return r1
        L29:
            java.lang.String r1 = "Invalid"
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof K1.h
            if (r0 != 0) goto L5
            goto Ld
        L5:
            K1.h r2 = (K1.h) r2
            int r2 = r2.f9874a
            int r1 = r1.f9874a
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
            int r0 = r0.f9874a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            int r0 = r0.f9874a
            java.lang.String r0 = a(r0)
            return r0
    }
}
