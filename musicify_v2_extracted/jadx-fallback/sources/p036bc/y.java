package p036bc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35867c;

    public y(long r1, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f35865a = r1
            r0.f35866b = r3
            r0.f35867c = r5
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p036bc.y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            bc.y r8 = (p036bc.y) r8
            long r3 = r8.f35865a
            long r5 = r7.f35865a
            boolean r1 = V0.C2558y.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f35866b
            long r5 = r8.f35866b
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            long r3 = r7.f35867c
            long r7 = r8.f35867c
            boolean r7 = V0.C2558y.c(r3, r7)
            if (r7 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f35865a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f35866b
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f35867c
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r5 = this;
            long r0 = r5.f35865a
            java.lang.String r0 = V0.C2558y.i(r0)
            long r1 = r5.f35866b
            java.lang.String r1 = V0.C2558y.i(r1)
            long r2 = r5.f35867c
            java.lang.String r5 = V0.C2558y.i(r2)
            java.lang.String r2 = "SelectableColor(normal="
            java.lang.String r3 = ", highlighted="
            java.lang.String r4 = ", selected="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = ")"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
