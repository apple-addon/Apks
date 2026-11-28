package O0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements O0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.i f14359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.i f14360b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<java.lang.String, O0.i.b, java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O0.f.a f14361a = null;

        static {
                O0.f$a r0 = new O0.f$a
                r1 = 2
                r0.<init>(r1)
                O0.f.a.f14361a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.String invoke(java.lang.String r1, O0.i.b r2) {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                O0.i$b r2 = (O0.i.b) r2
                int r0 = r1.length()
                if (r0 != 0) goto Lf
                java.lang.String r0 = r2.toString()
                return r0
            Lf:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r1)
                java.lang.String r1 = ", "
                r0.append(r1)
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public f(O0.i r1, O0.i r2) {
            r0 = this;
            r0.<init>()
            r0.f14359a = r1
            r0.f14360b = r2
            return
    }

    @Override // O0.i
    public final <R> R b(R r2, p308oi.p<? super R, ? super O0.i.b, ? extends R> r3) {
            r1 = this;
            O0.i r0 = r1.f14359a
            java.lang.Object r2 = r0.b(r2, r3)
            O0.i r1 = r1.f14360b
            java.lang.Object r1 = r1.b(r2, r3)
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof O0.f
            if (r0 == 0) goto L1c
            O0.f r3 = (O0.f) r3
            O0.i r0 = r3.f14359a
            O0.i r1 = r2.f14359a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L1c
            O0.i r2 = r2.f14360b
            O0.i r3 = r3.f14360b
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            O0.i r0 = r1.f14359a
            int r0 = r0.hashCode()
            O0.i r1 = r1.f14360b
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            int r1 = r1 + r0
            return r1
    }

    @Override // O0.i
    public final boolean l(p308oi.l<? super O0.i.b, java.lang.Boolean> r2) {
            r1 = this;
            O0.i r0 = r1.f14359a
            boolean r0 = r0.l(r2)
            if (r0 == 0) goto L12
            O0.i r1 = r1.f14360b
            boolean r1 = r1.l(r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            java.lang.String r1 = ""
            O0.f$a r2 = O0.f.a.f14361a
            java.lang.Object r3 = r3.b(r1, r2)
            java.lang.String r3 = (java.lang.String) r3
            r1 = 93
            java.lang.String r3 = H.C1151a.f(r0, r3, r1)
            return r3
    }
}
