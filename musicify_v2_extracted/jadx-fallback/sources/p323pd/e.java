package p323pd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.PARAMETER})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface e {

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final enum a extends java.lang.Enum<pd.e.a> {
        private static final /* synthetic */ pd.e.a[] $VALUES = null;
        public static final pd.e.a ALWAYS = null;
        public static final pd.e.a DEFAULT_INCLUSION = null;
        public static final pd.e.a NON_DEFAULT = null;
        public static final pd.e.a NON_EMPTY = null;
        public static final pd.e.a NON_NULL = null;

        static {
                pd.e$a r0 = new pd.e$a
                java.lang.String r1 = "ALWAYS"
                r2 = 0
                r0.<init>(r1, r2)
                pd.e.a.ALWAYS = r0
                pd.e$a r1 = new pd.e$a
                java.lang.String r2 = "NON_NULL"
                r3 = 1
                r1.<init>(r2, r3)
                pd.e.a.NON_NULL = r1
                pd.e$a r2 = new pd.e$a
                java.lang.String r3 = "NON_DEFAULT"
                r4 = 2
                r2.<init>(r3, r4)
                pd.e.a.NON_DEFAULT = r2
                pd.e$a r3 = new pd.e$a
                java.lang.String r4 = "NON_EMPTY"
                r5 = 3
                r3.<init>(r4, r5)
                pd.e.a.NON_EMPTY = r3
                pd.e$a r4 = new pd.e$a
                java.lang.String r5 = "DEFAULT_INCLUSION"
                r6 = 4
                r4.<init>(r5, r6)
                pd.e.a.DEFAULT_INCLUSION = r4
                pd.e$a[] r0 = new pd.e.a[]{r0, r1, r2, r3, r4}
                pd.e.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static pd.e.a valueOf(java.lang.String r1) {
                java.lang.Class<pd.e$a> r0 = pd.e.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                pd.e$a r1 = (pd.e.a) r1
                return r1
        }

        public static pd.e.a[] values() {
                pd.e$a[] r0 = pd.e.a.$VALUES
                java.lang.Object r0 = r0.clone()
                pd.e$a[] r0 = (pd.e.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<pd.e.b> {
        private static final /* synthetic */ pd.e.b[] $VALUES = null;
        public static final pd.e.b DEFAULT_TYPING = null;
        public static final pd.e.b DYNAMIC = null;
        public static final pd.e.b STATIC = null;

        static {
                pd.e$b r0 = new pd.e$b
                java.lang.String r1 = "DYNAMIC"
                r2 = 0
                r0.<init>(r1, r2)
                pd.e.b.DYNAMIC = r0
                pd.e$b r1 = new pd.e$b
                java.lang.String r2 = "STATIC"
                r3 = 1
                r1.<init>(r2, r3)
                pd.e.b.STATIC = r1
                pd.e$b r2 = new pd.e$b
                java.lang.String r3 = "DEFAULT_TYPING"
                r4 = 2
                r2.<init>(r3, r4)
                pd.e.b.DEFAULT_TYPING = r2
                pd.e$b[] r0 = new pd.e.b[]{r0, r1, r2}
                pd.e.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static pd.e.b valueOf(java.lang.String r1) {
                java.lang.Class<pd.e$b> r0 = pd.e.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                pd.e$b r1 = (pd.e.b) r1
                return r1
        }

        public static pd.e.b[] values() {
                pd.e$b[] r0 = pd.e.b.$VALUES
                java.lang.Object r0 = r0.clone()
                pd.e$b[] r0 = (pd.e.b[]) r0
                return r0
        }
    }

    java.lang.Class<?> as() default java.lang.Void.class;

    java.lang.Class<?> contentAs() default java.lang.Void.class;

    java.lang.Class<? extends Bd.h> contentConverter() default Bd.h.a.class;

    java.lang.Class<? extends p303od.l> contentUsing() default od.l.a.class;

    java.lang.Class<? extends Bd.h> converter() default Bd.h.a.class;

    @java.lang.Deprecated
    pd.e.a include() default pd.e.a.DEFAULT_INCLUSION;

    java.lang.Class<?> keyAs() default java.lang.Void.class;

    java.lang.Class<? extends p303od.l> keyUsing() default od.l.a.class;

    java.lang.Class<? extends p303od.l> nullsUsing() default od.l.a.class;

    pd.e.b typing() default pd.e.b.DEFAULT_TYPING;

    java.lang.Class<? extends p303od.l> using() default od.l.a.class;
}
