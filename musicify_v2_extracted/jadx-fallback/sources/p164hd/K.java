package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum K extends java.lang.Enum<p164hd.K> {
    private static final /* synthetic */ p164hd.K[] $VALUES = null;
    public static final p164hd.K ALL = null;
    public static final p164hd.K CREATOR = null;
    public static final p164hd.K FIELD = null;
    public static final p164hd.K GETTER = null;
    public static final p164hd.K IS_GETTER = null;
    public static final p164hd.K NONE = null;
    public static final p164hd.K SETTER = null;

    static {
            hd.K r0 = new hd.K
            java.lang.String r1 = "GETTER"
            r2 = 0
            r0.<init>(r1, r2)
            p164hd.K.GETTER = r0
            hd.K r1 = new hd.K
            java.lang.String r2 = "SETTER"
            r3 = 1
            r1.<init>(r2, r3)
            p164hd.K.SETTER = r1
            hd.K r2 = new hd.K
            java.lang.String r3 = "CREATOR"
            r4 = 2
            r2.<init>(r3, r4)
            p164hd.K.CREATOR = r2
            hd.K r3 = new hd.K
            java.lang.String r4 = "FIELD"
            r5 = 3
            r3.<init>(r4, r5)
            p164hd.K.FIELD = r3
            hd.K r4 = new hd.K
            java.lang.String r5 = "IS_GETTER"
            r6 = 4
            r4.<init>(r5, r6)
            p164hd.K.IS_GETTER = r4
            hd.K r5 = new hd.K
            java.lang.String r6 = "NONE"
            r7 = 5
            r5.<init>(r6, r7)
            p164hd.K.NONE = r5
            hd.K r6 = new hd.K
            java.lang.String r7 = "ALL"
            r8 = 6
            r6.<init>(r7, r8)
            p164hd.K.ALL = r6
            hd.K[] r0 = new p164hd.K[]{r0, r1, r2, r3, r4, r5, r6}
            p164hd.K.$VALUES = r0
            return
    }

    public K() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p164hd.K valueOf(java.lang.String r1) {
            java.lang.Class<hd.K> r0 = p164hd.K.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            hd.K r1 = (p164hd.K) r1
            return r1
    }

    public static p164hd.K[] values() {
            hd.K[] r0 = p164hd.K.$VALUES
            java.lang.Object r0 = r0.clone()
            hd.K[] r0 = (p164hd.K[]) r0
            return r0
    }
}
