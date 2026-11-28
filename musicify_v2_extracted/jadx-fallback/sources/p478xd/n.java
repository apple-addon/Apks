package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends p478xd.c {
    private static final long serialVersionUID = 1;

    public n() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p478xd.c
    public final void i(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.lang.Exception {
            r4 = this;
            java.lang.Object r0 = r4.l(r7)
            if (r0 != 0) goto L13
            od.l<java.lang.Object> r4 = r4.f83800x
            if (r4 == 0) goto Lf
            r5 = 0
            r4.f(r5, r6, r7)
            return
        Lf:
            r6.p()
            return
        L13:
            od.l<java.lang.Object> r1 = r4.l
            if (r1 != 0) goto L29
            java.lang.Class r1 = r0.getClass()
            yd.l r2 = r4.f83787H
            od.l r3 = r2.c(r1)
            if (r3 != 0) goto L28
            od.l r1 = r4.d(r2, r1, r7)
            goto L29
        L28:
            r1 = r3
        L29:
            java.lang.Object r2 = r4.f83789M
            if (r2 == 0) goto L45
            hd.p$a r3 = p478xd.c.f83786U
            if (r3 != r2) goto L3b
            boolean r2 = r1.d(r0, r7)
            if (r2 == 0) goto L45
            r4.k(r6, r7)
            return
        L3b:
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L45
            r4.k(r6, r7)
            return
        L45:
            if (r0 != r5) goto L4a
            r4.e(r7, r1)
        L4a:
            vd.d r4 = r4.f83801y
            if (r4 != 0) goto L52
            r1.f(r0, r6, r7)
            return
        L52:
            r1.g(r0, r6, r7, r4)
            return
    }

    @Override // p478xd.c
    public final void j(java.lang.Object r6, com.fasterxml.jackson.core.f r7, p303od.w r8) throws java.lang.Exception {
            r5 = this;
            java.lang.Object r0 = r5.l(r8)
            jd.e r1 = r5.f83792c
            if (r0 != 0) goto L16
            od.l<java.lang.Object> r6 = r5.f83800x
            if (r6 == 0) goto L41
            r7.o(r1)
            od.l<java.lang.Object> r5 = r5.f83800x
            r6 = 0
            r5.f(r6, r7, r8)
            return
        L16:
            od.l<java.lang.Object> r2 = r5.l
            if (r2 != 0) goto L2c
            java.lang.Class r2 = r0.getClass()
            yd.l r3 = r5.f83787H
            od.l r4 = r3.c(r2)
            if (r4 != 0) goto L2b
            od.l r2 = r5.d(r3, r2, r8)
            goto L2c
        L2b:
            r2 = r4
        L2c:
            java.lang.Object r3 = r5.f83789M
            if (r3 == 0) goto L42
            hd.p$a r4 = p478xd.c.f83786U
            if (r4 != r3) goto L3b
            boolean r3 = r2.d(r0, r8)
            if (r3 == 0) goto L42
            goto L41
        L3b:
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L42
        L41:
            return
        L42:
            if (r0 != r6) goto L47
            r5.e(r8, r2)
        L47:
            r7.o(r1)
            vd.d r5 = r5.f83801y
            if (r5 != 0) goto L52
            r2.f(r0, r7, r8)
            return
        L52:
            r2.g(r0, r7, r8, r5)
            return
    }

    public abstract java.lang.Object l(p303od.w r1) throws java.lang.Exception;

    public abstract p478xd.n m();
}
