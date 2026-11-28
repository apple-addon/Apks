package Ta;

/* JADX INFO: renamed from: Ta.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum EnumC2378c extends java.lang.Enum<Ta.EnumC2378c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ Ta.EnumC2378c[] $VALUES = null;
    public static final Ta.EnumC2378c RUNNING = null;
    public static final Ta.EnumC2378c STOPPED = null;

    static {
            Ta.c r0 = new Ta.c
            java.lang.String r1 = "RUNNING"
            r2 = 0
            r0.<init>(r1, r2)
            Ta.EnumC2378c.RUNNING = r0
            Ta.c r1 = new Ta.c
            java.lang.String r2 = "STOPPED"
            r3 = 1
            r1.<init>(r2, r3)
            Ta.EnumC2378c.STOPPED = r1
            Ta.c[] r0 = new Ta.EnumC2378c[]{r0, r1}
            Ta.EnumC2378c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            Ta.EnumC2378c.$ENTRIES = r0
            return
    }

    public EnumC2378c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static Ta.EnumC2378c valueOf(java.lang.String r1) {
            java.lang.Class<Ta.c> r0 = Ta.EnumC2378c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Ta.c r1 = (Ta.EnumC2378c) r1
            return r1
    }

    public static Ta.EnumC2378c[] values() {
            Ta.c[] r0 = Ta.EnumC2378c.$VALUES
            java.lang.Object r0 = r0.clone()
            Ta.c[] r0 = (Ta.EnumC2378c[]) r0
            return r0
    }
}
