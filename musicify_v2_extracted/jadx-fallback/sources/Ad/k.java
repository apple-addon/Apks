package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class k extends Ad.l {
    private static final long serialVersionUID = 1;

    public k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public k(java.lang.Class<?> r3) {
            r2 = this;
            Ad.m r0 = Ad.m.f439g
            r1 = 0
            r2.<init>(r3, r0, r1, r1)
            return
    }

    public k(java.lang.Class<?> r10, Ad.m r11, p303od.g r12, p303od.g[] r13) {
            r9 = this;
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public static Ad.k J1(java.lang.Class<?> r9) {
            Ad.k r0 = new Ad.k
            r5 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p303od.g
    public p303od.g A1(java.lang.Class<?> r1, Ad.m r2, p303od.g r3, p303od.g[] r4) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p303od.g
    public p303od.g B1(p303od.g r1) {
            r0 = this;
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Simple types have no content types; cannot call withContentType()"
            r0.<init>(r1)
            throw r0
    }

    @Override // p303od.g
    public p303od.g C1(p440vd.d r1) {
            r0 = this;
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Simple types have no content types; cannot call withContenTypeHandler()"
            r0.<init>(r1)
            throw r0
    }

    @Override // p303od.g
    public /* bridge */ /* synthetic */ p303od.g E1() {
            r0 = this;
            Ad.k r0 = r0.K1()
            return r0
    }

    @Override // p303od.g
    public /* bridge */ /* synthetic */ p303od.g F1(java.lang.Object r1) {
            r0 = this;
            Ad.k r0 = r0.L1(r1)
            return r0
    }

    @Override // p303od.g
    public /* bridge */ /* synthetic */ p303od.g G1(java.lang.Object r1) {
            r0 = this;
            Ad.k r0 = r0.M1(r1)
            return r0
    }

    @Override // Ad.l
    public java.lang.String I1() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<?> r1 = r5.f67370b
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            Ad.m r1 = r5.f436j
            od.g[] r1 = r1.f441b
            int r1 = r1.length
            if (r1 <= 0) goto L37
            r2 = 60
            r0.append(r2)
            r2 = 0
        L1b:
            if (r2 >= r1) goto L32
            od.g r3 = r5.h1(r2)
            if (r2 <= 0) goto L28
            r4 = 44
            r0.append(r4)
        L28:
            java.lang.String r3 = r3.f1()
            r0.append(r3)
            int r2 = r2 + 1
            goto L1b
        L32:
            r5 = 62
            r0.append(r5)
        L37:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public Ad.k K1() {
            r10 = this;
            boolean r0 = r10.f67374f
            if (r0 == 0) goto L5
            return r10
        L5:
            Ad.k r1 = new Ad.k
            r6 = 0
            java.lang.Class<?> r2 = r10.f67370b
            Ad.m r3 = r10.f436j
            od.g r4 = r10.f434g
            od.g[] r5 = r10.f435h
            java.lang.Object r7 = r10.f67372d
            java.lang.Object r8 = r10.f67373e
            r9 = 1
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    public Ad.k L1(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = r10.f67373e
            if (r0 != r11) goto L5
            return r10
        L5:
            Ad.k r1 = new Ad.k
            r6 = 0
            java.lang.Class<?> r2 = r10.f67370b
            Ad.m r3 = r10.f436j
            od.g r4 = r10.f434g
            od.g[] r5 = r10.f435h
            java.lang.Object r7 = r10.f67372d
            boolean r9 = r10.f67374f
            r8 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    public Ad.k M1(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = r10.f67372d
            if (r11 != r0) goto L5
            return r10
        L5:
            Ad.k r1 = new Ad.k
            r6 = 0
            java.lang.Class<?> r2 = r10.f67370b
            Ad.m r3 = r10.f436j
            od.g r4 = r10.f434g
            od.g[] r5 = r10.f435h
            java.lang.Object r8 = r10.f67373e
            boolean r9 = r10.f67374f
            r7 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    @Override // p303od.g
    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 != r3) goto L4
            r3 = 1
            return r3
        L4:
            r0 = 0
            if (r4 != 0) goto L8
            return r0
        L8:
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r3.getClass()
            if (r1 == r2) goto L13
            return r0
        L13:
            Ad.k r4 = (Ad.k) r4
            java.lang.Class<?> r1 = r4.f67370b
            java.lang.Class<?> r2 = r3.f67370b
            if (r1 == r2) goto L1c
            return r0
        L1c:
            Ad.m r3 = r3.f436j
            Ad.m r4 = r4.f436j
            boolean r3 = r3.equals(r4)
            return r3
    }

    @Override // p303od.g
    public java.lang.StringBuilder m1(java.lang.StringBuilder r4) {
            r3 = this;
            java.lang.Class<?> r0 = r3.f67370b
            Ad.l.H1(r0, r4)
            Ad.m r0 = r3.f436j
            od.g[] r0 = r0.f441b
            int r0 = r0.length
            if (r0 <= 0) goto L24
            r1 = 60
            r4.append(r1)
            r1 = 0
        L12:
            if (r1 >= r0) goto L1f
            od.g r2 = r3.h1(r1)
            java.lang.StringBuilder r4 = r2.m1(r4)
            int r1 = r1 + 1
            goto L12
        L1f:
            r3 = 62
            r4.append(r3)
        L24:
            r3 = 59
            r4.append(r3)
            return r4
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 40
            r0.<init>(r1)
            java.lang.String r1 = "[simple type, class "
            r0.append(r1)
            java.lang.String r2 = r2.I1()
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // p303od.g
    public final boolean x1() {
            r0 = this;
            r0 = 0
            return r0
    }
}
