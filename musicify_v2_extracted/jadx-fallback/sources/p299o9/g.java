package p299o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum g extends java.lang.Enum<p299o9.g> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p299o9.g[] $VALUES = null;
    public static final p299o9.g DOWNLOAD = null;
    public static final p299o9.g PLAYBACK = null;

    static {
            o9.g r0 = new o9.g
            java.lang.String r1 = "PLAYBACK"
            r2 = 0
            r0.<init>(r1, r2)
            p299o9.g.PLAYBACK = r0
            o9.g r1 = new o9.g
            java.lang.String r2 = "DOWNLOAD"
            r3 = 1
            r1.<init>(r2, r3)
            p299o9.g.DOWNLOAD = r1
            o9.g[] r0 = new p299o9.g[]{r0, r1}
            p299o9.g.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p299o9.g.$ENTRIES = r0
            return
    }

    public g() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p299o9.g valueOf(java.lang.String r1) {
            java.lang.Class<o9.g> r0 = p299o9.g.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            o9.g r1 = (p299o9.g) r1
            return r1
    }

    public static p299o9.g[] values() {
            o9.g[] r0 = p299o9.g.$VALUES
            java.lang.Object r0 = r0.clone()
            o9.g[] r0 = (p299o9.g[]) r0
            return r0
    }
}
