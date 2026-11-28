package p164hd;

/* JADX INFO: renamed from: hd.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.annotation.Target({java.lang.annotation.ElementType.ANNOTATION_TYPE, java.lang.annotation.ElementType.METHOD, java.lang.annotation.ElementType.CONSTRUCTOR})
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface InterfaceC5013g {

    /* JADX INFO: renamed from: hd.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<p164hd.InterfaceC5013g.a> {
        private static final /* synthetic */ p164hd.InterfaceC5013g.a[] $VALUES = null;
        public static final p164hd.InterfaceC5013g.a DEFAULT = null;
        public static final p164hd.InterfaceC5013g.a DELEGATING = null;
        public static final p164hd.InterfaceC5013g.a DISABLED = null;
        public static final p164hd.InterfaceC5013g.a PROPERTIES = null;

        static {
                hd.g$a r0 = new hd.g$a
                java.lang.String r1 = "DEFAULT"
                r2 = 0
                r0.<init>(r1, r2)
                p164hd.InterfaceC5013g.a.DEFAULT = r0
                hd.g$a r1 = new hd.g$a
                java.lang.String r2 = "DELEGATING"
                r3 = 1
                r1.<init>(r2, r3)
                p164hd.InterfaceC5013g.a.DELEGATING = r1
                hd.g$a r2 = new hd.g$a
                java.lang.String r3 = "PROPERTIES"
                r4 = 2
                r2.<init>(r3, r4)
                p164hd.InterfaceC5013g.a.PROPERTIES = r2
                hd.g$a r3 = new hd.g$a
                java.lang.String r4 = "DISABLED"
                r5 = 3
                r3.<init>(r4, r5)
                p164hd.InterfaceC5013g.a.DISABLED = r3
                hd.g$a[] r0 = new p164hd.InterfaceC5013g.a[]{r0, r1, r2, r3}
                p164hd.InterfaceC5013g.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p164hd.InterfaceC5013g.a valueOf(java.lang.String r1) {
                java.lang.Class<hd.g$a> r0 = p164hd.InterfaceC5013g.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                hd.g$a r1 = (p164hd.InterfaceC5013g.a) r1
                return r1
        }

        public static p164hd.InterfaceC5013g.a[] values() {
                hd.g$a[] r0 = p164hd.InterfaceC5013g.a.$VALUES
                java.lang.Object r0 = r0.clone()
                hd.g$a[] r0 = (p164hd.InterfaceC5013g.a[]) r0
                return r0
        }
    }

    p164hd.InterfaceC5013g.a mode() default p164hd.InterfaceC5013g.a.DEFAULT;
}
