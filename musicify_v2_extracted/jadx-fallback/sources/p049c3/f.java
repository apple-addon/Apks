package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.glance.appwidget.protobuf.AbstractC2900x<p049c3.f, c3.f.a> implements androidx.glance.appwidget.protobuf.T {
    private static final p049c3.f DEFAULT_INSTANCE = null;
    public static final int LAYOUT_FIELD_NUMBER = 1;
    public static final int NEXT_INDEX_FIELD_NUMBER = 2;
    private static volatile androidx.glance.appwidget.protobuf.a0<p049c3.f> PARSER;
    private androidx.glance.appwidget.protobuf.C2902z.e<p049c3.g> layout_;
    private int nextIndex_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<p049c3.f, c3.f.a> implements androidx.glance.appwidget.protobuf.T {
        public a() {
                r1 = this;
                c3.f r0 = p049c3.f.q()
                r1.<init>(r0)
                return
        }
    }

    static {
            c3.f r0 = new c3.f
            r0.<init>()
            p049c3.f.DEFAULT_INSTANCE = r0
            java.lang.Class<c3.f> r1 = p049c3.f.class
            androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
            return
    }

    public f() {
            r1 = this;
            r1.<init>()
            androidx.glance.appwidget.protobuf.e0<java.lang.Object> r0 = androidx.glance.appwidget.protobuf.e0.f31273d
            r1.layout_ = r0
            return
    }

    public static /* synthetic */ p049c3.f q() {
            c3.f r0 = p049c3.f.DEFAULT_INSTANCE
            return r0
    }

    public static void r(p049c3.f r2, p049c3.g r3) {
            r2.getClass()
            androidx.glance.appwidget.protobuf.z$e<c3.g> r0 = r2.layout_
            boolean r1 = r0.j()
            if (r1 != 0) goto L1c
            int r1 = r0.size()
            if (r1 != 0) goto L14
            r1 = 10
            goto L16
        L14:
            int r1 = r1 * 2
        L16:
            androidx.glance.appwidget.protobuf.z$e r0 = r0.k(r1)
            r2.layout_ = r0
        L1c:
            androidx.glance.appwidget.protobuf.z$e<c3.g> r2 = r2.layout_
            r2.add(r3)
            return
    }

    public static void s(p049c3.f r1) {
            r1.getClass()
            androidx.glance.appwidget.protobuf.e0<java.lang.Object> r0 = androidx.glance.appwidget.protobuf.e0.f31273d
            r1.layout_ = r0
            return
    }

    public static void t(p049c3.f r0, int r1) {
            r0.nextIndex_ = r1
            return
    }

    public static p049c3.f u() {
            c3.f r0 = p049c3.f.DEFAULT_INSTANCE
            return r0
    }

    public static p049c3.f x(java.io.FileInputStream r4) throws java.io.IOException {
            c3.f r0 = p049c3.f.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.j$b r1 = new androidx.glance.appwidget.protobuf.j$b
            r1.<init>(r4)
            androidx.glance.appwidget.protobuf.p r4 = androidx.glance.appwidget.protobuf.C2893p.a()
            androidx.glance.appwidget.protobuf.x r0 = r0.o()
            androidx.glance.appwidget.protobuf.d0 r2 = androidx.glance.appwidget.protobuf.d0.f31265c     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            r2.getClass()     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            java.lang.Class r3 = r0.getClass()     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            androidx.glance.appwidget.protobuf.g0 r2 = r2.a(r3)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            androidx.glance.appwidget.protobuf.k r3 = r1.f31297d     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            if (r3 == 0) goto L21
            goto L26
        L21:
            androidx.glance.appwidget.protobuf.k r3 = new androidx.glance.appwidget.protobuf.k     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            r3.<init>(r1)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
        L26:
            r2.e(r0, r3, r4)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            r2.b(r0)     // Catch: java.lang.RuntimeException -> L45 java.io.IOException -> L47 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4b
            r4 = 1
            boolean r4 = androidx.glance.appwidget.protobuf.AbstractC2900x.l(r0, r4)
            if (r4 == 0) goto L36
            c3.f r0 = (p049c3.f) r0
            return r0
        L36:
            androidx.glance.appwidget.protobuf.l0 r4 = new androidx.glance.appwidget.protobuf.l0
            r4.<init>()
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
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
            boolean r0 = r0 instanceof androidx.glance.appwidget.protobuf.A
            if (r0 == 0) goto L5c
            java.lang.Throwable r4 = r4.getCause()
            androidx.glance.appwidget.protobuf.A r4 = (androidx.glance.appwidget.protobuf.A) r4
            throw r4
        L5c:
            throw r4
        L5d:
            java.lang.Throwable r0 = r4.getCause()
            boolean r0 = r0 instanceof androidx.glance.appwidget.protobuf.A
            if (r0 == 0) goto L6c
            java.lang.Throwable r4 = r4.getCause()
            androidx.glance.appwidget.protobuf.A r4 = (androidx.glance.appwidget.protobuf.A) r4
            throw r4
        L6c:
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = r4.getMessage()
            r0.<init>(r1, r4)
            throw r0
        L76:
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r4 = r4.getMessage()
            r0.<init>(r4)
            throw r0
        L80:
            boolean r0 = r4.f31222a
            if (r0 == 0) goto L8e
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = r4.getMessage()
            r0.<init>(r1, r4)
            r4 = r0
        L8e:
            throw r4
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r3) {
            r2 = this;
            int[] r2 = p049c3.a.f36558a
            int r3 = r3.ordinal()
            r2 = r2[r3]
            switch(r2) {
                case 1: goto L50;
                case 2: goto L4a;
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
            androidx.glance.appwidget.protobuf.a0<c3.f> r2 = p049c3.f.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<c3.f> r3 = p049c3.f.class
            monitor-enter(r3)
            androidx.glance.appwidget.protobuf.a0<c3.f> r2 = p049c3.f.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            p049c3.f.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
            c3.f r2 = p049c3.f.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "layout_"
            java.lang.Class<c3.g> r3 = p049c3.g.class
            java.lang.String r0 = "nextIndex_"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0004"
            c3.f r0 = p049c3.f.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
            r1.<init>(r0, r3, r2)
            return r1
        L4a:
            c3.f$a r2 = new c3.f$a
            r2.<init>()
            return r2
        L50:
            c3.f r2 = new c3.f
            r2.<init>()
            return r2
    }

    public final androidx.glance.appwidget.protobuf.C2902z.e v() {
            r0 = this;
            androidx.glance.appwidget.protobuf.z$e<c3.g> r0 = r0.layout_
            return r0
    }

    public final int w() {
            r0 = this;
            int r0 = r0.nextIndex_
            return r0
    }
}
