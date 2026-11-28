package Ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Ad.l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f421y = 0;
    public final p303od.g l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.Object f422x;

    public a(p303od.g r10, Ad.m r11, java.lang.Object r12, java.lang.Object r13, java.lang.Object r14, boolean r15) {
            r9 = this;
            java.lang.Class r1 = r12.getClass()
            int r5 = r10.f67371c
            r3 = 0
            r4 = 0
            r0 = r9
            r2 = r11
            r6 = r13
            r7 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0.l = r10
            r0.f422x = r12
            return
    }

    @Override // p303od.g
    public final p303od.g A1(java.lang.Class<?> r1, Ad.m r2, p303od.g r3, p303od.g[] r4) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p303od.g
    public final p303od.g B1(p303od.g r10) {
            r9 = this;
            java.lang.Class<?> r0 = r10.f67370b
            r1 = 0
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r0, r1)
            Ad.a r2 = new Ad.a
            java.lang.Object r7 = r9.f67373e
            boolean r8 = r9.f67374f
            Ad.m r4 = r9.f436j
            java.lang.Object r6 = r9.f67372d
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    @Override // p303od.g
    public final p303od.g C1(p440vd.d r10) {
            r9 = this;
            od.g r0 = r9.l
            java.lang.Object r1 = r0.f67373e
            if (r10 != r1) goto L7
            return r9
        L7:
            Ad.a r2 = new Ad.a
            od.g r3 = r0.F1(r10)
            java.lang.Object r7 = r9.f67373e
            boolean r8 = r9.f67374f
            Ad.m r4 = r9.f436j
            java.lang.Object r5 = r9.f422x
            java.lang.Object r6 = r9.f67372d
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
    }

    @Override // p303od.g
    public final p303od.g E1() {
            r8 = this;
            boolean r0 = r8.f67374f
            if (r0 == 0) goto L5
            return r8
        L5:
            Ad.a r1 = new Ad.a
            od.g r0 = r8.l
            od.g r2 = r0.E1()
            java.lang.Object r6 = r8.f67373e
            r7 = 1
            Ad.m r3 = r8.f436j
            java.lang.Object r4 = r8.f422x
            java.lang.Object r5 = r8.f67372d
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    @Override // p303od.g
    public final p303od.g F1(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f67373e
            if (r9 != r0) goto L5
            return r8
        L5:
            Ad.a r1 = new Ad.a
            Ad.m r3 = r8.f436j
            java.lang.Object r4 = r8.f422x
            od.g r2 = r8.l
            java.lang.Object r5 = r8.f67372d
            boolean r7 = r8.f67374f
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    @Override // p303od.g
    public final p303od.g G1(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f67372d
            if (r9 != r0) goto L5
            return r8
        L5:
            Ad.a r1 = new Ad.a
            Ad.m r3 = r8.f436j
            java.lang.Object r4 = r8.f422x
            od.g r2 = r8.l
            java.lang.Object r6 = r8.f67373e
            boolean r7 = r8.f67374f
            r5 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    @Override // p303od.g
    public final boolean equals(java.lang.Object r4) {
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
            java.lang.Class<Ad.a> r2 = Ad.a.class
            if (r1 == r2) goto L11
            return r0
        L11:
            Ad.a r4 = (Ad.a) r4
            od.g r3 = r3.l
            od.g r4 = r4.l
            boolean r3 = r3.equals(r4)
            return r3
    }

    @Override // p303od.g
    public final p303od.g l1() {
            r0 = this;
            od.g r0 = r0.l
            return r0
    }

    @Override // p303od.g
    public final java.lang.StringBuilder m1(java.lang.StringBuilder r2) {
            r1 = this;
            r0 = 91
            r2.append(r0)
            od.g r1 = r1.l
            java.lang.StringBuilder r1 = r1.m1(r2)
            return r1
    }

    @Override // p303od.g
    public final boolean t1() {
            r0 = this;
            od.g r0 = r0.l
            boolean r0 = r0.t1()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[array type, component type: "
            r0.<init>(r1)
            od.g r2 = r2.l
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // p303od.g
    public final boolean u1() {
            r1 = this;
            boolean r0 = super.u1()
            if (r0 != 0) goto L11
            od.g r1 = r1.l
            boolean r1 = r1.u1()
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    @Override // p303od.g
    public final boolean x1() {
            r0 = this;
            r0 = 1
            return r0
    }
}
