package N2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends androidx.datastore.preferences.protobuf.AbstractC2849w<N2.g, N2.g.a> implements androidx.datastore.preferences.protobuf.S {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final N2.g DEFAULT_INSTANCE = null;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile androidx.datastore.preferences.protobuf.Z<N2.g> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_;
    private java.lang.Object value_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.datastore.preferences.protobuf.AbstractC2849w.a<N2.g, N2.g.a> implements androidx.datastore.preferences.protobuf.S {
        public a() {
                r1 = this;
                N2.g r0 = N2.g.s()
                r1.<init>(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<N2.g.b> {
        private static final /* synthetic */ N2.g.b[] $VALUES = null;
        public static final N2.g.b BOOLEAN = null;
        public static final N2.g.b BYTES = null;
        public static final N2.g.b DOUBLE = null;
        public static final N2.g.b FLOAT = null;
        public static final N2.g.b INTEGER = null;
        public static final N2.g.b LONG = null;
        public static final N2.g.b STRING = null;
        public static final N2.g.b STRING_SET = null;
        public static final N2.g.b VALUE_NOT_SET = null;
        private final int value;

        static {
                N2.g$b r0 = new N2.g$b
                java.lang.String r1 = "BOOLEAN"
                r2 = 0
                r3 = 1
                r0.<init>(r1, r2, r3)
                N2.g.b.BOOLEAN = r0
                N2.g$b r1 = new N2.g$b
                java.lang.String r4 = "FLOAT"
                r5 = 2
                r1.<init>(r4, r3, r5)
                N2.g.b.FLOAT = r1
                r3 = r2
                N2.g$b r2 = new N2.g$b
                java.lang.String r4 = "INTEGER"
                r6 = 3
                r2.<init>(r4, r5, r6)
                N2.g.b.INTEGER = r2
                r4 = r3
                N2.g$b r3 = new N2.g$b
                java.lang.String r5 = "LONG"
                r7 = 4
                r3.<init>(r5, r6, r7)
                N2.g.b.LONG = r3
                r5 = r4
                N2.g$b r4 = new N2.g$b
                java.lang.String r6 = "STRING"
                r8 = 5
                r4.<init>(r6, r7, r8)
                N2.g.b.STRING = r4
                r6 = r5
                N2.g$b r5 = new N2.g$b
                java.lang.String r7 = "STRING_SET"
                r9 = 6
                r5.<init>(r7, r8, r9)
                N2.g.b.STRING_SET = r5
                r7 = r6
                N2.g$b r6 = new N2.g$b
                java.lang.String r8 = "DOUBLE"
                r10 = 7
                r6.<init>(r8, r9, r10)
                N2.g.b.DOUBLE = r6
                r8 = r7
                N2.g$b r7 = new N2.g$b
                java.lang.String r9 = "BYTES"
                r11 = 8
                r7.<init>(r9, r10, r11)
                N2.g.b.BYTES = r7
                r9 = r8
                N2.g$b r8 = new N2.g$b
                java.lang.String r10 = "VALUE_NOT_SET"
                r8.<init>(r10, r11, r9)
                N2.g.b.VALUE_NOT_SET = r8
                N2.g$b[] r0 = new N2.g.b[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                N2.g.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static N2.g.b valueOf(java.lang.String r1) {
                java.lang.Class<N2.g$b> r0 = N2.g.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                N2.g$b r1 = (N2.g.b) r1
                return r1
        }

        public static N2.g.b[] values() {
                N2.g$b[] r0 = N2.g.b.$VALUES
                java.lang.Object r0 = r0.clone()
                N2.g$b[] r0 = (N2.g.b[]) r0
                return r0
        }
    }

    static {
            N2.g r0 = new N2.g
            r0.<init>()
            N2.g.DEFAULT_INSTANCE = r0
            java.lang.Class<N2.g> r1 = N2.g.class
            androidx.datastore.preferences.protobuf.AbstractC2849w.m(r1, r0)
            return
    }

    public g() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.valueCase_ = r0
            return
    }

    public static N2.g.a G() {
            N2.g r0 = N2.g.DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.w$f r1 = androidx.datastore.preferences.protobuf.AbstractC2849w.f.NEW_BUILDER
            java.lang.Object r0 = r0.f(r1)
            androidx.datastore.preferences.protobuf.w$a r0 = (androidx.datastore.preferences.protobuf.AbstractC2849w.a) r0
            N2.g$a r0 = (N2.g.a) r0
            return r0
    }

    public static void n(N2.g r1, long r2) {
            r0 = 4
            r1.valueCase_ = r0
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.value_ = r2
            return
    }

    public static void o(N2.g r1, java.lang.String r2) {
            r1.getClass()
            r2.getClass()
            r0 = 5
            r1.valueCase_ = r0
            r1.value_ = r2
            return
    }

    public static void p(N2.g r0, N2.f r1) {
            r0.getClass()
            r0.value_ = r1
            r1 = 6
            r0.valueCase_ = r1
            return
    }

    public static void q(N2.g r1, double r2) {
            r0 = 7
            r1.valueCase_ = r0
            java.lang.Double r2 = java.lang.Double.valueOf(r2)
            r1.value_ = r2
            return
    }

    public static void r(N2.g r1, androidx.datastore.preferences.protobuf.AbstractC2835h.f r2) {
            r1.getClass()
            r0 = 8
            r1.valueCase_ = r0
            r1.value_ = r2
            return
    }

    public static /* synthetic */ N2.g s() {
            N2.g r0 = N2.g.DEFAULT_INSTANCE
            return r0
    }

    public static void t(N2.g r1, boolean r2) {
            r0 = 1
            r1.valueCase_ = r0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r1.value_ = r2
            return
    }

    public static void u(N2.g r1, float r2) {
            r0 = 2
            r1.valueCase_ = r0
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r1.value_ = r2
            return
    }

    public static void v(N2.g r1, int r2) {
            r0 = 3
            r1.valueCase_ = r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.value_ = r2
            return
    }

    public static N2.g y() {
            N2.g r0 = N2.g.DEFAULT_INSTANCE
            return r0
    }

    public final float A() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 2
            if (r0 != r1) goto Le
            java.lang.Object r2 = r2.value_
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            return r2
        Le:
            r2 = 0
            return r2
    }

    public final int B() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 3
            if (r0 != r1) goto Le
            java.lang.Object r2 = r2.value_
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            return r2
        Le:
            r2 = 0
            return r2
    }

    public final long C() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 4
            if (r0 != r1) goto Le
            java.lang.Object r2 = r2.value_
            java.lang.Long r2 = (java.lang.Long) r2
            long r0 = r2.longValue()
            return r0
        Le:
            r0 = 0
            return r0
    }

    public final java.lang.String D() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 5
            if (r0 != r1) goto La
            java.lang.Object r2 = r2.value_
            java.lang.String r2 = (java.lang.String) r2
            return r2
        La:
            java.lang.String r2 = ""
            return r2
    }

    public final N2.f E() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 6
            if (r0 != r1) goto La
            java.lang.Object r2 = r2.value_
            N2.f r2 = (N2.f) r2
            return r2
        La:
            N2.f r2 = N2.f.p()
            return r2
    }

    public final N2.g.b F() {
            r0 = this;
            int r0 = r0.valueCase_
            switch(r0) {
                case 0: goto L1f;
                case 1: goto L1c;
                case 2: goto L19;
                case 3: goto L16;
                case 4: goto L13;
                case 5: goto L10;
                case 6: goto Ld;
                case 7: goto La;
                case 8: goto L7;
                default: goto L5;
            }
        L5:
            r0 = 0
            return r0
        L7:
            N2.g$b r0 = N2.g.b.BYTES
            return r0
        La:
            N2.g$b r0 = N2.g.b.DOUBLE
            return r0
        Ld:
            N2.g$b r0 = N2.g.b.STRING_SET
            return r0
        L10:
            N2.g$b r0 = N2.g.b.STRING
            return r0
        L13:
            N2.g$b r0 = N2.g.b.LONG
            return r0
        L16:
            N2.g$b r0 = N2.g.b.INTEGER
            return r0
        L19:
            N2.g$b r0 = N2.g.b.FLOAT
            return r0
        L1c:
            N2.g$b r0 = N2.g.b.BOOLEAN
            return r0
        L1f:
            N2.g$b r0 = N2.g.b.VALUE_NOT_SET
            return r0
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2849w
    public final java.lang.Object f(androidx.datastore.preferences.protobuf.AbstractC2849w.f r3) {
            r2 = this;
            int[] r2 = N2.d.f12671a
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
            androidx.datastore.preferences.protobuf.Z<N2.g> r2 = N2.g.PARSER
            if (r2 != 0) goto L32
            java.lang.Class<N2.g> r3 = N2.g.class
            monitor-enter(r3)
            androidx.datastore.preferences.protobuf.Z<N2.g> r2 = N2.g.PARSER     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2e
            androidx.datastore.preferences.protobuf.w$b r2 = new androidx.datastore.preferences.protobuf.w$b     // Catch: java.lang.Throwable -> L2c
            r2.<init>()     // Catch: java.lang.Throwable -> L2c
            N2.g.PARSER = r2     // Catch: java.lang.Throwable -> L2c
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
            N2.g r2 = N2.g.DEFAULT_INSTANCE
            return r2
        L36:
            java.lang.String r2 = "value_"
            java.lang.String r3 = "valueCase_"
            java.lang.Class<N2.f> r0 = N2.f.class
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r0}
            java.lang.String r3 = "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000"
            N2.g r0 = N2.g.DEFAULT_INSTANCE
            androidx.datastore.preferences.protobuf.e0 r1 = new androidx.datastore.preferences.protobuf.e0
            r1.<init>(r0, r3, r2)
            return r1
        L4a:
            N2.g$a r2 = new N2.g$a
            r2.<init>()
            return r2
        L50:
            N2.g r2 = new N2.g
            r2.<init>()
            return r2
    }

    public final boolean w() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 1
            if (r0 != r1) goto Le
            java.lang.Object r2 = r2.value_
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
        Le:
            r2 = 0
            return r2
    }

    public final androidx.datastore.preferences.protobuf.AbstractC2835h x() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 8
            if (r0 != r1) goto Lb
            java.lang.Object r2 = r2.value_
            androidx.datastore.preferences.protobuf.h r2 = (androidx.datastore.preferences.protobuf.AbstractC2835h) r2
            return r2
        Lb:
            androidx.datastore.preferences.protobuf.h$f r2 = androidx.datastore.preferences.protobuf.AbstractC2835h.f30667b
            return r2
    }

    public final double z() {
            r2 = this;
            int r0 = r2.valueCase_
            r1 = 7
            if (r0 != r1) goto Le
            java.lang.Object r2 = r2.value_
            java.lang.Double r2 = (java.lang.Double) r2
            double r0 = r2.doubleValue()
            return r0
        Le:
            r0 = 0
            return r0
    }
}
