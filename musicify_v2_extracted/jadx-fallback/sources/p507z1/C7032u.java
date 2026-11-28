package p507z1;

/* JADX INFO: renamed from: z1.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7032u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7014b f86410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f86415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f86416g;

    public C7032u(p507z1.C7014b r1, int r2, int r3, int r4, int r5, float r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.f86410a = r1
            r0.f86411b = r2
            r0.f86412c = r3
            r0.f86413d = r4
            r0.f86414e = r5
            r0.f86415f = r6
            r0.f86416g = r7
            return
    }

    public final U0.d a(U0.d r7) {
            r6 = this;
            r0 = 0
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            float r6 = r6.f86415f
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r2 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            U0.d r6 = r7.k(r0)
            return r6
    }

    public final long b(long r3, boolean r5) {
            r2 = this;
            if (r5 == 0) goto Lb
            long r0 = p507z1.W.f86327b
            boolean r5 = p507z1.W.c(r3, r0)
            if (r5 == 0) goto Lb
            return r0
        Lb:
            int r5 = p507z1.W.f86328c
            r5 = 32
            long r0 = r3 >> r5
            int r5 = (int) r0
            int r2 = r2.f86411b
            int r5 = r5 + r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r0
            int r3 = (int) r3
            int r3 = r3 + r2
            long r2 = Nj.C1727u0.d(r5, r3)
            return r2
    }

    public final U0.d c(U0.d r7) {
            r6 = this;
            float r6 = r6.f86415f
            float r6 = -r6
            r0 = 0
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r2 = (long) r6
            r6 = 32
            long r0 = r0 << r6
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            U0.d r6 = r7.k(r0)
            return r6
    }

    public final int d(int r2) {
            r1 = this;
            int r0 = r1.f86412c
            int r1 = r1.f86411b
            int r2 = p425ui.j.h(r2, r1, r0)
            int r2 = r2 - r1
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L48
        L3:
            boolean r0 = r3 instanceof p507z1.C7032u
            if (r0 != 0) goto L8
            goto L46
        L8:
            z1.u r3 = (p507z1.C7032u) r3
            z1.b r0 = r3.f86410a
            z1.b r1 = r2.f86410a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L46
        L15:
            int r0 = r2.f86411b
            int r1 = r3.f86411b
            if (r0 == r1) goto L1c
            goto L46
        L1c:
            int r0 = r2.f86412c
            int r1 = r3.f86412c
            if (r0 == r1) goto L23
            goto L46
        L23:
            int r0 = r2.f86413d
            int r1 = r3.f86413d
            if (r0 == r1) goto L2a
            goto L46
        L2a:
            int r0 = r2.f86414e
            int r1 = r3.f86414e
            if (r0 == r1) goto L31
            goto L46
        L31:
            float r0 = r2.f86415f
            float r1 = r3.f86415f
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 == 0) goto L3c
            goto L46
        L3c:
            float r2 = r2.f86416g
            float r3 = r3.f86416g
            int r2 = java.lang.Float.compare(r2, r3)
            if (r2 == 0) goto L48
        L46:
            r2 = 0
            return r2
        L48:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            z1.b r0 = r3.f86410a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f86411b
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f86412c
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f86413d
            int r0 = I.W.a(r2, r0, r1)
            int r2 = r3.f86414e
            int r0 = I.W.a(r2, r0, r1)
            float r2 = r3.f86415f
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f86416g
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphInfo(paragraph="
            r0.<init>(r1)
            z1.b r1 = r2.f86410a
            r0.append(r1)
            java.lang.String r1 = ", startIndex="
            r0.append(r1)
            int r1 = r2.f86411b
            r0.append(r1)
            java.lang.String r1 = ", endIndex="
            r0.append(r1)
            int r1 = r2.f86412c
            r0.append(r1)
            java.lang.String r1 = ", startLineIndex="
            r0.append(r1)
            int r1 = r2.f86413d
            r0.append(r1)
            java.lang.String r1 = ", endLineIndex="
            r0.append(r1)
            int r1 = r2.f86414e
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            float r1 = r2.f86415f
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            float r2 = r2.f86416g
            r1 = 41
            java.lang.String r2 = H.C1151a.e(r0, r2, r1)
            return r2
    }
}
