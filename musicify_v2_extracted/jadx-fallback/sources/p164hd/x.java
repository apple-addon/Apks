package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.PARAMETER})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface x {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.io.Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final hd.x.a f59221c = null;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p164hd.F f59222a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p164hd.F f59223b;

        static {
                hd.x$a r0 = new hd.x$a
                hd.F r1 = p164hd.F.DEFAULT
                r0.<init>(r1, r1)
                hd.x.a.f59221c = r0
                return
        }

        public a(p164hd.F r1, p164hd.F r2) {
                r0 = this;
                r0.<init>()
                r0.f59222a = r1
                r0.f59223b = r2
                return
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
                java.lang.Class<hd.x$a> r3 = hd.x.a.class
                if (r2 != r3) goto L1f
                hd.x$a r5 = (hd.x.a) r5
                hd.F r2 = r5.f59222a
                hd.F r3 = r4.f59222a
                if (r2 != r3) goto L1f
                hd.F r5 = r5.f59223b
                hd.F r4 = r4.f59223b
                if (r5 != r4) goto L1f
                return r0
            L1f:
                return r1
        }

        public final int hashCode() {
                r1 = this;
                hd.F r0 = r1.f59222a
                int r0 = r0.ordinal()
                hd.F r1 = r1.f59223b
                int r1 = r1.ordinal()
                int r1 = r1 << 2
                int r0 = r0 + r1
                return r0
        }

        public java.lang.Object readResolve() {
                r2 = this;
                hd.F r0 = p164hd.F.DEFAULT
                hd.F r1 = r2.f59222a
                if (r1 != r0) goto Lc
                hd.F r1 = r2.f59223b
                if (r1 != r0) goto Lc
                hd.x$a r2 = hd.x.a.f59221c
            Lc:
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "JsonSetter.Value(valueNulls="
                r0.<init>(r1)
                hd.F r1 = r2.f59222a
                r0.append(r1)
                java.lang.String r1 = ",contentNulls="
                r0.append(r1)
                hd.F r2 = r2.f59223b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    p164hd.F contentNulls() default p164hd.F.DEFAULT;

    p164hd.F nulls() default p164hd.F.DEFAULT;

    java.lang.String value() default "";
}
