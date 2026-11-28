package p164hd;

/* JADX INFO: renamed from: hd.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.FIELD, java.lang.annotation.ElementType.PARAMETER})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface InterfaceC5008b {

    /* JADX INFO: renamed from: hd.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements java.io.Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final p164hd.InterfaceC5008b.a f59194c = null;
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f59195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Boolean f59196b;

        static {
                hd.b$a r0 = new hd.b$a
                r1 = 0
                r0.<init>(r1, r1)
                p164hd.InterfaceC5008b.a.f59194c = r0
                return
        }

        public a(java.lang.Boolean r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.f59195a = r2
                r0.f59196b = r1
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
                java.lang.Class<hd.b$a> r3 = p164hd.InterfaceC5008b.a.class
                if (r2 != r3) goto L33
                hd.b$a r5 = (p164hd.InterfaceC5008b.a) r5
                java.lang.Boolean r2 = r4.f59196b
                java.lang.Boolean r3 = r5.f59196b
                if (r2 != 0) goto L1e
                if (r3 != 0) goto L1c
                r2 = r0
                goto L22
            L1c:
                r2 = r1
                goto L22
            L1e:
                boolean r2 = r2.equals(r3)
            L22:
                if (r2 == 0) goto L33
                java.lang.Object r5 = r5.f59195a
                java.lang.Object r4 = r4.f59195a
                if (r4 != 0) goto L2e
                if (r5 != 0) goto L2d
                return r0
            L2d:
                return r1
            L2e:
                boolean r4 = r4.equals(r5)
                return r4
            L33:
                return r1
        }

        public final int hashCode() {
                r2 = this;
                r0 = 1
                java.lang.Object r1 = r2.f59195a
                if (r1 == 0) goto La
                int r1 = r1.hashCode()
                int r0 = r0 + r1
            La:
                java.lang.Boolean r2 = r2.f59196b
                if (r2 == 0) goto L14
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                return r2
            L14:
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                java.lang.Object r0 = r1.f59195a
                java.lang.Boolean r1 = r1.f59196b
                java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
                java.lang.String r0 = "JacksonInject.Value(id=%s,useInput=%s)"
                java.lang.String r1 = java.lang.String.format(r0, r1)
                return r1
        }
    }

    p164hd.J useInput() default p164hd.J.DEFAULT;

    java.lang.String value() default "";
}
