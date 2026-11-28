package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum d extends java.lang.Enum<Oa.d> {
    private static final /* synthetic */ Oa.d[] $VALUES = null;
    public static final Oa.d BY_ARTIST = null;
    public static final Oa.d BY_NEWEST_FIRST = null;
    public static final Oa.d BY_OLDEST_FIRST = null;
    public static final Oa.d BY_PLAYLIST_TYPE = null;
    public static final Oa.d BY_RECENTLY_ADDED = null;
    public static final Oa.d BY_RECENTLY_DOWNLOADED = null;
    public static final Oa.d BY_RECENTLY_PLAYED = null;
    public static final Oa.d BY_RECENTLY_UPDATED = null;
    public static final Oa.d BY_TITLE = null;
    private final int displayStringId;

    static {
            Oa.d r0 = new Oa.d
            r1 = 2132019902(0x7f140abe, float:1.9678152E38)
            java.lang.String r2 = "BY_ARTIST"
            r3 = 0
            r0.<init>(r2, r3, r1)
            Oa.d.BY_ARTIST = r0
            Oa.d r1 = new Oa.d
            r2 = 2132019910(0x7f140ac6, float:1.9678168E38)
            java.lang.String r3 = "BY_TITLE"
            r4 = 1
            r1.<init>(r3, r4, r2)
            Oa.d.BY_TITLE = r1
            Oa.d r2 = new Oa.d
            r3 = 2132019905(0x7f140ac1, float:1.9678158E38)
            java.lang.String r4 = "BY_PLAYLIST_TYPE"
            r5 = 2
            r2.<init>(r4, r5, r3)
            Oa.d.BY_PLAYLIST_TYPE = r2
            Oa.d r3 = new Oa.d
            r4 = 2132019906(0x7f140ac2, float:1.967816E38)
            java.lang.String r5 = "BY_RECENTLY_ADDED"
            r6 = 3
            r3.<init>(r5, r6, r4)
            Oa.d.BY_RECENTLY_ADDED = r3
            Oa.d r4 = new Oa.d
            r5 = 2132019904(0x7f140ac0, float:1.9678156E38)
            java.lang.String r6 = "BY_OLDEST_FIRST"
            r7 = 4
            r4.<init>(r6, r7, r5)
            Oa.d.BY_OLDEST_FIRST = r4
            Oa.d r5 = new Oa.d
            r6 = 2132019903(0x7f140abf, float:1.9678154E38)
            java.lang.String r7 = "BY_NEWEST_FIRST"
            r8 = 5
            r5.<init>(r7, r8, r6)
            Oa.d.BY_NEWEST_FIRST = r5
            Oa.d r6 = new Oa.d
            r7 = 2132019908(0x7f140ac4, float:1.9678164E38)
            java.lang.String r8 = "BY_RECENTLY_PLAYED"
            r9 = 6
            r6.<init>(r8, r9, r7)
            Oa.d.BY_RECENTLY_PLAYED = r6
            Oa.d r7 = new Oa.d
            r8 = 2132019907(0x7f140ac3, float:1.9678162E38)
            java.lang.String r9 = "BY_RECENTLY_DOWNLOADED"
            r10 = 7
            r7.<init>(r9, r10, r8)
            Oa.d.BY_RECENTLY_DOWNLOADED = r7
            Oa.d r8 = new Oa.d
            r9 = 2132019909(0x7f140ac5, float:1.9678166E38)
            java.lang.String r10 = "BY_RECENTLY_UPDATED"
            r11 = 8
            r8.<init>(r10, r11, r9)
            Oa.d.BY_RECENTLY_UPDATED = r8
            Oa.d[] r0 = new Oa.d[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            Oa.d.$VALUES = r0
            return
    }

    public d(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.displayStringId = r3
            return
    }

    public static Oa.d valueOf(java.lang.String r1) {
            java.lang.Class<Oa.d> r0 = Oa.d.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            Oa.d r1 = (Oa.d) r1
            return r1
    }

    public static Oa.d[] values() {
            Oa.d[] r0 = Oa.d.$VALUES
            java.lang.Object r0 = r0.clone()
            Oa.d[] r0 = (Oa.d[]) r0
            return r0
    }

    public final int a() {
            r0 = this;
            int r0 = r0.displayStringId
            return r0
    }

    public final int getPosition() {
            r0 = this;
            int r0 = r0.ordinal()
            int r0 = r0 + 1
            return r0
    }
}
