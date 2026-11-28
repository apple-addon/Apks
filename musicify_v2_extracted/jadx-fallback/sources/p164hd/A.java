package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface A {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<hd.A.a> {
        private static final /* synthetic */ hd.A.a[] $VALUES = null;
        public static final hd.A.a EXISTING_PROPERTY = null;
        public static final hd.A.a EXTERNAL_PROPERTY = null;
        public static final hd.A.a PROPERTY = null;
        public static final hd.A.a WRAPPER_ARRAY = null;
        public static final hd.A.a WRAPPER_OBJECT = null;

        static {
                hd.A$a r0 = new hd.A$a
                java.lang.String r1 = "PROPERTY"
                r2 = 0
                r0.<init>(r1, r2)
                hd.A.a.PROPERTY = r0
                hd.A$a r1 = new hd.A$a
                java.lang.String r2 = "WRAPPER_OBJECT"
                r3 = 1
                r1.<init>(r2, r3)
                hd.A.a.WRAPPER_OBJECT = r1
                hd.A$a r2 = new hd.A$a
                java.lang.String r3 = "WRAPPER_ARRAY"
                r4 = 2
                r2.<init>(r3, r4)
                hd.A.a.WRAPPER_ARRAY = r2
                hd.A$a r3 = new hd.A$a
                java.lang.String r4 = "EXTERNAL_PROPERTY"
                r5 = 3
                r3.<init>(r4, r5)
                hd.A.a.EXTERNAL_PROPERTY = r3
                hd.A$a r4 = new hd.A$a
                java.lang.String r5 = "EXISTING_PROPERTY"
                r6 = 4
                r4.<init>(r5, r6)
                hd.A.a.EXISTING_PROPERTY = r4
                hd.A$a[] r0 = new hd.A.a[]{r0, r1, r2, r3, r4}
                hd.A.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static hd.A.a valueOf(java.lang.String r1) {
                java.lang.Class<hd.A$a> r0 = hd.A.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                hd.A$a r1 = (hd.A.a) r1
                return r1
        }

        public static hd.A.a[] values() {
                hd.A$a[] r0 = hd.A.a.$VALUES
                java.lang.Object r0 = r0.clone()
                hd.A$a[] r0 = (hd.A.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<hd.A.b> {
        private static final /* synthetic */ hd.A.b[] $VALUES = null;
        public static final hd.A.b CLASS = null;
        public static final hd.A.b CUSTOM = null;
        public static final hd.A.b MINIMAL_CLASS = null;
        public static final hd.A.b NAME = null;
        public static final hd.A.b NONE = null;
        private final java.lang.String _defaultPropertyName;

        static {
                hd.A$b r0 = new hd.A$b
                java.lang.String r1 = "NONE"
                r2 = 0
                r3 = 0
                r0.<init>(r1, r2, r3)
                hd.A.b.NONE = r0
                hd.A$b r1 = new hd.A$b
                java.lang.String r2 = "@class"
                java.lang.String r4 = "CLASS"
                r5 = 1
                r1.<init>(r4, r5, r2)
                hd.A.b.CLASS = r1
                hd.A$b r2 = new hd.A$b
                java.lang.String r4 = "@c"
                java.lang.String r5 = "MINIMAL_CLASS"
                r6 = 2
                r2.<init>(r5, r6, r4)
                hd.A.b.MINIMAL_CLASS = r2
                hd.A$b r4 = new hd.A$b
                java.lang.String r5 = "@type"
                java.lang.String r6 = "NAME"
                r7 = 3
                r4.<init>(r6, r7, r5)
                hd.A.b.NAME = r4
                hd.A$b r5 = new hd.A$b
                java.lang.String r6 = "CUSTOM"
                r7 = 4
                r5.<init>(r6, r7, r3)
                hd.A.b.CUSTOM = r5
                hd.A$b[] r0 = new hd.A.b[]{r0, r1, r2, r4, r5}
                hd.A.b.$VALUES = r0
                return
        }

        public b(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0._defaultPropertyName = r3
                return
        }

        public static hd.A.b valueOf(java.lang.String r1) {
                java.lang.Class<hd.A$b> r0 = hd.A.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                hd.A$b r1 = (hd.A.b) r1
                return r1
        }

        public static hd.A.b[] values() {
                hd.A$b[] r0 = hd.A.b.$VALUES
                java.lang.Object r0 = r0.clone()
                hd.A$b[] r0 = (hd.A.b[]) r0
                return r0
        }

        public final java.lang.String a() {
                r0 = this;
                java.lang.String r0 = r0._defaultPropertyName
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static abstract class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    java.lang.Class<?> defaultImpl() default p164hd.A.class;

    hd.A.a include() default hd.A.a.PROPERTY;

    java.lang.String property() default "";

    hd.A.b use();

    boolean visible() default false;
}
