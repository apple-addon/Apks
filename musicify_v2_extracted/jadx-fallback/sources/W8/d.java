package W8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum d extends java.lang.Enum<W8.d> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ W8.d[] $VALUES = null;
    public static final W8.d Stacked = null;
    public static final W8.d Swiping = null;

    static {
            W8.d r0 = new W8.d
            java.lang.String r1 = "Swiping"
            r2 = 0
            r0.<init>(r1, r2)
            W8.d.Swiping = r0
            W8.d r1 = new W8.d
            java.lang.String r2 = "Stacked"
            r3 = 1
            r1.<init>(r2, r3)
            W8.d.Stacked = r1
            W8.d[] r0 = new W8.d[]{r0, r1}
            W8.d.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            W8.d.$ENTRIES = r0
            return
    }

    public d() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static W8.d valueOf(java.lang.String r1) {
            java.lang.Class<W8.d> r0 = W8.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            W8.d r1 = (W8.d) r1
            return r1
    }

    public static W8.d[] values() {
            W8.d[] r0 = W8.d.$VALUES
            java.lang.Object r0 = r0.clone()
            W8.d[] r0 = (W8.d[]) r0
            return r0
    }
}
