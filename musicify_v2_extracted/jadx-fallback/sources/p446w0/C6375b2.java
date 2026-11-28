package p446w0;

/* JADX INFO: renamed from: w0.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6375b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f78947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f78948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f78949f;

    public C6375b2(long r1, long r3, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.f78944a = r1
            r0.f78945b = r3
            r0.f78946c = r5
            r0.f78947d = r7
            r0.f78948e = r9
            r0.f78949f = r11
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L51
            boolean r2 = r7 instanceof p446w0.C6375b2
            if (r2 != 0) goto Lc
            goto L51
        Lc:
            w0.b2 r7 = (p446w0.C6375b2) r7
            long r2 = r7.f78944a
            long r4 = r6.f78944a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f78945b
            long r4 = r7.f78945b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f78946c
            long r4 = r7.f78946c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f78947d
            long r4 = r7.f78947d
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.f78948e
            long r4 = r7.f78948e
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.f78949f
            long r6 = r7.f78949f
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L50
            return r1
        L50:
            return r0
        L51:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f78944a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f78945b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78946c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78947d
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78948e
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f78949f
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
