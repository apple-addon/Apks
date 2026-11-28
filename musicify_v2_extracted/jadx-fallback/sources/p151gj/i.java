package p151gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface i {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<gj.i.a> {
        private static final /* synthetic */ gj.i.a[] $VALUES = null;
        public static final gj.i.a BOTH = null;
        public static final gj.i.a CONFLICTS_ONLY = null;
        public static final gj.i.a SUCCESS_ONLY = null;

        static {
                gj.i$a r0 = new gj.i$a
                java.lang.String r1 = "CONFLICTS_ONLY"
                r2 = 0
                r0.<init>(r1, r2)
                gj.i.a.CONFLICTS_ONLY = r0
                gj.i$a r1 = new gj.i$a
                java.lang.String r2 = "SUCCESS_ONLY"
                r3 = 1
                r1.<init>(r2, r3)
                gj.i.a.SUCCESS_ONLY = r1
                gj.i$a r2 = new gj.i$a
                java.lang.String r3 = "BOTH"
                r4 = 2
                r2.<init>(r3, r4)
                gj.i.a.BOTH = r2
                gj.i$a[] r0 = new gj.i.a[]{r0, r1, r2}
                gj.i.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static gj.i.a valueOf(java.lang.String r1) {
                java.lang.Class<gj.i$a> r0 = gj.i.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                gj.i$a r1 = (gj.i.a) r1
                return r1
        }

        public static gj.i.a[] values() {
                gj.i$a[] r0 = gj.i.a.$VALUES
                java.lang.Object r0 = r0.clone()
                gj.i$a[] r0 = (gj.i.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<gj.i.b> {
        private static final /* synthetic */ gj.i.b[] $VALUES = null;
        public static final gj.i.b INCOMPATIBLE = null;
        public static final gj.i.b OVERRIDABLE = null;
        public static final gj.i.b UNKNOWN = null;

        static {
                gj.i$b r0 = new gj.i$b
                java.lang.String r1 = "OVERRIDABLE"
                r2 = 0
                r0.<init>(r1, r2)
                gj.i.b.OVERRIDABLE = r0
                gj.i$b r1 = new gj.i$b
                java.lang.String r2 = "INCOMPATIBLE"
                r3 = 1
                r1.<init>(r2, r3)
                gj.i.b.INCOMPATIBLE = r1
                gj.i$b r2 = new gj.i$b
                java.lang.String r3 = "UNKNOWN"
                r4 = 2
                r2.<init>(r3, r4)
                gj.i.b.UNKNOWN = r2
                gj.i$b[] r0 = new gj.i.b[]{r0, r1, r2}
                gj.i.b.$VALUES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static gj.i.b valueOf(java.lang.String r1) {
                java.lang.Class<gj.i$b> r0 = gj.i.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                gj.i$b r1 = (gj.i.b) r1
                return r1
        }

        public static gj.i.b[] values() {
                gj.i$b[] r0 = gj.i.b.$VALUES
                java.lang.Object r0 = r0.clone()
                gj.i$b[] r0 = (gj.i.b[]) r0
                return r0
        }
    }

    gj.i.a a();

    gj.i.b b(Ei.InterfaceC1068a r1, Ei.InterfaceC1068a r2, Ei.InterfaceC1072e r3);
}
