package p164hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final enum J extends java.lang.Enum<p164hd.J> {
    private static final /* synthetic */ p164hd.J[] $VALUES = null;
    public static final p164hd.J DEFAULT = null;
    public static final p164hd.J FALSE = null;
    public static final p164hd.J TRUE = null;

    static {
            hd.J r0 = new hd.J
            java.lang.String r1 = "TRUE"
            r2 = 0
            r0.<init>(r1, r2)
            p164hd.J.TRUE = r0
            hd.J r1 = new hd.J
            java.lang.String r2 = "FALSE"
            r3 = 1
            r1.<init>(r2, r3)
            p164hd.J.FALSE = r1
            hd.J r2 = new hd.J
            java.lang.String r3 = "DEFAULT"
            r4 = 2
            r2.<init>(r3, r4)
            p164hd.J.DEFAULT = r2
            hd.J[] r0 = new p164hd.J[]{r0, r1, r2}
            p164hd.J.$VALUES = r0
            return
    }

    public J() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p164hd.J valueOf(java.lang.String r1) {
            java.lang.Class<hd.J> r0 = p164hd.J.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            hd.J r1 = (p164hd.J) r1
            return r1
    }

    public static p164hd.J[] values() {
            hd.J[] r0 = p164hd.J.$VALUES
            java.lang.Object r0 = r0.clone()
            hd.J[] r0 = (p164hd.J[]) r0
            return r0
    }
}
