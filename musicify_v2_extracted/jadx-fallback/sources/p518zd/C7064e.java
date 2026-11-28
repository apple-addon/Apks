package p518zd;

/* JADX INFO: renamed from: zd.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7064e extends p518zd.T<java.lang.Object> implements p478xd.h {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f87409c;

    /* JADX INFO: renamed from: zd.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p518zd.T<java.lang.Object> implements p478xd.h {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f87410c;

        public a(boolean r2) {
                r1 = this;
                if (r2 == 0) goto L5
                java.lang.Class r0 = java.lang.Boolean.TYPE
                goto L7
            L5:
                java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            L7:
                r1.<init>(r0)
                r1.f87410c = r2
                return
        }

        @Override // p478xd.h
        public final p303od.l<?> a(p303od.w r2, p303od.c r3) throws p303od.i {
                r1 = this;
                java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
                hd.i$d r2 = p518zd.U.k(r2, r3, r0)
                if (r2 == 0) goto L18
                hd.i$c r2 = r2.f59204b
                boolean r2 = r2.a()
                if (r2 != 0) goto L18
                zd.e r2 = new zd.e
                boolean r1 = r1.f87410c
                r2.<init>(r1)
                return r2
            L18:
                return r1
        }

        @Override // p303od.l
        public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
                r0 = this;
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                boolean r0 = r0.equals(r1)
                r0 = r0 ^ 1
                r2.u(r0)
                return
        }

        @Override // p518zd.T, p303od.l
        public final void g(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3, p440vd.d r4) throws java.io.IOException {
                r0 = this;
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = r0.equals(r1)
                r2.k(r0)
                return
        }
    }

    public C7064e(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L5
            java.lang.Class r0 = java.lang.Boolean.TYPE
            goto L7
        L5:
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
        L7:
            r1.<init>(r0)
            r1.f87409c = r2
            return
    }

    @Override // p478xd.h
    public final p303od.l<?> a(p303od.w r2, p303od.c r3) throws p303od.i {
            r1 = this;
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            hd.i$d r2 = p518zd.U.k(r2, r3, r0)
            if (r2 == 0) goto L18
            hd.i$c r2 = r2.f59204b
            boolean r2 = r2.a()
            if (r2 == 0) goto L18
            zd.e$a r2 = new zd.e$a
            boolean r1 = r1.f87409c
            r2.<init>(r1)
            return r2
        L18:
            return r1
    }

    @Override // p303od.l
    public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = r0.equals(r1)
            r2.k(r0)
            return
    }

    @Override // p518zd.T, p303od.l
    public final void g(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3, p440vd.d r4) throws java.io.IOException {
            r0 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = r0.equals(r1)
            r2.k(r0)
            return
    }
}
