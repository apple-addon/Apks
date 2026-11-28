package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends yg.G.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f85275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f85276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f85277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f85278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f85279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f85280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f85281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f85282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f85283i;

    public D(int r4, int r5, long r6, long r8, boolean r10, int r11) {
            r3 = this;
            java.lang.String r0 = android.os.Build.MODEL
            java.lang.String r1 = android.os.Build.MANUFACTURER
            java.lang.String r2 = android.os.Build.PRODUCT
            r3.<init>()
            r3.f85275a = r4
            if (r0 == 0) goto L32
            r3.f85276b = r0
            r3.f85277c = r5
            r3.f85278d = r6
            r3.f85279e = r8
            r3.f85280f = r10
            r3.f85281g = r11
            if (r1 == 0) goto L2a
            r3.f85282h = r1
            if (r2 == 0) goto L22
            r3.f85283i = r2
            return
        L22:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Null modelClass"
            r3.<init>(r4)
            throw r3
        L2a:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Null manufacturer"
            r3.<init>(r4)
            throw r3
        L32:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "Null model"
            r3.<init>(r4)
            throw r3
    }

    @Override // yg.G.b
    public final int a() {
            r0 = this;
            int r0 = r0.f85275a
            return r0
    }

    @Override // yg.G.b
    public final int b() {
            r0 = this;
            int r0 = r0.f85277c
            return r0
    }

    @Override // yg.G.b
    public final long c() {
            r2 = this;
            long r0 = r2.f85279e
            return r0
    }

    @Override // yg.G.b
    public final boolean d() {
            r0 = this;
            boolean r0 = r0.f85280f
            return r0
    }

    @Override // yg.G.b
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f85282h
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L61
        L3:
            boolean r0 = r5 instanceof yg.G.b
            if (r0 == 0) goto L63
            yg.G$b r5 = (yg.G.b) r5
            int r0 = r5.a()
            int r1 = r4.f85275a
            if (r1 != r0) goto L63
            java.lang.String r0 = r4.f85276b
            java.lang.String r1 = r5.f()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            int r0 = r4.f85277c
            int r1 = r5.b()
            if (r0 != r1) goto L63
            long r0 = r4.f85278d
            long r2 = r5.i()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L63
            long r0 = r4.f85279e
            long r2 = r5.c()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L63
            boolean r0 = r4.f85280f
            boolean r1 = r5.d()
            if (r0 != r1) goto L63
            int r0 = r4.f85281g
            int r1 = r5.h()
            if (r0 != r1) goto L63
            java.lang.String r0 = r4.f85282h
            java.lang.String r1 = r5.e()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L63
            java.lang.String r4 = r4.f85283i
            java.lang.String r5 = r5.g()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L63
        L61:
            r4 = 1
            return r4
        L63:
            r4 = 0
            return r4
    }

    @Override // yg.G.b
    public final java.lang.String f() {
            r0 = this;
            java.lang.String r0 = r0.f85276b
            return r0
    }

    @Override // yg.G.b
    public final java.lang.String g() {
            r0 = this;
            java.lang.String r0 = r0.f85283i
            return r0
    }

    @Override // yg.G.b
    public final int h() {
            r0 = this;
            int r0 = r0.f85281g
            return r0
    }

    public final int hashCode() {
            r7 = this;
            int r0 = r7.f85275a
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            java.lang.String r2 = r7.f85276b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r7.f85277c
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85278d
            r4 = 32
            long r5 = r2 >>> r4
            long r2 = r2 ^ r5
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            long r2 = r7.f85279e
            long r4 = r2 >>> r4
            long r2 = r2 ^ r4
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            boolean r2 = r7.f85280f
            if (r2 == 0) goto L2c
            r2 = 1231(0x4cf, float:1.725E-42)
            goto L2e
        L2c:
            r2 = 1237(0x4d5, float:1.733E-42)
        L2e:
            r0 = r0 ^ r2
            int r0 = r0 * r1
            int r2 = r7.f85281g
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r7.f85282h
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r7 = r7.f85283i
            int r7 = r7.hashCode()
            r7 = r7 ^ r0
            return r7
    }

    @Override // yg.G.b
    public final long i() {
            r2 = this;
            long r0 = r2.f85278d
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeviceData{arch="
            r0.<init>(r1)
            int r1 = r3.f85275a
            r0.append(r1)
            java.lang.String r1 = ", model="
            r0.append(r1)
            java.lang.String r1 = r3.f85276b
            r0.append(r1)
            java.lang.String r1 = ", availableProcessors="
            r0.append(r1)
            int r1 = r3.f85277c
            r0.append(r1)
            java.lang.String r1 = ", totalRam="
            r0.append(r1)
            long r1 = r3.f85278d
            r0.append(r1)
            java.lang.String r1 = ", diskSpace="
            r0.append(r1)
            long r1 = r3.f85279e
            r0.append(r1)
            java.lang.String r1 = ", isEmulator="
            r0.append(r1)
            boolean r1 = r3.f85280f
            r0.append(r1)
            java.lang.String r1 = ", state="
            r0.append(r1)
            int r1 = r3.f85281g
            r0.append(r1)
            java.lang.String r1 = ", manufacturer="
            r0.append(r1)
            java.lang.String r1 = r3.f85282h
            r0.append(r1)
            java.lang.String r1 = ", modelClass="
            r0.append(r1)
            java.lang.String r3 = r3.f85283i
            java.lang.String r1 = "}"
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
    }
}
