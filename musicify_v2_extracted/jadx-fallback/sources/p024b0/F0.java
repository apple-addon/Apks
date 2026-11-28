package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum F0 extends java.lang.Enum<p024b0.F0> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p024b0.F0[] $VALUES = null;
    public static final p024b0.F0 Cursor = null;
    public static final p024b0.F0 SelectionEnd = null;
    public static final p024b0.F0 SelectionStart = null;

    static {
            b0.F0 r0 = new b0.F0
            java.lang.String r1 = "Cursor"
            r2 = 0
            r0.<init>(r1, r2)
            p024b0.F0.Cursor = r0
            b0.F0 r1 = new b0.F0
            java.lang.String r2 = "SelectionStart"
            r3 = 1
            r1.<init>(r2, r3)
            p024b0.F0.SelectionStart = r1
            b0.F0 r2 = new b0.F0
            java.lang.String r3 = "SelectionEnd"
            r4 = 2
            r2.<init>(r3, r4)
            p024b0.F0.SelectionEnd = r2
            b0.F0[] r0 = new p024b0.F0[]{r0, r1, r2}
            p024b0.F0.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p024b0.F0.$ENTRIES = r0
            return
    }

    public F0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p024b0.F0 valueOf(java.lang.String r1) {
            java.lang.Class<b0.F0> r0 = p024b0.F0.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            b0.F0 r1 = (p024b0.F0) r1
            return r1
    }

    public static p024b0.F0[] values() {
            b0.F0[] r0 = p024b0.F0.$VALUES
            java.lang.Object r0 = r0.clone()
            b0.F0[] r0 = (p024b0.F0[]) r0
            return r0
    }
}
