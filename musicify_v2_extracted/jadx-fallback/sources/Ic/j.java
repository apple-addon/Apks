package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum j extends java.lang.Enum<Ic.j> {
    private static final /* synthetic */ Ic.j[] $VALUES = null;
    public static final Ic.j DISPLAY_P3 = null;
    public static final Ic.j SRGB = null;

    static {
            Ic.j r0 = new Ic.j
            java.lang.String r1 = "SRGB"
            r2 = 0
            r0.<init>(r1, r2)
            Ic.j.SRGB = r0
            Ic.j r1 = new Ic.j
            java.lang.String r2 = "DISPLAY_P3"
            r3 = 1
            r1.<init>(r2, r3)
            Ic.j.DISPLAY_P3 = r1
            Ic.j[] r0 = new Ic.j[]{r0, r1}
            Ic.j.$VALUES = r0
            return
    }

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ic.j valueOf(java.lang.String r1) {
            java.lang.Class<Ic.j> r0 = Ic.j.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ic.j r1 = (Ic.j) r1
            return r1
    }

    public static Ic.j[] values() {
            Ic.j[] r0 = Ic.j.$VALUES
            java.lang.Object r0 = r0.clone()
            Ic.j[] r0 = (Ic.j[]) r0
            return r0
    }
}
