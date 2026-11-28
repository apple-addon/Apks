package p013ab;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum e extends java.lang.Enum<p013ab.e> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p013ab.e[] $VALUES = null;
    public static final p013ab.e follow = null;
    public static final p013ab.e invite = null;
    public static final p013ab.e removeFollowRequest = null;
    public static final p013ab.e unblock = null;
    public static final p013ab.e unfollow = null;

    static {
            ab.e r0 = new ab.e
            java.lang.String r1 = "follow"
            r2 = 0
            r0.<init>(r1, r2)
            p013ab.e.follow = r0
            ab.e r1 = new ab.e
            java.lang.String r2 = "unfollow"
            r3 = 1
            r1.<init>(r2, r3)
            p013ab.e.unfollow = r1
            ab.e r2 = new ab.e
            java.lang.String r3 = "removeFollowRequest"
            r4 = 2
            r2.<init>(r3, r4)
            p013ab.e.removeFollowRequest = r2
            ab.e r3 = new ab.e
            java.lang.String r4 = "unblock"
            r5 = 3
            r3.<init>(r4, r5)
            p013ab.e.unblock = r3
            ab.e r4 = new ab.e
            java.lang.String r5 = "invite"
            r6 = 4
            r4.<init>(r5, r6)
            p013ab.e.invite = r4
            ab.e[] r0 = new p013ab.e[]{r0, r1, r2, r3, r4}
            p013ab.e.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p013ab.e.$ENTRIES = r0
            return
    }

    public e() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p013ab.e valueOf(java.lang.String r1) {
            java.lang.Class<ab.e> r0 = p013ab.e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            ab.e r1 = (p013ab.e) r1
            return r1
    }

    public static p013ab.e[] values() {
            ab.e[] r0 = p013ab.e.$VALUES
            java.lang.Object r0 = r0.clone()
            ab.e[] r0 = (p013ab.e[]) r0
            return r0
    }
}
