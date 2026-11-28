package p220k7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum c extends java.lang.Enum<p220k7.c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p220k7.c[] $VALUES = null;
    public static final p220k7.c BUTTON = null;
    public static final p220k7.c CONTEXTUAL_MENU_ITEM = null;

    static {
            k7.c r0 = new k7.c
            java.lang.String r1 = "BUTTON"
            r2 = 0
            r0.<init>(r1, r2)
            p220k7.c.BUTTON = r0
            k7.c r1 = new k7.c
            java.lang.String r2 = "CONTEXTUAL_MENU_ITEM"
            r3 = 1
            r1.<init>(r2, r3)
            p220k7.c.CONTEXTUAL_MENU_ITEM = r1
            k7.c[] r0 = new p220k7.c[]{r0, r1}
            p220k7.c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p220k7.c.$ENTRIES = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p220k7.c valueOf(java.lang.String r1) {
            java.lang.Class<k7.c> r0 = p220k7.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            k7.c r1 = (p220k7.c) r1
            return r1
    }

    public static p220k7.c[] values() {
            k7.c[] r0 = p220k7.c.$VALUES
            java.lang.Object r0 = r0.clone()
            k7.c[] r0 = (p220k7.c[]) r0
            return r0
    }
}
