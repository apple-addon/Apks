package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f11887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f11888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f11889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11890e;

    public final int a(long r8) {
            r7 = this;
            int r0 = r7.f11886a
            int r0 = r0 + 1
            long[] r1 = r7.f11887b
            int r2 = r1.length
            r3 = 14
            r4 = 0
            if (r0 > r2) goto Ld
            goto L20
        Ld:
            int r2 = r2 * 2
            long[] r0 = new long[r2]
            int[] r2 = new int[r2]
            int r5 = r1.length
            p242la.C5335f0.j(r1, r0, r4, r4, r5)
            int[] r1 = r7.f11888c
            p242la.C5335f0.k(r4, r4, r3, r1, r2)
            r7.f11887b = r0
            r7.f11888c = r2
        L20:
            int r0 = r7.f11886a
            int r1 = r0 + 1
            r7.f11886a = r1
            int[] r1 = r7.f11889d
            int r1 = r1.length
            int r2 = r7.f11890e
            if (r2 < r1) goto L41
            int r1 = r1 * 2
            int[] r2 = new int[r1]
            r5 = r4
        L32:
            if (r5 >= r1) goto L3a
            int r6 = r5 + 1
            r2[r5] = r6
            r5 = r6
            goto L32
        L3a:
            int[] r1 = r7.f11889d
            p242la.C5335f0.k(r4, r4, r3, r1, r2)
            r7.f11889d = r2
        L41:
            int r1 = r7.f11890e
            int[] r2 = r7.f11889d
            r3 = r2[r1]
            r7.f11890e = r3
            long[] r3 = r7.f11887b
            r3[r0] = r8
            int[] r4 = r7.f11888c
            r4[r0] = r1
            r2[r1] = r0
        L53:
            if (r0 <= 0) goto L68
            int r2 = r0 + 1
            int r2 = r2 >> 1
            int r2 = r2 + (-1)
            r4 = r3[r2]
            int r4 = kotlin.jvm.internal.l.i(r4, r8)
            if (r4 <= 0) goto L68
            r7.b(r2, r0)
            r0 = r2
            goto L53
        L68:
            return r1
    }

    public final void b(int r7, int r8) {
            r6 = this;
            long[] r0 = r6.f11887b
            int[] r1 = r6.f11888c
            int[] r6 = r6.f11889d
            r2 = r0[r7]
            r4 = r0[r8]
            r0[r7] = r4
            r0[r8] = r2
            r0 = r1[r7]
            r2 = r1[r8]
            r1[r7] = r2
            r1[r8] = r0
            r6[r2] = r7
            r6[r0] = r8
            return
    }
}
