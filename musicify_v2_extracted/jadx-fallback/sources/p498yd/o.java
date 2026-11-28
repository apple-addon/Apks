package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class o extends p518zd.K<java.util.Collection<java.lang.String>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p498yd.o f85252d = null;

    static {
            yd.o r0 = new yd.o
            java.lang.Class<java.util.Collection> r1 = java.util.Collection.class
            r0.<init>(r1)
            p498yd.o.f85252d = r0
            return
    }

    public static void p(java.util.Collection r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
            r0 = 0
            java.util.Iterator r1 = r3.iterator()     // Catch: java.lang.Exception -> L17
        L5:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> L17
            if (r2 == 0) goto L1f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> L17
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L17
            if (r2 != 0) goto L19
            r5.h(r4)     // Catch: java.lang.Exception -> L17
            goto L1c
        L17:
            r4 = move-exception
            goto L20
        L19:
            r4.o0(r2)     // Catch: java.lang.Exception -> L17
        L1c:
            int r0 = r0 + 1
            goto L5
        L1f:
            return
        L20:
            p518zd.U.m(r5, r4, r3, r0)
            r3 = 0
            throw r3
    }

    @Override // p303od.l
    public final void f(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
            r2 = this;
            java.util.Collection r3 = (java.util.Collection) r3
            r4.h(r3)
            int r0 = r3.size()
            r1 = 1
            if (r0 != r1) goto L22
            java.lang.Boolean r2 = r2.f87378c
            if (r2 != 0) goto L1a
            od.v r0 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r1 = r5.f67407a
            boolean r0 = r1.j(r0)
            if (r0 != 0) goto L1e
        L1a:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r2 != r0) goto L22
        L1e:
            p(r3, r4, r5)
            return
        L22:
            r4.e0()
            p(r3, r4, r5)
            r4.l()
            return
    }

    @Override // p303od.l
    public final void g(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3, p440vd.d r4) throws java.io.IOException {
            r0 = this;
            java.util.Collection r1 = (java.util.Collection) r1
            r2.h(r1)
            com.fasterxml.jackson.core.k r0 = com.fasterxml.jackson.core.k.START_ARRAY
            md.a r0 = r4.d(r1, r0)
            md.a r0 = r4.e(r2, r0)
            p(r1, r2, r3)
            r4.f(r2, r0)
            return
    }

    @Override // p518zd.K
    public final p303od.l<?> o(p303od.c r1, java.lang.Boolean r2) {
            r0 = this;
            yd.o r1 = new yd.o
            r1.<init>(r0, r2)
            return r1
    }
}
