package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface e {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<ad.e.a> {
        private static final /* synthetic */ ad.e.a[] $VALUES = null;
        public static final ad.e.a CLEARED = null;
        public static final ad.e.a FAILED = null;
        public static final ad.e.a PAUSED = null;
        public static final ad.e.a RUNNING = null;
        public static final ad.e.a SUCCESS = null;
        private final boolean isComplete;

        static {
                ad.e$a r0 = new ad.e$a
                java.lang.String r1 = "RUNNING"
                r2 = 0
                r0.<init>(r1, r2, r2)
                ad.e.a.RUNNING = r0
                ad.e$a r1 = new ad.e$a
                java.lang.String r3 = "PAUSED"
                r4 = 1
                r1.<init>(r3, r4, r2)
                ad.e.a.PAUSED = r1
                ad.e$a r3 = new ad.e$a
                java.lang.String r5 = "CLEARED"
                r6 = 2
                r3.<init>(r5, r6, r2)
                ad.e.a.CLEARED = r3
                ad.e$a r2 = new ad.e$a
                java.lang.String r5 = "SUCCESS"
                r6 = 3
                r2.<init>(r5, r6, r4)
                ad.e.a.SUCCESS = r2
                ad.e$a r5 = new ad.e$a
                java.lang.String r6 = "FAILED"
                r7 = 4
                r5.<init>(r6, r7, r4)
                ad.e.a.FAILED = r5
                ad.e$a[] r0 = new ad.e.a[]{r0, r1, r3, r2, r5}
                ad.e.a.$VALUES = r0
                return
        }

        public a(java.lang.String r1, int r2, boolean r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.isComplete = r3
                return
        }

        public static ad.e.a valueOf(java.lang.String r1) {
                java.lang.Class<ad.e$a> r0 = ad.e.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                ad.e$a r1 = (ad.e.a) r1
                return r1
        }

        public static ad.e.a[] values() {
                ad.e$a[] r0 = ad.e.a.$VALUES
                java.lang.Object r0 = r0.clone()
                ad.e$a[] r0 = (ad.e.a[]) r0
                return r0
        }

        public final boolean a() {
                r0 = this;
                boolean r0 = r0.isComplete
                return r0
        }
    }

    boolean b();

    boolean c(p015ad.d r1);

    boolean d(p015ad.d r1);

    void e(p015ad.d r1);

    p015ad.e getRoot();

    void h(p015ad.d r1);

    boolean i(p015ad.d r1);
}
