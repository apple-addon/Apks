package p518zd;

/* JADX INFO: renamed from: zd.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7069j extends p518zd.AbstractC7061b<java.util.Collection<?>> {
    private static final long serialVersionUID = 1;

    public C7069j(p303od.g r7, boolean r8, p440vd.d r9, p303od.l<java.lang.Object> r10) {
            r6 = this;
            java.lang.Class<java.util.Collection> r1 = java.util.Collection.class
            r0 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r0 = r1.isEmpty()
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            java.util.Collection r4 = (java.util.Collection) r4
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
            zd.j r0 = new zd.j
            od.c r2 = r6.f87394d
            od.l<java.lang.Object> r4 = r6.f87398h
            java.lang.Boolean r5 = r6.f87396f
            r1 = r6
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p518zd.AbstractC7061b
    public final /* bridge */ /* synthetic */ void q(java.util.Collection<?> r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.util.Collection r1 = (java.util.Collection) r1
            r0.s(r1, r2, r3)
            return
    }

    @Override // p518zd.AbstractC7061b
    public final p518zd.AbstractC7061b<java.util.Collection<?>> r(p303od.c r7, p440vd.d r8, p303od.l r9, java.lang.Boolean r10) {
            r6 = this;
            zd.j r0 = new zd.j
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public final void s(java.util.Collection<?> r10, com.fasterxml.jackson.core.f r11, p303od.w r12) throws java.io.IOException {
            r9 = this;
            od.g r0 = r9.f87393c
            r11.h(r10)
            r1 = 0
            vd.d r2 = r9.f87397g
            r3 = 0
            od.l<java.lang.Object> r4 = r9.f87398h
            if (r4 == 0) goto L39
            java.util.Iterator r9 = r10.iterator()
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L8d
        L17:
            java.lang.Object r0 = r9.next()
            if (r0 != 0) goto L23
            r12.h(r11)     // Catch: java.lang.Exception -> L21
            goto L2c
        L21:
            r9 = move-exception
            goto L35
        L23:
            if (r2 != 0) goto L29
            r4.f(r0, r11, r12)     // Catch: java.lang.Exception -> L21
            goto L2c
        L29:
            r4.g(r0, r11, r12, r2)     // Catch: java.lang.Exception -> L21
        L2c:
            int r3 = r3 + 1
            boolean r0 = r9.hasNext()
            if (r0 != 0) goto L17
            goto L8d
        L35:
            p518zd.U.m(r12, r9, r10, r3)
            throw r1
        L39:
            java.util.Iterator r4 = r10.iterator()
            boolean r5 = r4.hasNext()
            if (r5 != 0) goto L44
            goto L8d
        L44:
            yd.l r5 = r9.f87399j
        L46:
            java.lang.Object r6 = r4.next()     // Catch: java.lang.Exception -> L50
            if (r6 != 0) goto L52
            r12.h(r11)     // Catch: java.lang.Exception -> L50
            goto L85
        L50:
            r9 = move-exception
            goto L8e
        L52:
            java.lang.Class r7 = r6.getClass()     // Catch: java.lang.Exception -> L50
            od.l r8 = r5.c(r7)     // Catch: java.lang.Exception -> L50
            if (r8 != 0) goto L7c
            boolean r8 = r0.t1()     // Catch: java.lang.Exception -> L50
            if (r8 == 0) goto L6c
            od.g r7 = r12.a(r7, r0)     // Catch: java.lang.Exception -> L50
            od.l r5 = r9.p(r5, r7, r12)     // Catch: java.lang.Exception -> L50
            r8 = r5
            goto L7a
        L6c:
            od.c r8 = r9.f87394d     // Catch: java.lang.Exception -> L50
            od.l r8 = r12.m(r7, r8)     // Catch: java.lang.Exception -> L50
            yd.l r7 = r5.b(r7, r8)     // Catch: java.lang.Exception -> L50
            if (r5 == r7) goto L7a
            r9.f87399j = r7     // Catch: java.lang.Exception -> L50
        L7a:
            yd.l r5 = r9.f87399j     // Catch: java.lang.Exception -> L50
        L7c:
            if (r2 != 0) goto L82
            r8.f(r6, r11, r12)     // Catch: java.lang.Exception -> L50
            goto L85
        L82:
            r8.g(r6, r11, r12, r2)     // Catch: java.lang.Exception -> L50
        L85:
            int r3 = r3 + 1
            boolean r6 = r4.hasNext()     // Catch: java.lang.Exception -> L50
            if (r6 != 0) goto L46
        L8d:
            return
        L8e:
            p518zd.U.m(r12, r9, r10, r3)
            throw r1
    }
}
