package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class f extends p518zd.AbstractC7061b<java.util.List<?>> {
    private static final long serialVersionUID = 1;

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            boolean r0 = r1.isEmpty()
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            java.util.List r4 = (java.util.List) r4
            int r0 = r4.size()
            r1 = 1
            if (r0 != r1) goto L1f
            java.lang.Boolean r0 = r3.f87396f
            if (r0 != 0) goto L17
            od.v r1 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r2 = r6.f67407a
            boolean r1 = r2.j(r1)
            if (r1 != 0) goto L1b
        L17:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            if (r0 != r1) goto L1f
        L1b:
            r3.s(r4, r5, r6)
            return
        L1f:
            r5.e0()
            r3.s(r4, r5, r6)
            r5.l()
            return
    }

    @Override // p478xd.g
    public final p478xd.g<?> o(p440vd.d r7) {
            r6 = this;
            yd.f r0 = new yd.f
            od.c r2 = r6.f87394d
            od.l<java.lang.Object> r4 = r6.f87398h
            java.lang.Boolean r5 = r6.f87396f
            r1 = r6
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p518zd.AbstractC7061b
    public final /* bridge */ /* synthetic */ void q(java.util.List<?> r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            r0.s(r1, r2, r3)
            return
    }

    @Override // p518zd.AbstractC7061b
    public final p518zd.AbstractC7061b<java.util.List<?>> r(p303od.c r7, p440vd.d r8, p303od.l r9, java.lang.Boolean r10) {
            r6 = this;
            yd.f r0 = new yd.f
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public final void s(java.util.List<?> r11, com.fasterxml.jackson.core.f r12, p303od.w r13) throws java.io.IOException {
            r10 = this;
            r0 = 0
            vd.d r1 = r10.f87397g
            r2 = 0
            od.l<java.lang.Object> r3 = r10.f87398h
            if (r3 == 0) goto L2e
            int r10 = r11.size()
            if (r10 != 0) goto L10
            goto Lc3
        L10:
            if (r2 >= r10) goto Lc3
            java.lang.Object r4 = r11.get(r2)
            if (r4 != 0) goto L1e
            r13.h(r12)     // Catch: java.lang.Exception -> L1c
            goto L27
        L1c:
            r10 = move-exception
            goto L2a
        L1e:
            if (r1 != 0) goto L24
            r3.f(r4, r12, r13)     // Catch: java.lang.Exception -> L1c
            goto L27
        L24:
            r3.g(r4, r12, r13, r1)     // Catch: java.lang.Exception -> L1c
        L27:
            int r2 = r2 + 1
            goto L10
        L2a:
            p518zd.U.m(r13, r10, r11, r2)
            throw r0
        L2e:
            od.c r3 = r10.f87394d
            od.g r4 = r10.f87393c
            if (r1 == 0) goto L7e
            int r5 = r11.size()
            if (r5 != 0) goto L3c
            goto Lc3
        L3c:
            yd.l r6 = r10.f87399j     // Catch: java.lang.Exception -> L4a
        L3e:
            if (r2 >= r5) goto Lc3
            java.lang.Object r7 = r11.get(r2)     // Catch: java.lang.Exception -> L4a
            if (r7 != 0) goto L4c
            r13.h(r12)     // Catch: java.lang.Exception -> L4a
            goto L77
        L4a:
            r10 = move-exception
            goto L7a
        L4c:
            java.lang.Class r8 = r7.getClass()     // Catch: java.lang.Exception -> L4a
            od.l r9 = r6.c(r8)     // Catch: java.lang.Exception -> L4a
            if (r9 != 0) goto L74
            boolean r9 = r4.t1()     // Catch: java.lang.Exception -> L4a
            if (r9 == 0) goto L66
            od.g r8 = r13.a(r8, r4)     // Catch: java.lang.Exception -> L4a
            od.l r6 = r10.p(r6, r8, r13)     // Catch: java.lang.Exception -> L4a
            r9 = r6
            goto L72
        L66:
            od.l r9 = r13.m(r8, r3)     // Catch: java.lang.Exception -> L4a
            yd.l r8 = r6.b(r8, r9)     // Catch: java.lang.Exception -> L4a
            if (r6 == r8) goto L72
            r10.f87399j = r8     // Catch: java.lang.Exception -> L4a
        L72:
            yd.l r6 = r10.f87399j     // Catch: java.lang.Exception -> L4a
        L74:
            r9.g(r7, r12, r13, r1)     // Catch: java.lang.Exception -> L4a
        L77:
            int r2 = r2 + 1
            goto L3e
        L7a:
            p518zd.U.m(r13, r10, r11, r2)
            throw r0
        L7e:
            int r1 = r11.size()
            if (r1 != 0) goto L85
            goto Lc3
        L85:
            yd.l r5 = r10.f87399j     // Catch: java.lang.Exception -> L93
        L87:
            if (r2 >= r1) goto Lc3
            java.lang.Object r6 = r11.get(r2)     // Catch: java.lang.Exception -> L93
            if (r6 != 0) goto L95
            r13.h(r12)     // Catch: java.lang.Exception -> L93
            goto Lc0
        L93:
            r10 = move-exception
            goto Lc4
        L95:
            java.lang.Class r7 = r6.getClass()     // Catch: java.lang.Exception -> L93
            od.l r8 = r5.c(r7)     // Catch: java.lang.Exception -> L93
            if (r8 != 0) goto Lbd
            boolean r8 = r4.t1()     // Catch: java.lang.Exception -> L93
            if (r8 == 0) goto Laf
            od.g r7 = r13.a(r7, r4)     // Catch: java.lang.Exception -> L93
            od.l r5 = r10.p(r5, r7, r13)     // Catch: java.lang.Exception -> L93
            r8 = r5
            goto Lbb
        Laf:
            od.l r8 = r13.m(r7, r3)     // Catch: java.lang.Exception -> L93
            yd.l r7 = r5.b(r7, r8)     // Catch: java.lang.Exception -> L93
            if (r5 == r7) goto Lbb
            r10.f87399j = r7     // Catch: java.lang.Exception -> L93
        Lbb:
            yd.l r5 = r10.f87399j     // Catch: java.lang.Exception -> L93
        Lbd:
            r8.f(r6, r12, r13)     // Catch: java.lang.Exception -> L93
        Lc0:
            int r2 = r2 + 1
            goto L87
        Lc3:
            return
        Lc4:
            p518zd.U.m(r13, r10, r11, r2)
            throw r0
    }
}
