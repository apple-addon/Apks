package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<J6.f.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ J6.f.a[] $VALUES = null;
        public static final J6.f.a.C0076a Companion = null;
        public static final J6.f.a PLAYLIST_ARTWORK_URL = null;
        public static final J6.f.a PLAYLIST_COVER_ARTWORK_RECIPE = null;
        public static final J6.f.a PLAYLIST_DESCRIPTION = null;
        public static final J6.f.a PLAYLIST_INTELLIGENCE_SESSION_ID = null;
        public static final J6.f.a PLAYLIST_NAME = null;
        private static final J6.f.a[] allValues = null;
        private final int type;

        /* JADX INFO: renamed from: J6.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0076a {
        }

        static {
                J6.f$a r0 = new J6.f$a
                java.lang.String r1 = "PLAYLIST_NAME"
                r2 = 0
                r0.<init>(r1, r2, r2)
                J6.f.a.PLAYLIST_NAME = r0
                J6.f$a r1 = new J6.f$a
                java.lang.String r2 = "PLAYLIST_DESCRIPTION"
                r3 = 1
                r1.<init>(r2, r3, r3)
                J6.f.a.PLAYLIST_DESCRIPTION = r1
                J6.f$a r2 = new J6.f$a
                java.lang.String r3 = "PLAYLIST_ARTWORK_URL"
                r4 = 2
                r2.<init>(r3, r4, r4)
                J6.f.a.PLAYLIST_ARTWORK_URL = r2
                J6.f$a r3 = new J6.f$a
                java.lang.String r4 = "PLAYLIST_COVER_ARTWORK_RECIPE"
                r5 = 3
                r3.<init>(r4, r5, r5)
                J6.f.a.PLAYLIST_COVER_ARTWORK_RECIPE = r3
                J6.f$a r4 = new J6.f$a
                java.lang.String r5 = "PLAYLIST_INTELLIGENCE_SESSION_ID"
                r6 = 4
                r4.<init>(r5, r6, r6)
                J6.f.a.PLAYLIST_INTELLIGENCE_SESSION_ID = r4
                J6.f$a[] r0 = new J6.f.a[]{r0, r1, r2, r3, r4}
                J6.f.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                J6.f.a.$ENTRIES = r0
                J6.f$a$a r0 = new J6.f$a$a
                r0.<init>()
                J6.f.a.Companion = r0
                J6.f$a[] r0 = values()
                J6.f.a.allValues = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static J6.f.a valueOf(java.lang.String r1) {
                java.lang.Class<J6.f$a> r0 = J6.f.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                J6.f$a r1 = (J6.f.a) r1
                return r1
        }

        public static J6.f.a[] values() {
                J6.f$a[] r0 = J6.f.a.$VALUES
                java.lang.Object r0 = r0.clone()
                J6.f$a[] r0 = (J6.f.a[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<J6.f.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ J6.f.b[] $VALUES = null;
        public static final J6.f.b CREATE_PLIST_SESSION = null;
        public static final J6.f.b.a Companion = null;
        public static final J6.f.b EDIT_PLIST_SESSION = null;
        private static final J6.f.b[] allValues = null;
        private final int type;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
        }

        static {
                J6.f$b r0 = new J6.f$b
                java.lang.String r1 = "CREATE_PLIST_SESSION"
                r2 = 0
                r0.<init>(r1, r2, r2)
                J6.f.b.CREATE_PLIST_SESSION = r0
                J6.f$b r1 = new J6.f$b
                java.lang.String r2 = "EDIT_PLIST_SESSION"
                r3 = 1
                r1.<init>(r2, r3, r3)
                J6.f.b.EDIT_PLIST_SESSION = r1
                J6.f$b[] r0 = new J6.f.b[]{r0, r1}
                J6.f.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                J6.f.b.$ENTRIES = r0
                J6.f$b$a r0 = new J6.f$b$a
                r0.<init>()
                J6.f.b.Companion = r0
                J6.f$b[] r0 = values()
                J6.f.b.allValues = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static final /* synthetic */ J6.f.b[] a() {
                J6.f$b[] r0 = J6.f.b.allValues
                return r0
        }

        public static J6.f.b valueOf(java.lang.String r1) {
                java.lang.Class<J6.f$b> r0 = J6.f.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                J6.f$b r1 = (J6.f.b) r1
                return r1
        }

        public static J6.f.b[] values() {
                J6.f$b[] r0 = J6.f.b.$VALUES
                java.lang.Object r0 = r0.clone()
                J6.f$b[] r0 = (J6.f.b[]) r0
                return r0
        }
    }

    void addEntities(com.apple.android.medialibrary.results.l r1, com.apple.android.music.model.CollectionItemView r2);

    void addEntities(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r1, com.apple.android.music.model.CollectionItemView r2);

    void addEntity(M6.d r1, com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr r2);

    void addEntity(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.model.CollectionItemView r2);

    void discardActiveSession();

    com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1);

    int getItemsSizeFromCurrentSession();

    java.util.List<java.lang.Long> getPlaylistItemsIdsToSave();

    java.lang.String getPlaylistProperty(J6.f.a r1);

    boolean isPlaylistVisible();

    boolean isSaved();

    void makePlaylistVisible(boolean r1);

    com.apple.android.medialibrary.results.SVMediaError moveItemToIdx(int r1, int r2);

    int numOfItems();

    long playlistPersistentID();

    void release();

    void removeEntities(com.apple.android.medialibrary.results.l r1, com.apple.android.music.model.CollectionItemView r2);

    void removeEntities(java.util.List<? extends com.apple.android.music.model.CollectionItemView> r1, com.apple.android.music.model.CollectionItemView r2);

    void removeEntity(com.apple.android.music.model.CollectionItemView r1, com.apple.android.music.model.CollectionItemView r2);

    com.apple.android.medialibrary.results.SVMediaError removeItemAtIdx(int r1);

    p522zh.m<com.apple.android.medialibrary.results.c> save();

    void saveActiveSession();

    int sessionID();

    androidx.lifecycle.H<com.apple.android.medialibrary.playlist.events.f> sessionLiveData();

    J6.e sessionRegistry();

    J6.f.b sessionType();

    com.apple.android.medialibrary.results.SVMediaError setPlaylistProperty(J6.f.a r1, java.lang.String r2);

    boolean wasChanged();
}
