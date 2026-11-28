package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class h extends p518zd.AbstractC7061b<java.util.Iterator<?>> {
    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.util.Iterator r1 = (java.util.Iterator) r1
            boolean r0 = r1.hasNext()
            r0 = r0 ^ 1
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.util.Iterator r1 = (java.util.Iterator) r1
            r2.e0()
            r0.s(r1, r2, r3)
            r2.l()
            return
    }

    @Override // p478xd.g
    public final p478xd.g<?> o(p440vd.d r7) {
            r6 = this;
            yd.h r0 = new yd.h
            od.c r2 = r6.f87394d
            od.l<java.lang.Object> r4 = r6.f87398h
            java.lang.Boolean r5 = r6.f87396f
            r1 = r6
            r3 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p518zd.AbstractC7061b
    public final /* bridge */ /* synthetic */ void q(java.util.Iterator<?> r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.util.Iterator r1 = (java.util.Iterator) r1
            r0.s(r1, r2, r3)
            return
    }

    @Override // p518zd.AbstractC7061b
    public final p518zd.AbstractC7061b<java.util.Iterator<?>> r(p303od.c r7, p440vd.d r8, p303od.l r9, java.lang.Boolean r10) {
            r6 = this;
            yd.h r0 = new yd.h
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public final void s(java.util.Iterator<?> r7, com.fasterxml.jackson.core.f r8, p303od.w r9) throws java.io.IOException {
            r6 = this;
            boolean r0 = r7.hasNext()
            if (r0 != 0) goto L8
            goto L6f
        L8:
            vd.d r0 = r6.f87397g
            od.l<java.lang.Object> r1 = r6.f87398h
            if (r1 != 0) goto L56
            yd.l r1 = r6.f87399j
        L10:
            java.lang.Object r2 = r7.next()
            if (r2 != 0) goto L1a
            r9.h(r8)
            goto L4f
        L1a:
            java.lang.Class r3 = r2.getClass()
            od.l r4 = r1.c(r3)
            if (r4 != 0) goto L46
            od.g r4 = r6.f87393c
            boolean r5 = r4.t1()
            if (r5 == 0) goto L36
            od.g r3 = r9.a(r3, r4)
            od.l r1 = r6.p(r1, r3, r9)
            r4 = r1
            goto L44
        L36:
            od.c r4 = r6.f87394d
            od.l r4 = r9.m(r3, r4)
            yd.l r3 = r1.b(r3, r4)
            if (r1 == r3) goto L44
            r6.f87399j = r3
        L44:
            yd.l r1 = r6.f87399j
        L46:
            if (r0 != 0) goto L4c
            r4.f(r2, r8, r9)
            goto L4f
        L4c:
            r4.g(r2, r8, r9, r0)
        L4f:
            boolean r2 = r7.hasNext()
            if (r2 != 0) goto L10
            goto L6f
        L56:
            java.lang.Object r6 = r7.next()
            if (r6 != 0) goto L60
            r9.h(r8)
            goto L69
        L60:
            if (r0 != 0) goto L66
            r1.f(r6, r8, r9)
            goto L69
        L66:
            r1.g(r6, r8, r9, r0)
        L69:
            boolean r6 = r7.hasNext()
            if (r6 != 0) goto L56
        L6f:
            return
    }
}
