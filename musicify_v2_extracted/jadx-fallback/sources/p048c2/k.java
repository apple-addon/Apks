package p048c2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f36545a = null;

    static {
            r0 = 3
            boolean[] r0 = new boolean[r0]
            p048c2.k.f36545a = r0
            return
    }

    public static void a(p048c2.f r7, V1.d r8, p048c2.e r9) {
            r0 = -1
            r9.f36456p = r0
            r9.f36458q = r0
            c2.e$b[] r0 = r7.f36422V
            r1 = 0
            r0 = r0[r1]
            c2.e$b r2 = c2.e.b.WRAP_CONTENT
            r3 = 2
            if (r0 == r2) goto L47
            c2.e$b[] r0 = r9.f36422V
            r0 = r0[r1]
            c2.e$b r1 = c2.e.b.MATCH_PARENT
            if (r0 != r1) goto L47
            c2.d r0 = r9.f36411K
            int r1 = r0.f36398g
            int r4 = r7.v()
            c2.d r5 = r9.f36413M
            int r6 = r5.f36398g
            int r4 = r4 - r6
            V1.g r6 = r8.k(r0)
            r0.f36400i = r6
            V1.g r6 = r8.k(r5)
            r5.f36400i = r6
            V1.g r0 = r0.f36400i
            r8.d(r0, r1)
            V1.g r0 = r5.f36400i
            r8.d(r0, r4)
            r9.f36456p = r3
            r9.f36430b0 = r1
            int r4 = r4 - r1
            r9.f36424X = r4
            int r0 = r9.f36436e0
            if (r4 >= r0) goto L47
            r9.f36424X = r0
        L47:
            c2.e$b[] r0 = r7.f36422V
            r1 = 1
            r0 = r0[r1]
            if (r0 == r2) goto La0
            c2.e$b[] r0 = r9.f36422V
            r0 = r0[r1]
            c2.e$b r1 = c2.e.b.MATCH_PARENT
            if (r0 != r1) goto La0
            c2.d r0 = r9.f36412L
            int r1 = r0.f36398g
            int r7 = r7.p()
            c2.d r2 = r9.f36414N
            int r4 = r2.f36398g
            int r7 = r7 - r4
            V1.g r4 = r8.k(r0)
            r0.f36400i = r4
            V1.g r4 = r8.k(r2)
            r2.f36400i = r4
            V1.g r0 = r0.f36400i
            r8.d(r0, r1)
            V1.g r0 = r2.f36400i
            r8.d(r0, r7)
            int r0 = r9.f36434d0
            if (r0 > 0) goto L83
            int r0 = r9.f36446j0
            r2 = 8
            if (r0 != r2) goto L93
        L83:
            c2.d r0 = r9.f36415O
            V1.g r2 = r8.k(r0)
            r0.f36400i = r2
            V1.g r0 = r0.f36400i
            int r2 = r9.f36434d0
            int r2 = r2 + r1
            r8.d(r0, r2)
        L93:
            r9.f36458q = r3
            r9.f36432c0 = r1
            int r7 = r7 - r1
            r9.f36425Y = r7
            int r8 = r9.f36438f0
            if (r7 >= r8) goto La0
            r9.f36425Y = r8
        La0:
            return
    }

    public static final boolean b(int r0, int r1) {
            r0 = r0 & r1
            if (r0 != r1) goto L5
            r0 = 1
            return r0
        L5:
            r0 = 0
            return r0
    }
}
