package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface s {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<hd.s.a> {
        private static final /* synthetic */ hd.s.a[] $VALUES = null;
        public static final hd.s.a AUTO = null;
        public static final hd.s.a READ_ONLY = null;
        public static final hd.s.a READ_WRITE = null;
        public static final hd.s.a WRITE_ONLY = null;

        static {
                hd.s$a r0 = new hd.s$a
                java.lang.String r1 = "AUTO"
                r2 = 0
                r0.<init>(r1, r2)
                hd.s.a.AUTO = r0
                hd.s$a r1 = new hd.s$a
                java.lang.String r2 = "READ_ONLY"
                r3 = 1
                r1.<init>(r2, r3)
                hd.s.a.READ_ONLY = r1
                hd.s$a r2 = new hd.s$a
                java.lang.String r3 = "WRITE_ONLY"
                r4 = 2
                r2.<init>(r3, r4)
                hd.s.a.WRITE_ONLY = r2
                hd.s$a r3 = new hd.s$a
                java.lang.String r4 = "READ_WRITE"
                r5 = 3
                r3.<init>(r4, r5)
                hd.s.a.READ_WRITE = r3
                hd.s$a[] r0 = new hd.s.a[]{r0, r1, r2, r3}
                hd.s.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static hd.s.a valueOf(java.lang.String r1) {
                java.lang.Class<hd.s$a> r0 = hd.s.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                hd.s$a r1 = (hd.s.a) r1
                return r1
        }

        public static hd.s.a[] values() {
                hd.s$a[] r0 = hd.s.a.$VALUES
                java.lang.Object r0 = r0.clone()
                hd.s$a[] r0 = (hd.s.a[]) r0
                return r0
        }
    }

    hd.s.a access() default hd.s.a.AUTO;

    java.lang.String defaultValue() default "";

    int index() default -1;

    boolean required() default false;

    java.lang.String value() default "";
}
