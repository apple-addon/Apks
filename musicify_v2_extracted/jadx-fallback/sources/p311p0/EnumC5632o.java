package p311p0;

/* JADX INFO: renamed from: p0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum EnumC5632o extends java.lang.Enum<p311p0.EnumC5632o> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p311p0.EnumC5632o[] $VALUES = null;
    public static final p311p0.EnumC5632o Cancel = null;
    public static final p311p0.EnumC5632o Drag = null;
    public static final p311p0.EnumC5632o Timeout = null;
    public static final p311p0.EnumC5632o Up = null;

    static {
            p0.o r0 = new p0.o
            java.lang.String r1 = "Up"
            r2 = 0
            r0.<init>(r1, r2)
            p311p0.EnumC5632o.Up = r0
            p0.o r1 = new p0.o
            java.lang.String r2 = "Drag"
            r3 = 1
            r1.<init>(r2, r3)
            p311p0.EnumC5632o.Drag = r1
            p0.o r2 = new p0.o
            java.lang.String r3 = "Timeout"
            r4 = 2
            r2.<init>(r3, r4)
            p311p0.EnumC5632o.Timeout = r2
            p0.o r3 = new p0.o
            java.lang.String r4 = "Cancel"
            r5 = 3
            r3.<init>(r4, r5)
            p311p0.EnumC5632o.Cancel = r3
            p0.o[] r0 = new p311p0.EnumC5632o[]{r0, r1, r2, r3}
            p311p0.EnumC5632o.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p311p0.EnumC5632o.$ENTRIES = r0
            return
    }

    public EnumC5632o() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p311p0.EnumC5632o valueOf(java.lang.String r1) {
            java.lang.Class<p0.o> r0 = p311p0.EnumC5632o.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            p0.o r1 = (p311p0.EnumC5632o) r1
            return r1
    }

    public static p311p0.EnumC5632o[] values() {
            p0.o[] r0 = p311p0.EnumC5632o.$VALUES
            java.lang.Object r0 = r0.clone()
            p0.o[] r0 = (p311p0.EnumC5632o[]) r0
            return r0
    }
}
