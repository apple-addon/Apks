package Ng;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface h {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Ng.h.a> {
        private static final /* synthetic */ Ng.h.a[] $VALUES = null;
        public static final Ng.h.a COMBINED = null;
        public static final Ng.h.a GLOBAL = null;
        public static final Ng.h.a NONE = null;
        public static final Ng.h.a SDK = null;
        private final int code;

        static {
                Ng.h$a r0 = new Ng.h$a
                java.lang.String r1 = "NONE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Ng.h.a.NONE = r0
                Ng.h$a r1 = new Ng.h$a
                java.lang.String r2 = "SDK"
                r3 = 1
                r1.<init>(r2, r3, r3)
                Ng.h.a.SDK = r1
                Ng.h$a r2 = new Ng.h$a
                java.lang.String r3 = "GLOBAL"
                r4 = 2
                r2.<init>(r3, r4, r4)
                Ng.h.a.GLOBAL = r2
                Ng.h$a r3 = new Ng.h$a
                java.lang.String r4 = "COMBINED"
                r5 = 3
                r3.<init>(r4, r5, r5)
                Ng.h.a.COMBINED = r3
                Ng.h$a[] r0 = new Ng.h.a[]{r0, r1, r2, r3}
                Ng.h.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.code = r3
                return
        }

        public static Ng.h.a valueOf(java.lang.String r1) {
                java.lang.Class<Ng.h$a> r0 = Ng.h.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Ng.h$a r1 = (Ng.h.a) r1
                return r1
        }

        public static Ng.h.a[] values() {
                Ng.h$a[] r0 = Ng.h.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Ng.h$a[] r0 = (Ng.h.a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.code
                return r0
        }
    }

    Ng.h.a b();
}
