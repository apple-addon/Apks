package Sb;

/* JADX INFO: renamed from: Sb.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2199g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f20176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f20177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20178c;

    public C2199g4(long r1, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f20176a = r1
            r0.f20177b = r3
            r0.f20178c = r5
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Sb.C2199g4
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sb.g4 r8 = (Sb.C2199g4) r8
            long r3 = r8.f20176a
            long r5 = r7.f20176a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f20177b
            long r5 = r8.f20177b
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f20178c
            long r7 = r8.f20178c
            boolean r7 = V0.C2558y.c(r3, r7)
            if (r7 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f20176a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f20177b
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f20178c
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r5 = this;
            long r0 = r5.f20176a
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r5.f20177b
            java.lang.String r1 = V0.C2558y.i(r1)
            long r2 = r5.f20178c
            java.lang.String r5 = V0.C2558y.i(r2)
            java.lang.String r2 = "SubscriptionUpsellColors(tintColor="
            java.lang.String r3 = ", backgroundColor="
            java.lang.String r4 = ", platterColor="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = ")"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
