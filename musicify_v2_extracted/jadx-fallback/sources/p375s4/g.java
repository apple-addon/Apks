package p375s4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements p375s4.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f75215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f75216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f75218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f75219e;

    public g(long[] r1, long[] r2, long r3, long r5, long r7, int r9) {
            r0 = this;
            r0.<init>()
            r0.f75215a = r1
            r0.f75216b = r2
            r0.f75217c = r3
            r0.f75218d = r7
            r0.f75219e = r9
            return
    }

    @Override // p375s4.f
    public final int b() {
            r0 = this;
            int r0 = r0.f75219e
            return r0
    }

    @Override // p375s4.f
    public final long getDataEndPosition() {
            r2 = this;
            long r0 = r2.f75218d
            return r0
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            long r0 = r2.f75217c
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r9) {
            r8 = this;
            long[] r0 = r8.f75215a
            r1 = 1
            int r2 = C3.d0.f(r0, r9, r1)
            Z3.G r3 = new Z3.G
            r4 = r0[r2]
            long[] r8 = r8.f75216b
            r6 = r8[r2]
            r3.<init>(r4, r6)
            int r9 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r9 >= 0) goto L2b
            int r9 = r0.length
            int r9 = r9 - r1
            if (r2 != r9) goto L1b
            goto L2b
        L1b:
            Z3.G r9 = new Z3.G
            int r2 = r2 + r1
            r0 = r0[r2]
            r4 = r8[r2]
            r9.<init>(r0, r4)
            Z3.F$a r8 = new Z3.F$a
            r8.<init>(r3, r9)
            return r8
        L2b:
            Z3.F$a r8 = new Z3.F$a
            r8.<init>(r3, r3)
            return r8
    }

    @Override // p375s4.f
    public final long getTimeUs(long r3) {
            r2 = this;
            long[] r0 = r2.f75216b
            r1 = 1
            int r3 = C3.d0.f(r0, r3, r1)
            long[] r2 = r2.f75215a
            r2 = r2[r3]
            return r2
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }
}
