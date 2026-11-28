package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class E extends p518zd.AbstractC7060a<java.lang.Object[]> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f87363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p303od.g f87364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p440vd.d f87365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f87366h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p498yd.l f87367j;

    public E(p303od.g r2, boolean r3, p440vd.d r4, p303od.l<java.lang.Object> r5) {
            r1 = this;
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            r1.<init>(r0)
            r1.f87364f = r2
            r1.f87363e = r3
            r1.f87365g = r4
            yd.l$b r2 = yd.l.b.f85235a
            r1.f87367j = r2
            r1.f87366h = r5
            return
    }

    public E(p518zd.E r1, p303od.c r2, p440vd.d r3, p303od.l<?> r4, java.lang.Boolean r5) {
            r0 = this;
            r0.<init>(r1, r2, r5)
            od.g r2 = r1.f87364f
            r0.f87364f = r2
            r0.f87365g = r3
            boolean r1 = r1.f87363e
            r0.f87363e = r1
            yd.l$b r1 = yd.l.b.f85235a
            r0.f87367j = r1
            r0.f87366h = r4
            return
    }

    @Override // p518zd.AbstractC7060a, p478xd.h
    public final p303od.l<?> a(p303od.w r9, p303od.c r10) throws p303od.i {
            r8 = this;
            vd.d r0 = r8.f87365g
            if (r0 == 0) goto La
            vd.d r1 = r0.a(r10)
            r5 = r1
            goto Lb
        La:
            r5 = r0
        Lb:
            r1 = 0
            if (r10 == 0) goto L25
            ud.g r2 = r10.a()
            od.u r3 = r9.f67407a
            od.a r3 = r3.c()
            if (r2 == 0) goto L25
            java.lang.Object r3 = r3.c(r2)
            if (r3 == 0) goto L25
            od.l r2 = r9.x(r2, r3)
            goto L26
        L25:
            r2 = r1
        L26:
            java.lang.Class<T> r3 = r8.f87388a
            hd.i$d r3 = p518zd.U.k(r9, r10, r3)
            if (r3 == 0) goto L34
            hd.i$a r1 = p164hd.InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r1 = r3.b(r1)
        L34:
            r7 = r1
            od.l<java.lang.Object> r1 = r8.f87366h
            if (r2 != 0) goto L3a
            r2 = r1
        L3a:
            od.l r2 = p518zd.U.j(r9, r10, r2)
            if (r2 != 0) goto L52
            od.g r3 = r8.f87364f
            if (r3 == 0) goto L52
            boolean r4 = r8.f87363e
            if (r4 == 0) goto L52
            boolean r4 = r3.y1()
            if (r4 != 0) goto L52
            od.l r2 = r9.n(r3, r10)
        L52:
            r6 = r2
            od.c r9 = r8.f87391c
            if (r9 != r10) goto L60
            if (r6 != r1) goto L60
            if (r0 != r5) goto L60
            java.lang.Boolean r9 = r8.f87392d
            if (r9 != r7) goto L60
            return r8
        L60:
            zd.E r2 = new zd.E
            r3 = r8
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            return r2
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r0 = r1.length
            if (r0 != 0) goto L7
            r0 = 1
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            int r0 = r4.length
            r1 = 1
            if (r0 != r1) goto L1c
            java.lang.Boolean r0 = r3.f87392d
            if (r0 != 0) goto L14
            od.v r1 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r2 = r6.f67407a
            boolean r1 = r2.j(r1)
            if (r1 != 0) goto L18
        L14:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            if (r0 != r1) goto L1c
        L18:
            r3.s(r4, r5, r6)
            return
        L1c:
            r5.e0()
            r3.s(r4, r5, r6)
            r5.l()
            return
    }

    @Override // p478xd.g
    public final p478xd.g<?> o(p440vd.d r4) {
            r3 = this;
            zd.E r0 = new zd.E
            boolean r1 = r3.f87363e
            od.l<java.lang.Object> r2 = r3.f87366h
            od.g r3 = r3.f87364f
            r0.<init>(r3, r1, r4, r2)
            return r0
    }

    @Override // p518zd.AbstractC7060a
    public final p303od.l<?> q(p303od.c r7, java.lang.Boolean r8) {
            r6 = this;
            zd.E r0 = new zd.E
            vd.d r3 = r6.f87365g
            od.l<java.lang.Object> r4 = r6.f87366h
            r1 = r6
            r2 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p518zd.AbstractC7060a
    public final /* bridge */ /* synthetic */ void r(java.lang.Object[] r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0.s(r1, r2, r3)
            return
    }

    public final void s(java.lang.Object[] r10, com.fasterxml.jackson.core.f r11, p303od.w r12) throws java.io.IOException {
            r9 = this;
            od.g r0 = r9.f87364f
            int r1 = r10.length
            if (r1 != 0) goto L7
            goto La5
        L7:
            od.l<java.lang.Object> r2 = r9.f87366h
            r3 = 0
            vd.d r4 = r9.f87365g
            r5 = 0
            if (r2 == 0) goto L2d
            int r9 = r10.length
            r0 = r3
        L11:
            if (r5 >= r9) goto La5
            r0 = r10[r5]     // Catch: java.lang.Exception -> L1b
            if (r0 != 0) goto L1d
            r12.h(r11)     // Catch: java.lang.Exception -> L1b
            goto L26
        L1b:
            r9 = move-exception
            goto L29
        L1d:
            if (r4 != 0) goto L23
            r2.f(r0, r11, r12)     // Catch: java.lang.Exception -> L1b
            goto L26
        L23:
            r2.g(r0, r11, r12, r4)     // Catch: java.lang.Exception -> L1b
        L26:
            int r5 = r5 + 1
            goto L11
        L29:
            p518zd.U.m(r12, r9, r0, r5)
            throw r3
        L2d:
            od.c r2 = r9.f87391c
            if (r4 == 0) goto L63
            int r0 = r10.length
            yd.l r1 = r9.f87367j     // Catch: java.lang.Exception -> L5d
            r6 = r3
        L35:
            if (r5 >= r0) goto La5
            r6 = r10[r5]     // Catch: java.lang.Exception -> L3f
            if (r6 != 0) goto L41
            r12.h(r11)     // Catch: java.lang.Exception -> L3f
            goto L5a
        L3f:
            r9 = move-exception
            goto L5f
        L41:
            java.lang.Class r7 = r6.getClass()     // Catch: java.lang.Exception -> L3f
            od.l r8 = r1.c(r7)     // Catch: java.lang.Exception -> L3f
            if (r8 != 0) goto L57
            od.l r8 = r12.m(r7, r2)     // Catch: java.lang.Exception -> L3f
            yd.l r7 = r1.b(r7, r8)     // Catch: java.lang.Exception -> L3f
            if (r1 == r7) goto L57
            r9.f87367j = r7     // Catch: java.lang.Exception -> L3f
        L57:
            r8.g(r6, r11, r12, r4)     // Catch: java.lang.Exception -> L3f
        L5a:
            int r5 = r5 + 1
            goto L35
        L5d:
            r9 = move-exception
            r6 = r3
        L5f:
            p518zd.U.m(r12, r9, r6, r5)
            throw r3
        L63:
            yd.l r4 = r9.f87367j     // Catch: java.lang.Exception -> La6
            r6 = r3
        L66:
            if (r5 >= r1) goto La5
            r6 = r10[r5]     // Catch: java.lang.Exception -> L70
            if (r6 != 0) goto L72
            r12.h(r11)     // Catch: java.lang.Exception -> L70
            goto La2
        L70:
            r9 = move-exception
            goto La8
        L72:
            java.lang.Class r7 = r6.getClass()     // Catch: java.lang.Exception -> L70
            od.l r8 = r4.c(r7)     // Catch: java.lang.Exception -> L70
            if (r8 != 0) goto L9f
            boolean r8 = r0.t1()     // Catch: java.lang.Exception -> L70
            if (r8 == 0) goto L93
            od.g r7 = r12.a(r7, r0)     // Catch: java.lang.Exception -> L70
            yd.l$d r7 = r4.a(r7, r12, r2)     // Catch: java.lang.Exception -> L70
            yd.l r8 = r7.f85238b     // Catch: java.lang.Exception -> L70
            if (r4 == r8) goto L90
            r9.f87367j = r8     // Catch: java.lang.Exception -> L70
        L90:
            od.l<java.lang.Object> r8 = r7.f85237a     // Catch: java.lang.Exception -> L70
            goto L9f
        L93:
            od.l r8 = r12.m(r7, r2)     // Catch: java.lang.Exception -> L70
            yd.l r7 = r4.b(r7, r8)     // Catch: java.lang.Exception -> L70
            if (r4 == r7) goto L9f
            r9.f87367j = r7     // Catch: java.lang.Exception -> L70
        L9f:
            r8.f(r6, r11, r12)     // Catch: java.lang.Exception -> L70
        La2:
            int r5 = r5 + 1
            goto L66
        La5:
            return
        La6:
            r9 = move-exception
            r6 = r3
        La8:
            p518zd.U.m(r12, r9, r6, r5)
            throw r3
    }
}
