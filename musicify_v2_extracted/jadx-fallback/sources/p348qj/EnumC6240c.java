package p348qj;

/* JADX INFO: renamed from: qj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum EnumC6240c extends java.lang.Enum<p348qj.EnumC6240c> {
    private static final /* synthetic */ p348qj.EnumC6240c[] $VALUES = null;
    public static final p348qj.EnumC6240c FUNCTION = null;
    public static final p348qj.EnumC6240c PROPERTY = null;
    public static final p348qj.EnumC6240c PROPERTY_GETTER = null;
    public static final p348qj.EnumC6240c PROPERTY_SETTER = null;

    static {
            qj.c r0 = new qj.c
            java.lang.String r1 = "FUNCTION"
            r2 = 0
            r0.<init>(r1, r2)
            p348qj.EnumC6240c.FUNCTION = r0
            qj.c r1 = new qj.c
            java.lang.String r2 = "PROPERTY"
            r3 = 1
            r1.<init>(r2, r3)
            p348qj.EnumC6240c.PROPERTY = r1
            qj.c r2 = new qj.c
            java.lang.String r3 = "PROPERTY_GETTER"
            r4 = 2
            r2.<init>(r3, r4)
            p348qj.EnumC6240c.PROPERTY_GETTER = r2
            qj.c r3 = new qj.c
            java.lang.String r4 = "PROPERTY_SETTER"
            r5 = 3
            r3.<init>(r4, r5)
            p348qj.EnumC6240c.PROPERTY_SETTER = r3
            qj.c[] r0 = new p348qj.EnumC6240c[]{r0, r1, r2, r3}
            p348qj.EnumC6240c.$VALUES = r0
            return
    }

    public EnumC6240c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p348qj.EnumC6240c valueOf(java.lang.String r1) {
            java.lang.Class<qj.c> r0 = p348qj.EnumC6240c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            qj.c r1 = (p348qj.EnumC6240c) r1
            return r1
    }

    public static p348qj.EnumC6240c[] values() {
            qj.c[] r0 = p348qj.EnumC6240c.$VALUES
            java.lang.Object r0 = r0.clone()
            qj.c[] r0 = (p348qj.EnumC6240c[]) r0
            return r0
    }
}
