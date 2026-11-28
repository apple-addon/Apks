package p242la;

/* JADX INFO: renamed from: la.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5370r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f64144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f64145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f64146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64147d;

    public C5370r0(long r3) {
            r2 = this;
            r2.<init>()
            r2.f64144a = r3
            r0 = 1039516303(0x3df5c28f, float:0.12)
            long r0 = V0.C2558y.b(r3, r0)
            r2.f64145b = r0
            r0 = 1042536202(0x3e23d70a, float:0.16)
            long r3 = V0.C2558y.b(r3, r0)
            r2.f64146c = r3
            float r3 = p242la.F1.f63546e
            r2.f64147d = r3
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof p242la.C5370r0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            la.r0 r6 = (p242la.C5370r0) r6
            long r3 = r5.f64144a
            long r5 = r6.f64144a
            boolean r5 = V0.C2558y.c(r3, r5)
            if (r5 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r2.f64144a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f64144a
            java.lang.String r2 = V0.C2558y.i(r0)
            java.lang.String r0 = "ArtistHeaderBadgeStyle(tintColor="
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
