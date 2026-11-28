package Wb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum x extends java.lang.Enum<Wb.x> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Wb.x[] $VALUES = null;
    public static final Wb.x Both = null;
    public static final Wb.x FullSwipeOnly = null;
    public static final Wb.x RevealOnly = null;

    static {
            Wb.x r0 = new Wb.x
            java.lang.String r1 = "Both"
            r2 = 0
            r0.<init>(r1, r2)
            Wb.x.Both = r0
            Wb.x r1 = new Wb.x
            java.lang.String r2 = "RevealOnly"
            r3 = 1
            r1.<init>(r2, r3)
            Wb.x.RevealOnly = r1
            Wb.x r2 = new Wb.x
            java.lang.String r3 = "FullSwipeOnly"
            r4 = 2
            r2.<init>(r3, r4)
            Wb.x.FullSwipeOnly = r2
            Wb.x[] r0 = new Wb.x[]{r0, r1, r2}
            Wb.x.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Wb.x.$ENTRIES = r0
            return
    }

    public x() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Wb.x valueOf(java.lang.String r1) {
            java.lang.Class<Wb.x> r0 = Wb.x.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Wb.x r1 = (Wb.x) r1
            return r1
    }

    public static Wb.x[] values() {
            Wb.x[] r0 = Wb.x.$VALUES
            java.lang.Object r0 = r0.clone()
            Wb.x[] r0 = (Wb.x[]) r0
            return r0
    }
}
