package Lg;

/* JADX WARN: Method from annotation default annotation not found: intEncoding */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public @interface d {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Lg.d.a> {
        private static final /* synthetic */ Lg.d.a[] $VALUES = null;
        public static final Lg.d.a DEFAULT = null;
        public static final Lg.d.a FIXED = null;
        public static final Lg.d.a SIGNED = null;

        static {
                Lg.d$a r0 = new Lg.d$a
                java.lang.String r1 = "DEFAULT"
                r2 = 0
                r0.<init>(r1, r2)
                Lg.d.a.DEFAULT = r0
                Lg.d$a r1 = new Lg.d$a
                java.lang.String r2 = "SIGNED"
                r3 = 1
                r1.<init>(r2, r3)
                Lg.d.a.SIGNED = r1
                Lg.d$a r2 = new Lg.d$a
                java.lang.String r3 = "FIXED"
                r4 = 2
                r2.<init>(r3, r4)
                Lg.d.a.FIXED = r2
                Lg.d$a[] r0 = new Lg.d.a[]{r0, r1, r2}
                Lg.d.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Lg.d.a valueOf(java.lang.String r1) {
                java.lang.Class<Lg.d$a> r0 = Lg.d.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Lg.d$a r1 = (Lg.d.a) r1
                return r1
        }

        public static Lg.d.a[] values() {
                Lg.d$a[] r0 = Lg.d.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Lg.d$a[] r0 = (Lg.d.a[]) r0
                return r0
        }
    }
}
