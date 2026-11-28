package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum C extends java.lang.Enum<p311p0.C> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p311p0.C[] $VALUES = null;
    public static final p311p0.C EditableText = null;
    public static final p311p0.C StaticText = null;

    static {
            p0.C r0 = new p0.C
            java.lang.String r1 = "EditableText"
            r2 = 0
            r0.<init>(r1, r2)
            p311p0.C.EditableText = r0
            p0.C r1 = new p0.C
            java.lang.String r2 = "StaticText"
            r3 = 1
            r1.<init>(r2, r3)
            p311p0.C.StaticText = r1
            p0.C[] r0 = new p311p0.C[]{r0, r1}
            p311p0.C.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p311p0.C.$ENTRIES = r0
            return
    }

    public C() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p311p0.C valueOf(java.lang.String r1) {
            java.lang.Class<p0.C> r0 = p311p0.C.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            p0.C r1 = (p311p0.C) r1
            return r1
    }

    public static p311p0.C[] values() {
            p0.C[] r0 = p311p0.C.$VALUES
            java.lang.Object r0 = r0.clone()
            p0.C[] r0 = (p311p0.C[]) r0
            return r0
    }
}
