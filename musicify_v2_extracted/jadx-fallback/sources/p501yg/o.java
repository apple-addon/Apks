package p501yg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends yg.F.e.d.a.b.AbstractC0899a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f85565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f85566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f85567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f85568d;

    public o(java.lang.String r1, long r2, long r4, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.f85565a = r2
            r0.f85566b = r4
            r0.f85567c = r1
            r0.f85568d = r6
            return
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final long a() {
            r2 = this;
            long r0 = r2.f85565a
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f85567c
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final long c() {
            r2 = this;
            long r0 = r2.f85566b
            return r0
    }

    @Override // yg.F.e.d.a.b.AbstractC0899a
    public final java.lang.String d() {
            r0 = this;
            java.lang.String r0 = r0.f85568d
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r5 != r4) goto L3
            goto L3e
        L3:
            boolean r0 = r5 instanceof yg.F.e.d.a.b.AbstractC0899a
            if (r0 == 0) goto L40
            yg.F$e$d$a$b$a r5 = (yg.F.e.d.a.b.AbstractC0899a) r5
            long r0 = r5.a()
            long r2 = r4.f85565a
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L40
            long r0 = r4.f85566b
            long r2 = r5.c()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L40
            java.lang.String r0 = r4.f85567c
            java.lang.String r1 = r5.b()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L40
            java.lang.String r4 = r4.f85568d
            if (r4 != 0) goto L34
            java.lang.String r4 = r5.d()
            if (r4 != 0) goto L40
            goto L3e
        L34:
            java.lang.String r5 = r5.d()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L40
        L3e:
            r4 = 1
            return r4
        L40:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r7 = this;
            long r0 = r7.f85565a
            r2 = 32
            long r3 = r0 >>> r2
            long r0 = r0 ^ r3
            int r0 = (int) r0
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            long r3 = r7.f85566b
            long r5 = r3 >>> r2
            long r2 = r5 ^ r3
            int r2 = (int) r2
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r2 = r7.f85567c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r7 = r7.f85568d
            if (r7 != 0) goto L24
            r7 = 0
            goto L28
        L24:
            int r7 = r7.hashCode()
        L28:
            r7 = r7 ^ r0
            return r7
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BinaryImage{baseAddress="
            r0.<init>(r1)
            long r1 = r3.f85565a
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            long r1 = r3.f85566b
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r3.f85567c
            r0.append(r1)
            java.lang.String r1 = ", uuid="
            r0.append(r1)
            java.lang.String r3 = r3.f85568d
            java.lang.String r1 = "}"
            java.lang.String r3 = J3.B.a(r0, r3, r1)
            return r3
    }
}
