package com.apple.android.music.library.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p044bk.h
public final enum LibrarySections extends java.lang.Enum<com.apple.android.music.library.model.LibrarySections> {
    private static final /* synthetic */ com.apple.android.music.library.model.LibrarySections[] $VALUES = null;
    public static final com.apple.android.music.library.model.LibrarySections ALBUMS = null;
    public static final com.apple.android.music.library.model.LibrarySections ARTISTS = null;
    public static final com.apple.android.music.library.model.LibrarySections COMPILATIONS = null;
    public static final com.apple.android.music.library.model.LibrarySections COMPOSERS = null;
    public static final com.apple.android.music.library.model.LibrarySections CURRENTLY_DOWNLOADING = null;
    public static final com.apple.android.music.library.model.LibrarySections DOWNLOADED = null;
    public static final com.apple.android.music.library.model.LibrarySections GENRES = null;
    public static final com.apple.android.music.library.model.LibrarySections MADEFORYOU = null;
    public static final java.lang.String MADE_FOR_YOU_TARGET_ID = "MadeForYou";
    public static final com.apple.android.music.library.model.LibrarySections MUSICVIDEOS = null;
    public static final com.apple.android.music.library.model.LibrarySections PINS = null;
    public static final com.apple.android.music.library.model.LibrarySections PLAYLISTS = null;
    public static final com.apple.android.music.library.model.LibrarySections RECENTLY_ADDED = null;
    public static final com.apple.android.music.library.model.LibrarySections SHOWS = null;
    public static final com.apple.android.music.library.model.LibrarySections SONGS = null;
    private final int iconResource;
    private boolean isEnabled;
    private final java.util.concurrent.atomic.AtomicBoolean isHidden;
    private final java.lang.String playActivityFeatureName;
    private final int position;
    private final int titleResourceId;

