package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum o extends java.lang.Enum<Rb.o> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Rb.o[] $VALUES = null;
    public static final Rb.o HIGH = null;
    public static final Rb.o LOW = null;
    public static final Rb.o MID = null;

    static {
            Rb.o r0 = new Rb.o
            java.lang.String r1 = "HIGH"
            r2 = 0
            r0.<init>(r1, r2)
            Rb.o.HIGH = r0
            Rb.o r1 = new Rb.o
            java.lang.String r2 = "MID"
            r3 = 1
            r1.<init>(r2, r3)
            Rb.o.MID = r1
            Rb.o r2 = new Rb.o
            java.lang.String r3 = "LOW"
            r4 = 2
            r2.<init>(r3, r4)
            Rb.o.LOW = r2
            Rb.o[] r0 = new Rb.o[]{r0, r1, r2}
            Rb.o.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Rb.o.$ENTRIES = r0
            return
    }

    public o() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Rb.o valueOf(java.lang.String r1) {
            java.lang.Class<Rb.o> r0 = Rb.o.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Rb.o r1 = (Rb.o) r1
            return r1
    }

    public static Rb.o[] values() {
            Rb.o[] r0 = Rb.o.$VALUES
            java.lang.Object r0 = r0.clone()
            Rb.o[] r0 = (Rb.o[]) r0
            return r0
    }
}
