package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface k extends p445vi.b {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<vi.k.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ vi.k.a[] $VALUES = null;
        public static final vi.k.a EXTENSION_RECEIVER = null;
        public static final vi.k.a INSTANCE = null;
        public static final vi.k.a VALUE = null;

        static {
                vi.k$a r0 = new vi.k$a
                java.lang.String r1 = "INSTANCE"
                r2 = 0
                r0.<init>(r1, r2)
                vi.k.a.INSTANCE = r0
                vi.k$a r1 = new vi.k$a
                java.lang.String r2 = "EXTENSION_RECEIVER"
                r3 = 1
                r1.<init>(r2, r3)
                vi.k.a.EXTENSION_RECEIVER = r1
                vi.k$a r2 = new vi.k$a
                java.lang.String r3 = "VALUE"
                r4 = 2
                r2.<init>(r3, r4)
                vi.k.a.VALUE = r2
                vi.k$a[] r0 = new vi.k.a[]{r0, r1, r2}
                vi.k.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                vi.k.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static vi.k.a valueOf(java.lang.String r1) {
                java.lang.Class<vi.k$a> r0 = vi.k.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                vi.k$a r1 = (vi.k.a) r1
                return r1
        }

        public static vi.k.a[] values() {
                vi.k$a[] r0 = vi.k.a.$VALUES
                java.lang.Object r0 = r0.clone()
                vi.k$a[] r0 = (vi.k.a[]) r0
                return r0
        }
    }

    boolean d();

    int getIndex();

    vi.k.a getKind();

    java.lang.String getName();

    p503yi.e0 getType();

    boolean l();
}
