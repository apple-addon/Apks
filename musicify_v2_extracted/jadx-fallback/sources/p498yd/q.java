package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q extends p518zd.U<java.lang.Object> {
    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p303od.l
    public final void f(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
            r2 = this;
            od.v r0 = p303od.v.FAIL_ON_EMPTY_BEANS
            od.u r1 = r5.f67407a
            boolean r0 = r1.j(r0)
            if (r0 != 0) goto L11
            r4.f0()
            r4.m()
            return
        L11:
            r2.o(r3, r5)
            r2 = 0
            throw r2
    }

    @Override // p303od.l
    public final void g(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5, p440vd.d r6) throws java.io.IOException {
            r2 = this;
            od.v r0 = p303od.v.FAIL_ON_EMPTY_BEANS
            od.u r1 = r5.f67407a
            boolean r0 = r1.j(r0)
            if (r0 != 0) goto L18
            com.fasterxml.jackson.core.k r2 = com.fasterxml.jackson.core.k.START_OBJECT
            md.a r2 = r6.d(r3, r2)
            md.a r2 = r6.e(r4, r2)
            r6.f(r4, r2)
            return
        L18:
            r2.o(r3, r5)
            r2 = 0
            throw r2
    }

    public final void o(java.lang.Object r4, p303od.w r5) throws p303od.i {
            r3 = this;
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r0 = "No serializer found for class "
            java.lang.String r1 = " and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)"
            java.lang.String r4 = F9.j.c(r0, r4, r1)
            r0 = 0
            java.lang.Class<T> r3 = r3.f87388a
            if (r3 != 0) goto L16
            goto L1f
        L16:
            Ad.n r1 = r5.o()
            Ad.m r2 = Ad.n.f464d
            r1.b(r0, r3, r2)
        L1f:
            r5.u(r4)
            throw r0
    }
}
