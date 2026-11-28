package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f23785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f23786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f23787d;

    public I(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f23784a = r1
            r0.f23785b = r3
            r0.f23786c = r5
            r0.f23787d = r7
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Vb.I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Vb.I r8 = (Vb.I) r8
            long r3 = r8.f23784a
            long r5 = r7.f23784a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f23785b
            long r5 = r8.f23785b
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f23786c
            long r5 = r8.f23786c
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            long r3 = r7.f23787d
            long r7 = r8.f23787d
            boolean r7 = V0.C2558y.c(r3, r7)
            if (r7 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f23784a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f23785b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f23786c
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f23787d
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r6 = this;
            long r0 = r6.f23784a
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r6.f23785b
            java.lang.String r1 = V0.C2558y.i(r1)
            long r2 = r6.f23786c
            java.lang.String r2 = V0.C2558y.i(r2)
            long r3 = r6.f23787d
            java.lang.String r6 = V0.C2558y.i(r3)
            java.lang.String r3 = "LockupColors(label="
            java.lang.String r4 = ", secondaryLabel="
            java.lang.String r5 = ", explicitBadge="
            java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
            java.lang.String r1 = ", favoriteBadge="
            java.lang.String r3 = ")"
            java.lang.String r6 = I3.C1283d.e(r0, r2, r1, r6, r3)
            return r6
    }
}
