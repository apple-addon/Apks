package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum b extends java.lang.Enum<Ic.b> {
    private static final /* synthetic */ Ic.b[] $VALUES = null;
    public static final Ic.b DEFAULT = null;
    public static final Ic.b PREFER_ARGB_8888 = null;
    public static final Ic.b PREFER_RGB_565 = null;

    static {
            Ic.b r0 = new Ic.b
            java.lang.String r1 = "PREFER_ARGB_8888"
            r2 = 0
            r0.<init>(r1, r2)
            Ic.b.PREFER_ARGB_8888 = r0
            Ic.b r1 = new Ic.b
            java.lang.String r2 = "PREFER_RGB_565"
            r3 = 1
            r1.<init>(r2, r3)
            Ic.b.PREFER_RGB_565 = r1
            Ic.b[] r1 = new Ic.b[]{r0, r1}
            Ic.b.$VALUES = r1
            Ic.b.DEFAULT = r0
            return
    }

    public b() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ic.b valueOf(java.lang.String r1) {
            java.lang.Class<Ic.b> r0 = Ic.b.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ic.b r1 = (Ic.b) r1
            return r1
    }

    public static Ic.b[] values() {
            Ic.b[] r0 = Ic.b.$VALUES
            java.lang.Object r0 = r0.clone()
            Ic.b[] r0 = (Ic.b[]) r0
            return r0
    }
}
