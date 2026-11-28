package p240l8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum a extends java.lang.Enum<p240l8.a> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ p240l8.a[] $VALUES = null;
    public static final p240l8.a CONCERN_TYPE_CREDITS = null;
    public static final p240l8.a CONCERN_TYPE_CREDIT_ARTIST = null;
    public static final p240l8.a CONCERN_TYPE_LYRICS = null;
    public static final p240l8.a CONCERN_TYPE_PLAYLIST_EDIT = null;
    public static final p240l8.a CONCERN_TYPE_PROFILE = null;
    public static final p240l8.a CONCERN_TYPE_QUERY_CONTEXT = null;
    public static final p240l8.a CONCERN_TYPE_SHARED_PLAYLIST = null;
    private final java.lang.String concernActionItemType;
    private final java.lang.String freeFormTextId;

    static {
            l8.a r0 = new l8.a
            java.lang.String r1 = "CONCERN_TYPE_SHARED_PLAYLIST"
            r2 = 0
            java.lang.String r3 = "PUBLIC_PLAYLIST"
            java.lang.String r4 = "CONCERN_NOT_LISTED"
            r0.<init>(r1, r2, r3, r4)
            p240l8.a.CONCERN_TYPE_SHARED_PLAYLIST = r0
            l8.a r1 = new l8.a
            java.lang.String r2 = "SOCIAL_PROFILE"
            java.lang.String r3 = "CONCERN_TYPE_PROFILE"
            r5 = 1
            r1.<init>(r3, r5, r2, r4)
            p240l8.a.CONCERN_TYPE_PROFILE = r1
            l8.a r2 = new l8.a
            java.lang.String r3 = "CONCERN_TYPE_LYRICS"
            r5 = 2
            java.lang.String r6 = "LYRICS"
            java.lang.String r7 = "LYRICS_NOT_LISTED"
            r2.<init>(r3, r5, r6, r7)
            p240l8.a.CONCERN_TYPE_LYRICS = r2
            l8.a r3 = new l8.a
            java.lang.String r5 = "CREDITS"
            java.lang.String r6 = "CONCERN_TYPE_CREDITS"
            r7 = 3
            r3.<init>(r6, r7, r5, r4)
            p240l8.a.CONCERN_TYPE_CREDITS = r3
            r5 = r4
            l8.a r4 = new l8.a
            java.lang.String r6 = "CREDIT_ARTISTS"
            java.lang.String r7 = "CONCERN_TYPE_CREDIT_ARTIST"
            r8 = 4
            r4.<init>(r7, r8, r6, r5)
            p240l8.a.CONCERN_TYPE_CREDIT_ARTIST = r4
            r6 = r5
            l8.a r5 = new l8.a
            java.lang.String r7 = "QUERY_CONTEXT"
            java.lang.String r8 = "CONCERN_TYPE_QUERY_CONTEXT"
            r9 = 5
            r5.<init>(r8, r9, r7, r6)
            p240l8.a.CONCERN_TYPE_QUERY_CONTEXT = r5
            r7 = r6
            l8.a r6 = new l8.a
            java.lang.String r8 = "PLAYLIST-EDIT"
            java.lang.String r9 = "CONCERN_TYPE_PLAYLIST_EDIT"
            r10 = 6
            r6.<init>(r9, r10, r8, r7)
            p240l8.a.CONCERN_TYPE_PLAYLIST_EDIT = r6
            l8.a[] r0 = new p240l8.a[]{r0, r1, r2, r3, r4, r5, r6}
            p240l8.a.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            p240l8.a.$ENTRIES = r0
            return
    }

    public a(java.lang.String r1, int r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.concernActionItemType = r3
            r0.freeFormTextId = r4
            return
    }

    public static p240l8.a valueOf(java.lang.String r1) {
            java.lang.Class<l8.a> r0 = p240l8.a.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            l8.a r1 = (p240l8.a) r1
            return r1
    }

    public static p240l8.a[] values() {
            l8.a[] r0 = p240l8.a.$VALUES
            java.lang.Object r0 = r0.clone()
            l8.a[] r0 = (p240l8.a[]) r0
            return r0
    }

    public final java.lang.String a() {
            r0 = this;
            java.lang.String r0 = r0.concernActionItemType
            return r0
    }
}
