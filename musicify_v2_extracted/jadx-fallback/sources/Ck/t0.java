package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum t0 extends java.lang.Enum<Ck.t0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ck.t0[] $VALUES = null;
    public static final Ck.t0 INSERT = null;
    public static final Ck.t0 SWAP = null;

    static {
            Ck.t0 r0 = new Ck.t0
            java.lang.String r1 = "SWAP"
            r2 = 0
            r0.<init>(r1, r2)
            Ck.t0.SWAP = r0
            Ck.t0 r1 = new Ck.t0
            java.lang.String r2 = "INSERT"
            r3 = 1
            r1.<init>(r2, r3)
            Ck.t0.INSERT = r1
            Ck.t0[] r0 = new Ck.t0[]{r0, r1}
            Ck.t0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ck.t0.$ENTRIES = r0
            return
    }

    public t0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ck.t0 valueOf(java.lang.String r1) {
            java.lang.Class<Ck.t0> r0 = Ck.t0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ck.t0 r1 = (Ck.t0) r1
            return r1
    }

    public static Ck.t0[] values() {
            Ck.t0[] r0 = Ck.t0.$VALUES
            java.lang.Object r0 = r0.clone()
            Ck.t0[] r0 = (Ck.t0[]) r0
            return r0
    }
}
