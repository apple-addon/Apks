package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR, java.lang.annotation.ElementType.FIELD})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface n {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.io.Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final hd.n.a f59210f = null;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Set<java.lang.String> f59211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f59212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f59213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f59214d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f59215e;

        static {
                hd.n$a r0 = new hd.n$a
                java.util.Set r1 = java.util.Collections.EMPTY_SET
                r4 = 0
                r5 = 1
                r2 = 0
                r3 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                hd.n.a.f59210f = r0
                return
        }

        public a(java.util.Set<java.lang.String> r1, boolean r2, boolean r3, boolean r4, boolean r5) {
                r0 = this;
                r0.<init>()
                if (r1 != 0) goto La
                java.util.Set r1 = java.util.Collections.EMPTY_SET
                r0.f59211a = r1
                goto Lc
            La:
                r0.f59211a = r1
            Lc:
                r0.f59212b = r2
                r0.f59213c = r3
                r0.f59214d = r4
                r0.f59215e = r5
                return
        }

        public static boolean a(java.util.Set<java.lang.String> r2, boolean r3, boolean r4, boolean r5, boolean r6) {
                hd.n$a r0 = hd.n.a.f59210f
                boolean r1 = r0.f59212b
                if (r3 != r1) goto L1c
                boolean r3 = r0.f59213c
                if (r4 != r3) goto L1c
                boolean r3 = r0.f59214d
                if (r5 != r3) goto L1c
                boolean r3 = r0.f59215e
                if (r6 != r3) goto L1c
                if (r2 == 0) goto L1a
                int r2 = r2.size()
                if (r2 != 0) goto L1c
            L1a:
                r2 = 1
                return r2
            L1c:
                r2 = 0
                return r2
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 != 0) goto L8
                goto L35
            L8:
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<hd.n$a> r3 = hd.n.a.class
                if (r2 != r3) goto L35
                hd.n$a r5 = (hd.n.a) r5
                boolean r2 = r5.f59212b
                boolean r3 = r4.f59212b
                if (r3 != r2) goto L35
                boolean r2 = r4.f59215e
                boolean r3 = r5.f59215e
                if (r2 != r3) goto L35
                boolean r2 = r4.f59213c
                boolean r3 = r5.f59213c
                if (r2 != r3) goto L35
                boolean r2 = r4.f59214d
                boolean r3 = r5.f59214d
                if (r2 != r3) goto L35
                java.util.Set<java.lang.String> r4 = r4.f59211a
                java.util.Set<java.lang.String> r5 = r5.f59211a
                boolean r4 = r4.equals(r5)
                if (r4 == 0) goto L35
                return r0
            L35:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                java.util.Set<java.lang.String> r0 = r2.f59211a
                int r0 = r0.size()
                boolean r1 = r2.f59212b
                if (r1 == 0) goto Lc
                r1 = 1
                goto Ld
            Lc:
                r1 = -3
            Ld:
                int r0 = r0 + r1
                boolean r1 = r2.f59213c
                if (r1 == 0) goto L14
                r1 = 3
                goto L15
            L14:
                r1 = -7
            L15:
                int r0 = r0 + r1
                boolean r1 = r2.f59214d
                if (r1 == 0) goto L1c
                r1 = 7
                goto L1e
            L1c:
                r1 = -11
            L1e:
                int r0 = r0 + r1
                boolean r2 = r2.f59215e
                if (r2 == 0) goto L26
                r2 = 11
                goto L28
            L26:
                r2 = -13
            L28:
                int r0 = r0 + r2
                return r0
        }

        public java.lang.Object readResolve() {
                r5 = this;
                boolean r0 = r5.f59212b
                boolean r1 = r5.f59213c
                java.util.Set<java.lang.String> r2 = r5.f59211a
                boolean r3 = r5.f59214d
                boolean r4 = r5.f59215e
                boolean r0 = a(r2, r0, r1, r3, r4)
                if (r0 == 0) goto L12
                hd.n$a r5 = hd.n.a.f59210f
            L12:
                return r5
        }

        public final java.lang.String toString() {
                r4 = this;
                boolean r0 = r4.f59212b
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                boolean r1 = r4.f59213c
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                boolean r2 = r4.f59214d
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                boolean r3 = r4.f59215e
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                java.util.Set<java.lang.String> r4 = r4.f59211a
                java.lang.Object[] r4 = new java.lang.Object[]{r4, r0, r1, r2, r3}
                java.lang.String r0 = "JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)"
                java.lang.String r4 = java.lang.String.format(r0, r4)
                return r4
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    java.lang.String[] value() default {};
}
