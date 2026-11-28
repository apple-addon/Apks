package Z3;

/* JADX INFO: renamed from: Z3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2799g implements Z3.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f28075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f28076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f28077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f28078e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28079f;

    public C2799g(int[] r3, long[] r4, long[] r5, long[] r6) {
            r2 = this;
            r2.<init>()
            r2.f28075b = r3
            r2.f28076c = r4
            r2.f28077d = r5
            r2.f28078e = r6
            int r3 = r3.length
            r2.f28074a = r3
            if (r3 <= 0) goto L1c
            int r4 = r3 + (-1)
            r4 = r5[r4]
            int r3 = r3 + (-1)
            r0 = r6[r3]
            long r4 = r4 + r0
            r2.f28079f = r4
            return
        L1c:
            r3 = 0
            r2.f28079f = r3
            return
    }

    @Override // Z3.F
    public final long getDurationUs() {
            r2 = this;
            long r0 = r2.f28079f
            return r0
    }

    @Override // Z3.F
    public final Z3.F.a getSeekPoints(long r10) {
            r9 = this;
            long[] r0 = r9.f28078e
            r1 = 1
            int r2 = C3.d0.f(r0, r10, r1)
            Z3.G r3 = new Z3.G
            r4 = r0[r2]
            long[] r6 = r9.f28076c
            r7 = r6[r2]
            r3.<init>(r4, r7)
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 >= 0) goto L2c
            int r9 = r9.f28074a
            int r9 = r9 - r1
            if (r2 != r9) goto L1c
            goto L2c
        L1c:
            Z3.G r9 = new Z3.G
            int r2 = r2 + r1
            r10 = r0[r2]
            r0 = r6[r2]
            r9.<init>(r10, r0)
            Z3.F$a r10 = new Z3.F$a
            r10.<init>(r3, r9)
            return r10
        L2c:
            Z3.F$a r9 = new Z3.F$a
            r9.<init>(r3, r3)
            return r9
    }

    @Override // Z3.F
    public final boolean isSeekable() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChunkIndex(length="
            r0.<init>(r1)
            int r1 = r2.f28074a
            r0.append(r1)
            java.lang.String r1 = ", sizes="
            r0.append(r1)
            int[] r1 = r2.f28075b
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", offsets="
            r0.append(r1)
            long[] r1 = r2.f28076c
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", timeUs="
            r0.append(r1)
            long[] r1 = r2.f28078e
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = ", durationsUs="
            r0.append(r1)
            long[] r2 = r2.f28077d
            java.lang.String r2 = java.util.Arrays.toString(r2)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
