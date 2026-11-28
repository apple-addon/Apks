package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f78238d;

    public H1(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f78235a = r1
            r0.f78236b = r3
            r0.f78237c = r5
            r0.f78238d = r7
            return
    }

    public static p446w0.H1 a(p446w0.H1 r25, long r26, long r28, long r30, int r32) {
            r0 = r25
            r1 = r32 & 1
            long r2 = r0.f78235a
            if (r1 == 0) goto La
            r4 = r2
            goto Lc
        La:
            r4 = r26
        Lc:
            r1 = r32 & 2
            long r6 = r0.f78236b
            if (r1 == 0) goto L14
            r8 = r6
            goto L16
        L14:
            r8 = r28
        L16:
            r1 = r32 & 8
            long r10 = r0.f78238d
            if (r1 == 0) goto L1e
            r12 = r10
            goto L20
        L1e:
            r12 = r30
        L20:
            r14 = 16
            int r1 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r1 == 0) goto L29
            r17 = r4
            goto L2b
        L29:
            r17 = r2
        L2b:
            int r1 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r1 == 0) goto L32
            r19 = r8
            goto L34
        L32:
            r19 = r6
        L34:
            int r1 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r1 == 0) goto L3b
            r23 = r12
            goto L3d
        L3b:
            r23 = r10
        L3d:
            w0.H1 r16 = new w0.H1
            long r0 = r0.f78237c
            r21 = r0
            r16.<init>(r17, r19, r21, r23)
            return r16
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3b
            boolean r2 = r7 instanceof p446w0.H1
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            w0.H1 r7 = (p446w0.H1) r7
            long r2 = r7.f78235a
            long r4 = r6.f78235a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f78236b
            long r4 = r7.f78236b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f78237c
            long r4 = r7.f78237c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f78238d
            long r6 = r7.f78238d
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f78235a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f78236b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78237c
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f78238d
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
