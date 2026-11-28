package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d6 implements S1.S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f79069a;

    public d6(int r1) {
            r0 = this;
            r0.<init>()
            r0.f79069a = r1
            return
    }

    @Override // S1.S
    public final long a(O1.k r5, long r6, O1.n r8, long r9) {
            r4 = this;
            int r8 = r5.f14402a
            int r0 = r5.d()
            r1 = 32
            long r2 = r9 >> r1
            int r2 = (int) r2
            r3 = 2
            int r8 = G3.f.a(r0, r2, r3, r8)
            if (r8 >= 0) goto L15
            int r8 = r5.f14402a
            goto L1f
        L15:
            int r0 = r8 + r2
            long r6 = r6 >> r1
            int r6 = (int) r6
            if (r0 <= r6) goto L1f
            int r6 = r5.f14404c
            int r8 = r6 - r2
        L1f:
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r6
            int r9 = (int) r9
            int r10 = r5.f14403b
            int r10 = r10 - r9
            int r4 = r4.f79069a
            int r10 = r10 - r4
            if (r10 >= 0) goto L32
            int r5 = r5.f14405d
            int r10 = r5 + r4
        L32:
            long r4 = (long) r8
            long r4 = r4 << r1
            long r8 = (long) r10
            long r6 = r6 & r8
            long r4 = r4 | r6
            return r4
    }
}
