package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f79288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f79289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f79290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f79291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f79292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f79293f;

    public j6(long r1, long r3, long r5, long r7, long r9, long r11) {
            r0 = this;
            r0.<init>()
            r0.f79288a = r1
            r0.f79289b = r3
            r0.f79290c = r5
            r0.f79291d = r7
            r0.f79292e = r9
            r0.f79293f = r11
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
            boolean r2 = r7 instanceof p446w0.j6
            if (r2 != 0) goto Lc
            goto L51
        Lc:
            w0.j6 r7 = (p446w0.j6) r7
            long r2 = r7.f79288a
            long r4 = r6.f79288a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            long r2 = r6.f79289b
            long r4 = r7.f79289b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L24
            return r1
        L24:
            long r2 = r6.f79290c
            long r4 = r7.f79290c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            long r2 = r6.f79291d
            long r4 = r7.f79291d
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L3a
            return r1
        L3a:
            long r2 = r6.f79292e
            long r4 = r7.f79292e
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L45
            return r1
        L45:
            long r2 = r6.f79293f
            long r6 = r7.f79293f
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
            long r0 = r4.f79288a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f79289b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79290c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79291d
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f79292e
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.f79293f
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
