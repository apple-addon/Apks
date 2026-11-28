package p079db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum k extends java.lang.Enum<p079db.k> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p079db.k[] $VALUES = null;
    public static final p079db.k OWN_USER_PROFILE_UPDATE = null;
    public static final p079db.k USER_PROFILE_MATCH_CHECK = null;

    static {
            db.k r0 = new db.k
            java.lang.String r1 = "OWN_USER_PROFILE_UPDATE"
            r2 = 0
            r0.<init>(r1, r2)
            p079db.k.OWN_USER_PROFILE_UPDATE = r0
            db.k r1 = new db.k
            java.lang.String r2 = "USER_PROFILE_MATCH_CHECK"
            r3 = 1
            r1.<init>(r2, r3)
            p079db.k.USER_PROFILE_MATCH_CHECK = r1
            db.k[] r0 = new p079db.k[]{r0, r1}
            p079db.k.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p079db.k.$ENTRIES = r0
            return
    }

    public k() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public static p079db.k valueOf(java.lang.String r1) {
            java.lang.Class<db.k> r0 = p079db.k.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            db.k r1 = (p079db.k) r1
            return r1
    }

    public static p079db.k[] values() {
            db.k[] r0 = p079db.k.$VALUES
            java.lang.Object r0 = r0.clone()
            db.k[] r0 = (p079db.k[]) r0
            return r0
    }
}
