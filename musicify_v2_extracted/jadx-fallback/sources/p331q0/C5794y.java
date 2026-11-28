package p331q0;

/* JADX INFO: renamed from: q0.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5794y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f69340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f69341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f69342d;

    public C5794y(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f69339a = r1
            r0.f69340b = r3
            r0.f69341c = r5
            r0.f69342d = r7
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3f
            java.lang.Class r2 = r7.getClass()
            java.lang.Class<q0.y> r3 = p331q0.C5794y.class
            if (r3 == r2) goto L10
            goto L3f
        L10:
            q0.y r7 = (p331q0.C5794y) r7
            long r2 = r6.f69339a
            long r4 = r7.f69339a
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L1d
            return r1
        L1d:
            long r2 = r6.f69340b
            long r4 = r7.f69340b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L28
            return r1
        L28:
            long r2 = r6.f69341c
            long r4 = r7.f69341c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L33
            return r1
        L33:
            long r2 = r6.f69342d
            long r6 = r7.f69342d
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L3e
            return r1
        L3e:
            return r0
        L3f:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f69339a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f69340b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f69341c
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f69342d
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
