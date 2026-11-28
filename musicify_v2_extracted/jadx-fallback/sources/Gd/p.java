package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@com.google.auto.value.AutoValue
public abstract class p {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Gd.p.a> {
        private static final /* synthetic */ Gd.p.a[] $VALUES = null;
        public static final Gd.p.a EVENT_OVERRIDE = null;
        public static final Gd.p.a NOT_SET = null;
        private static final android.util.SparseArray<Gd.p.a> valueMap = null;
        private final int value;

        static {
                Gd.p$a r0 = new Gd.p$a
                java.lang.String r1 = "NOT_SET"
                r2 = 0
                r0.<init>(r1, r2, r2)
                Gd.p.a.NOT_SET = r0
                Gd.p$a r1 = new Gd.p$a
                java.lang.String r3 = "EVENT_OVERRIDE"
                r4 = 1
                r5 = 5
                r1.<init>(r3, r4, r5)
                Gd.p.a.EVENT_OVERRIDE = r1
                Gd.p$a[] r3 = new Gd.p.a[]{r0, r1}
                Gd.p.a.$VALUES = r3
                android.util.SparseArray r3 = new android.util.SparseArray
                r3.<init>()
                Gd.p.a.valueMap = r3
                r3.put(r2, r0)
                r3.put(r5, r1)
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static Gd.p.a valueOf(java.lang.String r1) {
                java.lang.Class<Gd.p$a> r0 = Gd.p.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Gd.p$a r1 = (Gd.p.a) r1
                return r1
        }

        public static Gd.p.a[] values() {
                Gd.p$a[] r0 = Gd.p.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Gd.p$a[] r0 = (Gd.p.a[]) r0
                return r0
        }
    }

    public p() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract Gd.s a();

    public abstract Gd.p.a b();
}
