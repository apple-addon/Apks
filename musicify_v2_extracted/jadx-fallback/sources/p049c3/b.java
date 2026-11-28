package p049c3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.glance.appwidget.protobuf.AbstractC2900x<p049c3.b, c3.b.a> implements androidx.glance.appwidget.protobuf.T {
    private static final p049c3.b DEFAULT_INSTANCE = null;
    public static final int DELETE_FIELD_NUMBER = 3;
    public static final int LAMBDA_FIELD_NUMBER = 4;
    public static final int MY_PACKAGE_REPLACED_FIELD_NUMBER = 6;
    public static final int OPTIONS_CHANGED_FIELD_NUMBER = 2;
    private static volatile androidx.glance.appwidget.protobuf.a0<p049c3.b> PARSER = null;
    public static final int RUN_CALLBACK_FIELD_NUMBER = 5;
    public static final int UPDATE_FIELD_NUMBER = 1;
    private int requestCase_;
    private java.lang.Object request_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<p049c3.b, c3.b.a> implements androidx.glance.appwidget.protobuf.T {
        public a() {
                r1 = this;
                c3.b r0 = p049c3.b.q()
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: renamed from: c3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0445b extends androidx.glance.appwidget.protobuf.AbstractC2900x<p049c3.b.C0445b, p049c3.b.C0445b.a> implements androidx.glance.appwidget.protobuf.T {
        public static final int APP_WIDGET_IDS_FIELD_NUMBER = 2;
        private static final p049c3.b.C0445b DEFAULT_INSTANCE = null;
        private static volatile androidx.glance.appwidget.protobuf.a0<p049c3.b.C0445b> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetIdsMemoizedSerializedSize;
        private androidx.glance.appwidget.protobuf.C2902z.d appWidgetIds_;
        private java.lang.String receiver_;

        /* JADX INFO: renamed from: c3.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<p049c3.b.C0445b, p049c3.b.C0445b.a> implements androidx.glance.appwidget.protobuf.T {
            public a() {
                    r1 = this;
                    c3.b$b r0 = p049c3.b.C0445b.q()
                    r1.<init>(r0)
                    return
            }
        }

        static {
                c3.b$b r0 = new c3.b$b
                r0.<init>()
                p049c3.b.C0445b.DEFAULT_INSTANCE = r0
                java.lang.Class<c3.b$b> r1 = p049c3.b.C0445b.class
                androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
                return
        }

        public C0445b() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.appWidgetIdsMemoizedSerializedSize = r0
                java.lang.String r0 = ""
                r1.receiver_ = r0
                androidx.glance.appwidget.protobuf.y r0 = androidx.glance.appwidget.protobuf.C2901y.f31386d
                r1.appWidgetIds_ = r0
                return
        }

        public static /* synthetic */ p049c3.b.C0445b q() {
                c3.b$b r0 = p049c3.b.C0445b.DEFAULT_INSTANCE
                return r0
        }

        public static void r(p049c3.b.C0445b r0, java.lang.String r1) {
                r0.getClass()
                r1.getClass()
                r0.receiver_ = r1
                return
        }

        public static void s(p049c3.b.C0445b r4, java.lang.Iterable r5) {
                androidx.glance.appwidget.protobuf.z$d r0 = r4.appWidgetIds_
                r1 = r0
                androidx.glance.appwidget.protobuf.c r1 = (androidx.glance.appwidget.protobuf.AbstractC2880c) r1
                boolean r1 = r1.f31262a
                if (r1 != 0) goto L31
                int r1 = r0.size()
                if (r1 != 0) goto L12
                r1 = 10
                goto L14
            L12:
                int r1 = r1 * 2
            L14:
                androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
                int r2 = r0.f31388c
                if (r1 < r2) goto L2b
                androidx.glance.appwidget.protobuf.y r2 = new androidx.glance.appwidget.protobuf.y
                int[] r3 = r0.f31387b
                int[] r1 = java.util.Arrays.copyOf(r3, r1)
                int r0 = r0.f31388c
                r3 = 1
                r2.<init>(r1, r0, r3)
                r4.appWidgetIds_ = r2
                goto L31
            L2b:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                r4.<init>()
                throw r4
            L31:
                androidx.glance.appwidget.protobuf.z$d r4 = r4.appWidgetIds_
                androidx.glance.appwidget.protobuf.AbstractC2878a.c(r5, r4)
                return
        }

        public static p049c3.b.C0445b u() {
                c3.b$b r0 = p049c3.b.C0445b.DEFAULT_INSTANCE
                return r0
        }

        public static p049c3.b.C0445b.a w() {
                c3.b$b r0 = p049c3.b.C0445b.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
                c3.b$b$a r0 = (p049c3.b.C0445b.a) r0
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
        public final java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r3) {
                r2 = this;
                int[] r2 = p049c3.a.f36558a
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
                androidx.glance.appwidget.protobuf.a0<c3.b$b> r2 = p049c3.b.C0445b.PARSER
                if (r2 != 0) goto L32
                java.lang.Class<c3.b$b> r3 = p049c3.b.C0445b.class
                monitor-enter(r3)
                androidx.glance.appwidget.protobuf.a0<c3.b$b> r2 = p049c3.b.C0445b.PARSER     // Catch: java.lang.Throwable -> L2c
                if (r2 != 0) goto L2e
                androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
                r2.<init>()     // Catch: java.lang.Throwable -> L2c
                p049c3.b.C0445b.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
                c3.b$b r2 = p049c3.b.C0445b.DEFAULT_INSTANCE
                return r2
            L36:
                java.lang.String r2 = "receiver_"
                java.lang.String r3 = "appWidgetIds_"
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
                java.lang.String r3 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'"
                c3.b$b r0 = p049c3.b.C0445b.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
                r1.<init>(r0, r3, r2)
                return r1
            L48:
                c3.b$b$a r2 = new c3.b$b$a
                r2.<init>()
                return r2
            L4e:
                c3.b$b r2 = new c3.b$b
                r2.<init>()
                return r2
        }

        public final androidx.glance.appwidget.protobuf.C2902z.d t() {
                r0 = this;
                androidx.glance.appwidget.protobuf.z$d r0 = r0.appWidgetIds_
                return r0
        }

        public final java.lang.String v() {
                r0 = this;
                java.lang.String r0 = r0.receiver_
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends androidx.glance.appwidget.protobuf.AbstractC2900x<c3.b.c, c3.b.c.a> implements androidx.glance.appwidget.protobuf.T {
        public static final int ACTIONKEY_FIELD_NUMBER = 3;
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        private static final c3.b.c DEFAULT_INSTANCE = null;
        private static volatile androidx.glance.appwidget.protobuf.a0<c3.b.c> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private java.lang.String actionKey_;
        private int appWidgetId_;
        private java.lang.String receiver_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<c3.b.c, c3.b.c.a> implements androidx.glance.appwidget.protobuf.T {
            public a() {
                    r1 = this;
                    c3.b$c r0 = c3.b.c.q()
                    r1.<init>(r0)
                    return
            }
        }

        static {
                c3.b$c r0 = new c3.b$c
                r0.<init>()
                c3.b.c.DEFAULT_INSTANCE = r0
                java.lang.Class<c3.b$c> r1 = c3.b.c.class
                androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
                return
        }

        public c() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.receiver_ = r0
                r1.actionKey_ = r0
                return
        }

        public static /* synthetic */ c3.b.c q() {
                c3.b$c r0 = c3.b.c.DEFAULT_INSTANCE
                return r0
        }

        public static void r(c3.b.c r0, java.lang.String r1) {
                r0.getClass()
                r1.getClass()
                r0.receiver_ = r1
                return
        }

        public static void s(c3.b.c r0, int r1) {
                r0.appWidgetId_ = r1
                return
        }

        public static void t(c3.b.c r0, java.lang.String r1) {
                r0.getClass()
                r0.actionKey_ = r1
                return
        }

        public static c3.b.c w() {
                c3.b$c r0 = c3.b.c.DEFAULT_INSTANCE
                return r0
        }

        public static c3.b.c.a y() {
                c3.b$c r0 = c3.b.c.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
                c3.b$c$a r0 = (c3.b.c.a) r0
                return r0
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
                androidx.glance.appwidget.protobuf.a0<c3.b$c> r2 = c3.b.c.PARSER
                if (r2 != 0) goto L32
                java.lang.Class<c3.b$c> r3 = c3.b.c.class
                monitor-enter(r3)
                androidx.glance.appwidget.protobuf.a0<c3.b$c> r2 = c3.b.c.PARSER     // Catch: java.lang.Throwable -> L2c
                if (r2 != 0) goto L2e
                androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
                r2.<init>()     // Catch: java.lang.Throwable -> L2c
                c3.b.c.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
                c3.b$c r2 = c3.b.c.DEFAULT_INSTANCE
                return r2
            L36:
                java.lang.String r2 = "receiver_"
                java.lang.String r3 = "appWidgetId_"
                java.lang.String r0 = "actionKey_"
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
                java.lang.String r3 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ"
                c3.b$c r0 = c3.b.c.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
                r1.<init>(r0, r3, r2)
                return r1
            L4a:
                c3.b$c$a r2 = new c3.b$c$a
                r2.<init>()
                return r2
            L50:
                c3.b$c r2 = new c3.b$c
                r2.<init>()
                return r2
        }

        public final java.lang.String u() {
                r0 = this;
                java.lang.String r0 = r0.actionKey_
                return r0
        }

        public final int v() {
                r0 = this;
                int r0 = r0.appWidgetId_
                return r0
        }

        public final java.lang.String x() {
                r0 = this;
                java.lang.String r0 = r0.receiver_
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends androidx.glance.appwidget.protobuf.AbstractC2900x<c3.b.d, c3.b.d.a> implements androidx.glance.appwidget.protobuf.T {
        private static final c3.b.d DEFAULT_INSTANCE = null;
        private static volatile androidx.glance.appwidget.protobuf.a0<c3.b.d> PARSER;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<c3.b.d, c3.b.d.a> implements androidx.glance.appwidget.protobuf.T {
            public a() {
                    r1 = this;
                    c3.b$d r0 = c3.b.d.q()
                    r1.<init>(r0)
                    return
            }
        }

        static {
                c3.b$d r0 = new c3.b$d
                r0.<init>()
                c3.b.d.DEFAULT_INSTANCE = r0
                java.lang.Class<c3.b$d> r1 = c3.b.d.class
                androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
                return
        }

        public d() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ c3.b.d q() {
                c3.b$d r0 = c3.b.d.DEFAULT_INSTANCE
                return r0
        }

        public static c3.b.d.a r() {
                c3.b$d r0 = c3.b.d.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
                c3.b$d$a r0 = (c3.b.d.a) r0
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
        public final java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r3) {
                r2 = this;
                int[] r2 = p049c3.a.f36558a
                int r3 = r3.ordinal()
                r2 = r2[r3]
                r3 = 0
                switch(r2) {
                    case 1: goto L46;
                    case 2: goto L40;
                    case 3: goto L36;
                    case 4: goto L33;
                    case 5: goto L19;
                    case 6: goto L13;
                    case 7: goto L12;
                    default: goto Lc;
                }
            Lc:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                r2.<init>()
                throw r2
            L12:
                return r3
            L13:
                r2 = 1
                java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
                return r2
            L19:
                androidx.glance.appwidget.protobuf.a0<c3.b$d> r2 = c3.b.d.PARSER
                if (r2 != 0) goto L32
                java.lang.Class<c3.b$d> r3 = c3.b.d.class
                monitor-enter(r3)
                androidx.glance.appwidget.protobuf.a0<c3.b$d> r2 = c3.b.d.PARSER     // Catch: java.lang.Throwable -> L2c
                if (r2 != 0) goto L2e
                androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
                r2.<init>()     // Catch: java.lang.Throwable -> L2c
                c3.b.d.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
                c3.b$d r2 = c3.b.d.DEFAULT_INSTANCE
                return r2
            L36:
                java.lang.String r2 = "\u0000\u0000"
                c3.b$d r0 = c3.b.d.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
                r1.<init>(r0, r2, r3)
                return r1
            L40:
                c3.b$d$a r2 = new c3.b$d$a
                r2.<init>()
                return r2
            L46:
                c3.b$d r2 = new c3.b$d
                r2.<init>()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends androidx.glance.appwidget.protobuf.AbstractC2900x<c3.b.e, c3.b.e.a> implements androidx.glance.appwidget.protobuf.T {
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        public static final int BUNDLE_FIELD_NUMBER = 3;
        private static final c3.b.e DEFAULT_INSTANCE = null;
        private static volatile androidx.glance.appwidget.protobuf.a0<c3.b.e> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetId_;
        private androidx.glance.appwidget.protobuf.AbstractC2886i bundle_;
        private java.lang.String receiver_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<c3.b.e, c3.b.e.a> implements androidx.glance.appwidget.protobuf.T {
            public a() {
                    r1 = this;
                    c3.b$e r0 = c3.b.e.q()
                    r1.<init>(r0)
                    return
            }
        }

        static {
                c3.b$e r0 = new c3.b$e
                r0.<init>()
                c3.b.e.DEFAULT_INSTANCE = r0
                java.lang.Class<c3.b$e> r1 = c3.b.e.class
                androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
                return
        }

        public e() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.receiver_ = r0
                androidx.glance.appwidget.protobuf.i$f r0 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
                r1.bundle_ = r0
                return
        }

        public static /* synthetic */ c3.b.e q() {
                c3.b$e r0 = c3.b.e.DEFAULT_INSTANCE
                return r0
        }

        public static void r(c3.b.e r0, java.lang.String r1) {
                r0.getClass()
                r1.getClass()
                r0.receiver_ = r1
                return
        }

        public static void s(c3.b.e r0, int r1) {
                r0.appWidgetId_ = r1
                return
        }

        public static void t(c3.b.e r0, androidx.glance.appwidget.protobuf.AbstractC2886i.f r1) {
                r0.getClass()
                r0.bundle_ = r1
                return
        }

        public static c3.b.e w() {
                c3.b$e r0 = c3.b.e.DEFAULT_INSTANCE
                return r0
        }

        public static c3.b.e.a y() {
                c3.b$e r0 = c3.b.e.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
                c3.b$e$a r0 = (c3.b.e.a) r0
                return r0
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
                androidx.glance.appwidget.protobuf.a0<c3.b$e> r2 = c3.b.e.PARSER
                if (r2 != 0) goto L32
                java.lang.Class<c3.b$e> r3 = c3.b.e.class
                monitor-enter(r3)
                androidx.glance.appwidget.protobuf.a0<c3.b$e> r2 = c3.b.e.PARSER     // Catch: java.lang.Throwable -> L2c
                if (r2 != 0) goto L2e
                androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
                r2.<init>()     // Catch: java.lang.Throwable -> L2c
                c3.b.e.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
                c3.b$e r2 = c3.b.e.DEFAULT_INSTANCE
                return r2
            L36:
                java.lang.String r2 = "receiver_"
                java.lang.String r3 = "appWidgetId_"
                java.lang.String r0 = "bundle_"
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
                java.lang.String r3 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n"
                c3.b$e r0 = c3.b.e.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
                r1.<init>(r0, r3, r2)
                return r1
            L4a:
                c3.b$e$a r2 = new c3.b$e$a
                r2.<init>()
                return r2
            L50:
                c3.b$e r2 = new c3.b$e
                r2.<init>()
                return r2
        }

        public final int u() {
                r0 = this;
                int r0 = r0.appWidgetId_
                return r0
        }

        public final androidx.glance.appwidget.protobuf.AbstractC2886i v() {
                r0 = this;
                androidx.glance.appwidget.protobuf.i r0 = r0.bundle_
                return r0
        }

        public final java.lang.String x() {
                r0 = this;
                java.lang.String r0 = r0.receiver_
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends androidx.glance.appwidget.protobuf.AbstractC2900x<c3.b.f, c3.b.f.a> implements androidx.glance.appwidget.protobuf.T {
        public static final int ACTION_PARAMETERS_FIELD_NUMBER = 3;
        public static final int APP_WIDGET_ID_FIELD_NUMBER = 2;
        public static final int CLASS_NAME_FIELD_NUMBER = 1;
        private static final c3.b.f DEFAULT_INSTANCE = null;
        private static volatile androidx.glance.appwidget.protobuf.a0<c3.b.f> PARSER;
        private androidx.glance.appwidget.protobuf.AbstractC2886i actionParameters_;
        private int appWidgetId_;
        private java.lang.String className_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<c3.b.f, c3.b.f.a> implements androidx.glance.appwidget.protobuf.T {
            public a() {
                    r1 = this;
                    c3.b$f r0 = c3.b.f.q()
                    r1.<init>(r0)
                    return
            }
        }

        static {
                c3.b$f r0 = new c3.b$f
                r0.<init>()
                c3.b.f.DEFAULT_INSTANCE = r0
                java.lang.Class<c3.b$f> r1 = c3.b.f.class
                androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
                return
        }

        public f() {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = ""
                r1.className_ = r0
                androidx.glance.appwidget.protobuf.i$f r0 = androidx.glance.appwidget.protobuf.AbstractC2886i.f31288b
                r1.actionParameters_ = r0
                return
        }

        public static /* synthetic */ c3.b.f q() {
                c3.b$f r0 = c3.b.f.DEFAULT_INSTANCE
                return r0
        }

        public static void r(c3.b.f r0, java.lang.String r1) {
                r0.getClass()
                r0.className_ = r1
                return
        }

        public static void s(c3.b.f r0, int r1) {
                r0.appWidgetId_ = r1
                return
        }

        public static void t(c3.b.f r0, androidx.glance.appwidget.protobuf.AbstractC2886i.f r1) {
                r0.getClass()
                r0.actionParameters_ = r1
                return
        }

        public static c3.b.f w() {
                c3.b$f r0 = c3.b.f.DEFAULT_INSTANCE
                return r0
        }

        public static c3.b.f.a x() {
                c3.b$f r0 = c3.b.f.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
                c3.b$f$a r0 = (c3.b.f.a) r0
                return r0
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
                androidx.glance.appwidget.protobuf.a0<c3.b$f> r2 = c3.b.f.PARSER
                if (r2 != 0) goto L32
                java.lang.Class<c3.b$f> r3 = c3.b.f.class
                monitor-enter(r3)
                androidx.glance.appwidget.protobuf.a0<c3.b$f> r2 = c3.b.f.PARSER     // Catch: java.lang.Throwable -> L2c
                if (r2 != 0) goto L2e
                androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
                r2.<init>()     // Catch: java.lang.Throwable -> L2c
                c3.b.f.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
                c3.b$f r2 = c3.b.f.DEFAULT_INSTANCE
                return r2
            L36:
                java.lang.String r2 = "className_"
                java.lang.String r3 = "appWidgetId_"
                java.lang.String r0 = "actionParameters_"
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
                java.lang.String r3 = "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\n"
                c3.b$f r0 = c3.b.f.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
                r1.<init>(r0, r3, r2)
                return r1
            L4a:
                c3.b$f$a r2 = new c3.b$f$a
                r2.<init>()
                return r2
            L50:
                c3.b$f r2 = new c3.b$f
                r2.<init>()
                return r2
        }

        public final androidx.glance.appwidget.protobuf.AbstractC2886i u() {
                r0 = this;
                androidx.glance.appwidget.protobuf.i r0 = r0.actionParameters_
                return r0
        }

        public final java.lang.String v() {
                r0 = this;
                java.lang.String r0 = r0.className_
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends androidx.glance.appwidget.protobuf.AbstractC2900x<c3.b.g, c3.b.g.a> implements androidx.glance.appwidget.protobuf.T {
        public static final int APP_WIDGET_IDS_FIELD_NUMBER = 2;
        private static final c3.b.g DEFAULT_INSTANCE = null;
        private static volatile androidx.glance.appwidget.protobuf.a0<c3.b.g> PARSER = null;
        public static final int RECEIVER_FIELD_NUMBER = 1;
        private int appWidgetIdsMemoizedSerializedSize;
        private androidx.glance.appwidget.protobuf.C2902z.d appWidgetIds_;
        private java.lang.String receiver_;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends androidx.glance.appwidget.protobuf.AbstractC2900x.a<c3.b.g, c3.b.g.a> implements androidx.glance.appwidget.protobuf.T {
            public a() {
                    r1 = this;
                    c3.b$g r0 = c3.b.g.q()
                    r1.<init>(r0)
                    return
            }
        }

        static {
                c3.b$g r0 = new c3.b$g
                r0.<init>()
                c3.b.g.DEFAULT_INSTANCE = r0
                java.lang.Class<c3.b$g> r1 = c3.b.g.class
                androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
                return
        }

        public g() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.appWidgetIdsMemoizedSerializedSize = r0
                java.lang.String r0 = ""
                r1.receiver_ = r0
                androidx.glance.appwidget.protobuf.y r0 = androidx.glance.appwidget.protobuf.C2901y.f31386d
                r1.appWidgetIds_ = r0
                return
        }

        public static /* synthetic */ c3.b.g q() {
                c3.b$g r0 = c3.b.g.DEFAULT_INSTANCE
                return r0
        }

        public static void r(c3.b.g r0, java.lang.String r1) {
                r0.getClass()
                r1.getClass()
                r0.receiver_ = r1
                return
        }

        public static void s(c3.b.g r4, java.lang.Iterable r5) {
                androidx.glance.appwidget.protobuf.z$d r0 = r4.appWidgetIds_
                r1 = r0
                androidx.glance.appwidget.protobuf.c r1 = (androidx.glance.appwidget.protobuf.AbstractC2880c) r1
                boolean r1 = r1.f31262a
                if (r1 != 0) goto L31
                int r1 = r0.size()
                if (r1 != 0) goto L12
                r1 = 10
                goto L14
            L12:
                int r1 = r1 * 2
            L14:
                androidx.glance.appwidget.protobuf.y r0 = (androidx.glance.appwidget.protobuf.C2901y) r0
                int r2 = r0.f31388c
                if (r1 < r2) goto L2b
                androidx.glance.appwidget.protobuf.y r2 = new androidx.glance.appwidget.protobuf.y
                int[] r3 = r0.f31387b
                int[] r1 = java.util.Arrays.copyOf(r3, r1)
                int r0 = r0.f31388c
                r3 = 1
                r2.<init>(r1, r0, r3)
                r4.appWidgetIds_ = r2
                goto L31
            L2b:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                r4.<init>()
                throw r4
            L31:
                androidx.glance.appwidget.protobuf.z$d r4 = r4.appWidgetIds_
                androidx.glance.appwidget.protobuf.AbstractC2878a.c(r5, r4)
                return
        }

        public static c3.b.g u() {
                c3.b$g r0 = c3.b.g.DEFAULT_INSTANCE
                return r0
        }

        public static c3.b.g.a w() {
                c3.b$g r0 = c3.b.g.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
                c3.b$g$a r0 = (c3.b.g.a) r0
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
        public final java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r3) {
                r2 = this;
                int[] r2 = p049c3.a.f36558a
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
                androidx.glance.appwidget.protobuf.a0<c3.b$g> r2 = c3.b.g.PARSER
                if (r2 != 0) goto L32
                java.lang.Class<c3.b$g> r3 = c3.b.g.class
                monitor-enter(r3)
                androidx.glance.appwidget.protobuf.a0<c3.b$g> r2 = c3.b.g.PARSER     // Catch: java.lang.Throwable -> L2c
                if (r2 != 0) goto L2e
                androidx.glance.appwidget.protobuf.x$b r2 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
                r2.<init>()     // Catch: java.lang.Throwable -> L2c
                c3.b.g.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
                c3.b$g r2 = c3.b.g.DEFAULT_INSTANCE
                return r2
            L36:
                java.lang.String r2 = "receiver_"
                java.lang.String r3 = "appWidgetIds_"
                java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
                java.lang.String r3 = "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002'"
                c3.b$g r0 = c3.b.g.DEFAULT_INSTANCE
                androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
                r1.<init>(r0, r3, r2)
                return r1
            L48:
                c3.b$g$a r2 = new c3.b$g$a
                r2.<init>()
                return r2
            L4e:
                c3.b$g r2 = new c3.b$g
                r2.<init>()
                return r2
        }

        public final androidx.glance.appwidget.protobuf.C2902z.d t() {
                r0 = this;
                androidx.glance.appwidget.protobuf.z$d r0 = r0.appWidgetIds_
                return r0
        }

        public final java.lang.String v() {
                r0 = this;
                java.lang.String r0 = r0.receiver_
                return r0
        }
    }

    static {
            c3.b r0 = new c3.b
            r0.<init>()
            p049c3.b.DEFAULT_INSTANCE = r0
            java.lang.Class<c3.b> r1 = p049c3.b.class
            androidx.glance.appwidget.protobuf.AbstractC2900x.p(r1, r0)
            return
    }

    public b() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.requestCase_ = r0
            return
    }

    public static c3.b.a I() {
            c3.b r0 = p049c3.b.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.x$a r0 = r0.h()
            c3.b$a r0 = (c3.b.a) r0
            return r0
    }

    public static p049c3.b J(byte[] r7) throws androidx.glance.appwidget.protobuf.A {
            c3.b r0 = p049c3.b.DEFAULT_INSTANCE
            int r5 = r7.length
            androidx.glance.appwidget.protobuf.p r1 = androidx.glance.appwidget.protobuf.C2893p.a()
            if (r5 != 0) goto La
            goto L2a
        La:
            androidx.glance.appwidget.protobuf.x r2 = r0.o()
            androidx.glance.appwidget.protobuf.d0 r0 = androidx.glance.appwidget.protobuf.d0.f31265c     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            r0.getClass()     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            java.lang.Class r3 = r2.getClass()     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            androidx.glance.appwidget.protobuf.g0 r0 = r0.a(r3)     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            androidx.glance.appwidget.protobuf.e$a r6 = new androidx.glance.appwidget.protobuf.e$a     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            r6.<init>(r1)     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            r4 = 0
            r3 = r7
            r1 = r0
            r1.h(r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            r1.b(r2)     // Catch: java.io.IOException -> L46 androidx.glance.appwidget.protobuf.l0 -> L49 androidx.glance.appwidget.protobuf.A -> L4c java.lang.IndexOutOfBoundsException -> L4f
            r0 = r2
        L2a:
            if (r0 == 0) goto L43
            r7 = 1
            boolean r7 = androidx.glance.appwidget.protobuf.AbstractC2900x.l(r0, r7)
            if (r7 == 0) goto L34
            goto L43
        L34:
            androidx.glance.appwidget.protobuf.l0 r7 = new androidx.glance.appwidget.protobuf.l0
            r7.<init>()
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r7 = r7.getMessage()
            r0.<init>(r7)
            throw r0
        L43:
            c3.b r0 = (p049c3.b) r0
            return r0
        L46:
            r0 = move-exception
            r7 = r0
            goto L54
        L49:
            r0 = move-exception
            r7 = r0
            goto L6d
        L4c:
            r0 = move-exception
            r7 = r0
            goto L77
        L4f:
            androidx.glance.appwidget.protobuf.A r7 = androidx.glance.appwidget.protobuf.A.g()
            throw r7
        L54:
            java.lang.Throwable r0 = r7.getCause()
            boolean r0 = r0 instanceof androidx.glance.appwidget.protobuf.A
            if (r0 == 0) goto L63
            java.lang.Throwable r7 = r7.getCause()
            androidx.glance.appwidget.protobuf.A r7 = (androidx.glance.appwidget.protobuf.A) r7
            throw r7
        L63:
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = r7.getMessage()
            r0.<init>(r1, r7)
            throw r0
        L6d:
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r7 = r7.getMessage()
            r0.<init>(r7)
            throw r0
        L77:
            boolean r0 = r7.f31222a
            if (r0 == 0) goto L85
            androidx.glance.appwidget.protobuf.A r0 = new androidx.glance.appwidget.protobuf.A
            java.lang.String r1 = r7.getMessage()
            r0.<init>(r1, r7)
            r7 = r0
        L85:
            throw r7
    }

    public static /* synthetic */ p049c3.b q() {
            c3.b r0 = p049c3.b.DEFAULT_INSTANCE
            return r0
    }

    public static void r(p049c3.b r0, c3.b.g r1) {
            r0.getClass()
            r0.request_ = r1
            r1 = 1
            r0.requestCase_ = r1
            return
    }

    public static void s(p049c3.b r0, c3.b.e r1) {
            r0.getClass()
            r0.request_ = r1
            r1 = 2
            r0.requestCase_ = r1
            return
    }

    public static void t(p049c3.b r0, p049c3.b.C0445b r1) {
            r0.getClass()
            r0.request_ = r1
            r1 = 3
            r0.requestCase_ = r1
            return
    }

    public static void u(p049c3.b r0, c3.b.c r1) {
            r0.getClass()
            r0.request_ = r1
            r1 = 4
            r0.requestCase_ = r1
            return
    }

    public static void v(p049c3.b r0, c3.b.f r1) {
            r0.getClass()
            r0.request_ = r1
            r1 = 5
            r0.requestCase_ = r1
            return
    }

    public static void w(p049c3.b r0, c3.b.d r1) {
            r0.getClass()
            r0.request_ = r1
            r1 = 6
            r0.requestCase_ = r1
            return
    }

    public final c3.b.f A() {
            r2 = this;
            int r0 = r2.requestCase_
            r1 = 5
            if (r0 != r1) goto La
            java.lang.Object r2 = r2.request_
            c3.b$f r2 = (c3.b.f) r2
            return r2
        La:
            c3.b$f r2 = c3.b.f.w()
            return r2
    }

    public final c3.b.g B() {
            r2 = this;
            int r0 = r2.requestCase_
            r1 = 1
            if (r0 != r1) goto La
            java.lang.Object r2 = r2.request_
            c3.b$g r2 = (c3.b.g) r2
            return r2
        La:
            c3.b$g r2 = c3.b.g.u()
            return r2
    }

    public final boolean C() {
            r1 = this;
            int r1 = r1.requestCase_
            r0 = 3
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final boolean D() {
            r1 = this;
            int r1 = r1.requestCase_
            r0 = 4
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final boolean E() {
            r1 = this;
            int r1 = r1.requestCase_
            r0 = 6
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final boolean F() {
            r1 = this;
            int r1 = r1.requestCase_
            r0 = 2
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final boolean G() {
            r1 = this;
            int r1 = r1.requestCase_
            r0 = 5
            if (r1 != r0) goto L7
            r1 = 1
            return r1
        L7:
            r1 = 0
            return r1
    }

    public final boolean H() {
            r1 = this;
            int r1 = r1.requestCase_
            r0 = 1
            if (r1 != r0) goto L6
            return r0
        L6:
            r1 = 0
            return r1
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2900x
    public final java.lang.Object i(androidx.glance.appwidget.protobuf.AbstractC2900x.f r9) {
            r8 = this;
            int[] r8 = p049c3.a.f36558a
            int r9 = r9.ordinal()
            r8 = r8[r9]
            switch(r8) {
                case 1: goto L5b;
                case 2: goto L55;
                case 3: goto L37;
                case 4: goto L34;
                case 5: goto L19;
                case 6: goto L13;
                case 7: goto L11;
                default: goto Lb;
            }
        Lb:
            java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
            r8.<init>()
            throw r8
        L11:
            r8 = 0
            return r8
        L13:
            r8 = 1
            java.lang.Byte r8 = java.lang.Byte.valueOf(r8)
            return r8
        L19:
            androidx.glance.appwidget.protobuf.a0<c3.b> r8 = p049c3.b.PARSER
            if (r8 != 0) goto L33
            java.lang.Class<c3.b> r9 = p049c3.b.class
            monitor-enter(r9)
            androidx.glance.appwidget.protobuf.a0<c3.b> r8 = p049c3.b.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r8 != 0) goto L2f
            androidx.glance.appwidget.protobuf.x$b r8 = new androidx.glance.appwidget.protobuf.x$b     // Catch: java.lang.Throwable -> L2c
            r8.<init>()     // Catch: java.lang.Throwable -> L2c
            p049c3.b.PARSER = r8     // Catch: java.lang.Throwable -> L2c
            goto L2f
        L2c:
            r0 = move-exception
            r8 = r0
            goto L31
        L2f:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2c
            return r8
        L31:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2c
            throw r8
        L33:
            return r8
        L34:
            c3.b r8 = p049c3.b.DEFAULT_INSTANCE
            return r8
        L37:
            java.lang.String r0 = "request_"
            java.lang.String r1 = "requestCase_"
            java.lang.Class<c3.b$g> r2 = c3.b.g.class
            java.lang.Class<c3.b$e> r3 = c3.b.e.class
            java.lang.Class<c3.b$b> r4 = p049c3.b.C0445b.class
            java.lang.Class<c3.b$c> r5 = c3.b.c.class
            java.lang.Class<c3.b$f> r6 = c3.b.f.class
            java.lang.Class<c3.b$d> r7 = c3.b.d.class
            java.lang.Object[] r8 = new java.lang.Object[]{r0, r1, r2, r3, r4, r5, r6, r7}
            java.lang.String r9 = "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000"
            c3.b r0 = p049c3.b.DEFAULT_INSTANCE
            androidx.glance.appwidget.protobuf.f0 r1 = new androidx.glance.appwidget.protobuf.f0
            r1.<init>(r0, r9, r8)
            return r1
        L55:
            c3.b$a r8 = new c3.b$a
            r8.<init>()
            return r8
        L5b:
            c3.b r8 = new c3.b
            r8.<init>()
            return r8
    }

    public final p049c3.b.C0445b x() {
            r2 = this;
            int r0 = r2.requestCase_
            r1 = 3
            if (r0 != r1) goto La
            java.lang.Object r2 = r2.request_
            c3.b$b r2 = (p049c3.b.C0445b) r2
            return r2
        La:
            c3.b$b r2 = p049c3.b.C0445b.u()
            return r2
    }

    public final c3.b.c y() {
            r2 = this;
            int r0 = r2.requestCase_
            r1 = 4
            if (r0 != r1) goto La
            java.lang.Object r2 = r2.request_
            c3.b$c r2 = (c3.b.c) r2
            return r2
        La:
            c3.b$c r2 = c3.b.c.w()
            return r2
    }

    public final c3.b.e z() {
            r2 = this;
            int r0 = r2.requestCase_
            r1 = 2
            if (r0 != r1) goto La
            java.lang.Object r2 = r2.request_
            c3.b$e r2 = (c3.b.e) r2
            return r2
        La:
            c3.b$e r2 = c3.b.e.w()
            return r2
    }
}
