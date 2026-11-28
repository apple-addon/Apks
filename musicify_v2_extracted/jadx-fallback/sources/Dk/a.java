package Dk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum a extends java.lang.Enum<Dk.a> {
    private static final /* synthetic */ Dk.a[] $VALUES = null;
    public static final Dk.a Line = null;
    public static final Dk.a None = null;
    public static final Dk.a Word = null;

    static {
            Dk.a r0 = new Dk.a
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2)
            Dk.a.None = r0
            Dk.a r1 = new Dk.a
            java.lang.String r2 = "Line"
            r3 = 1
            r1.<init>(r2, r3)
            Dk.a.Line = r1
            Dk.a r2 = new Dk.a
            java.lang.String r3 = "Word"
            r4 = 2
            r2.<init>(r3, r4)
            Dk.a.Word = r2
            Dk.a[] r0 = new Dk.a[]{r0, r1, r2}
            Dk.a.$VALUES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Dk.a valueOf(java.lang.String r1) {
            java.lang.Class<Dk.a> r0 = Dk.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Dk.a r1 = (Dk.a) r1
            return r1
    }

    public static Dk.a[] values() {
            Dk.a[] r0 = Dk.a.$VALUES
            java.lang.Object r0 = r0.clone()
            Dk.a[] r0 = (Dk.a[]) r0
            return r0
    }
}
