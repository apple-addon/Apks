package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class J0 {
    public static final O0.i a(O0.i r2, float r3, boolean r4) {
            S.f r0 = new S.f
            p1.G0$a r1 = p312p1.G0.f67799a
            r0.<init>(r3, r4, r1)
            O0.i r2 = r2.d1(r0)
            return r2
    }

    public static long b(long r4, S.EnumC2098w0 r6) {
            S.w0 r0 = S.EnumC2098w0.Horizontal
            if (r6 != r0) goto L9
            int r1 = O1.a.j(r4)
            goto Ld
        L9:
            int r1 = O1.a.i(r4)
        Ld:
            if (r6 != r0) goto L14
            int r2 = O1.a.h(r4)
            goto L18
        L14:
            int r2 = O1.a.g(r4)
        L18:
            if (r6 != r0) goto L1f
            int r3 = O1.a.i(r4)
            goto L23
        L1f:
            int r3 = O1.a.j(r4)
        L23:
            if (r6 != r0) goto L2a
            int r4 = O1.a.g(r4)
            goto L2e
        L2a:
            int r4 = O1.a.h(r4)
        L2e:
            long r4 = O1.b.a(r1, r2, r3, r4)
            return r4
    }

    public static long c(int r2, long r3) {
            int r0 = O1.a.h(r3)
            r2 = r2 & 4
            r1 = 0
            if (r2 == 0) goto Le
            int r2 = O1.a.i(r3)
            goto Lf
        Le:
            r2 = r1
        Lf:
            int r3 = O1.a.g(r3)
            long r2 = O1.b.a(r1, r0, r2, r3)
            return r2
    }

    public static final boolean d(int r2, int r3, long r4) {
            int r0 = O1.a.j(r4)
            int r1 = O1.a.h(r4)
            if (r2 > r1) goto L1a
            if (r0 > r2) goto L1a
            int r2 = O1.a.i(r4)
            int r4 = O1.a.g(r4)
            if (r3 > r4) goto L1a
            if (r2 > r3) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    public static final long e(long r2, S.EnumC2098w0 r4) {
            S.w0 r0 = S.EnumC2098w0.Horizontal
            if (r4 != r0) goto L19
            int r4 = O1.a.j(r2)
            int r0 = O1.a.h(r2)
            int r1 = O1.a.i(r2)
            int r2 = O1.a.g(r2)
            long r2 = O1.b.a(r4, r0, r1, r2)
            return r2
        L19:
            int r4 = O1.a.i(r2)
            int r0 = O1.a.g(r2)
            int r1 = O1.a.j(r2)
            int r2 = O1.a.h(r2)
            long r2 = O1.b.a(r4, r0, r1, r2)
            return r2
    }
}
