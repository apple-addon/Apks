package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum c extends java.lang.Enum<Ic.c> {
    private static final /* synthetic */ Ic.c[] $VALUES = null;
    public static final Ic.c NONE = null;
    public static final Ic.c SOURCE = null;
    public static final Ic.c TRANSFORMED = null;

    static {
            Ic.c r0 = new Ic.c
            java.lang.String r1 = "SOURCE"
            r2 = 0
            r0.<init>(r1, r2)
            Ic.c.SOURCE = r0
            Ic.c r1 = new Ic.c
            java.lang.String r2 = "TRANSFORMED"
            r3 = 1
            r1.<init>(r2, r3)
            Ic.c.TRANSFORMED = r1
            Ic.c r2 = new Ic.c
            java.lang.String r3 = "NONE"
            r4 = 2
            r2.<init>(r3, r4)
            Ic.c.NONE = r2
            Ic.c[] r0 = new Ic.c[]{r0, r1, r2}
            Ic.c.$VALUES = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ic.c valueOf(java.lang.String r1) {
            java.lang.Class<Ic.c> r0 = Ic.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ic.c r1 = (Ic.c) r1
            return r1
    }

    public static Ic.c[] values() {
            Ic.c[] r0 = Ic.c.$VALUES
            java.lang.Object r0 = r0.clone()
            Ic.c[] r0 = (Ic.c[]) r0
            return r0
    }
}
