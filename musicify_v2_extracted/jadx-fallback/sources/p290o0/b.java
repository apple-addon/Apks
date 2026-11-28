package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final long a(float r0, int r1, long r2, boolean r4) {
            if (r4 != 0) goto Ld
            r4 = 2
            if (r1 != r4) goto L6
            goto Ld
        L6:
            r4 = 4
            if (r1 != r4) goto La
            goto Ld
        La:
            r4 = 5
            if (r1 != r4) goto L18
        Ld:
            boolean r1 = O1.a.d(r2)
            if (r1 == 0) goto L18
            int r1 = O1.a.h(r2)
            goto L1b
        L18:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L1b:
            int r4 = O1.a.j(r2)
            if (r4 != r1) goto L22
            goto L2e
        L22:
            int r0 = p024b0.C3021l1.a(r0)
            int r4 = O1.a.j(r2)
            int r1 = p425ui.j.h(r0, r4, r1)
        L2e:
            int r0 = O1.a.g(r2)
            r2 = 0
            long r0 = O1.a.C0145a.b(r2, r1, r2, r0)
            return r0
    }
}
