package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p070d2.p f56549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayList<p070d2.p> f56550b;

    public static long a(p070d2.f r9, long r10) {
            d2.p r0 = r9.f56537d
            boolean r1 = r0 instanceof p070d2.k
            if (r1 == 0) goto L7
            return r10
        L7:
            java.util.ArrayList r1 = r9.f56544k
            int r2 = r1.size()
            r3 = 0
            r4 = r10
        Lf:
            if (r3 >= r2) goto L31
            java.lang.Object r6 = r1.get(r3)
            d2.d r6 = (p070d2.d) r6
            boolean r7 = r6 instanceof p070d2.f
            if (r7 == 0) goto L2e
            d2.f r6 = (p070d2.f) r6
            d2.p r7 = r6.f56537d
            if (r7 != r0) goto L22
            goto L2e
        L22:
            int r7 = r6.f56539f
            long r7 = (long) r7
            long r7 = r7 + r10
            long r6 = a(r6, r7)
            long r4 = java.lang.Math.min(r4, r6)
        L2e:
            int r3 = r3 + 1
            goto Lf
        L31:
            d2.f r1 = r0.f56567i
            if (r9 != r1) goto L4d
            long r1 = r0.j()
            d2.f r9 = r0.f56566h
            long r10 = r10 - r1
            long r0 = a(r9, r10)
            long r0 = java.lang.Math.min(r4, r0)
            int r9 = r9.f56539f
            long r2 = (long) r9
            long r10 = r10 - r2
            long r9 = java.lang.Math.min(r0, r10)
            return r9
        L4d:
            return r4
    }

    public static long b(p070d2.f r9, long r10) {
            d2.p r0 = r9.f56537d
            boolean r1 = r0 instanceof p070d2.k
            if (r1 == 0) goto L7
            return r10
        L7:
            java.util.ArrayList r1 = r9.f56544k
            int r2 = r1.size()
            r3 = 0
            r4 = r10
        Lf:
            if (r3 >= r2) goto L31
            java.lang.Object r6 = r1.get(r3)
            d2.d r6 = (p070d2.d) r6
            boolean r7 = r6 instanceof p070d2.f
            if (r7 == 0) goto L2e
            d2.f r6 = (p070d2.f) r6
            d2.p r7 = r6.f56537d
            if (r7 != r0) goto L22
            goto L2e
        L22:
            int r7 = r6.f56539f
            long r7 = (long) r7
            long r7 = r7 + r10
            long r6 = b(r6, r7)
            long r4 = java.lang.Math.max(r4, r6)
        L2e:
            int r3 = r3 + 1
            goto Lf
        L31:
            d2.f r1 = r0.f56566h
            if (r9 != r1) goto L4d
            long r1 = r0.j()
            d2.f r9 = r0.f56567i
            long r10 = r10 + r1
            long r0 = b(r9, r10)
            long r0 = java.lang.Math.max(r4, r0)
            int r9 = r9.f56539f
            long r2 = (long) r9
            long r10 = r10 - r2
            long r9 = java.lang.Math.max(r0, r10)
            return r9
        L4d:
            return r4
    }
}
