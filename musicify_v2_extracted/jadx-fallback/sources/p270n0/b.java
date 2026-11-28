package p270n0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum b extends java.lang.Enum<p270n0.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p270n0.b[] $VALUES = null;
    public static final p270n0.b Delete = null;
    public static final p270n0.b Insert = null;
    public static final p270n0.b Replace = null;

    static {
            n0.b r0 = new n0.b
            java.lang.String r1 = "Insert"
            r2 = 0
            r0.<init>(r1, r2)
            p270n0.b.Insert = r0
            n0.b r1 = new n0.b
            java.lang.String r2 = "Delete"
            r3 = 1
            r1.<init>(r2, r3)
            p270n0.b.Delete = r1
            n0.b r2 = new n0.b
            java.lang.String r3 = "Replace"
            r4 = 2
            r2.<init>(r3, r4)
            p270n0.b.Replace = r2
            n0.b[] r0 = new p270n0.b[]{r0, r1, r2}
            p270n0.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p270n0.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p270n0.b valueOf(java.lang.String r1) {
            java.lang.Class<n0.b> r0 = p270n0.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            n0.b r1 = (p270n0.b) r1
            return r1
    }

    public static p270n0.b[] values() {
            n0.b[] r0 = p270n0.b.$VALUES
            java.lang.Object r0 = r0.clone()
            n0.b[] r0 = (p270n0.b[]) r0
            return r0
    }
}
