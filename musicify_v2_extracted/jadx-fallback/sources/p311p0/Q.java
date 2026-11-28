package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p024b0.F0 f67550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p311p0.P f67552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f67553d;

    public Q(p024b0.F0 r1, long r2, p311p0.P r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f67550a = r1
            r0.f67551b = r2
            r0.f67552c = r4
            r0.f67553d = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L2b
        L3:
            boolean r0 = r5 instanceof p311p0.Q
            if (r0 != 0) goto L8
            goto L29
        L8:
            p0.Q r5 = (p311p0.Q) r5
            b0.F0 r0 = r5.f67550a
            b0.F0 r1 = r4.f67550a
            if (r1 == r0) goto L11
            goto L29
        L11:
            long r0 = r4.f67551b
            long r2 = r5.f67551b
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L1c
            goto L29
        L1c:
            p0.P r0 = r4.f67552c
            p0.P r1 = r5.f67552c
            if (r0 == r1) goto L23
            goto L29
        L23:
            boolean r4 = r4.f67553d
            boolean r5 = r5.f67553d
            if (r4 == r5) goto L2b
        L29:
            r4 = 0
            return r4
        L2b:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r4 = this;
            b0.F0 r0 = r4.f67550a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f67551b
            int r0 = F9.h.b(r0, r1, r2)
            p0.P r2 = r4.f67552c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r4 = r4.f67553d
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r2
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SelectionHandleInfo(handle="
            r0.<init>(r1)
            b0.F0 r1 = r3.f67550a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f67551b
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", anchor="
            r0.append(r1)
            p0.P r1 = r3.f67552c
            r0.append(r1)
            java.lang.String r1 = ", visible="
            r0.append(r1)
            boolean r3 = r3.f67553d
            r1 = 41
            java.lang.String r3 = I8.a.a(r0, r3, r1)
            return r3
    }
}
