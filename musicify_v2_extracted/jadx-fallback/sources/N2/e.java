package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.datastore.preferences.protobuf.AbstractC2849w<N2.e, N2.e.a> implements androidx.datastore.preferences.protobuf.S {
    private static final N2.e DEFAULT_INSTANCE = null;
    private static volatile androidx.datastore.preferences.protobuf.Z<N2.e> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private androidx.datastore.preferences.protobuf.K<java.lang.String, N2.g> preferences_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.datastore.preferences.protobuf.AbstractC2849w.a<N2.e, N2.e.a> implements androidx.datastore.preferences.protobuf.S {
        public a() {
                r1 = this;
                N2.e r0 = N2.e.n()
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final androidx.datastore.preferences.protobuf.J<java.lang.String, N2.g> f12672a = null;

        static {
                androidx.datastore.preferences.protobuf.q0 r0 = androidx.datastore.preferences.protobuf.q0.STRING
                androidx.datastore.preferences.protobuf.q0 r1 = androidx.datastore.preferences.protobuf.q0.MESSAGE
                N2.g r2 = N2.g.y()
                androidx.datastore.preferences.protobuf.J r3 = new androidx.datastore.preferences.protobuf.J
                r3.<init>(r0, r1, r2)
                N2.e.b.f12672a = r3
                return
        }
    }

    static {
            N2.e r0 = new N2.e
            r0.<init>()
            N2.e.DEFAULT_INSTANCE = r0
            java.lang.Class<N2.e> r1 = N2.e.class
            androidx.datastore.preferences.protobuf.AbstractC2849w.m(r1, r0)
            return
    }

    public e() {
            r1 = this;
            r1.<init>()
            androidx.datastore.preferences.protobuf.K<?, ?> r0 = androidx.datastore.preferences.protobuf.K.f30619b
            r1.preferences_ = r0
            return
    }

    public static /* synthetic */ N2.e n() {
            N2.e r0 = N2.e.DEFAULT_INSTANCE
            return r0
    }

    public static androidx.datastore.preferences.protobuf.K o(N2.e r2) {
            androidx.datastore.preferences.protobuf.K<java.lang.String, N2.g> r0 = r2.preferences_
            boolean r1 = r0.f30620a
            if (r1 != 0) goto Lc
            androidx.datastore.preferences.protobuf.K r0 = r0.c()
            r2.preferences_ = r0
        Lc:
            androidx.datastore.preferences.protobuf.K<java.lang.String, N2.g> r2 = r2.preferences_
            return r2
    }

    public static N2.e.a q() {
            N2.e r0 = N2.e.DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.w$f r1 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_BUILDER
            java.lang.Object r0 = r0.f(r1)
            androidx.datastore.preferences.protobuf.w$a r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w.a) r0
            N2.e$a r0 = (N2.e.a) r0
            return r0
    }

    public static N2.e r(java.io.FileInputStream r4) throws java.io.IOException {
            N2.e r0 = N2.e.DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.i$b r1 = new androidx.datastore.preferences.protobuf.i$b
            r1.<init>(r4)
            androidx.datastore.preferences.protobuf.o r4 = androidx.datastore.preferences.protobuf.C2842o.a()
            androidx.datastore.preferences.protobuf.w r0 = r0.l()
            androidx.datastore.preferences.protobuf.c0 r2 = androidx.datastore.preferences.protobuf.c0.f30647c     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            r2.getClass()     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            java.lang.Class r3 = r0.getClass()     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            androidx.datastore.preferences.protobuf.f0 r2 = r2.a(r3)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            androidx.datastore.preferences.protobuf.j r3 = r1.f30676d     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            if (r3 == 0) goto L21
            goto L26
        L21:
            androidx.datastore.preferences.protobuf.j r3 = new androidx.datastore.preferences.protobuf.j     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            r3.<init>(r1)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
        L26:
            r2.f(r0, r3, r4)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            r2.b(r0)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.datastore.preferences.protobuf.k0 -> L49 androidx.datastore.preferences.protobuf.C2852z -> L4b
            r4 = 1
            boolean r4 = androidx.datastore.preferences.protobuf.AbstractC2849w.i(r0, r4)
            if (r4 == 0) goto L36
            N2.e r0 = (N2.e) r0
            return r0
        L36:
            androidx.datastore.preferences.protobuf.k0 r4 = new androidx.datastore.preferences.protobuf.k0
            r4.<init>()
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r4 = r4.getMessage()
            r0.<init>(r4)
            throw r0
        L45:
            r4 = move-exception
            goto L4d
        L47:
            r4 = move-exception
            goto L5d
        L49:
            r4 = move-exception
            goto L76
        L4b:
            r4 = move-exception
            goto L80
        L4d:
            java.lang.Throwable r0 = r4.getCause()
            boolean r0 = r0 instanceof androidx.datastore.preferences.protobuf.C2852z
            if (r0 == 0) goto L5c
            java.lang.Throwable r4 = r4.getCause()
            androidx.datastore.preferences.protobuf.z r4 = (androidx.datastore.preferences.protobuf.C2852z) r4
            throw r4
        L5c:
            throw r4
        L5d:
            java.lang.Throwable r0 = r4.getCause()
            boolean r0 = r0 instanceof androidx.datastore.preferences.protobuf.C2852z
            if (r0 == 0) goto L6c
            java.lang.Throwable r4 = r4.getCause()
            androidx.datastore.preferences.protobuf.z r4 = (androidx.datastore.preferences.protobuf.C2852z) r4
            throw r4
        L6c:
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r1 = r4.getMessage()
            r0.<init>(r1, r4)
            throw r0
        L76:
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r4 = r4.getMessage()
            r0.<init>(r4)
            throw r0
        L80:
            boolean r0 = r4.f30770a
            if (r0 == 0) goto L8e
            androidx.datastore.preferences.protobuf.z r0 = new androidx.datastore.preferences.protobuf.z
            java.lang.String r1 = r4.getMessage()
            r0.<init>(r1, r4)
            r4 = r0
        L8e:
            throw r4
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2849w
    public final java.lang.Object f(androidx.datastore.preferences.protobuf.AbstractC2849w.f r3) {
            r2 = this;
            int[] r2 = N2.d.f12671a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L4e;
                case 2: goto L48;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L19;
                case 6: goto L13;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>()
            throw r2
        L11:
            r2 = 0
            return r2
        L13:
            r2 = 1
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            return r2
        L19:
            androidx.datastore.preferences.protobuf.Z<N2.e> r2 = N2.e.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<N2.e> r3 = N2.e.class
            monitor-enter(r3)
            androidx.datastore.preferences.protobuf.Z<N2.e> r2 = N2.e.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            androidx.datastore.preferences.protobuf.w$b r2 = new androidx.datastore.preferences.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            N2.e.PARSER = r2     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r2 = move-exception
            goto L30
        L2e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            return r2
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r2
        L32:
            return r2
        L33:
            N2.e r2 = N2.e.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "preferences_"
            androidx.datastore.preferences.protobuf.J<java.lang.String, N2.g> r3 = N2.e.b.f12672a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
            java.lang.String r3 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012"
            N2.e r0 = N2.e.DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.e0 r1 = new androidx.datastore.preferences.protobuf.e0
            r1.<init>(r0, r3, r2)
            return r1
        L48:
            N2.e$a r2 = new N2.e$a
            r2.<init>()
            return r2
        L4e:
            N2.e r2 = new N2.e
            r2.<init>()
            return r2
    }

    public final java.util.Map<java.lang.String, N2.g> p() {
            r0 = this;
            androidx.datastore.preferences.protobuf.K<java.lang.String, N2.g> r0 = r0.preferences_
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
            return r0
    }
}
