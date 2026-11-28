package Q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f15608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q0.e f15609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p372s1.b f15610d;

    public d(int r1, long r2, Q0.e r4, p372s1.b r5) {
            r0 = this;
            r0.<init>()
            r0.f15607a = r1
            r0.f15608b = r2
            r0.f15609c = r4
            r0.f15610d = r5
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Q0.d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Q0.d r8 = (Q0.d) r8
            int r1 = r8.f15607a
            int r3 = r7.f15607a
            if (r3 == r1) goto L13
            return r2
        L13:
            long r3 = r7.f15608b
            long r5 = r8.f15608b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L1c
            return r2
        L1c:
            Q0.e r1 = r7.f15609c
            Q0.e r3 = r8.f15609c
            if (r1 == r3) goto L23
            return r2
        L23:
            s1.b r7 = r7.f15610d
            s1.b r8 = r8.f15610d
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L2e
            return r2
        L2e:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            int r0 = r4.f15607a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f15608b
            int r0 = F9.h.b(r0, r1, r2)
            Q0.e r2 = r4.f15609c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            s1.b r4 = r4.f15610d
            if (r4 != 0) goto L1d
            r4 = 0
            goto L21
        L1d:
            int r4 = r4.hashCode()
        L21:
            int r2 = r2 + r4
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ContentCaptureEvent(id="
            r0.<init>(r1)
            int r1 = r3.f15607a
            r0.append(r1)
            java.lang.String r1 = ", timestamp="
            r0.append(r1)
            long r1 = r3.f15608b
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            Q0.e r1 = r3.f15609c
            r0.append(r1)
            java.lang.String r1 = ", structureCompat="
            r0.append(r1)
            s1.b r3 = r3.f15610d
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
