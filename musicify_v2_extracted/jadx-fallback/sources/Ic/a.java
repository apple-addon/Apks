package Ic;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum a extends java.lang.Enum<Ic.a> {
    private static final /* synthetic */ Ic.a[] $VALUES = null;
    public static final Ic.a DATA_DISK_CACHE = null;
    public static final Ic.a LOCAL = null;
    public static final Ic.a MEMORY_CACHE = null;
    public static final Ic.a REMOTE = null;
    public static final Ic.a RESOURCE_DISK_CACHE = null;

    static {
            Ic.a r0 = new Ic.a
            java.lang.String r1 = "LOCAL"
            r2 = 0
            r0.<init>(r1, r2)
            Ic.a.LOCAL = r0
            Ic.a r1 = new Ic.a
            java.lang.String r2 = "REMOTE"
            r3 = 1
            r1.<init>(r2, r3)
            Ic.a.REMOTE = r1
            Ic.a r2 = new Ic.a
            java.lang.String r3 = "DATA_DISK_CACHE"
            r4 = 2
            r2.<init>(r3, r4)
            Ic.a.DATA_DISK_CACHE = r2
            Ic.a r3 = new Ic.a
            java.lang.String r4 = "RESOURCE_DISK_CACHE"
            r5 = 3
            r3.<init>(r4, r5)
            Ic.a.RESOURCE_DISK_CACHE = r3
            Ic.a r4 = new Ic.a
            java.lang.String r5 = "MEMORY_CACHE"
            r6 = 4
            r4.<init>(r5, r6)
            Ic.a.MEMORY_CACHE = r4
            Ic.a[] r0 = new Ic.a[]{r0, r1, r2, r3, r4}
            Ic.a.$VALUES = r0
            return
    }

    public a() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ic.a valueOf(java.lang.String r1) {
            java.lang.Class<Ic.a> r0 = Ic.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ic.a r1 = (Ic.a) r1
            return r1
    }

    public static Ic.a[] values() {
            Ic.a[] r0 = Ic.a.$VALUES
            java.lang.Object r0 = r0.clone()
            Ic.a[] r0 = (Ic.a[]) r0
            return r0
    }
}
