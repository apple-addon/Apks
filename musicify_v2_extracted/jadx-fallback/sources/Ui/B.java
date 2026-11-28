package Ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum B extends java.lang.Enum<Ui.B> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ui.B[] $VALUES = null;
    public static final Ui.B BINARY = null;
    public static final Ui.B SOURCE = null;

    static {
            Ui.B r0 = new Ui.B
            java.lang.String r1 = "SOURCE"
            r2 = 0
            r0.<init>(r1, r2)
            Ui.B.SOURCE = r0
            Ui.B r1 = new Ui.B
            java.lang.String r2 = "BINARY"
            r3 = 1
            r1.<init>(r2, r3)
            Ui.B.BINARY = r1
            Ui.B[] r0 = new Ui.B[]{r0, r1}
            Ui.B.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ui.B.$ENTRIES = r0
            return
    }

    public B() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ui.B valueOf(java.lang.String r1) {
            java.lang.Class<Ui.B> r0 = Ui.B.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ui.B r1 = (Ui.B) r1
            return r1
    }

    public static Ui.B[] values() {
            Ui.B[] r0 = Ui.B.$VALUES
            java.lang.Object r0 = r0.clone()
            Ui.B[] r0 = (Ui.B[]) r0
            return r0
    }
}
