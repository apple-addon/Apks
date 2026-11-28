package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum T4 extends java.lang.Enum<Sb.T4> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Sb.T4[] $VALUES = null;
    public static final Sb.T4 NONE = null;
    public static final Sb.T4 PINS = null;
    public static final Sb.T4 PLAYLIST_PLAYGROUND = null;
    public static final Sb.T4 RED_CARPET = null;
    private final long expiresAfterDays;

    static {
            Sb.T4 r0 = new Sb.T4
            r1 = 7
            java.lang.String r3 = "RED_CARPET"
            r4 = 0
            r0.<init>(r4, r1, r3)
            Sb.T4.RED_CARPET = r0
            Sb.T4 r1 = new Sb.T4
            java.lang.String r2 = "PLAYLIST_PLAYGROUND"
            r3 = 1
            r4 = 90
            r1.<init>(r3, r4, r2)
            Sb.T4.PLAYLIST_PLAYGROUND = r1
            Sb.T4 r2 = new Sb.T4
            java.lang.String r3 = "PINS"
            r6 = 2
            r2.<init>(r6, r4, r3)
            Sb.T4.PINS = r2
            Sb.T4 r3 = new Sb.T4
            r4 = 0
            java.lang.String r6 = "NONE"
            r7 = 3
            r3.<init>(r7, r4, r6)
            Sb.T4.NONE = r3
            Sb.T4[] r0 = new Sb.T4[]{r0, r1, r2, r3}
            Sb.T4.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Sb.T4.$ENTRIES = r0
            return
    }

    public T4(int r1, long r2, java.lang.String r4) {
            r0 = this;
            r0.<init>(r4, r1)
            r0.expiresAfterDays = r2
            return
    }

    public static Sb.T4 valueOf(java.lang.String r1) {
            java.lang.Class<Sb.T4> r0 = Sb.T4.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Sb.T4 r1 = (Sb.T4) r1
            return r1
    }

    public static Sb.T4[] values() {
            Sb.T4[] r0 = Sb.T4.$VALUES
            java.lang.Object r0 = r0.clone()
            Sb.T4[] r0 = (Sb.T4[]) r0
            return r0
    }

    public final long a() {
            r2 = this;
            long r0 = r2.expiresAfterDays
            return r0
    }
}
