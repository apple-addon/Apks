package p331q0;

/* JADX INFO: renamed from: q0.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5778p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69254a;

    public C5778p0() {
            r2 = this;
            long r0 = V0.C2558y.f23311i
            r2.<init>()
            r2.f69254a = r0
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L16
        L3:
            boolean r0 = r3 instanceof p331q0.C5778p0
            if (r0 != 0) goto L8
            goto L14
        L8:
            q0.p0 r3 = (p331q0.C5778p0) r3
            long r0 = r3.f69254a
            long r2 = r2.f69254a
            boolean r2 = V0.C2558y.c(r2, r0)
            if (r2 != 0) goto L16
        L14:
            r2 = 0
            return r2
        L16:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f69254a
            int r2 = java.lang.Long.hashCode(r0)
            int r2 = r2 * 31
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RippleConfiguration(color="
            r0.<init>(r1)
            long r1 = r3.f69254a
            java.lang.String r3 = V0.C2558y.i(r1)
            r0.append(r3)
            java.lang.String r3 = ", rippleAlpha=null)"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
