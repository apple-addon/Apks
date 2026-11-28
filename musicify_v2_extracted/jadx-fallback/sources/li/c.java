package li;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum c extends java.lang.Enum<li.c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ li.c[] $VALUES = null;
    public static final li.c BOTTOM_UP = null;
    public static final li.c TOP_DOWN = null;

    static {
            li.c r0 = new li.c
            java.lang.String r1 = "TOP_DOWN"
            r2 = 0
            r0.<init>(r1, r2)
            li.c.TOP_DOWN = r0
            li.c r1 = new li.c
            java.lang.String r2 = "BOTTOM_UP"
            r3 = 1
            r1.<init>(r2, r3)
            li.c.BOTTOM_UP = r1
            li.c[] r0 = new li.c[]{r0, r1}
            li.c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            li.c.$ENTRIES = r0
            return
    }

    public c() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static li.c valueOf(java.lang.String r1) {
            java.lang.Class<li.c> r0 = li.c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            li.c r1 = (li.c) r1
            return r1
    }

    public static li.c[] values() {
            li.c[] r0 = li.c.$VALUES
            java.lang.Object r0 = r0.clone()
            li.c[] r0 = (li.c[]) r0
            return r0
    }
}
