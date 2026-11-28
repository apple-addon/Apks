package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static Z3.v.a a(C3.K r10) {
            r0 = 1
            r10.O(r0)
            int r0 = r10.D()
            int r1 = r10.f1639b
            long r1 = (long) r1
            long r3 = (long) r0
            long r1 = r1 + r3
            int r0 = r0 / 18
            long[] r3 = new long[r0]
            long[] r4 = new long[r0]
            r5 = 0
        L14:
            if (r5 >= r0) goto L38
            long r6 = r10.u()
            r8 = -1
            int r8 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r8 != 0) goto L29
            long[] r3 = java.util.Arrays.copyOf(r3, r5)
            long[] r4 = java.util.Arrays.copyOf(r4, r5)
            goto L38
        L29:
            r3[r5] = r6
            long r6 = r10.u()
            r4[r5] = r6
            r6 = 2
            r10.O(r6)
            int r5 = r5 + 1
            goto L14
        L38:
            int r0 = r10.f1639b
            long r5 = (long) r0
            long r1 = r1 - r5
            int r0 = (int) r1
            r10.O(r0)
            Z3.v$a r10 = new Z3.v$a
            r10.<init>(r3, r4)
            return r10
    }
}
