package p179i7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum b extends java.lang.Enum<p179i7.b> {
    private static final /* synthetic */ p179i7.b[] $VALUES = null;
    public static final p179i7.b LARGE = null;
    public static final p179i7.b MEDIUM = null;
    public static final p179i7.b SMALL = null;
    private final int widthInPx;

    static {
            i7.b r0 = new i7.b
            r1 = 600(0x258, float:8.41E-43)
            java.lang.String r2 = "LARGE"
            r3 = 0
            r0.<init>(r2, r3, r1)
            p179i7.b.LARGE = r0
            i7.b r1 = new i7.b
            r2 = 350(0x15e, float:4.9E-43)
            java.lang.String r3 = "MEDIUM"
            r4 = 1
            r1.<init>(r3, r4, r2)
            p179i7.b.MEDIUM = r1
            i7.b r2 = new i7.b
            r3 = 100
            java.lang.String r4 = "SMALL"
            r5 = 2
            r2.<init>(r4, r5, r3)
            p179i7.b.SMALL = r2
            i7.b[] r0 = new p179i7.b[]{r0, r1, r2}
            p179i7.b.$VALUES = r0
            return
    }

    public b(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.widthInPx = r3
            return
    }

    public static p179i7.b valueOf(java.lang.String r1) {
            java.lang.Class<i7.b> r0 = p179i7.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            i7.b r1 = (p179i7.b) r1
            return r1
    }

    public static p179i7.b[] values() {
            i7.b[] r0 = p179i7.b.$VALUES
            java.lang.Object r0 = r0.clone()
            i7.b[] r0 = (p179i7.b[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.widthInPx
            return r0
    }
}
