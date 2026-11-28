package com.apple.android.medialibrary.library;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface MediaLibrary {

    /* JADX INFO: compiled from: MusicApp */
    public static final enum MediaLibraryState extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState CONTAINERS_INITIALIZED = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState ERROR = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState IDLE = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState IMPORT_IN_PROGRESS = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState INITIALIZED = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState INITIAL_IMPORT_IN_PROGRESS = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState ITEMS_INITIALIZED = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState LYRICS_INITIALIZED = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState RESET_SYNC_IMPORT_IN_PROGRESS = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState TASTES_INITIALIZED = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState VALIDATING = null;
        private static com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState[] allValues;
        private final int state;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IDLE = r0
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r2 = "VALIDATING"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.VALIDATING = r1
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r2 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r3 = "INITIAL_IMPORT_IN_PROGRESS"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIAL_IMPORT_IN_PROGRESS = r2
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r4 = "IMPORT_IN_PROGRESS"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS = r3
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r5 = "INITIALIZED"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED = r4
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r6 = "ERROR"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR = r5
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r7 = "ITEMS_INITIALIZED"
                r8 = 6
                r6.<init>(r7, r8, r8)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ITEMS_INITIALIZED = r6
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r7 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r8 = "CONTAINERS_INITIALIZED"
                r9 = 7
                r7.<init>(r8, r9, r9)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.CONTAINERS_INITIALIZED = r7
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r8 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r9 = "TASTES_INITIALIZED"
                r10 = 8
                r8.<init>(r9, r10, r10)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.TASTES_INITIALIZED = r8
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r10 = "LYRICS_INITIALIZED"
                r11 = 9
                r9.<init>(r10, r11, r11)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.LYRICS_INITIALIZED = r9
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r10 = new com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState
                java.lang.String r11 = "RESET_SYNC_IMPORT_IN_PROGRESS"
                r12 = 10
                r10.<init>(r11, r12, r12)
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS = r10
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.$VALUES = r0
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState[] r0 = values()
                com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.allValues = r0
                return
        }

        public MediaLibraryState(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.state = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState> r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState[] r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.a> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.a[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.a AddToFavoritesBehaviorAddToFavoritesPlaylistOnly = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.a AddToFavoritesBehaviorAddToLibrary = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.a AddToFavoritesBehaviorUndecided = null;
        private static com.apple.android.medialibrary.library.MediaLibrary.a[] allValues;
        private final int type;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$a r0 = new com.apple.android.medialibrary.library.MediaLibrary$a
                java.lang.String r1 = "AddToFavoritesBehaviorUndecided"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.library.MediaLibrary.a.AddToFavoritesBehaviorUndecided = r0
                com.apple.android.medialibrary.library.MediaLibrary$a r1 = new com.apple.android.medialibrary.library.MediaLibrary$a
                java.lang.String r2 = "AddToFavoritesBehaviorAddToLibrary"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.library.MediaLibrary.a.AddToFavoritesBehaviorAddToLibrary = r1
                com.apple.android.medialibrary.library.MediaLibrary$a r2 = new com.apple.android.medialibrary.library.MediaLibrary$a
                java.lang.String r3 = "AddToFavoritesBehaviorAddToFavoritesPlaylistOnly"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.library.MediaLibrary.a.AddToFavoritesBehaviorAddToFavoritesPlaylistOnly = r2
                com.apple.android.medialibrary.library.MediaLibrary$a[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.a[]{r0, r1, r2}
                com.apple.android.medialibrary.library.MediaLibrary.a.$VALUES = r0
                com.apple.android.medialibrary.library.MediaLibrary$a[] r0 = values()
                com.apple.android.medialibrary.library.MediaLibrary.a.allValues = r0
                return
        }

        public a(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.a a(int r1) {
                com.apple.android.medialibrary.library.MediaLibrary$a[] r0 = com.apple.android.medialibrary.library.MediaLibrary.a.allValues
                r1 = r0[r1]
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$a> r0 = com.apple.android.medialibrary.library.MediaLibrary.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$a r1 = (com.apple.android.medialibrary.library.MediaLibrary.a) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.a[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$a[] r0 = com.apple.android.medialibrary.library.MediaLibrary.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$a[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.b> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.b[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.b AddToPlaylistBehaviorAddToLibrary = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.b AddToPlaylistBehaviorAddToPlaylistOnly = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.b AddToPlaylistBehaviorUndecided = null;
        private static com.apple.android.medialibrary.library.MediaLibrary.b[] allValues;
        private final int type;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$b r0 = new com.apple.android.medialibrary.library.MediaLibrary$b
                java.lang.String r1 = "AddToPlaylistBehaviorUndecided"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorUndecided = r0
                com.apple.android.medialibrary.library.MediaLibrary$b r1 = new com.apple.android.medialibrary.library.MediaLibrary$b
                java.lang.String r2 = "AddToPlaylistBehaviorAddToLibrary"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary = r1
                com.apple.android.medialibrary.library.MediaLibrary$b r2 = new com.apple.android.medialibrary.library.MediaLibrary$b
                java.lang.String r3 = "AddToPlaylistBehaviorAddToPlaylistOnly"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly = r2
                com.apple.android.medialibrary.library.MediaLibrary$b[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.b[]{r0, r1, r2}
                com.apple.android.medialibrary.library.MediaLibrary.b.$VALUES = r0
                com.apple.android.medialibrary.library.MediaLibrary$b[] r0 = values()
                com.apple.android.medialibrary.library.MediaLibrary.b.allValues = r0
                return
        }

        public b(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.b a(int r1) {
                com.apple.android.medialibrary.library.MediaLibrary$b[] r0 = com.apple.android.medialibrary.library.MediaLibrary.b.allValues
                r1 = r0[r1]
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.b valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$b> r0 = com.apple.android.medialibrary.library.MediaLibrary.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$b r1 = (com.apple.android.medialibrary.library.MediaLibrary.b) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.b[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$b[] r0 = com.apple.android.medialibrary.library.MediaLibrary.b.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$b[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.b[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.c> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.c[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.c ArtistHero = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.c Chapter = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.c Item = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.c Playlist = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.c Screenshot = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.c Unknown = null;
        private final int type;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$c r0 = new com.apple.android.medialibrary.library.MediaLibrary$c
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.library.MediaLibrary.c.Unknown = r0
                com.apple.android.medialibrary.library.MediaLibrary$c r1 = new com.apple.android.medialibrary.library.MediaLibrary$c
                java.lang.String r2 = "Item"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.library.MediaLibrary.c.Item = r1
                com.apple.android.medialibrary.library.MediaLibrary$c r2 = new com.apple.android.medialibrary.library.MediaLibrary$c
                java.lang.String r3 = "Screenshot"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.library.MediaLibrary.c.Screenshot = r2
                com.apple.android.medialibrary.library.MediaLibrary$c r3 = new com.apple.android.medialibrary.library.MediaLibrary$c
                java.lang.String r4 = "Chapter"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.apple.android.medialibrary.library.MediaLibrary.c.Chapter = r3
                com.apple.android.medialibrary.library.MediaLibrary$c r4 = new com.apple.android.medialibrary.library.MediaLibrary$c
                java.lang.String r5 = "ArtistHero"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.apple.android.medialibrary.library.MediaLibrary.c.ArtistHero = r4
                com.apple.android.medialibrary.library.MediaLibrary$c r5 = new com.apple.android.medialibrary.library.MediaLibrary$c
                java.lang.String r6 = "Playlist"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.apple.android.medialibrary.library.MediaLibrary.c.Playlist = r5
                com.apple.android.medialibrary.library.MediaLibrary$c[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.c[]{r0, r1, r2, r3, r4, r5}
                com.apple.android.medialibrary.library.MediaLibrary.c.$VALUES = r0
                return
        }

        public c(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.c valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$c> r0 = com.apple.android.medialibrary.library.MediaLibrary.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$c r1 = (com.apple.android.medialibrary.library.MediaLibrary.c) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.c[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$c[] r0 = com.apple.android.medialibrary.library.MediaLibrary.c.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$c[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.c[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.d> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.d[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.d SourceLibraryPage = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.d SourceNone = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.d SourceStorePage = null;
        private int sourceType;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$d r0 = new com.apple.android.medialibrary.library.MediaLibrary$d
                java.lang.String r1 = "SourceNone"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.library.MediaLibrary.d.SourceNone = r0
                com.apple.android.medialibrary.library.MediaLibrary$d r1 = new com.apple.android.medialibrary.library.MediaLibrary$d
                java.lang.String r2 = "SourceLibraryPage"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.library.MediaLibrary.d.SourceLibraryPage = r1
                com.apple.android.medialibrary.library.MediaLibrary$d r2 = new com.apple.android.medialibrary.library.MediaLibrary$d
                java.lang.String r3 = "SourceStorePage"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.library.MediaLibrary.d.SourceStorePage = r2
                com.apple.android.medialibrary.library.MediaLibrary$d[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.d[]{r0, r1, r2}
                com.apple.android.medialibrary.library.MediaLibrary.d.$VALUES = r0
                return
        }

        public d(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.sourceType = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.d valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$d> r0 = com.apple.android.medialibrary.library.MediaLibrary.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$d r1 = (com.apple.android.medialibrary.library.MediaLibrary.d) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.d[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$d[] r0 = com.apple.android.medialibrary.library.MediaLibrary.d.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$d[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.d[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.sourceType
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum e extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.e> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.e[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeAlbum = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeAlbumArtist = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeArtist = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeComposer = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeContainer = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeContainerItem = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeContainerItemPerson = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeGenre = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeLibraryProperty = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypePerson = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeStoreLink = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeTrack = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.e EntityTypeUnknown = null;
        private static com.apple.android.medialibrary.library.MediaLibrary.e[] allValues;
        private final int entityType;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$e r0 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r1 = "EntityTypeUnknown"
                r2 = 0
                r3 = -1
                r0.<init>(r1, r2, r3)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown = r0
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r3 = "EntityTypeTrack"
                r4 = 1
                r1.<init>(r3, r4, r2)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack = r1
                com.apple.android.medialibrary.library.MediaLibrary$e r2 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r3 = "EntityTypeContainer"
                r5 = 2
                r2.<init>(r3, r5, r4)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer = r2
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r4 = "EntityTypeArtist"
                r6 = 3
                r3.<init>(r4, r6, r5)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist = r3
                com.apple.android.medialibrary.library.MediaLibrary$e r4 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r5 = "EntityTypeGenre"
                r7 = 4
                r4.<init>(r5, r7, r6)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeGenre = r4
                com.apple.android.medialibrary.library.MediaLibrary$e r5 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r6 = "EntityTypeAlbum"
                r8 = 5
                r5.<init>(r6, r8, r7)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum = r5
                com.apple.android.medialibrary.library.MediaLibrary$e r6 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r7 = "EntityTypeComposer"
                r9 = 6
                r6.<init>(r7, r9, r8)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeComposer = r6
                com.apple.android.medialibrary.library.MediaLibrary$e r7 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r8 = "EntityTypeStoreLink"
                r10 = 7
                r7.<init>(r8, r10, r9)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeStoreLink = r7
                com.apple.android.medialibrary.library.MediaLibrary$e r8 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r9 = "EntityTypeAlbumArtist"
                r11 = 8
                r8.<init>(r9, r11, r10)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist = r8
                com.apple.android.medialibrary.library.MediaLibrary$e r9 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r10 = "EntityTypeLibraryProperty"
                r12 = 9
                r9.<init>(r10, r12, r11)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeLibraryProperty = r9
                com.apple.android.medialibrary.library.MediaLibrary$e r10 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r11 = "EntityTypeContainerItem"
                r13 = 10
                r10.<init>(r11, r13, r12)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainerItem = r10
                com.apple.android.medialibrary.library.MediaLibrary$e r11 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r12 = "EntityTypePerson"
                r14 = 11
                r11.<init>(r12, r14, r13)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypePerson = r11
                com.apple.android.medialibrary.library.MediaLibrary$e r12 = new com.apple.android.medialibrary.library.MediaLibrary$e
                java.lang.String r13 = "EntityTypeContainerItemPerson"
                r15 = 12
                r12.<init>(r13, r15, r14)
                com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainerItemPerson = r12
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.e[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12}
                com.apple.android.medialibrary.library.MediaLibrary.e.$VALUES = r0
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = values()
                com.apple.android.medialibrary.library.MediaLibrary.e.allValues = r0
                return
        }

        public e(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.entityType = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.e a(int r6) {
                com.apple.android.medialibrary.library.MediaLibrary$e r0 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeUnknown
                com.apple.android.medialibrary.library.MediaLibrary$e[] r1 = com.apple.android.medialibrary.library.MediaLibrary.e.allValues
                int r2 = r1.length
                r3 = 0
            L6:
                if (r3 >= r2) goto L12
                r4 = r1[r3]
                int r5 = r4.entityType
                if (r5 != r6) goto Lf
                return r4
            Lf:
                int r3 = r3 + 1
                goto L6
            L12:
                return r0
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.e valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$e> r0 = com.apple.android.medialibrary.library.MediaLibrary.e.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$e r1 = (com.apple.android.medialibrary.library.MediaLibrary.e) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.e[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = com.apple.android.medialibrary.library.MediaLibrary.e.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.e[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.entityType
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum f extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.f> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.f[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.f Liked = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.f None = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.f Unknown = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.f Unliked = null;
        private static com.apple.android.medialibrary.library.MediaLibrary.f[] allValues;
        private int state;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$f r0 = new com.apple.android.medialibrary.library.MediaLibrary$f
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.library.MediaLibrary.f.Unknown = r0
                com.apple.android.medialibrary.library.MediaLibrary$f r1 = new com.apple.android.medialibrary.library.MediaLibrary$f
                java.lang.String r2 = "None"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.library.MediaLibrary.f.None = r1
                com.apple.android.medialibrary.library.MediaLibrary$f r2 = new com.apple.android.medialibrary.library.MediaLibrary$f
                java.lang.String r3 = "Liked"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.library.MediaLibrary.f.Liked = r2
                com.apple.android.medialibrary.library.MediaLibrary$f r3 = new com.apple.android.medialibrary.library.MediaLibrary$f
                java.lang.String r4 = "Unliked"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.apple.android.medialibrary.library.MediaLibrary.f.Unliked = r3
                com.apple.android.medialibrary.library.MediaLibrary$f[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.f[]{r0, r1, r2, r3}
                com.apple.android.medialibrary.library.MediaLibrary.f.$VALUES = r0
                com.apple.android.medialibrary.library.MediaLibrary$f[] r0 = values()
                com.apple.android.medialibrary.library.MediaLibrary.f.allValues = r0
                return
        }

        public f(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.state = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.f a(int r1) {
                com.apple.android.medialibrary.library.MediaLibrary$f[] r0 = com.apple.android.medialibrary.library.MediaLibrary.f.allValues
                r1 = r0[r1]
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.f valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$f> r0 = com.apple.android.medialibrary.library.MediaLibrary.f.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$f r1 = (com.apple.android.medialibrary.library.MediaLibrary.f) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.f[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$f[] r0 = com.apple.android.medialibrary.library.MediaLibrary.f.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$f[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.f[]) r0
                return r0
        }

        public final int e() {
                r0 = this;
                int r0 = r0.state
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum g extends java.lang.Enum<com.apple.android.medialibrary.library.MediaLibrary.g> {
        private static final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary.g[] $VALUES = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g AppLaunchPoll = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g DeferredPush = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g EditErrorReload = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g EditInitiatedPoll = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g ForcePins = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g InitialLoad = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g PeriodicPoll = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g PeriodicReload = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g Push = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g SubscribedPlaylistManual = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g SubscribedPlaylistPoll = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g SubscribedPlaylistTTL = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g Undefined = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g UserInitiatedPoll = null;
        public static final com.apple.android.medialibrary.library.MediaLibrary.g UserInitiatedReload = null;
        private int reason;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$g r0 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r1 = "Undefined"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.medialibrary.library.MediaLibrary.g.Undefined = r0
                com.apple.android.medialibrary.library.MediaLibrary$g r1 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r2 = "InitialLoad"
                r3 = 1
                r1.<init>(r2, r3, r3)
                com.apple.android.medialibrary.library.MediaLibrary.g.InitialLoad = r1
                com.apple.android.medialibrary.library.MediaLibrary$g r2 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r3 = "Push"
                r4 = 2
                r2.<init>(r3, r4, r4)
                com.apple.android.medialibrary.library.MediaLibrary.g.Push = r2
                com.apple.android.medialibrary.library.MediaLibrary$g r3 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r4 = "UserInitiatedPoll"
                r5 = 3
                r3.<init>(r4, r5, r5)
                com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedPoll = r3
                com.apple.android.medialibrary.library.MediaLibrary$g r4 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r5 = "PeriodicPoll"
                r6 = 4
                r4.<init>(r5, r6, r6)
                com.apple.android.medialibrary.library.MediaLibrary.g.PeriodicPoll = r4
                com.apple.android.medialibrary.library.MediaLibrary$g r5 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r6 = "PeriodicReload"
                r7 = 5
                r5.<init>(r6, r7, r7)
                com.apple.android.medialibrary.library.MediaLibrary.g.PeriodicReload = r5
                com.apple.android.medialibrary.library.MediaLibrary$g r6 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r7 = "UserInitiatedReload"
                r8 = 6
                r6.<init>(r7, r8, r8)
                com.apple.android.medialibrary.library.MediaLibrary.g.UserInitiatedReload = r6
                com.apple.android.medialibrary.library.MediaLibrary$g r7 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r8 = "AppLaunchPoll"
                r9 = 7
                r7.<init>(r8, r9, r9)
                com.apple.android.medialibrary.library.MediaLibrary.g.AppLaunchPoll = r7
                com.apple.android.medialibrary.library.MediaLibrary$g r8 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r9 = "EditInitiatedPoll"
                r10 = 8
                r8.<init>(r9, r10, r10)
                com.apple.android.medialibrary.library.MediaLibrary.g.EditInitiatedPoll = r8
                com.apple.android.medialibrary.library.MediaLibrary$g r9 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r10 = "EditErrorReload"
                r11 = 9
                r9.<init>(r10, r11, r11)
                com.apple.android.medialibrary.library.MediaLibrary.g.EditErrorReload = r9
                com.apple.android.medialibrary.library.MediaLibrary$g r10 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r11 = "SubscribedPlaylistPoll"
                r12 = 10
                r10.<init>(r11, r12, r12)
                com.apple.android.medialibrary.library.MediaLibrary.g.SubscribedPlaylistPoll = r10
                com.apple.android.medialibrary.library.MediaLibrary$g r11 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r12 = "SubscribedPlaylistTTL"
                r13 = 11
                r11.<init>(r12, r13, r13)
                com.apple.android.medialibrary.library.MediaLibrary.g.SubscribedPlaylistTTL = r11
                com.apple.android.medialibrary.library.MediaLibrary$g r12 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r13 = "SubscribedPlaylistManual"
                r14 = 12
                r12.<init>(r13, r14, r14)
                com.apple.android.medialibrary.library.MediaLibrary.g.SubscribedPlaylistManual = r12
                com.apple.android.medialibrary.library.MediaLibrary$g r13 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r14 = "DeferredPush"
                r15 = 13
                r13.<init>(r14, r15, r15)
                com.apple.android.medialibrary.library.MediaLibrary.g.DeferredPush = r13
                com.apple.android.medialibrary.library.MediaLibrary$g r14 = new com.apple.android.medialibrary.library.MediaLibrary$g
                java.lang.String r15 = "ForcePins"
                r16 = r0
                r0 = 14
                r14.<init>(r15, r0, r0)
                com.apple.android.medialibrary.library.MediaLibrary.g.ForcePins = r14
                r0 = r16
                com.apple.android.medialibrary.library.MediaLibrary$g[] r0 = new com.apple.android.medialibrary.library.MediaLibrary.g[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}
                com.apple.android.medialibrary.library.MediaLibrary.g.$VALUES = r0
                return
        }

        public g(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.reason = r3
                return
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.g valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.medialibrary.library.MediaLibrary$g> r0 = com.apple.android.medialibrary.library.MediaLibrary.g.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.medialibrary.library.MediaLibrary$g r1 = (com.apple.android.medialibrary.library.MediaLibrary.g) r1
                return r1
        }

        public static com.apple.android.medialibrary.library.MediaLibrary.g[] values() {
                com.apple.android.medialibrary.library.MediaLibrary$g[] r0 = com.apple.android.medialibrary.library.MediaLibrary.g.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.medialibrary.library.MediaLibrary$g[] r0 = (com.apple.android.medialibrary.library.MediaLibrary.g[]) r0
                return r0
        }

        public final int a() {
                r0 = this;
                int r0 = r0.reason
                return r0
        }
    }

    Xh.b A();

    p522zh.m<com.apple.android.medialibrary.results.c> B(com.apple.android.medialibrary.library.MediaLibrary.a r1);

    p522zh.m<com.apple.android.medialibrary.results.l> C(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.l> D(java.util.List<M6.d> r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.l> F(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.l> G(N6.g r1);

    p522zh.m<com.apple.android.medialibrary.results.l> H(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.c> I(com.apple.android.medialibrary.library.MediaLibrary.b r1);

    p522zh.m<com.apple.android.medialibrary.results.l> K(N6.g r1);

    p522zh.m<com.apple.android.medialibrary.results.l> L(N6.g r1);

    p522zh.m<com.apple.android.medialibrary.results.l> M(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.l> N(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.l> O(N6.g r1);

    p522zh.m<com.apple.android.medialibrary.results.l> P(M6.d r1);

    p522zh.m<com.apple.android.medialibrary.results.l> Q(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.l> R(N6.g r1);

    Xh.b S();

    p522zh.m a(java.util.ArrayList r1);

    p522zh.m b(java.util.List r1, java.util.List r2);

    com.apple.android.medialibrary.results.h c();

    p522zh.m<com.apple.android.medialibrary.results.l> d(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.l> e(M6.d r1, N6.g r2);

    Xh.c f();

    p522zh.m<com.apple.android.medialibrary.results.l> g(N6.g r1);

    p522zh.m<com.apple.android.medialibrary.results.l> h(N6.g r1);

    Xh.c i();

    boolean isReady();

    p522zh.m<com.apple.android.medialibrary.results.l> j(java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, N6.g> r1);

    p522zh.m<com.apple.android.medialibrary.results.l> k(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.c> m(M6.d r1, boolean r2);

    com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr n();

    p522zh.m<com.apple.android.medialibrary.results.SVMediaError> o(boolean r1);

    p522zh.m<java.lang.Boolean> p(N6.g r1);

    p522zh.m<p434v6.a> q(java.util.List<M6.d> r1);

    boolean r();

    p522zh.m<com.apple.android.medialibrary.results.c> s(java.util.List<M6.d> r1, java.util.List<com.apple.android.music.model.CollectionItemView> r2);

    com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState state();

    p522zh.m<com.apple.android.medialibrary.results.l> t(M6.d r1, N6.g r2);

    p522zh.m<com.apple.android.medialibrary.results.SVMediaError> u(M6.d r1, com.apple.android.medialibrary.library.MediaLibrary.d r2);

    p522zh.m<com.apple.android.medialibrary.results.l> v(N6.g r1);

    p522zh.m<p434v6.a> w(java.util.List<M6.d> r1, com.apple.android.medialibrary.library.MediaLibrary.c r2, boolean r3);

    p522zh.m<com.apple.android.medialibrary.results.l> x(M6.d r1);

    Xh.b y();
}
