package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19034e;

    public T(boolean r2, int r3) {
            r1 = this;
            r0 = 1
            r3 = r3 & r0
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            S1.U r3 = S1.U.Inherit
            r1.<init>(r2, r3, r0)
            return
    }

    public T(boolean r2, S1.U r3, boolean r4) {
            r1 = this;
            z0.T r0 = S1.C2116k.f19054a
            if (r2 != 0) goto L8
            r2 = 262152(0x40008, float:3.67353E-40)
            goto La
        L8:
            r2 = 262144(0x40000, float:3.67342E-40)
        La:
            S1.U r0 = S1.U.SecureOn
            if (r3 != r0) goto L10
            r2 = r2 | 8192(0x2000, float:1.148E-41)
        L10:
            if (r4 != 0) goto L14
            r2 = r2 | 512(0x200, float:7.17E-43)
        L14:
            S1.U r4 = S1.U.Inherit
            r0 = 1
            if (r3 != r4) goto L1b
            r3 = r0
            goto L1c
        L1b:
            r3 = 0
        L1c:
            r1.<init>()
            r1.f19030a = r2
            r1.f19031b = r3
            r1.f19032c = r0
            r1.f19033d = r0
            r1.f19034e = r0
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof S1.T
            if (r1 != 0) goto L9
            goto L2d
        L9:
            S1.T r4 = (S1.T) r4
            int r1 = r4.f19030a
            int r2 = r3.f19030a
            if (r2 == r1) goto L12
            goto L2d
        L12:
            boolean r1 = r3.f19031b
            boolean r2 = r4.f19031b
            if (r1 == r2) goto L19
            goto L2d
        L19:
            boolean r1 = r3.f19032c
            boolean r2 = r4.f19032c
            if (r1 == r2) goto L20
            goto L2d
        L20:
            boolean r1 = r3.f19033d
            boolean r2 = r4.f19033d
            if (r1 == r2) goto L27
            goto L2d
        L27:
            boolean r3 = r3.f19034e
            boolean r4 = r4.f19034e
            if (r3 == r4) goto L2f
        L2d:
            r3 = 0
            return r3
        L2f:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f19030a
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f19031b
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f19032c
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r3.f19033d
            int r0 = F9.j.b(r0, r1, r2)
            boolean r3 = r3.f19034e
            int r3 = F9.j.b(r0, r1, r3)
            r0 = 0
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r3
            return r0
    }
}
