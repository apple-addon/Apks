package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final enum m extends java.lang.Enum<p248lh.m> {
    private static final /* synthetic */ p248lh.m[] $VALUES = null;
    public static final p248lh.m Async = null;
    public static final p248lh.m BackgroundThread = null;
    public static final p248lh.m MainThread = null;
    public static final p248lh.m PostThread = null;

    static {
            lh.m r0 = new lh.m
            java.lang.String r1 = "PostThread"
            r2 = 0
            r0.<init>(r1, r2)
            p248lh.m.PostThread = r0
            lh.m r1 = new lh.m
            java.lang.String r2 = "MainThread"
            r3 = 1
            r1.<init>(r2, r3)
            p248lh.m.MainThread = r1
            lh.m r2 = new lh.m
            java.lang.String r3 = "BackgroundThread"
            r4 = 2
            r2.<init>(r3, r4)
            p248lh.m.BackgroundThread = r2
            lh.m r3 = new lh.m
            java.lang.String r4 = "Async"
            r5 = 3
            r3.<init>(r4, r5)
            p248lh.m.Async = r3
            lh.m[] r0 = new p248lh.m[]{r0, r1, r2, r3}
            p248lh.m.$VALUES = r0
            return
    }

    public m() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p248lh.m valueOf(java.lang.String r1) {
            java.lang.Class<lh.m> r0 = p248lh.m.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            lh.m r1 = (p248lh.m) r1
            return r1
    }

    public static p248lh.m[] values() {
            lh.m[] r0 = p248lh.m.$VALUES
            java.lang.Object r0 = r0.clone()
            lh.m[] r0 = (p248lh.m[]) r0
            return r0
    }
}
