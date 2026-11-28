package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.TYPE, java.lang.annotation.ElementType.PARAMETER})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface p {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<hd.p.a> {
        private static final /* synthetic */ hd.p.a[] $VALUES = null;
        public static final hd.p.a ALWAYS = null;
        public static final hd.p.a CUSTOM = null;
        public static final hd.p.a NON_ABSENT = null;
        public static final hd.p.a NON_DEFAULT = null;
        public static final hd.p.a NON_EMPTY = null;
        public static final hd.p.a NON_NULL = null;
        public static final hd.p.a USE_DEFAULTS = null;

        static {
                hd.p$a r0 = new hd.p$a
                java.lang.String r1 = "ALWAYS"
                r2 = 0
                r0.<init>(r1, r2)
                hd.p.a.ALWAYS = r0
                hd.p$a r1 = new hd.p$a
                java.lang.String r2 = "NON_NULL"
                r3 = 1
                r1.<init>(r2, r3)
                hd.p.a.NON_NULL = r1
                hd.p$a r2 = new hd.p$a
                java.lang.String r3 = "NON_ABSENT"
                r4 = 2
                r2.<init>(r3, r4)
                hd.p.a.NON_ABSENT = r2
                hd.p$a r3 = new hd.p$a
                java.lang.String r4 = "NON_EMPTY"
                r5 = 3
                r3.<init>(r4, r5)
                hd.p.a.NON_EMPTY = r3
                hd.p$a r4 = new hd.p$a
                java.lang.String r5 = "NON_DEFAULT"
                r6 = 4
                r4.<init>(r5, r6)
                hd.p.a.NON_DEFAULT = r4
                hd.p$a r5 = new hd.p$a
                java.lang.String r6 = "CUSTOM"
                r7 = 5
                r5.<init>(r6, r7)
                hd.p.a.CUSTOM = r5
                hd.p$a r6 = new hd.p$a
                java.lang.String r7 = "USE_DEFAULTS"
                r8 = 6
                r6.<init>(r7, r8)
                hd.p.a.USE_DEFAULTS = r6
                hd.p$a[] r0 = new hd.p.a[]{r0, r1, r2, r3, r4, r5, r6}
                hd.p.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static hd.p.a valueOf(java.lang.String r1) {
                java.lang.Class<hd.p$a> r0 = hd.p.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                hd.p$a r1 = (hd.p.a) r1
                return r1
        }

        public static hd.p.a[] values() {
                hd.p$a[] r0 = hd.p.a.$VALUES
                java.lang.Object r0 = r0.clone()
                hd.p$a[] r0 = (hd.p.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements java.io.Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final hd.p.b f59216e = null;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final hd.p.a f59217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final hd.p.a f59218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Class<?> f59219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Class<?> f59220d;

        static {
                hd.p$b r0 = new hd.p$b
                hd.p$a r1 = hd.p.a.USE_DEFAULTS
                r2 = 0
                r0.<init>(r1, r1, r2, r2)
                hd.p.b.f59216e = r0
                return
        }

        public b(hd.p.a r1, hd.p.a r2, java.lang.Class<?> r3, java.lang.Class<?> r4) {
                r0 = this;
                r0.<init>()
                if (r1 != 0) goto L7
                hd.p$a r1 = hd.p.a.USE_DEFAULTS
            L7:
                r0.f59217a = r1
                if (r2 != 0) goto Ld
                hd.p$a r2 = hd.p.a.USE_DEFAULTS
            Ld:
                r0.f59218b = r2
                r1 = 0
                java.lang.Class<java.lang.Void> r2 = java.lang.Void.class
                if (r3 != r2) goto L15
                r3 = r1
            L15:
                r0.f59219c = r3
                if (r4 != r2) goto L1a
                r4 = r1
            L1a:
                r0.f59220d = r4
                return
        }

        public final hd.p.b a(hd.p.b r11) {
                r10 = this;
                if (r11 == 0) goto L4d
                hd.p$b r0 = hd.p.b.f59216e
                if (r11 != r0) goto L7
                goto L4d
            L7:
                r0 = 0
                r1 = 1
                hd.p$a r2 = r11.f59217a
                hd.p$a r3 = r10.f59217a
                if (r2 == r3) goto L15
                hd.p$a r4 = hd.p.a.USE_DEFAULTS
                if (r2 == r4) goto L15
                r4 = r1
                goto L16
            L15:
                r4 = r0
            L16:
                hd.p$a r5 = r11.f59218b
                hd.p$a r6 = r10.f59218b
                if (r5 == r6) goto L22
                hd.p$a r7 = hd.p.a.USE_DEFAULTS
                if (r5 == r7) goto L22
                r7 = r1
                goto L23
            L22:
                r7 = r0
            L23:
                java.lang.Class<?> r8 = r11.f59219c
                java.lang.Class<?> r11 = r11.f59220d
                java.lang.Class<?> r9 = r10.f59219c
                if (r8 != r9) goto L2d
                if (r11 == r9) goto L2e
            L2d:
                r0 = r1
            L2e:
                if (r4 == 0) goto L3e
                if (r7 == 0) goto L38
                hd.p$b r10 = new hd.p$b
                r10.<init>(r2, r5, r8, r11)
                return r10
            L38:
                hd.p$b r10 = new hd.p$b
                r10.<init>(r2, r6, r8, r11)
                return r10
            L3e:
                if (r7 == 0) goto L46
                hd.p$b r10 = new hd.p$b
                r10.<init>(r3, r5, r8, r11)
                return r10
            L46:
                if (r0 == 0) goto L4d
                hd.p$b r10 = new hd.p$b
                r10.<init>(r3, r6, r8, r11)
            L4d:
                return r10
        }

        public final hd.p.b b(hd.p.a r4) {
                r3 = this;
                hd.p$a r0 = r3.f59217a
                if (r4 != r0) goto L5
                return r3
            L5:
                hd.p$b r0 = new hd.p$b
                java.lang.Class<?> r1 = r3.f59219c
                java.lang.Class<?> r2 = r3.f59220d
                hd.p$a r3 = r3.f59218b
                r0.<init>(r4, r3, r1, r2)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r5 != r4) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 != 0) goto L8
                return r1
            L8:
                java.lang.Class r2 = r5.getClass()
                java.lang.Class<hd.p$b> r3 = hd.p.b.class
                if (r2 == r3) goto L11
                return r1
            L11:
                hd.p$b r5 = (hd.p.b) r5
                hd.p$a r2 = r5.f59217a
                hd.p$a r3 = r4.f59217a
                if (r2 != r3) goto L2c
                hd.p$a r2 = r5.f59218b
                hd.p$a r3 = r4.f59218b
                if (r2 != r3) goto L2c
                java.lang.Class<?> r2 = r5.f59219c
                java.lang.Class<?> r3 = r4.f59219c
                if (r2 != r3) goto L2c
                java.lang.Class<?> r5 = r5.f59220d
                java.lang.Class<?> r4 = r4.f59220d
                if (r5 != r4) goto L2c
                return r0
            L2c:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                hd.p$a r0 = r1.f59217a
                int r0 = r0.hashCode()
                int r0 = r0 << 2
                hd.p$a r1 = r1.f59218b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public java.lang.Object readResolve() {
                r2 = this;
                hd.p$a r0 = hd.p.a.USE_DEFAULTS
                hd.p$a r1 = r2.f59217a
                if (r1 != r0) goto L14
                hd.p$a r1 = r2.f59218b
                if (r1 != r0) goto L14
                java.lang.Class<?> r0 = r2.f59219c
                if (r0 != 0) goto L14
                java.lang.Class<?> r0 = r2.f59220d
                if (r0 != 0) goto L14
                hd.p$b r2 = hd.p.b.f59216e
            L14:
                return r2
        }

        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r1 = 80
                r0.<init>(r1)
                java.lang.String r1 = "JsonInclude.Value(value="
                r0.append(r1)
                hd.p$a r1 = r4.f59217a
                r0.append(r1)
                java.lang.String r1 = ",content="
                r0.append(r1)
                hd.p$a r1 = r4.f59218b
                r0.append(r1)
                java.lang.String r1 = ".class"
                java.lang.Class<?> r2 = r4.f59219c
                if (r2 == 0) goto L30
                java.lang.String r3 = ",valueFilter="
                r0.append(r3)
                java.lang.String r2 = r2.getName()
                r0.append(r2)
                r0.append(r1)
            L30:
                java.lang.Class<?> r4 = r4.f59220d
                if (r4 == 0) goto L43
                java.lang.String r2 = ",contentFilter="
                r0.append(r2)
                java.lang.String r4 = r4.getName()
                r0.append(r4)
                r0.append(r1)
            L43:
                r4 = 41
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    hd.p.a content() default hd.p.a.ALWAYS;

    java.lang.Class<?> contentFilter() default java.lang.Void.class;

    hd.p.a value() default hd.p.a.ALWAYS;

    java.lang.Class<?> valueFilter() default java.lang.Void.class;
}
