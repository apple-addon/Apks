package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum b extends java.lang.Enum<p381sa.b> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p381sa.b[] $VALUES = null;
    public static final p381sa.b Head = null;
    public static final p381sa.b Last = null;
    public static final p381sa.b Specified = null;
    private java.lang.String afterContentItemId;
    private java.lang.String beforeContentItemId;
    private final int value;

    static {
            sa.b r0 = new sa.b
            java.lang.String r1 = "Head"
            r2 = 0
            r0.<init>(r1, r2, r2)
            p381sa.b.Head = r0
            sa.b r1 = new sa.b
            java.lang.String r2 = "Last"
            r3 = 1
            r4 = 2
            r1.<init>(r2, r3, r4)
            p381sa.b.Last = r1
            sa.b r2 = new sa.b
            java.lang.String r3 = "Specified"
            r5 = 3
            r2.<init>(r3, r4, r5)
            p381sa.b.Specified = r2
            sa.b[] r0 = new p381sa.b[]{r0, r1, r2}
            p381sa.b.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p381sa.b.$ENTRIES = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public b(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            r1 = 0
            r0.beforeContentItemId = r1
            r0.afterContentItemId = r1
            return
    }

    public static p381sa.b valueOf(java.lang.String r1) {
            java.lang.Class<sa.b> r0 = p381sa.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            sa.b r1 = (p381sa.b) r1
            return r1
    }

    public static p381sa.b[] values() {
            sa.b[] r0 = p381sa.b.$VALUES
            java.lang.Object r0 = r0.clone()
            sa.b[] r0 = (p381sa.b[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.afterContentItemId
            return r0
    }

    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.beforeContentItemId
            return r0
    }

    public final int g() {
            r0 = this;
            int r0 = r0.value
            return r0
    }

    public final void n(java.lang.String r1) {
            r0 = this;
            r0.afterContentItemId = r1
            return
    }
}
