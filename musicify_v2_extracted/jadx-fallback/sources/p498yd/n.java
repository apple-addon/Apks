package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class n extends p518zd.AbstractC7060a<java.lang.String[]> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p498yd.n f85250f = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f85251e;

    static {
            Ad.n r0 = Ad.n.f463c
            r0.getClass()
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            Ad.n.i(r0)
            yd.n r0 = new yd.n
            r0.<init>()
            p498yd.n.f85250f = r0
            return
    }

    public n() {
            r1 = this;
            java.lang.Class<java.lang.String[]> r0 = java.lang.String[].class
            r1.<init>(r0)
            r0 = 0
            r1.f85251e = r0
            return
    }

    public n(p498yd.n r1, p303od.c r2, p303od.l<?> r3, java.lang.Boolean r4) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            r0.f85251e = r3
            return
    }

    @Override // p518zd.AbstractC7060a, p478xd.h
    public final p303od.l<?> a(p303od.w r5, p303od.c r6) throws p303od.i {
            r4 = this;
            r0 = 0
            if (r6 == 0) goto L1a
            od.u r1 = r5.f67407a
            od.a r1 = r1.c()
            ud.g r2 = r6.a()
            if (r2 == 0) goto L1a
            java.lang.Object r1 = r1.c(r2)
            if (r1 == 0) goto L1a
            od.l r1 = r5.x(r2, r1)
            goto L1b
        L1a:
            r1 = r0
        L1b:
            hd.i$a r2 = p164hd.InterfaceC5015i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Class<java.lang.String[]> r3 = java.lang.String[].class
            hd.i$d r3 = p518zd.U.k(r5, r6, r3)
            if (r3 == 0) goto L2a
            java.lang.Boolean r2 = r3.b(r2)
            goto L2b
        L2a:
            r2 = r0
        L2b:
            od.l<java.lang.Object> r3 = r4.f85251e
            if (r1 != 0) goto L30
            r1 = r3
        L30:
            od.l r1 = p518zd.U.j(r5, r6, r1)
            if (r1 != 0) goto L3c
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            od.l r1 = r5.m(r1, r6)
        L3c:
            boolean r5 = Bd.g.m(r1)
            if (r5 == 0) goto L43
            goto L44
        L43:
            r0 = r1
        L44:
            if (r0 != r3) goto L4b
            java.lang.Boolean r5 = r4.f87392d
            if (r2 != r5) goto L4b
            return r4
        L4b:
            yd.n r5 = new yd.n
            r5.<init>(r4, r6, r0, r2)
            return r5
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r1, p303od.w r2) {
            r0 = this;
            java.lang.String[] r1 = (java.lang.String[]) r1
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
            java.lang.String[] r4 = (java.lang.String[]) r4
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
    public final p478xd.g<?> o(p440vd.d r1) {
            r0 = this;
            return r0
    }

    @Override // p518zd.AbstractC7060a
    public final p303od.l<?> q(p303od.c r3, java.lang.Boolean r4) {
            r2 = this;
            yd.n r0 = new yd.n
            od.l<java.lang.Object> r1 = r2.f85251e
            r0.<init>(r2, r3, r1, r4)
            return r0
    }

    @Override // p518zd.AbstractC7060a
    public final /* bridge */ /* synthetic */ void r(java.lang.String[] r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.lang.String[] r1 = (java.lang.String[]) r1
            r0.s(r1, r2, r3)
            return
    }

    public final void s(java.lang.String[] r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
            r3 = this;
            int r0 = r4.length
            if (r0 != 0) goto L4
            goto L2a
        L4:
            r1 = 0
            od.l<java.lang.Object> r3 = r3.f85251e
            if (r3 == 0) goto L1a
            int r0 = r4.length
        La:
            if (r1 >= r0) goto L2a
            r2 = r4[r1]
            if (r2 != 0) goto L14
            r6.h(r5)
            goto L17
        L14:
            r3.f(r2, r5, r6)
        L17:
            int r1 = r1 + 1
            goto La
        L1a:
            if (r1 >= r0) goto L2a
            r3 = r4[r1]
            if (r3 != 0) goto L24
            r5.p()
            goto L27
        L24:
            r5.o0(r3)
        L27:
            int r1 = r1 + 1
            goto L1a
        L2a:
            return
    }
}