    private static /* synthetic */ com.apple.android.music.library.model.LibrarySections[] $values() {
            com.apple.android.music.library.model.LibrarySections r0 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            com.apple.android.music.library.model.LibrarySections r3 = com.apple.android.music.library.model.LibrarySections.SONGS
            com.apple.android.music.library.model.LibrarySections r4 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            com.apple.android.music.library.model.LibrarySections r5 = com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS
            com.apple.android.music.library.model.LibrarySections r6 = com.apple.android.music.library.model.LibrarySections.GENRES
            com.apple.android.music.library.model.LibrarySections r7 = com.apple.android.music.library.model.LibrarySections.COMPILATIONS
            com.apple.android.music.library.model.LibrarySections r8 = com.apple.android.music.library.model.LibrarySections.COMPOSERS
            com.apple.android.music.library.model.LibrarySections r9 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            com.apple.android.music.library.model.LibrarySections r10 = com.apple.android.music.library.model.LibrarySections.SHOWS
            com.apple.android.music.library.model.LibrarySections r11 = com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED
            com.apple.android.music.library.model.LibrarySections r12 = com.apple.android.music.library.model.LibrarySections.PINS
            com.apple.android.music.library.model.LibrarySections r13 = com.apple.android.music.library.model.LibrarySections.CURRENTLY_DOWNLOADING
            com.apple.android.music.library.model.LibrarySections[] r0 = new com.apple.android.music.library.model.LibrarySections[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
            return r0
    }

    static {
            com.apple.android.music.library.model.LibrarySections r0 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r5 = "playlists"
            r6 = 2131232058(0x7f08053a, float:1.8080215E38)
            java.lang.String r1 = "PLAYLISTS"
            r2 = 0
            r3 = 2132019212(0x7f14080c, float:1.9676753E38)
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.library.model.LibrarySections.PLAYLISTS = r0
            com.apple.android.music.library.model.LibrarySections r1 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r6 = "artists"
            r7 = 2131232051(0x7f080533, float:1.80802E38)
            java.lang.String r2 = "ARTISTS"
            r3 = 1
            r4 = 2132017679(0x7f14020f, float:1.9673643E38)
            r5 = 1
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.library.model.LibrarySections.ARTISTS = r1
            com.apple.android.music.library.model.LibrarySections r2 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r7 = "albums"
            r8 = 2131232050(0x7f080532, float:1.8080198E38)
            java.lang.String r3 = "ALBUMS"
            r4 = 2
            r5 = 2132017549(0x7f14018d, float:1.967338E38)
            r6 = 2
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.library.model.LibrarySections.ALBUMS = r2
            com.apple.android.music.library.model.LibrarySections r3 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r8 = "songs"
            r9 = 2131232060(0x7f08053c, float:1.8080219E38)
            java.lang.String r4 = "SONGS"
            r5 = 3
            r6 = 2132019892(0x7f140ab4, float:1.9678132E38)
            r7 = 3
            r3.<init>(r4, r5, r6, r7, r8, r9)
            com.apple.android.music.library.model.LibrarySections.SONGS = r3
            com.apple.android.music.library.model.LibrarySections r4 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r9 = "made_for_you"
            r10 = 2131232056(0x7f080538, float:1.808021E38)
            java.lang.String r5 = "MADEFORYOU"
            r6 = 4
            r7 = 2132018858(0x7f1406aa, float:1.9676035E38)
            r8 = 4
            r4.<init>(r5, r6, r7, r8, r9, r10)
            com.apple.android.music.library.model.LibrarySections.MADEFORYOU = r4
            com.apple.android.music.library.model.LibrarySections r5 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r10 = "music_videos"
            r11 = 2131232057(0x7f080539, float:1.8080213E38)
            java.lang.String r6 = "MUSICVIDEOS"
            r7 = 5
            r8 = 2132019972(0x7f140b04, float:1.9678294E38)
            r9 = 5
            r5.<init>(r6, r7, r8, r9, r10, r11)
            com.apple.android.music.library.model.LibrarySections.MUSICVIDEOS = r5
            com.apple.android.music.library.model.LibrarySections r6 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r11 = "genres"
            r12 = 2131232055(0x7f080537, float:1.8080208E38)
            java.lang.String r7 = "GENRES"
            r8 = 6
            r9 = 2132018573(0x7f14058d, float:1.9675456E38)
            r10 = 6
            r6.<init>(r7, r8, r9, r10, r11, r12)
            com.apple.android.music.library.model.LibrarySections.GENRES = r6
            com.apple.android.music.library.model.LibrarySections r7 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r12 = "compilations"
            r13 = 2131232052(0x7f080534, float:1.8080202E38)
            java.lang.String r8 = "COMPILATIONS"
            r9 = 7
            r10 = 2132018003(0x7f140353, float:1.96743E38)
            r11 = 7
            r7.<init>(r8, r9, r10, r11, r12, r13)
            com.apple.android.music.library.model.LibrarySections.COMPILATIONS = r7
            com.apple.android.music.library.model.LibrarySections r0 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r5 = "composers"
            r6 = 2131232053(0x7f080535, float:1.8080204E38)
            java.lang.String r1 = "COMPOSERS"
            r2 = 8
            r3 = 2132018026(0x7f14036a, float:1.9674347E38)
            r4 = 8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.apple.android.music.library.model.LibrarySections.COMPOSERS = r0
            com.apple.android.music.library.model.LibrarySections r1 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r6 = "downloaded_music"
            r7 = 2131232054(0x7f080536, float:1.8080206E38)
            java.lang.String r2 = "DOWNLOADED"
            r3 = 9
            r4 = 2132018311(0x7f140487, float:1.9674925E38)
            r5 = 9
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.library.model.LibrarySections.DOWNLOADED = r1
            com.apple.android.music.library.model.LibrarySections r2 = new com.apple.android.music.library.model.LibrarySections
            java.lang.String r7 = "tv_and_movies"
            r8 = 2131232061(0x7f08053d, float:1.808022E38)
            java.lang.String r3 = "SHOWS"
            r4 = 10
            r5 = 2132019720(0x7f140a08, float:1.9677783E38)
            r6 = 10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.library.model.LibrarySections.SHOWS = r2
            com.apple.android.music.library.model.LibrarySections r3 = new com.apple.android.music.library.model.LibrarySections
            r9 = 2131232059(0x7f08053b, float:1.8080217E38)
            r10 = 1
            java.lang.String r4 = "RECENTLY_ADDED"
            r5 = 11
            r6 = 2132019297(0x7f140861, float:1.9676925E38)
            r7 = 11
            java.lang.String r8 = "recently_added"
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED = r3
            com.apple.android.music.library.model.LibrarySections r4 = new com.apple.android.music.library.model.LibrarySections
            r10 = 2131231544(0x7f080338, float:1.8079172E38)
            r11 = 1
            java.lang.String r5 = "PINS"
            r6 = 12
            r7 = 2132019141(0x7f1407c5, float:1.9676609E38)
            r8 = 12
            java.lang.String r9 = "pins"
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            com.apple.android.music.library.model.LibrarySections.PINS = r4
            com.apple.android.music.library.model.LibrarySections r5 = new com.apple.android.music.library.model.LibrarySections
            r11 = 2131232054(0x7f080536, float:1.8080206E38)
            r12 = 1
            java.lang.String r6 = "CURRENTLY_DOWNLOADING"
            r7 = 13
            r8 = 2132018313(0x7f140489, float:1.967493E38)
            r9 = 13
            java.lang.String r10 = "currently_downloading"
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.apple.android.music.library.model.LibrarySections.CURRENTLY_DOWNLOADING = r5
            com.apple.android.music.library.model.LibrarySections[] r0 = $values()
            com.apple.android.music.library.model.LibrarySections.$VALUES = r0
            return
    }

    private LibrarySections(java.lang.String r1, int r2, int r3, int r4, java.lang.String r5, int r6) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 1
            r0.isEnabled = r1
            java.util.concurrent.atomic.AtomicBoolean r1 = new java.util.concurrent.atomic.AtomicBoolean
            r2 = 0
            r1.<init>(r2)
            r0.isHidden = r1
            r0.titleResourceId = r3
            r0.position = r4
            r0.playActivityFeatureName = r5
            r0.iconResource = r6
            return
    }

