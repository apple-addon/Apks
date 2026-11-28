package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class g extends p518zd.K<java.util.List<java.lang.String>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p498yd.g f85213d = null;
    private static final long serialVersionUID = 1;

    static {
            yd.g r0 = new yd.g
            java.lang.Class<java.util.List> r1 = java.util.List.class
            r0.<init>(r1)
            p498yd.g.f85213d = r0
            return
    }

    public static void p(java.util.List r2, com.fasterxml.jackson.core.f r3, p303od.w r4, int r5) throws java.io.IOException {
            r3.h(r2)
            r0 = 0
        L4:
            if (r0 >= r5) goto L1f
            java.lang.Object r1 = r2.get(r0)     // Catch: java.lang.Exception -> L12
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L12
            if (r1 != 0) goto L14
            r4.h(r3)     // Catch: java.lang.Exception -> L12
            goto L17
        L12:
            r3 = move-exception
            goto L1a
        L14:
            r3.o0(r1)     // Catch: java.lang.Exception -> L12
        L17:
            int r0 = r0 + 1
            goto L4
        L1a:
            p518zd.U.m(r4, r3, r2, r0)
            r2 = 0
            throw r2
        L1f:
            return
    }

    @Override // p303od.l
    public final void f(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.io.IOException {
            r4 = this;
            java.util.List r5 = (java.util.List) r5
            int r0 = r5.size()
            r1 = 1
            if (r0 != r1) goto L1f
            java.lang.Boolean r4 = r4.f87378c
            if (r4 != 0) goto L17
            od.v r2 = p303od.v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            od.u r3 = r7.f67407a
            boolean r2 = r3.j(r2)
            if (r2 != 0) goto L1b
        L17:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            if (r4 != r2) goto L1f
        L1b:
            p(r5, r6, r7, r1)
            return
        L1f:
            r6.e0()
            p(r5, r6, r7, r0)
            r6.l()
            return
    }

    @Override // p303od.l
    public final void g(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4, p440vd.d r5) throws java.io.IOException {
            r1 = this;
            java.util.List r2 = (java.util.List) r2
            com.fasterxml.jackson.core.k r1 = com.fasterxml.jackson.core.k.START_ARRAY
            md.a r1 = r5.d(r2, r1)
            md.a r1 = r5.e(r3, r1)
            int r0 = r2.size()
            p(r2, r3, r4, r0)
            r5.f(r3, r1)
            return
    }

    @Override // p518zd.K
    public final p303od.l<?> o(p303od.c r1, java.lang.Boolean r2) {
            r0 = this;
            yd.g r1 = new yd.g
            r1.<init>(r0, r2)
            return r1
    }
}
