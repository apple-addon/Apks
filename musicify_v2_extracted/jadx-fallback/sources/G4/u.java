package G4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f4985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4986c;
    }

    public static int a(C3.I r4, int r5, int r6, int r7) {
            int r0 = java.lang.Math.max(r5, r6)
            int r0 = java.lang.Math.max(r0, r7)
            r1 = 31
            r2 = 1
            if (r0 > r1) goto Lf
            r0 = r2
            goto L10
        Lf:
            r0 = 0
        L10:
            F3.m.n(r0)
            int r0 = r2 << r5
            int r0 = r0 - r2
            int r1 = r2 << r6
            int r1 = r1 - r2
            int r3 = Wf.b.a(r0, r1)
            int r2 = r2 << r7
            Wf.b.a(r3, r2)
            int r2 = r4.b()
            if (r2 >= r5) goto L28
            goto L42
        L28:
            int r5 = r4.g(r5)
            if (r5 != r0) goto L4a
            int r0 = r4.b()
            if (r0 >= r6) goto L35
            goto L42
        L35:
            int r6 = r4.g(r6)
            int r5 = r5 + r6
            if (r6 != r1) goto L4a
            int r6 = r4.b()
            if (r6 >= r7) goto L44
        L42:
            r4 = -1
            return r4
        L44:
            int r4 = r4.g(r7)
            int r4 = r4 + r5
            return r4
        L4a:
            return r5
    }

    public static void b(C3.I r2) {
            r0 = 3
            r2.o(r0)
            r0 = 8
            r2.o(r0)
            boolean r0 = r2.f()
            boolean r1 = r2.f()
            if (r0 == 0) goto L17
            r0 = 5
            r2.o(r0)
        L17:
            if (r1 == 0) goto L1d
            r0 = 6
            r2.o(r0)
        L1d:
            return
    }

    public static void c(C3.I r12) {
            r0 = 2
            int r1 = r12.g(r0)
            r2 = 6
            if (r1 != 0) goto Lc
            r12.o(r2)
            return
        Lc:
            r3 = 5
            r4 = 8
            r5 = 16
            int r5 = a(r12, r3, r4, r5)
            r6 = 1
            int r5 = r5 + r6
            r7 = 7
            if (r1 != r6) goto L1f
            int r5 = r5 * r7
            r12.o(r5)
            return
        L1f:
            if (r1 != r0) goto L6f
            boolean r1 = r12.f()
            if (r1 == 0) goto L29
            r8 = r6
            goto L2a
        L29:
            r8 = r3
        L2a:
            if (r1 == 0) goto L2d
            r3 = r7
        L2d:
            if (r1 == 0) goto L30
            r2 = r4
        L30:
            r1 = 0
            r4 = r1
        L32:
            if (r4 >= r5) goto L6f
            boolean r9 = r12.f()
            r10 = 180(0xb4, float:2.52E-43)
            if (r9 == 0) goto L41
            r12.o(r7)
            r9 = r1
            goto L61
        L41:
            int r9 = r12.g(r0)
            r11 = 3
            if (r9 != r11) goto L52
            int r9 = r12.g(r3)
            int r9 = r9 * r8
            if (r9 == 0) goto L52
            r12.n()
        L52:
            int r9 = r12.g(r2)
            int r9 = r9 * r8
            if (r9 == 0) goto L5e
            if (r9 == r10) goto L5e
            r12.n()
        L5e:
            r12.n()
        L61:
            if (r9 == 0) goto L6d
            if (r9 == r10) goto L6d
            boolean r9 = r12.f()
            if (r9 == 0) goto L6d
            int r4 = r4 + 1
        L6d:
            int r4 = r4 + r6
            goto L32
        L6f:
            return
    }
}
