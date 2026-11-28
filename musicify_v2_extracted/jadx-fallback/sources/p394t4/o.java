package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p394t4.l f76052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f76053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f76054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f76055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f76057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f76058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f76059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f76060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f76061j;

    public o(p394t4.l r5, long[] r6, int[] r7, int r8, long[] r9, int[] r10, int[] r11, boolean r12, long r13, int r15) {
            r4 = this;
            r4.<init>()
            int r0 = r7.length
            int r1 = r9.length
            r2 = 0
            r3 = 1
            if (r0 != r1) goto Lb
            r0 = r3
            goto Lc
        Lb:
            r0 = r2
        Lc:
            F3.m.n(r0)
            int r0 = r6.length
            int r1 = r9.length
            if (r0 != r1) goto L15
            r0 = r3
            goto L16
        L15:
            r0 = r2
        L16:
            F3.m.n(r0)
            int r0 = r10.length
            int r1 = r9.length
            if (r0 != r1) goto L1e
            r2 = r3
        L1e:
            F3.m.n(r2)
            r4.f76052a = r5
            r4.f76054c = r6
            r4.f76055d = r7
            r4.f76056e = r8
            r4.f76057f = r9
            r4.f76058g = r10
            r4.f76059h = r11
            r4.f76061j = r12
            r4.f76060i = r13
            r4.f76053b = r15
            int r4 = r10.length
            if (r4 <= 0) goto L41
            int r4 = r10.length
            int r4 = r4 - r3
            r5 = r10[r4]
            r6 = 536870912(0x20000000, float:1.0842022E-19)
            r5 = r5 | r6
            r10[r4] = r5
        L41:
            return
    }

    public final int a(long r9) {
            r8 = this;
            long[] r0 = r8.f76057f
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L9
            r1 = r3
            goto La
        L9:
            r1 = r2
        La:
            r4 = -1
            if (r1 != 0) goto Le
            goto L35
        Le:
            boolean r1 = r8.f76061j
            if (r1 == 0) goto L17
            int r8 = C3.d0.f(r0, r9, r2)
            return r8
        L17:
            int[] r8 = r8.f76059h
            int r1 = r8.length
            int r1 = r1 - r3
            r3 = r4
        L1c:
            if (r2 > r1) goto L33
            r5 = 2
            int r5 = G3.f.a(r1, r2, r5, r2)
            r6 = r8[r5]
            r6 = r0[r6]
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 > 0) goto L2f
            int r2 = r5 + 1
            r3 = r5
            goto L1c
        L2f:
            int r5 = r5 + (-1)
            r1 = r5
            goto L1c
        L33:
            if (r3 != r4) goto L36
        L35:
            return r4
        L36:
            r1 = r8[r3]
            r1 = r0[r1]
            int r9 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r9 != 0) goto L4d
        L3e:
            if (r3 <= 0) goto L4d
            int r9 = r3 + (-1)
            r9 = r8[r9]
            r9 = r0[r9]
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 != 0) goto L4d
            int r3 = r3 + (-1)
            goto L3e
        L4d:
            r8 = r8[r3]
            return r8
    }

    public final int b(long r10) {
            r9 = this;
            long[] r0 = r9.f76057f
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto L9
            r1 = r3
            goto La
        L9:
            r1 = r2
        La:
            r4 = -1
            if (r1 != 0) goto Le
            goto L35
        Le:
            boolean r1 = r9.f76061j
            if (r1 == 0) goto L17
            int r9 = C3.d0.b(r0, r10, r3)
            return r9
        L17:
            int[] r9 = r9.f76059h
            int r1 = r9.length
            int r1 = r1 - r3
            r5 = r4
        L1c:
            if (r2 > r1) goto L33
            r6 = 2
            int r6 = G3.f.a(r1, r2, r6, r2)
            r7 = r9[r6]
            r7 = r0[r7]
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 < 0) goto L2f
            int r1 = r6 + (-1)
            r5 = r6
            goto L1c
        L2f:
            int r6 = r6 + 1
            r2 = r6
            goto L1c
        L33:
            if (r5 != r4) goto L36
        L35:
            return r4
        L36:
            r1 = r9[r5]
            r1 = r0[r1]
            int r10 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r10 != 0) goto L4e
        L3e:
            int r10 = r9.length
            int r10 = r10 - r3
            if (r5 >= r10) goto L4e
            int r10 = r5 + 1
            r11 = r9[r10]
            r6 = r0[r11]
            int r11 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r11 != 0) goto L4e
            r5 = r10
            goto L3e
        L4e:
            r9 = r9[r5]
            return r9
    }
}
