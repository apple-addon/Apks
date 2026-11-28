package Gd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum x extends java.lang.Enum<Gd.x> {
    private static final /* synthetic */ Gd.x[] $VALUES = null;
    public static final Gd.x DEFAULT = null;
    public static final Gd.x FAST_IF_RADIO_AWAKE = null;
    public static final Gd.x NEVER = null;
    public static final Gd.x UNMETERED_ONLY = null;
    public static final Gd.x UNMETERED_OR_DAILY = null;
    public static final Gd.x UNRECOGNIZED = null;
    private static final android.util.SparseArray<Gd.x> valueMap = null;
    private final int value;

    static {
            Gd.x r0 = new Gd.x
            java.lang.String r1 = "DEFAULT"
            r6 = 0
            r0.<init>(r1, r6, r6)
            Gd.x.DEFAULT = r0
            Gd.x r1 = new Gd.x
            java.lang.String r2 = "UNMETERED_ONLY"
            r7 = 1
            r1.<init>(r2, r7, r7)
            Gd.x.UNMETERED_ONLY = r1
            Gd.x r2 = new Gd.x
            java.lang.String r3 = "UNMETERED_OR_DAILY"
            r8 = 2
            r2.<init>(r3, r8, r8)
            Gd.x.UNMETERED_OR_DAILY = r2
            Gd.x r3 = new Gd.x
            java.lang.String r4 = "FAST_IF_RADIO_AWAKE"
            r9 = 3
            r3.<init>(r4, r9, r9)
            Gd.x.FAST_IF_RADIO_AWAKE = r3
            Gd.x r4 = new Gd.x
            java.lang.String r5 = "NEVER"
            r10 = 4
            r4.<init>(r5, r10, r10)
            Gd.x.NEVER = r4
            Gd.x r5 = new Gd.x
            java.lang.String r11 = "UNRECOGNIZED"
            r12 = 5
            r13 = -1
            r5.<init>(r11, r12, r13)
            Gd.x.UNRECOGNIZED = r5
            Gd.x[] r11 = new Gd.x[]{r0, r1, r2, r3, r4, r5}
            Gd.x.$VALUES = r11
            android.util.SparseArray r11 = new android.util.SparseArray
            r11.<init>()
            Gd.x.valueMap = r11
            r11.put(r6, r0)
            r11.put(r7, r1)
            r11.put(r8, r2)
            r11.put(r9, r3)
            r11.put(r10, r4)
            r11.put(r13, r5)
            return
    }

    public x(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static Gd.x valueOf(java.lang.String r1) {
            java.lang.Class<Gd.x> r0 = Gd.x.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Gd.x r1 = (Gd.x) r1
            return r1
    }

    public static Gd.x[] values() {
            Gd.x[] r0 = Gd.x.$VALUES
            java.lang.Object r0 = r0.clone()
            Gd.x[] r0 = (Gd.x[]) r0
            return r0
    }
}
