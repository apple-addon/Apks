package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends Ad.l {
    private static final long serialVersionUID = 1;
    public final p303od.g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p303od.g f430x;

    public f(java.lang.Class<?> r12, Ad.m r13, p303od.g r14, p303od.g[] r15, p303od.g r16, p303od.g r17, java.lang.Object r18, java.lang.Object r19, boolean r20) {
            r11 = this;
            r9 = r16
            r10 = r17
            int r0 = r9.f67371c
            int r1 = r10.f67371c
            r5 = r0 ^ r1
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r18
            r7 = r19
            r8 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r11.l = r9
            r11.f430x = r10
            return
    }

    @Override // p303od.g
    public p303od.g A1(java.lang.Class<?> r11, Ad.m r12, p303od.g r13, p303od.g[] r14) {
            r10 = this;
            Ad.f r0 = new Ad.f
            od.g r6 = r10.f430x
            java.lang.Object r7 = r10.f67372d
            od.g r5 = r10.l
            java.lang.Object r8 = r10.f67373e
            boolean r9 = r10.f67374f
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    @Override // p303od.g
    public p303od.g B1(p303od.g r12) {
            r11 = this;
            od.g r0 = r11.f430x
            if (r0 != r12) goto L5
            return r11
        L5:
            Ad.f r1 = new Ad.f
            java.lang.Object r9 = r11.f67373e
            boolean r10 = r11.f67374f
            java.lang.Class<?> r2 = r11.f67370b
            Ad.m r3 = r11.f436j
            od.g r4 = r11.f434g
            od.g[] r5 = r11.f435h
            od.g r6 = r11.l
            java.lang.Object r8 = r11.f67372d
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r1
    }

    @Override // p303od.g
    public /* bridge */ /* synthetic */ p303od.g C1(p440vd.d r1) {
            r0 = this;
            Ad.f r0 = r0.J1(r1)
            return r0
    }

    @Override // p303od.g
    public final p303od.g D1(p303od.g r4) {
            r3 = this;
            od.g r0 = super.D1(r4)
            od.g r1 = r4.o1()
            boolean r2 = r0 instanceof Ad.f
            if (r2 == 0) goto L1c
            if (r1 == 0) goto L1c
            od.g r2 = r3.l
            od.g r1 = r2.D1(r1)
            if (r1 == r2) goto L1c
            Ad.f r0 = (Ad.f) r0
            Ad.f r0 = r0.K1(r1)
        L1c:
            od.g r4 = r4.l1()
            if (r4 == 0) goto L2f
            od.g r3 = r3.f430x
            od.g r4 = r3.D1(r4)
            if (r4 == r3) goto L2f
            od.g r3 = r0.B1(r4)
            return r3
        L2f:
            return r0
    }

    @Override // p303od.g
    public /* bridge */ /* synthetic */ p303od.g E1() {
            r0 = this;
            Ad.f r0 = r0.L1()
            return r0
    }

    @Override // p303od.g
    public /* bridge */ /* synthetic */ p303od.g F1(java.lang.Object r1) {
            r0 = this;
            Ad.f r0 = r0.M1(r1)
            return r0
    }

    @Override // p303od.g
    public /* bridge */ /* synthetic */ p303od.g G1(java.lang.Object r1) {
            r0 = this;
            Ad.f r0 = r0.N1(r1)
            return r0
    }

    @Override // Ad.l
    public final java.lang.String I1() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<?> r1 = r3.f67370b
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            od.g r1 = r3.l
            if (r1 == 0) goto L31
            r2 = 60
            r0.append(r2)
            java.lang.String r1 = r1.f1()
            r0.append(r1)
            r1 = 44
            r0.append(r1)
            od.g r3 = r3.f430x
            java.lang.String r3 = r3.f1()
            r0.append(r3)
            r3 = 62
            r0.append(r3)
        L31:
            java.lang.String r3 = r0.toString()
            return r3
    }

    public Ad.f J1(p440vd.d r11) {
            r10 = this;
            Ad.f r0 = new Ad.f
            od.g r1 = r10.f430x
            od.g r6 = r1.F1(r11)
            od.g r5 = r10.l
            java.lang.Object r7 = r10.f67372d
            java.lang.Class<?> r1 = r10.f67370b
            Ad.m r2 = r10.f436j
            od.g r3 = r10.f434g
            od.g[] r4 = r10.f435h
            java.lang.Object r8 = r10.f67373e
            boolean r9 = r10.f67374f
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public Ad.f K1(p303od.g r12) {
            r11 = this;
            od.g r0 = r11.l
            if (r12 != r0) goto L5
            return r11
        L5:
            Ad.f r1 = new Ad.f
            java.lang.Object r9 = r11.f67373e
            boolean r10 = r11.f67374f
            java.lang.Class<?> r2 = r11.f67370b
            Ad.m r3 = r11.f436j
            od.g r4 = r11.f434g
            od.g[] r5 = r11.f435h
            od.g r7 = r11.f430x
            java.lang.Object r8 = r11.f67372d
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r1
    }

    public Ad.f L1() {
            r11 = this;
            boolean r0 = r11.f67374f
            if (r0 == 0) goto L5
            return r11
        L5:
            Ad.f r1 = new Ad.f
            od.g r0 = r11.f430x
            od.g r7 = r0.E1()
            od.g r6 = r11.l
            java.lang.Object r8 = r11.f67372d
            java.lang.Class<?> r2 = r11.f67370b
            Ad.m r3 = r11.f436j
            od.g r4 = r11.f434g
            od.g[] r5 = r11.f435h
            java.lang.Object r9 = r11.f67373e
            r10 = 1
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r1
    }

    public Ad.f M1(java.lang.Object r11) {
            r10 = this;
            Ad.f r0 = new Ad.f
            java.lang.Object r7 = r10.f67372d
            boolean r9 = r10.f67374f
            java.lang.Class<?> r1 = r10.f67370b
            Ad.m r2 = r10.f436j
            od.g r3 = r10.f434g
            od.g[] r4 = r10.f435h
            od.g r5 = r10.l
            od.g r6 = r10.f430x
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public Ad.f N1(java.lang.Object r11) {
            r10 = this;
            Ad.f r0 = new Ad.f
            java.lang.Object r8 = r10.f67373e
            boolean r9 = r10.f67374f
            java.lang.Class<?> r1 = r10.f67370b
            Ad.m r2 = r10.f436j
            od.g r3 = r10.f434g
            od.g[] r4 = r10.f435h
            od.g r5 = r10.l
            od.g r6 = r10.f430x
            r7 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    @Override // p303od.g
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r4.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            Ad.f r5 = (Ad.f) r5
            java.lang.Class<?> r2 = r4.f67370b
            java.lang.Class<?> r3 = r5.f67370b
            if (r2 != r3) goto L30
            od.g r2 = r4.l
            od.g r3 = r5.l
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L30
            od.g r4 = r4.f430x
            od.g r5 = r5.f430x
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L30
            return r0
        L30:
            return r1
    }

    @Override // p303od.g
    public final p303od.g l1() {
            r0 = this;
            od.g r0 = r0.f430x
            return r0
    }

    @Override // p303od.g
    public final java.lang.StringBuilder m1(java.lang.StringBuilder r2) {
            r1 = this;
            java.lang.Class<?> r0 = r1.f67370b
            Ad.l.H1(r0, r2)
            r0 = 60
            r2.append(r0)
            od.g r0 = r1.l
            r0.m1(r2)
            od.g r1 = r1.f430x
            r1.m1(r2)
            java.lang.String r1 = ">;"
            r2.append(r1)
            return r2
    }

    @Override // p303od.g
    public final p303od.g o1() {
            r0 = this;
            od.g r0 = r0.l
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.Class<?> r0 = r2.f67370b
            java.lang.String r0 = r0.getName()
            od.g r1 = r2.l
            od.g r2 = r2.f430x
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r1, r2}
            java.lang.String r0 = "[map-like type; class %s, %s -> %s]"
            java.lang.String r2 = java.lang.String.format(r0, r2)
            return r2
    }

    @Override // p303od.g
    public final boolean u1() {
            r1 = this;
            boolean r0 = super.u1()
            if (r0 != 0) goto L19
            od.g r0 = r1.f430x
            boolean r0 = r0.u1()
            if (r0 != 0) goto L19
            od.g r1 = r1.l
            boolean r1 = r1.u1()
            if (r1 == 0) goto L17
            goto L19
        L17:
            r1 = 0
            return r1
        L19:
            r1 = 1
            return r1
    }

    @Override // p303od.g
    public final boolean x1() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p303od.g
    public final boolean z1() {
            r0 = this;
            r0 = 1
            return r0
    }
}