    private LibrarySections(java.lang.String r1, int r2, int r3, int r4, java.lang.String r5, int r6, boolean r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.setHidden(r7)
            return
    }

    public static java.util.Set<com.apple.android.music.library.model.LibrarySections> getDefaultEnabledSections(boolean r2) {
            java.util.HashSet r0 = new java.util.HashSet
            r1 = 10
            r0.<init>(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PINS
            r0.add(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            r0.add(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ARTISTS
            r0.add(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.ALBUMS
            r0.add(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.SONGS
            r0.add(r1)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.MADEFORYOU
            r0.add(r1)
            if (r2 != 0) goto L2c
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.DOWNLOADED
            r0.add(r2)
        L2c:
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.SHOWS
            r0.add(r2)
            com.apple.android.music.library.model.LibrarySections r2 = com.apple.android.music.library.model.LibrarySections.RECENTLY_ADDED
            r0.add(r2)
            return r0
    }

    public static com.apple.android.music.library.model.LibrarySections getItemAtPosition(int r5) {
            com.apple.android.music.library.model.LibrarySections[] r0 = values()
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L14
            r3 = r0[r2]
            int r4 = r3.getPosition()
            if (r4 != r5) goto L11
            return r3
        L11:
            int r2 = r2 + 1
            goto L6
        L14:
            r5 = 0
            return r5
    }

    public static com.apple.android.music.library.model.LibrarySections valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.library.model.LibrarySections> r0 = com.apple.android.music.library.model.LibrarySections.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.library.model.LibrarySections r1 = (com.apple.android.music.library.model.LibrarySections) r1
            return r1
    }

    public static com.apple.android.music.library.model.LibrarySections[] values() {
            com.apple.android.music.library.model.LibrarySections[] r0 = com.apple.android.music.library.model.LibrarySections.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.library.model.LibrarySections[] r0 = (com.apple.android.music.library.model.LibrarySections[]) r0
            return r0
    }

    public int getIconResource() {
            r0 = this;
            int r0 = r0.iconResource
            return r0
    }

    public java.lang.String getPlayActivityFeatureName() {
            r0 = this;
            java.lang.String r0 = r0.playActivityFeatureName
            return r0
    }

    public int getPosition() {
            r0 = this;
            int r0 = r0.position
            return r0
    }

    public int getTitleResourceId() {
            r0 = this;
            int r0 = r0.titleResourceId
            return r0
    }

    public boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.isEnabled
            return r0
    }

    public boolean isHidden() {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isHidden
            boolean r0 = r0.get()
            return r0
    }

    public void setEnabled(boolean r1) {
            r0 = this;
            r0.isEnabled = r1
            return
    }

    public void setHidden(boolean r1) {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.isHidden
            r0.set(r1)
            return
    }
}
