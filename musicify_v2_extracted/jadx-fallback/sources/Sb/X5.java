package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f19954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p507z1.X f19956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19957d;

    public X5(java.lang.String r2, long r3, p507z1.X r5, int r6) {
            r1 = this;
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f19954a = r2
            r1.f19955b = r3
            r1.f19956c = r5
            r1.f19957d = r6
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof Sb.X5
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sb.X5 r8 = (Sb.X5) r8
            java.lang.String r1 = r8.f19954a
            java.lang.String r3 = r7.f19954a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f19955b
            long r5 = r8.f19955b
            boolean r1 = V0.C2558y.c(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            z1.X r1 = r7.f19956c
            z1.X r3 = r8.f19956c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r7 = r7.f19957d
            int r8 = r8.f19957d
            if (r7 == r8) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f19954a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = V0.C2558y.f23312j
            long r2 = r4.f19955b
            int r0 = F9.h.b(r0, r1, r2)
            z1.X r2 = r4.f19956c
            int r0 = J3.C.c(r0, r1, r2)
            int r4 = r4.f19957d
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r5 = this;
            long r0 = r5.f19955b
            java.lang.String r0 = V0.C2558y.i(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "TrackTextStyle(text="
            r1.<init>(r2)
            java.lang.String r2 = r5.f19954a
            java.lang.String r3 = ", textColor="
            java.lang.String r4 = ", style="
            G4.A.c(r1, r2, r3, r0, r4)
            z1.X r0 = r5.f19956c
            r1.append(r0)
            java.lang.String r0 = ", maxLines="
            r1.append(r0)
            int r5 = r5.f19957d
            java.lang.String r0 = ")"
            java.lang.String r5 = G8.m.b(r5, r0, r1)
            return r5
    }
}
