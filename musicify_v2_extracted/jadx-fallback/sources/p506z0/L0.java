package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class L0 {
    public static final void a(F.A r3, int r4) {
            int r0 = r3.f3637b
            if (r0 == 0) goto L16
            r0 = 0
            int r0 = r3.b(r0)
            if (r0 == r4) goto L15
            int r0 = r3.f3637b
            int r0 = r0 + (-1)
            int r0 = r3.b(r0)
            if (r0 != r4) goto L16
        L15:
            return
        L16:
            int r0 = r3.f3637b
            r3.e(r4)
        L1b:
            if (r0 <= 0) goto L2e
            int r1 = r0 + 1
            int r1 = r1 >>> 1
            int r1 = r1 + (-1)
            int r2 = r3.b(r1)
            if (r4 <= r2) goto L2e
            r3.i(r0, r2)
            r0 = r1
            goto L1b
        L2e:
            r3.i(r0, r4)
            return
    }

    public static final int b(F.A r10) {
            int r0 = r10.f3637b
            r0 = 0
            int r1 = r10.b(r0)
        L7:
            int r2 = r10.f3637b
            if (r2 == 0) goto L50
            int r2 = r10.b(r0)
            if (r2 != r1) goto L50
            int r2 = r10.c()
            r10.i(r0, r2)
            int r2 = r10.f3637b
            int r2 = r2 + (-1)
            r10.h(r2)
            int r2 = r10.f3637b
            int r3 = r2 >>> 1
            r4 = r0
        L24:
            if (r4 >= r3) goto L7
            int r5 = r10.b(r4)
            int r6 = r4 + 1
            int r6 = r6 * 2
            int r7 = r6 + (-1)
            int r8 = r10.b(r7)
            if (r6 >= r2) goto L46
            int r9 = r10.b(r6)
            if (r9 <= r8) goto L46
            if (r9 <= r5) goto L7
            r10.i(r4, r9)
            r10.i(r6, r5)
            r4 = r6
            goto L24
        L46:
            if (r8 <= r5) goto L7
            r10.i(r4, r8)
            r10.i(r7, r5)
            r4 = r7
            goto L24
        L50:
            return r1
    }
}
