package p446w0;

/* JADX INFO: renamed from: w0.x3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6529x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f79963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f79964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f79965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f79966d;

    public C6529x3(long r1, long r3, long r5, long r7) {
            r0 = this;
            r0.<init>()
            r0.f79963a = r1
            r0.f79964b = r3
            r0.f79965c = r5
            r0.f79966d = r7
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L3b
            boolean r2 = r7 instanceof p446w0.C6529x3
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            w0.x3 r7 = (p446w0.C6529x3) r7
            long r2 = r7.f79963a
            long r4 = r6.f79963a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f79964b
            long r4 = r7.f79964b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f79965c
            long r4 = r7.f79965c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f79966d
            long r6 = r7.f79966d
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
            long r0 = r4.f79963a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f79964b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79965c
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f79966d
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
