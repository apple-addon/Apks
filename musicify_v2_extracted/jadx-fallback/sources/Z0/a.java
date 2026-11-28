package Z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Z0.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.O f27498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f27499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27500h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f27501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f27502k;
    public V0.C2559z l;

    public a(V0.O r7) {
            r6 = this;
            int r0 = r7.g()
            int r1 = r7.e()
            long r2 = (long) r0
            r0 = 32
            long r2 = r2 << r0
            long r0 = (long) r1
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r0 = r0 | r2
            r6.<init>(r7, r0)
            return
    }

    public a(V0.O r4, long r5) {
            r3 = this;
            r3.<init>()
            r3.f27498f = r4
            r3.f27499g = r5
            r0 = 1
            r3.f27500h = r0
            r0 = 0
            int r2 = (int) r0
            if (r2 < 0) goto L35
            int r0 = (int) r0
            if (r0 < 0) goto L35
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            if (r0 < 0) goto L35
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            int r1 = (int) r1
            if (r1 < 0) goto L35
            int r2 = r4.g()
            if (r0 > r2) goto L35
            int r4 = r4.e()
            if (r1 > r4) goto L35
            r3.f27501j = r5
            r4 = 1065353216(0x3f800000, float:1.0)
            r3.f27502k = r4
            return
        L35:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Failed requirement."
            r3.<init>(r4)
            throw r3
    }

    @Override // Z0.c
    public final boolean a(float r1) {
            r0 = this;
            r0.f27502k = r1
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final boolean b(V0.C2559z r1) {
            r0 = this;
            r0.l = r1
            r0 = 1
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L2f
        L3:
            boolean r0 = r5 instanceof Z0.a
            if (r0 != 0) goto L8
            goto L31
        L8:
            Z0.a r5 = (Z0.a) r5
            V0.O r0 = r5.f27498f
            V0.O r1 = r4.f27498f
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L31
        L15:
            r0 = 0
            boolean r0 = O1.j.b(r0, r0)
            if (r0 != 0) goto L1e
            goto L31
        L1e:
            long r0 = r4.f27499g
            long r2 = r5.f27499g
            boolean r0 = O1.l.b(r0, r2)
            if (r0 != 0) goto L29
            goto L31
        L29:
            int r4 = r4.f27500h
            int r5 = r5.f27500h
            if (r4 != r5) goto L31
        L2f:
            r4 = 1
            return r4
        L31:
            r4 = 0
            return r4
    }

    @Override // Z0.c
    public final long h() {
            r2 = this;
            long r0 = r2.f27501j
            long r0 = O1.m.c(r0)
            return r0
    }

    public final int hashCode() {
            r4 = this;
            V0.O r0 = r4.f27498f
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f27499g
            int r0 = F9.h.b(r0, r1, r2)
            int r4 = r4.f27500h
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    @Override // Z0.c
    public final void i(X0.e r22) {
            r21 = this;
            r0 = r21
            long r1 = r22.c()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = java.lang.Math.round(r1)
            long r4 = r22.c()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r2 = (int) r4
            float r2 = java.lang.Float.intBitsToFloat(r2)
            int r2 = java.lang.Math.round(r2)
            long r4 = (long) r1
            long r3 = r4 << r3
            long r1 = (long) r2
            long r1 = r1 & r6
            long r13 = r3 | r1
            float r15 = r0.f27502k
            V0.z r1 = r0.l
            int r2 = r0.f27500h
            r16 = 0
            r18 = 0
            V0.O r6 = r0.f27498f
            r7 = 0
            long r9 = r0.f27499g
            r11 = 0
            r20 = 328(0x148, float:4.6E-43)
            r5 = r22
            r17 = r1
            r19 = r2
            X0.e.b1(r5, r6, r7, r9, r11, r13, r15, r16, r17, r18, r19, r20)
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BitmapPainter(image="
            r0.<init>(r1)
            V0.O r1 = r3.f27498f
            r0.append(r1)
            java.lang.String r1 = ", srcOffset="
            r0.append(r1)
            r1 = 0
            java.lang.String r1 = O1.j.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", srcSize="
            r0.append(r1)
            long r1 = r3.f27499g
            java.lang.String r1 = O1.l.c(r1)
            r0.append(r1)
            java.lang.String r1 = ", filterQuality="
            r0.append(r1)
            int r3 = r3.f27500h
            if (r3 != 0) goto L34
            java.lang.String r3 = "None"
            goto L48
        L34:
            r1 = 1
            if (r3 != r1) goto L3a
            java.lang.String r3 = "Low"
            goto L48
        L3a:
            r1 = 2
            if (r3 != r1) goto L40
            java.lang.String r3 = "Medium"
            goto L48
        L40:
            r1 = 3
            if (r3 != r1) goto L46
            java.lang.String r3 = "High"
            goto L48
        L46:
            java.lang.String r3 = "Unknown"
        L48:
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
