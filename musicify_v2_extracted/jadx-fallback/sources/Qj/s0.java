package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum s0 extends java.lang.Enum<Qj.s0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Qj.s0[] $VALUES = null;
    public static final Qj.s0 START = null;
    public static final Qj.s0 STOP = null;
    public static final Qj.s0 STOP_AND_RESET_REPLAY_CACHE = null;

    static {
            Qj.s0 r0 = new Qj.s0
            java.lang.String r1 = "START"
            r2 = 0
            r0.<init>(r1, r2)
            Qj.s0.START = r0
            Qj.s0 r1 = new Qj.s0
            java.lang.String r2 = "STOP"
            r3 = 1
            r1.<init>(r2, r3)
            Qj.s0.STOP = r1
            Qj.s0 r2 = new Qj.s0
            java.lang.String r3 = "STOP_AND_RESET_REPLAY_CACHE"
            r4 = 2
            r2.<init>(r3, r4)
            Qj.s0.STOP_AND_RESET_REPLAY_CACHE = r2
            Qj.s0[] r0 = new Qj.s0[]{r0, r1, r2}
            Qj.s0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Qj.s0.$ENTRIES = r0
            return
    }

    public s0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Qj.s0 valueOf(java.lang.String r1) {
            java.lang.Class<Qj.s0> r0 = Qj.s0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Qj.s0 r1 = (Qj.s0) r1
            return r1
    }

    public static Qj.s0[] values() {
            Qj.s0[] r0 = Qj.s0.$VALUES
            java.lang.Object r0 = r0.clone()
            Qj.s0[] r0 = (Qj.s0[]) r0
            return r0
    }
}
