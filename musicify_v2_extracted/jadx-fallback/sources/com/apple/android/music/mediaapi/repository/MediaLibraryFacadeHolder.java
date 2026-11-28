package com.apple.android.music.mediaapi.repository;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\n\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000b\u0010\bJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0012\u0010\bJ,\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0010J,\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0017\u0010\u0015J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\u0010J\"\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0019\u0010\u0010J\"\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001a\u0010\u0010J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001b\u0010\u0010J\"\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001c\u0010\u0010J(\u0010\u001f\u001a\u0004\u0018\u00010\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b!\u0010\bJ\u001a\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\"\u0010\bJ\"\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b#\u0010\u0010J\"\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b$\u0010\u0010J(\u0010(\u001a\u0004\u0018\u00010\u00062\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\b(\u0010)J \u0010+\u001a\u0004\u0018\u00010*2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0086@¢\u0006\u0004\b+\u0010,J0\u0010+\u001a\u0004\u0018\u00010*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0086@¢\u0006\u0004\b+\u00102J*\u00104\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00060%2\f\u00103\u001a\b\u0012\u0004\u0012\u00020&0\u001dH\u0086@¢\u0006\u0004\b4\u0010,J\u0015\u00107\u001a\u0002062\u0006\u00105\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u000109¢\u0006\u0004\b>\u0010<J\u0015\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u000109¢\u0006\u0004\b@\u0010<J\u0015\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u000109¢\u0006\u0004\bB\u0010<J\u0015\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u000109¢\u0006\u0004\bD\u0010<J\u000f\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bF\u0010GJ6\u0010M\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\u001c\u0010L\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060K\u0012\u0006\u0012\u0004\u0018\u00010\u00010JH\u0082@¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bQ\u0010PJ\u0010\u0010R\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bR\u0010PJ\u0010\u0010S\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bS\u0010PJf\u0010V\u001a\u0004\u0018\u00010\u00062\u0006\u0010U\u001a\u00020T2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001d2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%2\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u00108¨\u0006^"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;", "", "<init>", "()V", "LN6/g;", "queryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryItemsFromLibrary", "(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAlbumsFromLibrary", "queryArtistsFromLibrary", "queryPlaylistFromLibrary", "LM6/d;", "itemInfo", "", "getLibraryContainerSize", "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryGenresFromLibrary", "queryComposersFromLibrary", "offset", "queryItemsFromAlbum", "(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryItemsFromArtist", "queryItemsFromPlaylist", "queryAlbumsFromArtist", "queryAlbumsFromGenre", "queryAlbumsFromComposer", "queryItemsFromComposer", "queryItemMetadata", "", "itemInfoList", "queryItemsMetadata", "(Ljava/util/List;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTVShowsFromLibrary", "queryTVSeasonsFromLibrary", "queryTVSeasonsFromShow", "queryTVEpisodesFromSeason", "", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "queryParamsMap", "queryEntitiesFromLibrary", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv6/a;", "queryArtworkForItems", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "items", "Lcom/apple/android/medialibrary/library/MediaLibrary$c;", "artworkType", "", "withUrlsFromCloud", "(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entityTypes", "queryByRelevance", "pageSize", "", "setPageSize", "(I)V", "LQj/g;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "stateFlow", "()LQj/g;", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "libraryLoadFlow", "Lw6/c;", "cloudServiceFlow", "Lcom/apple/android/medialibrary/results/l;", "playbackHistoryFlow", "Lv6/c;", "libraryEntityChangedFlow", "Lcom/apple/android/medialibrary/library/MediaLibrary;", "mlInstance", "()Lcom/apple/android/medialibrary/library/MediaLibrary;", "", "name", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "queryByRelevanceOrEmpty", "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAlbumsByRelevance", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryContainersByRelevance", "queryArtistsByRelevance", "queryTracksByRelevance", "LN6/h$b;", "queryType", "getMediaApiResponse", "(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultPageSize", "I", "getDefaultPageSize", "()I", "setDefaultPageSize", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaLibraryFacadeHolder {
    public static final com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private static com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder instance;
    private int defaultPageSize;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;", "", "<init>", "()V", "instance", "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;", "getInstance", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder getInstance() {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$getInstance$cp()
                if (r0 != 0) goto Le
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder
                r0.<init>()
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$setInstance$cp(r0)
            Le:
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$getInstance$cp()
                kotlin.jvm.internal.l.d(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = com.apple.android.medialibrary.library.MediaLibrary.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.medialibrary.library.MediaLibrary$e r2 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.WhenMappings.$EnumSwitchMapping$0 = r0
                N6.h$b[] r0 = N6.h.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                N6.h$b r3 = N6.h.b.ITEMS_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                N6.h$b r1 = N6.h.b.ALBUMS_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                N6.h$b r1 = N6.h.b.ARTISTS_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                N6.h$b r1 = N6.h.b.PLAYLISTS_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                N6.h$b r1 = N6.h.b.GENRES_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L4d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
            L4d:
                N6.h$b r1 = N6.h.b.COMPOSERS_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L56
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L56
            L56:
                N6.h$b r1 = N6.h.b.ITEMS_FROM_ALBUM     // Catch: java.lang.NoSuchFieldError -> L5f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5f
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5f
            L5f:
                N6.h$b r1 = N6.h.b.ITEMS_FROM_ARTIST     // Catch: java.lang.NoSuchFieldError -> L69
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L69
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L69
            L69:
                N6.h$b r1 = N6.h.b.ITEMS_FROM_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L73
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L73
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L73
            L73:
                N6.h$b r1 = N6.h.b.ALBUMS_FROM_ARTIST     // Catch: java.lang.NoSuchFieldError -> L7d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7d
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L7d
            L7d:
                N6.h$b r1 = N6.h.b.ALBUMS_FROM_GENRE     // Catch: java.lang.NoSuchFieldError -> L87
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L87
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L87
            L87:
                N6.h$b r1 = N6.h.b.ALBUMS_FROM_COMPOSER     // Catch: java.lang.NoSuchFieldError -> L91
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L91
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L91
            L91:
                N6.h$b r1 = N6.h.b.ITEMS_FROM_COMPOSER     // Catch: java.lang.NoSuchFieldError -> L9b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L9b
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L9b
            L9b:
                N6.h$b r1 = N6.h.b.ITEM_METADATA     // Catch: java.lang.NoSuchFieldError -> La5
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La5
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La5
            La5:
                N6.h$b r1 = N6.h.b.ITEMS_METADATA     // Catch: java.lang.NoSuchFieldError -> Laf
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laf
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Laf
            Laf:
                N6.h$b r1 = N6.h.b.TVSHOWS_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> Lb9
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb9
                r2 = 16
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb9
            Lb9:
                N6.h$b r1 = N6.h.b.TVSEASONS_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> Lc3
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc3
                r2 = 17
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc3
            Lc3:
                N6.h$b r1 = N6.h.b.TVSEASONS_FROM_SHOW     // Catch: java.lang.NoSuchFieldError -> Lcd
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lcd
                r2 = 18
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lcd
            Lcd:
                N6.h$b r1 = N6.h.b.TVEPISODES_FROM_SEASON     // Catch: java.lang.NoSuchFieldError -> Ld7
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld7
                r2 = 19
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld7
            Ld7:
                N6.h$b r1 = N6.h.b.NONE     // Catch: java.lang.NoSuchFieldError -> Le1
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le1
                r2 = 20
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Le1
            Le1:
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getLibraryContainerSize$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {67, 68}, m = "getLibraryContainerSize")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public AnonymousClass1(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getLibraryContainerSize(r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getMediaApiResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {556}, m = "getMediaApiResponse")
    public static final class C38211 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public C38211(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38211> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r8.result = r9
                int r9 = r8.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r9 = r9 | r0
                r8.label = r9
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0 = r8.this$0
                r5 = 0
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = r8
                java.lang.Object r8 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$getMediaApiResponse(r0, r1, r2, r3, r4, r5, r6, r7)
                return r8
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {213, 218, 223}, m = "queryAlbumsByRelevance")
    public static final class C38221 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public C38221(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38221> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$queryAlbumsByRelevance(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {337, 341, 345, 350}, m = "queryArtistsByRelevance")
    public static final class C38231 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public C38231(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38231> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$queryArtistsByRelevance(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {180}, m = "queryByRelevance")
    public static final class C38241 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public C38241(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38241> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.queryByRelevance(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2", f = "MediaLibraryFacadeHolder.kt", l = {194}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        final /* synthetic */ kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, Nj.N<com.apple.android.music.mediaapi.repository.MediaApiResponse>>> $asyncOperationsMap;
        final /* synthetic */ java.util.List<com.apple.android.medialibrary.library.MediaLibrary.e> $distinctEntityTypes;
        final /* synthetic */ kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, com.apple.android.music.mediaapi.repository.MediaApiResponse>> $results;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        int label;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

            static {
                    com.apple.android.medialibrary.library.MediaLibrary$e[] r0 = com.apple.android.medialibrary.library.MediaLibrary.e.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeArtist     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.medialibrary.library.MediaLibrary$e r1 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass2.WhenMappings.$EnumSwitchMapping$0 = r0
                    return
            }
        }

        public AnonymousClass2(java.util.List<? extends com.apple.android.medialibrary.library.MediaLibrary.e> r1, kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, Nj.N<com.apple.android.music.mediaapi.repository.MediaApiResponse>>> r2, com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r3, kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, com.apple.android.music.mediaapi.repository.MediaApiResponse>> r4, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass2> r5) {
                r0 = this;
                r0.$distinctEntityTypes = r1
                r0.$asyncOperationsMap = r2
                r0.this$0 = r3
                r0.$results = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2 r0 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2
                java.util.List<com.apple.android.medialibrary.library.MediaLibrary$e> r1 = r6.$distinctEntityTypes
                kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary$e, Nj.N<com.apple.android.music.mediaapi.repository.MediaApiResponse>>> r2 = r6.$asyncOperationsMap
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r3 = r6.this$0
                kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary$e, com.apple.android.music.mediaapi.repository.MediaApiResponse>> r4 = r6.$results
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r0.L$0 = r7
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final java.lang.Object invoke2(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2 r0 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass2) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p308oi.p
        public /* bridge */ /* synthetic */ java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Object r0 = r0.invoke2(r1, r2)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 1
                if (r1 == 0) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r11.L$2
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r3 = r11.L$1
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r11.L$0
                kotlin.jvm.internal.F r4 = (kotlin.jvm.internal.F) r4
                p020ai.r.b(r12)
                goto Lf8
            L1a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L22:
                p020ai.r.b(r12)
                java.lang.Object r12 = r11.L$0
                Nj.G r12 = (Nj.G) r12
                java.util.List<com.apple.android.medialibrary.library.MediaLibrary$e> r1 = r11.$distinctEntityTypes
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary$e, Nj.N<com.apple.android.music.mediaapi.repository.MediaApiResponse>>> r3 = r11.$asyncOperationsMap
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r4 = r11.this$0
                java.util.Iterator r1 = r1.iterator()
            L35:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto Lc4
                java.lang.Object r5 = r1.next()
                com.apple.android.medialibrary.library.MediaLibrary$e r5 = (com.apple.android.medialibrary.library.MediaLibrary.e) r5
                int[] r6 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass2.WhenMappings.$EnumSwitchMapping$0
                int r7 = r5.ordinal()
                r6 = r6[r7]
                r7 = 2
                r8 = 0
                if (r6 == r2) goto Lae
                if (r6 == r7) goto L99
                r9 = 3
                if (r6 == r9) goto L84
                r9 = 4
                if (r6 == r9) goto L6f
                java.lang.String r6 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$getTAG$cp()
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r8 = "Unknown EntityType: "
                r7.<init>(r8)
                r7.append(r5)
                java.lang.String r5 = r7.toString()
                int r5 = android.util.Log.e(r6, r5)
                Nj.K.c(r5)
                goto L35
            L6f:
                T r6 = r3.f62969a
                java.util.Map r6 = (java.util.Map) r6
                Xj.c r9 = Nj.Y.f13596a
                Xj.b r9 = Xj.b.f26480b
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$4 r10 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$4
                r10.<init>(r4, r8)
                Nj.O r7 = Nj.C1699g.a(r12, r9, r8, r10, r7)
                r6.put(r5, r7)
                goto L35
            L84:
                T r6 = r3.f62969a
                java.util.Map r6 = (java.util.Map) r6
                Xj.c r9 = Nj.Y.f13596a
                Xj.b r9 = Xj.b.f26480b
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$3 r10 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$3
                r10.<init>(r4, r8)
                Nj.O r7 = Nj.C1699g.a(r12, r9, r8, r10, r7)
                r6.put(r5, r7)
                goto L35
            L99:
                T r6 = r3.f62969a
                java.util.Map r6 = (java.util.Map) r6
                Xj.c r9 = Nj.Y.f13596a
                Xj.b r9 = Xj.b.f26480b
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2 r10 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$2
                r10.<init>(r4, r8)
                Nj.O r7 = Nj.C1699g.a(r12, r9, r8, r10, r7)
                r6.put(r5, r7)
                goto L35
            Lae:
                T r6 = r3.f62969a
                java.util.Map r6 = (java.util.Map) r6
                Xj.c r9 = Nj.Y.f13596a
                Xj.b r9 = Xj.b.f26480b
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1 r10 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$1$1
                r10.<init>(r4, r8)
                Nj.O r7 = Nj.C1699g.a(r12, r9, r8, r10, r7)
                r6.put(r5, r7)
                goto L35
            Lc4:
                kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary$e, Nj.N<com.apple.android.music.mediaapi.repository.MediaApiResponse>>> r12 = r11.$asyncOperationsMap
                T r12 = r12.f62969a
                java.util.Map r12 = (java.util.Map) r12
                kotlin.jvm.internal.F<java.util.Map<com.apple.android.medialibrary.library.MediaLibrary$e, com.apple.android.music.mediaapi.repository.MediaApiResponse>> r1 = r11.$results
                java.util.Set r12 = r12.entrySet()
                java.util.Iterator r12 = r12.iterator()
                r3 = r12
                r4 = r1
            Ld6:
                boolean r12 = r3.hasNext()
                if (r12 == 0) goto L106
                java.lang.Object r12 = r3.next()
                r1 = r12
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r12 = r1.getValue()
                Nj.N r12 = (Nj.N) r12
                r11.L$0 = r4
                r11.L$1 = r3
                r11.L$2 = r1
                r11.label = r2
                java.lang.Object r12 = r12.l(r11)
                if (r12 != r0) goto Lf8
                return r0
            Lf8:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
                T r5 = r4.f62969a
                java.util.Map r5 = (java.util.Map) r5
                java.lang.Object r1 = r1.getKey()
                r5.put(r1, r12)
                goto Ld6
            L106:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {157}, m = "queryByRelevanceOrEmpty")
    public static final class C38251 extends p150gi.c {
        java.lang.Object L$0;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public C38251(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38251> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$queryByRelevanceOrEmpty(r2, r0, r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {272, 276, 280, 285}, m = "queryContainersByRelevance")
    public static final class C38261 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public C38261(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38261> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$queryContainersByRelevance(r2, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {402, 406, 410, 415}, m = "queryTracksByRelevance")
    public static final class C38271 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder this$0;

        public C38271(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38271> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r2 = r1.this$0
                java.lang.Object r1 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.access$queryTracksByRelevance(r2, r1)
                return r1
        }
    }

    static {
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$Companion r0 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.Companion = r0
            java.lang.String r0 = "MediaLibraryFacadeHolder"
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.TAG = r0
            return
    }

    public MediaLibraryFacadeHolder() {
            r1 = this;
            r1.<init>()
            r0 = 100
            r1.defaultPageSize = r0
            return
    }

    public static /* synthetic */ p434v6.a a(java.lang.Throwable r0) {
            v6.a r0 = queryArtworkForItems$lambda$1(r0)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder access$getInstance$cp() {
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.instance
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getMediaApiResponse(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, N6.h.b r1, N6.g r2, M6.d r3, java.util.List r4, java.util.Map r5, int r6, kotlin.coroutines.Continuation r7) {
            java.lang.Object r0 = r0.getMediaApiResponse(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.TAG
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryAlbumsByRelevance(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.queryAlbumsByRelevance(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryArtistsByRelevance(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.queryArtistsByRelevance(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryByRelevanceOrEmpty(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, java.lang.String r1, p308oi.l r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.queryByRelevanceOrEmpty(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryContainersByRelevance(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.queryContainersByRelevance(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$queryTracksByRelevance(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.queryTracksByRelevance(r1)
            return r0
    }

    public static final /* synthetic */ void access$setInstance$cp(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0) {
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.instance = r0
            return
    }

    public static /* synthetic */ com.apple.android.medialibrary.results.l b(N6.h.b r0, java.lang.Throwable r1) {
            com.apple.android.medialibrary.results.l r0 = getMediaApiResponse$lambda$44(r0, r1)
            return r0
    }

    public static /* synthetic */ p434v6.a c(java.lang.Throwable r0) {
            v6.a r0 = queryArtworkForItems$lambda$0(r0)
            return r0
    }

    private final java.lang.Object getMediaApiResponse(N6.h.b r5, N6.g r6, M6.d r7, java.util.List<? extends M6.d> r8, java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, ? extends N6.g> r9, int r10, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r11) {
            r4 = this;
            boolean r10 = r11 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38211
            if (r10 == 0) goto L13
            r10 = r11
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getMediaApiResponse$1 r10 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38211) r10
            int r0 = r10.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r10.label = r0
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getMediaApiResponse$1 r10 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getMediaApiResponse$1
            r10.<init>(r4, r11)
        L18:
            java.lang.Object r11 = r10.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r4 = r10.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r4 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r4
            p020ai.r.b(r11)
            goto L172
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r11)
            com.apple.android.medialibrary.library.MediaLibrary r11 = r4.mlInstance()
            if (r11 != 0) goto L40
            goto L193
        L40:
            int[] r11 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.WhenMappings.$EnumSwitchMapping$1
            int r1 = r5.ordinal()
            r11 = r11[r1]
            switch(r11) {
                case 1: goto L155;
                case 2: goto L14a;
                case 3: goto L13f;
                case 4: goto L134;
                case 5: goto L129;
                case 6: goto L11e;
                case 7: goto L113;
                case 8: goto L108;
                case 9: goto Lfd;
                case 10: goto Leb;
                case 11: goto Ld8;
                case 12: goto Lc5;
                case 13: goto Lb9;
                case 14: goto Lad;
                case 15: goto La1;
                case 16: goto L95;
                case 17: goto L89;
                case 18: goto L7d;
                case 19: goto L71;
                case 20: goto L65;
                default: goto L4b;
            }
        L4b:
            java.lang.String r6 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.TAG
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "No query type supported "
            r7.<init>(r8)
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            int r6 = android.util.Log.e(r6, r7)
            Nj.K.c(r6)
        L62:
            r6 = r3
            goto L15f
        L65:
            com.apple.android.medialibrary.library.MediaLibrary r6 = r4.mlInstance()
            if (r6 == 0) goto L62
            zh.m r6 = r6.j(r9)
            goto L15f
        L71:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto L62
            zh.m r6 = r8.Q(r7, r6)
            goto L15f
        L7d:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto L62
            zh.m r6 = r8.F(r7, r6)
            goto L15f
        L89:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.G(r6)
            goto L15f
        L95:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.K(r6)
            goto L15f
        La1:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.D(r8, r6)
            goto L15f
        Lad:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto L62
            zh.m r6 = r8.C(r7, r6)
            goto L15f
        Lb9:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto L62
            zh.m r6 = r8.N(r7, r6)
            goto L15f
        Lc5:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto Ld0
            zh.m r6 = r8.H(r7, r6)
            goto Ld1
        Ld0:
            r6 = r3
        Ld1:
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            r7.getType()
            goto L15f
        Ld8:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto Le3
            zh.m r6 = r8.M(r7, r6)
            goto Le4
        Le3:
            r6 = r3
        Le4:
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            r7.getType()
            goto L15f
        Leb:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto Lf6
            zh.m r6 = r8.t(r7, r6)
            goto Lf7
        Lf6:
            r6 = r3
        Lf7:
            com.apple.android.music.mediaapi.models.Type r7 = com.apple.android.music.mediaapi.models.Type.LIBRARY_ALBUM
            r7.getType()
            goto L15f
        Lfd:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto L62
            zh.m r6 = r8.e(r7, r6)
            goto L15f
        L108:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto L62
            zh.m r6 = r8.k(r7, r6)
            goto L15f
        L113:
            com.apple.android.medialibrary.library.MediaLibrary r8 = r4.mlInstance()
            if (r8 == 0) goto L62
            zh.m r6 = r8.d(r7, r6)
            goto L15f
        L11e:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.L(r6)
            goto L15f
        L129:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.O(r6)
            goto L15f
        L134:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.R(r6)
            goto L15f
        L13f:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.h(r6)
            goto L15f
        L14a:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.v(r6)
            goto L15f
        L155:
            com.apple.android.medialibrary.library.MediaLibrary r7 = r4.mlInstance()
            if (r7 == 0) goto L62
            zh.m r6 = r7.g(r6)
        L15f:
            if (r6 == 0) goto L193
            Ba.X r7 = new Ba.X
            r8 = 6
            r7.<init>(r5, r8)
            r10.L$0 = r4
            r10.label = r2
            java.lang.Object r11 = p515z9.j.c(r6, r7, r10)
            if (r11 != r0) goto L172
            return r0
        L172:
            com.apple.android.medialibrary.results.l r11 = (com.apple.android.medialibrary.results.l) r11
            if (r11 != 0) goto L177
            goto L193
        L177:
            com.apple.android.music.mediaapi.repository.MediaApiPage r5 = new com.apple.android.music.mediaapi.repository.MediaApiPage
            r6 = 0
            int r4 = r4.defaultPageSize
            r5.<init>(r6, r4)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = C9.G.o(r11, r2, r5)
            if (r4 == 0) goto L192
            java.lang.Integer r5 = new java.lang.Integer
            r6 = 2
            r5.<init>(r6)
            java.util.Set r5 = G.b.m(r5)
            r4.setSources(r5)
        L192:
            return r4
        L193:
            return r3
    }

    public static /* synthetic */ java.lang.Object getMediaApiResponse$default(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r1, N6.h.b r2, N6.g r3, M6.d r4, java.util.List r5, java.util.Map r6, int r7, kotlin.coroutines.Continuation r8, int r9, java.lang.Object r10) {
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto L6
            r3 = r0
        L6:
            r10 = r9 & 4
            if (r10 == 0) goto Lb
            r4 = r0
        Lb:
            r10 = r9 & 8
            if (r10 == 0) goto L11
            bi.x r5 = p042bi.x.f36258a
        L11:
            r10 = r9 & 16
            if (r10 == 0) goto L17
            bi.y r6 = p042bi.y.f36259a
        L17:
            r9 = r9 & 32
            if (r9 == 0) goto L1c
            r7 = 0
        L1c:
            java.lang.Object r1 = r1.getMediaApiResponse(r2, r3, r4, r5, r6, r7, r8)
            return r1
    }

    private static final com.apple.android.medialibrary.results.l getMediaApiResponse$lambda$44(N6.h.b r1, java.lang.Throwable r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Objects.toString(r1)
            r1 = 0
            return r1
    }

    private final java.lang.Object queryAlbumsByRelevance(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r26) {
            r25 = this;
            r0 = r25
            r1 = r26
            boolean r2 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38221
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$1 r2 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38221) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$1 r2 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$1
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            r6 = 3
            r7 = 2
            r8 = 6
            java.lang.String r9 = "toSuspendable(...)"
            r10 = 0
            r11 = 0
            if (r4 == 0) goto L69
            if (r4 == r5) goto L58
            if (r4 == r7) goto L47
            if (r4 != r6) goto L3f
            java.lang.Object r0 = r2.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r2 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r2 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r2
            p020ai.r.b(r1)
            goto L117
        L3f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L47:
            java.lang.Object r0 = r2.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r4 = r2.L$1
            N6.a$b r4 = (N6.a.b) r4
            java.lang.Object r5 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r5 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r5
            p020ai.r.b(r1)
            goto Ldf
        L58:
            java.lang.Object r0 = r2.L$1
            N6.a$b r0 = (N6.a.b) r0
            java.lang.Object r4 = r2.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r4 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r4
            p020ai.r.b(r1)
            r24 = r4
            r4 = r0
            r0 = r24
            goto La4
        L69:
            p020ai.r.b(r1)
            N6.a$b r1 = new N6.a$b
            r1.<init>()
            N6.g$c r4 = N6.g.c.MediaTypeSong
            r1.e(r4)
            N6.l$a r4 = N6.l.a.BY_RECENTLY_ADDED
            N6.l$b r12 = N6.l.b.DESCENDING_ORDER
            N6.l r13 = new N6.l
            r13.<init>(r4, r12)
            r1.f13176a = r13
            com.apple.android.medialibrary.library.MediaLibrary r4 = r0.mlInstance()
            if (r4 == 0) goto L90
            N6.g r12 = r1.a()
            zh.m r4 = r4.v(r12)
            goto L91
        L90:
            r4 = r11
        L91:
            r2.L$0 = r0
            r2.L$1 = r1
            r2.label = r5
            java.lang.Object r4 = p515z9.j.b(r4, r2)
            if (r4 != r3) goto L9f
            goto L114
        L9f:
            r24 = r4
            r4 = r1
            r1 = r24
        La4:
            kotlin.jvm.internal.l.f(r1, r9)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r1, r10, r11, r8)     // Catch: java.lang.Throwable -> L365
            r1.release()
            N6.l$a r1 = N6.l.a.BY_DATE_PLAYED
            N6.l$b r12 = N6.l.b.DESCENDING_ORDER
            N6.l r13 = new N6.l
            r13.<init>(r1, r12)
            r4.f13176a = r13
            com.apple.android.medialibrary.library.MediaLibrary r1 = r0.mlInstance()
            if (r1 == 0) goto Lca
            N6.g r12 = r4.a()
            zh.m r1 = r1.v(r12)
            goto Lcb
        Lca:
            r1 = r11
        Lcb:
            r2.L$0 = r0
            r2.L$1 = r4
            r2.L$2 = r5
            r2.label = r7
            java.lang.Object r1 = p515z9.j.b(r1, r2)
            if (r1 != r3) goto Lda
            goto L114
        Lda:
            r24 = r5
            r5 = r0
            r0 = r24
        Ldf:
            kotlin.jvm.internal.l.f(r1, r9)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = C9.G.p(r1, r10, r11, r8)     // Catch: java.lang.Throwable -> L360
            r1.release()
            N6.l$a r1 = N6.l.a.BY_PLAYBACK_INFO
            N6.l$b r12 = N6.l.b.DESCENDING_ORDER
            N6.l r13 = new N6.l
            r13.<init>(r1, r12)
            r4.f13176a = r13
            com.apple.android.medialibrary.library.MediaLibrary r1 = r5.mlInstance()
            if (r1 == 0) goto L105
            N6.g r4 = r4.a()
            zh.m r1 = r1.v(r4)
            goto L106
        L105:
            r1 = r11
        L106:
            r2.L$0 = r0
            r2.L$1 = r7
            r2.L$2 = r11
            r2.label = r6
            java.lang.Object r1 = p515z9.j.b(r1, r2)
            if (r1 != r3) goto L115
        L114:
            return r3
        L115:
            r2 = r0
            r0 = r7
        L117:
            kotlin.jvm.internal.l.f(r1, r9)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = C9.G.p(r1, r10, r11, r8)     // Catch: java.lang.Throwable -> L35b
            r1.release()
            if (r2 == 0) goto L12b
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r2.getData()
            if (r1 != 0) goto L12d
        L12b:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r10]
        L12d:
            if (r0 == 0) goto L135
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            if (r0 != 0) goto L137
        L135:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r10]
        L137:
            java.lang.Object[] r0 = p242la.C5335f0.F(r1, r0)
            if (r3 == 0) goto L143
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r3.getData()
            if (r1 != 0) goto L145
        L143:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r10]
        L145:
            java.lang.Object[] r0 = p242la.C5335f0.F(r0, r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            int r3 = r0.length
            r4 = r10
        L155:
            if (r4 >= r3) goto L16c
            r5 = r0[r4]
            r6 = r5
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            java.lang.String r6 = r6.getId()
            boolean r6 = r1.add(r6)
            if (r6 == 0) goto L169
            r2.add(r5)
        L169:
            int r4 = r4 + 1
            goto L155
        L16c:
            java.util.Iterator r0 = r2.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L355
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r3 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album"
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes"
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
        L192:
            r14 = r5
        L193:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b6
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
            int r1 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r1 >= 0) goto L193
            goto L192
        L1b6:
            java.util.Iterator r0 = r2.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L34f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
        L1d8:
            r12 = r5
        L1d9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1fc
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
            int r1 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r1 <= 0) goto L1d9
            goto L1d8
        L1fc:
            java.util.Iterator r0 = r2.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L349
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
        L21e:
            r18 = r5
        L220:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L243
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
            int r1 = (r18 > r5 ? 1 : (r18 == r5 ? 0 : -1))
            if (r1 >= 0) goto L220
            goto L21e
        L243:
            java.util.Iterator r0 = r2.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L343
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
        L265:
            r16 = r5
        L267:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L28a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
            int r1 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
            if (r1 <= 0) goto L267
            goto L265
        L28a:
            java.util.Iterator r0 = r2.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L33d
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
        L2ac:
            r22 = r5
        L2ae:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d1
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
            int r1 = (r22 > r5 ? 1 : (r22 == r5 ? 0 : -1))
            if (r1 >= 0) goto L2ae
            goto L2ac
        L2d1:
            java.util.Iterator r0 = r2.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L337
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
        L2f3:
            r20 = r5
        L2f5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L318
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r3)
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
            int r1 = (r20 > r5 ? 1 : (r20 == r5 ? 0 : -1))
            if (r1 <= 0) goto L2f5
            goto L2f3
        L318:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1 r11 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1
            r11.<init>(r12, r14, r16, r18, r20, r22)
            java.util.List r0 = p042bi.v.E0(r2, r11)
            r0.size()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r1.<init>()
            java.util.Collection r0 = (java.util.Collection) r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r10]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            r1.setData(r0)
            return r1
        L337:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L33d:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L343:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L349:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L34f:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L355:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L35b:
            r0 = move-exception
            r1.release()
            throw r0
        L360:
            r0 = move-exception
            r1.release()
            throw r0
        L365:
            r0 = move-exception
            r1.release()
            throw r0
    }

    private final java.lang.Object queryArtistsByRelevance(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r31) {
            r30 = this;
            r0 = r30
            r1 = r31
            r2 = 1
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38231
            if (r3 == 0) goto L18
            r3 = r1
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$1 r3 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38231) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L18
            int r4 = r4 - r5
            r3.label = r4
            goto L1d
        L18:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$1 r3 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$1
            r3.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r3.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 6
            java.lang.String r10 = "toSuspendable(...)"
            r11 = 0
            r12 = 0
            if (r5 == 0) goto L88
            if (r5 == r2) goto L76
            if (r5 == r8) goto L65
            if (r5 == r7) goto L4e
            if (r5 != r6) goto L46
            java.lang.Object r0 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r4 = r3.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            java.lang.Object r3 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            p020ai.r.b(r1)
            goto L17f
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            java.lang.Object r0 = r3.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r5 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            java.lang.Object r7 = r3.L$1
            N6.b$a r7 = (N6.b.a) r7
            java.lang.Object r8 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r8 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r8
            p020ai.r.b(r1)
            r13 = r0
            r0 = r5
            goto L13d
        L65:
            java.lang.Object r0 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r5 = r3.L$1
            N6.b$a r5 = (N6.b.a) r5
            java.lang.Object r8 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r8 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r8
            p020ai.r.b(r1)
            goto L101
        L76:
            java.lang.Object r0 = r3.L$1
            N6.b$a r0 = (N6.b.a) r0
            java.lang.Object r5 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r5 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r5
            p020ai.r.b(r1)
            r29 = r1
            r1 = r0
            r0 = r5
            r5 = r29
            goto Lc2
        L88:
            p020ai.r.b(r1)
            N6.b$a r1 = new N6.b$a
            r1.<init>()
            N6.g$c r5 = N6.g.c.MediaTypeSong
            int r5 = r5.a()
            r1.f13144m = r5
            N6.l$a r5 = N6.l.a.BY_RECENTLY_ADDED
            N6.l$b r13 = N6.l.b.DESCENDING_ORDER
            N6.l r14 = new N6.l
            r14.<init>(r5, r13)
            r1.f13176a = r14
            com.apple.android.medialibrary.library.MediaLibrary r5 = r0.mlInstance()
            if (r5 == 0) goto Lb3
            N6.b r13 = new N6.b
            r13.<init>(r1)
            zh.m r5 = r5.h(r13)
            goto Lb4
        Lb3:
            r5 = r12
        Lb4:
            r3.L$0 = r0
            r3.L$1 = r1
            r3.label = r2
            java.lang.Object r5 = p515z9.j.b(r5, r3)
            if (r5 != r4) goto Lc2
            goto L17b
        Lc2:
            kotlin.jvm.internal.l.f(r5, r10)
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = C9.G.p(r5, r11, r12, r9)     // Catch: java.lang.Throwable -> L481
            r5.release()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            N6.l$a r5 = N6.l.a.BY_DATE_PLAYED
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r5, r14)
            r1.f13176a = r15
            com.apple.android.medialibrary.library.MediaLibrary r5 = r0.mlInstance()
            if (r5 == 0) goto Leb
            N6.b r14 = new N6.b
            r14.<init>(r1)
            zh.m r5 = r5.h(r14)
            goto Lec
        Leb:
            r5 = r12
        Lec:
            r3.L$0 = r0
            r3.L$1 = r1
            r3.L$2 = r13
            r3.label = r8
            java.lang.Object r5 = p515z9.j.b(r5, r3)
            if (r5 != r4) goto Lfc
            goto L17b
        Lfc:
            r8 = r5
            r5 = r1
            r1 = r8
            r8 = r0
            r0 = r13
        L101:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L47a
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            N6.l$a r1 = N6.l.a.BY_PLAYBACK_INFO
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r1, r14)
            r5.f13176a = r15
            com.apple.android.medialibrary.library.MediaLibrary r1 = r8.mlInstance()
            if (r1 == 0) goto L12a
            N6.b r14 = new N6.b
            r14.<init>(r5)
            zh.m r1 = r1.h(r14)
            goto L12b
        L12a:
            r1 = r12
        L12b:
            r3.L$0 = r8
            r3.L$1 = r5
            r3.L$2 = r0
            r3.L$3 = r13
            r3.label = r7
            java.lang.Object r1 = p515z9.j.b(r1, r3)
            if (r1 != r4) goto L13c
            goto L17b
        L13c:
            r7 = r5
        L13d:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L473
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            N6.l$a r1 = N6.l.a.BY_RECENTLY_DOWNLOADED
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r1, r14)
            r7.f13176a = r15
            N6.g$a r1 = N6.g.a.Downloaded
            r7.f13178c = r1
            com.apple.android.medialibrary.library.MediaLibrary r1 = r8.mlInstance()
            if (r1 == 0) goto L16a
            N6.b r8 = new N6.b
            r8.<init>(r7)
            zh.m r1 = r1.h(r8)
            goto L16b
        L16a:
            r1 = r12
        L16b:
            r3.L$0 = r0
            r3.L$1 = r13
            r3.L$2 = r5
            r3.L$3 = r12
            r3.label = r6
            java.lang.Object r1 = p515z9.j.b(r1, r3)
            if (r1 != r4) goto L17c
        L17b:
            return r4
        L17c:
            r3 = r0
            r0 = r5
            r4 = r13
        L17f:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L46c
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            if (r3 == 0) goto L195
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r3.getData()
            if (r1 != 0) goto L197
        L195:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L197:
            if (r4 == 0) goto L19f
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r4.getData()
            if (r3 != 0) goto L1a1
        L19f:
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L1a1:
            java.lang.Object[] r1 = p242la.C5335f0.F(r1, r3)
            if (r0 == 0) goto L1ad
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            if (r0 != 0) goto L1af
        L1ad:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L1af:
            java.lang.Object[] r0 = p242la.C5335f0.F(r1, r0)
            if (r5 == 0) goto L1bb
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r5.getData()
            if (r1 != 0) goto L1bd
        L1bb:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L1bd:
            java.lang.Object[] r0 = p242la.C5335f0.F(r0, r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r0.length
            r5 = r11
        L1cd:
            if (r5 >= r4) goto L1e3
            r6 = r0[r5]
            r7 = r6
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            java.lang.String r7 = r7.getId()
            boolean r7 = r1.add(r7)
            if (r7 == 0) goto L1e1
            r3.add(r6)
        L1e1:
            int r5 = r5 + r2
            goto L1cd
        L1e3:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L466
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes"
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
        L209:
            r15 = r5
        L20a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22d
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
            int r1 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            if (r1 >= 0) goto L20a
            goto L209
        L22d:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L460
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
        L24f:
            r13 = r5
        L250:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L273
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateAdded()
            int r1 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r1 <= 0) goto L250
            goto L24f
        L273:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L45a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
        L295:
            r19 = r5
        L297:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2ba
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
            int r1 = (r19 > r5 ? 1 : (r19 == r5 ? 0 : -1))
            if (r1 >= 0) goto L297
            goto L295
        L2ba:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L454
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
        L2dc:
            r17 = r5
        L2de:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L301
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDatePlayed()
            int r1 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r1 <= 0) goto L2de
            goto L2dc
        L301:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L44e
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
        L323:
            r23 = r5
        L325:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L348
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
            int r1 = (r23 > r5 ? 1 : (r23 == r5 ? 0 : -1))
            if (r1 >= 0) goto L325
            goto L323
        L348:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L448
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
        L36a:
            r21 = r5
        L36c:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L38f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getItemPlayCount()
            int r1 = (r21 > r5 ? 1 : (r21 == r5 ? 0 : -1))
            if (r1 <= 0) goto L36c
            goto L36a
        L38f:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L442
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateDownloaded()
        L3b1:
            r27 = r5
        L3b3:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d6
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateDownloaded()
            int r1 = (r27 > r5 ? 1 : (r27 == r5 ? 0 : -1))
            if (r1 >= 0) goto L3b3
            goto L3b1
        L3d6:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L43c
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateDownloaded()
        L3f8:
            r25 = r5
        L3fa:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L41d
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Artist r1 = (com.apple.android.music.mediaapi.models.Artist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes) r1
            long r5 = r1.getLatestItemDateDownloaded()
            int r1 = (r25 > r5 ? 1 : (r25 == r5 ? 0 : -1))
            if (r1 <= 0) goto L3fa
            goto L3f8
        L41d:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1 r12 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1
            r12.<init>(r13, r15, r17, r19, r21, r23, r25, r27)
            java.util.List r0 = p042bi.v.E0(r3, r12)
            r0.size()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r1.<init>()
            java.util.Collection r0 = (java.util.Collection) r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            r1.setData(r0)
            return r1
        L43c:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L442:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L448:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L44e:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L454:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L45a:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L460:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L466:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L46c:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L473:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L47a:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L481:
            r0 = move-exception
            r5.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
    }

    private static final p434v6.a queryArtworkForItems$lambda$0(java.lang.Throwable r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            r1 = 0
            return r1
    }

    private static final p434v6.a queryArtworkForItems$lambda$1(java.lang.Throwable r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            r1 = 0
            return r1
    }

    private final java.lang.Object queryByRelevanceOrEmpty(java.lang.String r5, p308oi.l<? super kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse>, ? extends java.lang.Object> r6, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38251
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1 r0 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38251) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1 r0 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            java.lang.Object r5 = r0.L$0
            java.lang.String r5 = (java.lang.String) r5
            p020ai.r.b(r4)     // Catch: java.lang.Exception -> L44
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r4)
            r0.L$0 = r5     // Catch: java.lang.Exception -> L44
            r0.label = r2     // Catch: java.lang.Exception -> L44
            java.lang.Object r4 = r6.invoke(r0)     // Catch: java.lang.Exception -> L44
            if (r4 != r7) goto L41
            return r7
        L41:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4     // Catch: java.lang.Exception -> L44
            return r4
        L44:
            ei.e r4 = r0.getContext()
            Nj.C1727u0.i(r4)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r4.<init>()
            return r4
    }

    private final java.lang.Object queryContainersByRelevance(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r31) {
            r30 = this;
            r0 = r30
            r1 = r31
            r2 = 1
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38261
            if (r3 == 0) goto L18
            r3 = r1
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$1 r3 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38261) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L18
            int r4 = r4 - r5
            r3.label = r4
            goto L1d
        L18:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$1 r3 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$1
            r3.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r3.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 6
            java.lang.String r10 = "toSuspendable(...)"
            r11 = 0
            r12 = 0
            if (r5 == 0) goto L88
            if (r5 == r2) goto L76
            if (r5 == r8) goto L65
            if (r5 == r7) goto L4e
            if (r5 != r6) goto L46
            java.lang.Object r0 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r4 = r3.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            java.lang.Object r3 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            p020ai.r.b(r1)
            goto L171
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            java.lang.Object r0 = r3.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r5 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            java.lang.Object r7 = r3.L$1
            N6.i$a r7 = (N6.i.a) r7
            java.lang.Object r8 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r8 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r8
            p020ai.r.b(r1)
            r13 = r0
            r0 = r5
            goto L134
        L65:
            java.lang.Object r0 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r5 = r3.L$1
            N6.i$a r5 = (N6.i.a) r5
            java.lang.Object r8 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r8 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r8
            p020ai.r.b(r1)
            goto Lf9
        L76:
            java.lang.Object r0 = r3.L$1
            N6.i$a r0 = (N6.i.a) r0
            java.lang.Object r5 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r5 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r5
            p020ai.r.b(r1)
            r29 = r1
            r1 = r0
            r0 = r5
            r5 = r29
            goto Lbb
        L88:
            p020ai.r.b(r1)
            N6.i$a r1 = new N6.i$a
            r1.<init>()
            r1.f13197p = r2
            N6.l$a r5 = N6.l.a.BY_DATE_ADDED
            N6.l$b r13 = N6.l.b.DESCENDING_ORDER
            N6.l r14 = new N6.l
            r14.<init>(r5, r13)
            r1.f13176a = r14
            com.apple.android.medialibrary.library.MediaLibrary r5 = r0.mlInstance()
            if (r5 == 0) goto Lac
            N6.g r13 = r1.a()
            zh.m r5 = r5.R(r13)
            goto Lad
        Lac:
            r5 = r12
        Lad:
            r3.L$0 = r0
            r3.L$1 = r1
            r3.label = r2
            java.lang.Object r5 = p515z9.j.b(r5, r3)
            if (r5 != r4) goto Lbb
            goto L16d
        Lbb:
            kotlin.jvm.internal.l.f(r5, r10)
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = C9.G.p(r5, r11, r12, r9)     // Catch: java.lang.Throwable -> L473
            r5.release()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            N6.l$a r5 = N6.l.a.BY_DATE_PLAYED
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r5, r14)
            r1.f13176a = r15
            com.apple.android.medialibrary.library.MediaLibrary r5 = r0.mlInstance()
            if (r5 == 0) goto Le3
            N6.g r14 = r1.a()
            zh.m r5 = r5.R(r14)
            goto Le4
        Le3:
            r5 = r12
        Le4:
            r3.L$0 = r0
            r3.L$1 = r1
            r3.L$2 = r13
            r3.label = r8
            java.lang.Object r5 = p515z9.j.b(r5, r3)
            if (r5 != r4) goto Lf4
            goto L16d
        Lf4:
            r8 = r5
            r5 = r1
            r1 = r8
            r8 = r0
            r0 = r13
        Lf9:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L46c
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            N6.l$a r1 = N6.l.a.BY_DATE_MODIFIED
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r1, r14)
            r5.f13176a = r15
            com.apple.android.medialibrary.library.MediaLibrary r1 = r8.mlInstance()
            if (r1 == 0) goto L121
            N6.g r14 = r5.a()
            zh.m r1 = r1.R(r14)
            goto L122
        L121:
            r1 = r12
        L122:
            r3.L$0 = r8
            r3.L$1 = r5
            r3.L$2 = r0
            r3.L$3 = r13
            r3.label = r7
            java.lang.Object r1 = p515z9.j.b(r1, r3)
            if (r1 != r4) goto L133
            goto L16d
        L133:
            r7 = r5
        L134:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L465
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            N6.l$a r1 = N6.l.a.BY_PLAYBACK_INFO
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r1, r14)
            r7.f13176a = r15
            com.apple.android.medialibrary.library.MediaLibrary r1 = r8.mlInstance()
            if (r1 == 0) goto L15c
            N6.g r7 = r7.a()
            zh.m r1 = r1.R(r7)
            goto L15d
        L15c:
            r1 = r12
        L15d:
            r3.L$0 = r0
            r3.L$1 = r13
            r3.L$2 = r5
            r3.L$3 = r12
            r3.label = r6
            java.lang.Object r1 = p515z9.j.b(r1, r3)
            if (r1 != r4) goto L16e
        L16d:
            return r4
        L16e:
            r3 = r0
            r0 = r5
            r4 = r13
        L171:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L45e
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            if (r3 == 0) goto L187
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r3.getData()
            if (r1 != 0) goto L189
        L187:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L189:
            if (r4 == 0) goto L191
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r4.getData()
            if (r3 != 0) goto L193
        L191:
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L193:
            java.lang.Object[] r1 = p242la.C5335f0.F(r1, r3)
            if (r0 == 0) goto L19f
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            if (r0 != 0) goto L1a1
        L19f:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L1a1:
            java.lang.Object[] r0 = p242la.C5335f0.F(r1, r0)
            if (r5 == 0) goto L1ad
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r5.getData()
            if (r1 != 0) goto L1af
        L1ad:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L1af:
            java.lang.Object[] r0 = p242la.C5335f0.F(r0, r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r0.length
            r5 = r11
        L1bf:
            if (r5 >= r4) goto L1d5
            r6 = r0[r5]
            r7 = r6
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            java.lang.String r7 = r7.getId()
            boolean r7 = r1.add(r7)
            if (r7 == 0) goto L1d3
            r3.add(r6)
        L1d3:
            int r5 = r5 + r2
            goto L1bf
        L1d5:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L458
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes"
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getDateCreated()
        L1fb:
            r15 = r5
        L1fc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getDateCreated()
            int r1 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            if (r1 >= 0) goto L1fc
            goto L1fb
        L21f:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L452
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getDateCreated()
        L241:
            r13 = r5
        L242:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L265
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getDateCreated()
            int r1 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r1 <= 0) goto L242
            goto L241
        L265:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L44c
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastDatePlayed()
        L287:
            r19 = r5
        L289:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2ac
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastDatePlayed()
            int r1 = (r19 > r5 ? 1 : (r19 == r5 ? 0 : -1))
            if (r1 >= 0) goto L289
            goto L287
        L2ac:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L446
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastDatePlayed()
        L2ce:
            r17 = r5
        L2d0:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2f3
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastDatePlayed()
            int r1 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r1 <= 0) goto L2d0
            goto L2ce
        L2f3:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L440
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getPlayCount()
        L315:
            r23 = r5
        L317:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L33a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getPlayCount()
            int r1 = (r23 > r5 ? 1 : (r23 == r5 ? 0 : -1))
            if (r1 >= 0) goto L317
            goto L315
        L33a:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L43a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getPlayCount()
        L35c:
            r21 = r5
        L35e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L381
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getPlayCount()
            int r1 = (r21 > r5 ? 1 : (r21 == r5 ? 0 : -1))
            if (r1 <= 0) goto L35e
            goto L35c
        L381:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L434
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastModifiedDate()
        L3a3:
            r27 = r5
        L3a5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3c8
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastModifiedDate()
            int r1 = (r27 > r5 ? 1 : (r27 == r5 ? 0 : -1))
            if (r1 >= 0) goto L3a5
            goto L3a3
        L3c8:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L42e
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastModifiedDate()
        L3ea:
            r25 = r5
        L3ec:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L40f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Playlist r1 = (com.apple.android.music.mediaapi.models.Playlist) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r1
            long r5 = r1.getLastModifiedDate()
            int r1 = (r25 > r5 ? 1 : (r25 == r5 ? 0 : -1))
            if (r1 <= 0) goto L3ec
            goto L3ea
        L40f:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1 r12 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1
            r12.<init>(r13, r15, r17, r19, r21, r23, r25, r27)
            java.util.List r0 = p042bi.v.E0(r3, r12)
            r0.size()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r1.<init>()
            java.util.Collection r0 = (java.util.Collection) r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            r1.setData(r0)
            return r1
        L42e:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L434:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L43a:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L440:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L446:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L44c:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L452:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L458:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L45e:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L465:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L46c:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L473:
            r0 = move-exception
            r5.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
    }

    public static /* synthetic */ java.lang.Object queryItemsFromAlbum$default(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, M6.d r1, N6.g r2, int r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r3 = 0
        L5:
            java.lang.Object r0 = r0.queryItemsFromAlbum(r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ java.lang.Object queryItemsFromPlaylist$default(com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r0, M6.d r1, N6.g r2, int r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r3 = 0
        L5:
            java.lang.Object r0 = r0.queryItemsFromPlaylist(r1, r2, r3, r4)
            return r0
    }

    private final java.lang.Object queryTracksByRelevance(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r31) {
            r30 = this;
            r0 = r30
            r1 = r31
            r2 = 1
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38271
            if (r3 == 0) goto L18
            r3 = r1
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$1 r3 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38271) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L18
            int r4 = r4 - r5
            r3.label = r4
            goto L1d
        L18:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$1 r3 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$1
            r3.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r3.result
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 4
            r7 = 3
            r8 = 2
            r9 = 6
            java.lang.String r10 = "toSuspendable(...)"
            r11 = 0
            r12 = 0
            if (r5 == 0) goto L88
            if (r5 == r2) goto L76
            if (r5 == r8) goto L65
            if (r5 == r7) goto L4e
            if (r5 != r6) goto L46
            java.lang.Object r0 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r4 = r3.L$1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r4 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r4
            java.lang.Object r3 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaApiResponse r3 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r3
            p020ai.r.b(r1)
            goto L17c
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4e:
            java.lang.Object r0 = r3.L$3
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r5 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            java.lang.Object r7 = r3.L$1
            N6.f$a r7 = (N6.f.a) r7
            java.lang.Object r8 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r8 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r8
            p020ai.r.b(r1)
            r13 = r0
            r0 = r5
            goto L13a
        L65:
            java.lang.Object r0 = r3.L$2
            com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
            java.lang.Object r5 = r3.L$1
            N6.f$a r5 = (N6.f.a) r5
            java.lang.Object r8 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r8 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r8
            p020ai.r.b(r1)
            goto Lfe
        L76:
            java.lang.Object r0 = r3.L$1
            N6.f$a r0 = (N6.f.a) r0
            java.lang.Object r5 = r3.L$0
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder r5 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder) r5
            p020ai.r.b(r1)
            r29 = r1
            r1 = r0
            r0 = r5
            r5 = r29
            goto Lbf
        L88:
            p020ai.r.b(r1)
            N6.f$a r1 = new N6.f$a
            r1.<init>()
            N6.g$c r5 = N6.g.c.MediaTypeSong
            r1.c(r5)
            N6.l$a r5 = N6.l.a.BY_RECENTLY_ADDED
            N6.l$b r13 = N6.l.b.DESCENDING_ORDER
            N6.l r14 = new N6.l
            r14.<init>(r5, r13)
            r1.f13176a = r14
            com.apple.android.medialibrary.library.MediaLibrary r5 = r0.mlInstance()
            if (r5 == 0) goto Lb0
            N6.f r13 = new N6.f
            r13.<init>(r1)
            zh.m r5 = r5.g(r13)
            goto Lb1
        Lb0:
            r5 = r12
        Lb1:
            r3.L$0 = r0
            r3.L$1 = r1
            r3.label = r2
            java.lang.Object r5 = p515z9.j.b(r5, r3)
            if (r5 != r4) goto Lbf
            goto L178
        Lbf:
            kotlin.jvm.internal.l.f(r5, r10)
            com.apple.android.medialibrary.results.l r5 = (com.apple.android.medialibrary.results.l) r5
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = C9.G.p(r5, r11, r12, r9)     // Catch: java.lang.Throwable -> L47e
            r5.release()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            N6.l$a r5 = N6.l.a.BY_DATE_PLAYED
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r5, r14)
            r1.f13176a = r15
            com.apple.android.medialibrary.library.MediaLibrary r5 = r0.mlInstance()
            if (r5 == 0) goto Le8
            N6.f r14 = new N6.f
            r14.<init>(r1)
            zh.m r5 = r5.g(r14)
            goto Le9
        Le8:
            r5 = r12
        Le9:
            r3.L$0 = r0
            r3.L$1 = r1
            r3.L$2 = r13
            r3.label = r8
            java.lang.Object r5 = p515z9.j.b(r5, r3)
            if (r5 != r4) goto Lf9
            goto L178
        Lf9:
            r8 = r5
            r5 = r1
            r1 = r8
            r8 = r0
            r0 = r13
        Lfe:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r13 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L477
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            N6.l$a r1 = N6.l.a.BY_PLAYBACK_INFO
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r1, r14)
            r5.f13176a = r15
            com.apple.android.medialibrary.library.MediaLibrary r1 = r8.mlInstance()
            if (r1 == 0) goto L127
            N6.f r14 = new N6.f
            r14.<init>(r5)
            zh.m r1 = r1.g(r14)
            goto L128
        L127:
            r1 = r12
        L128:
            r3.L$0 = r8
            r3.L$1 = r5
            r3.L$2 = r0
            r3.L$3 = r13
            r3.label = r7
            java.lang.Object r1 = p515z9.j.b(r1, r3)
            if (r1 != r4) goto L139
            goto L178
        L139:
            r7 = r5
        L13a:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L470
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            N6.l$a r1 = N6.l.a.BY_RECENTLY_DOWNLOADED
            N6.l$b r14 = N6.l.b.DESCENDING_ORDER
            N6.l r15 = new N6.l
            r15.<init>(r1, r14)
            r7.f13176a = r15
            N6.g$a r1 = N6.g.a.Downloaded
            r7.f13178c = r1
            com.apple.android.medialibrary.library.MediaLibrary r1 = r8.mlInstance()
            if (r1 == 0) goto L167
            N6.f r8 = new N6.f
            r8.<init>(r7)
            zh.m r1 = r1.g(r8)
            goto L168
        L167:
            r1 = r12
        L168:
            r3.L$0 = r0
            r3.L$1 = r13
            r3.L$2 = r5
            r3.L$3 = r12
            r3.label = r6
            java.lang.Object r1 = p515z9.j.b(r1, r3)
            if (r1 != r4) goto L179
        L178:
            return r4
        L179:
            r3 = r0
            r0 = r5
            r4 = r13
        L17c:
            kotlin.jvm.internal.l.f(r1, r10)
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = C9.G.p(r1, r11, r12, r9)     // Catch: java.lang.Throwable -> L469
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            if (r3 == 0) goto L192
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r3.getData()
            if (r1 != 0) goto L194
        L192:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L194:
            if (r4 == 0) goto L19c
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r4.getData()
            if (r3 != 0) goto L19e
        L19c:
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L19e:
            java.lang.Object[] r1 = p242la.C5335f0.F(r1, r3)
            if (r0 == 0) goto L1aa
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
            if (r0 != 0) goto L1ac
        L1aa:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L1ac:
            java.lang.Object[] r0 = p242la.C5335f0.F(r1, r0)
            if (r5 == 0) goto L1b8
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r5.getData()
            if (r1 != 0) goto L1ba
        L1b8:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
        L1ba:
            java.lang.Object[] r0 = p242la.C5335f0.F(r0, r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r0.length
            r5 = r11
        L1ca:
            if (r5 >= r4) goto L1e0
            r6 = r0[r5]
            r7 = r6
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            java.lang.String r7 = r7.getId()
            boolean r7 = r1.add(r7)
            if (r7 == 0) goto L1de
            r3.add(r6)
        L1de:
            int r5 = r5 + r2
            goto L1ca
        L1e0:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L463
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song"
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes"
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateAdded()
        L206:
            r15 = r5
        L207:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateAdded()
            int r1 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            if (r1 >= 0) goto L207
            goto L206
        L22a:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L45d
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateAdded()
        L24c:
            r13 = r5
        L24d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L270
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateAdded()
            int r1 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            if (r1 <= 0) goto L24d
            goto L24c
        L270:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L457
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDatePlayed()
        L292:
            r19 = r5
        L294:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b7
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDatePlayed()
            int r1 = (r19 > r5 ? 1 : (r19 == r5 ? 0 : -1))
            if (r1 >= 0) goto L294
            goto L292
        L2b7:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L451
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDatePlayed()
        L2d9:
            r17 = r5
        L2db:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2fe
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDatePlayed()
            int r1 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r1 <= 0) goto L2db
            goto L2d9
        L2fe:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L44b
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getPlayCount()
        L320:
            r23 = r5
        L322:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L345
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getPlayCount()
            int r1 = (r23 > r5 ? 1 : (r23 == r5 ? 0 : -1))
            if (r1 >= 0) goto L322
            goto L320
        L345:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L445
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getPlayCount()
        L367:
            r21 = r5
        L369:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L38c
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getPlayCount()
            int r1 = (r21 > r5 ? 1 : (r21 == r5 ? 0 : -1))
            if (r1 <= 0) goto L369
            goto L367
        L38c:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L43f
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateDownloaded()
        L3ae:
            r27 = r5
        L3b0:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3d3
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateDownloaded()
            int r1 = (r27 > r5 ? 1 : (r27 == r5 ? 0 : -1))
            if (r1 >= 0) goto L3b0
            goto L3ae
        L3d3:
            java.util.Iterator r0 = r3.iterator()
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L439
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateDownloaded()
        L3f5:
            r25 = r5
        L3f7:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L41a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            kotlin.jvm.internal.l.e(r1, r2)
            com.apple.android.music.mediaapi.models.Song r1 = (com.apple.android.music.mediaapi.models.Song) r1
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r1.getLibraryAttributes()
            kotlin.jvm.internal.l.e(r1, r4)
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r1
            long r5 = r1.getDateDownloaded()
            int r1 = (r25 > r5 ? 1 : (r25 == r5 ? 0 : -1))
            if (r1 <= 0) goto L3f7
            goto L3f5
        L41a:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1 r12 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1
            r12.<init>(r13, r15, r17, r19, r21, r23, r25, r27)
            java.util.List r0 = p042bi.v.E0(r3, r12)
            r0.size()
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = new com.apple.android.music.mediaapi.repository.MediaApiResponse
            r1.<init>()
            java.util.Collection r0 = (java.util.Collection) r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = new com.apple.android.music.mediaapi.models.MediaEntity[r11]
            java.lang.Object[] r0 = r0.toArray(r2)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            r1.setData(r0)
            return r1
        L439:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L43f:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L445:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L44b:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L451:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L457:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L45d:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L463:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L469:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L470:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L477:
            r0 = move-exception
            r1.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
        L47e:
            r0 = move-exception
            r5.release()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            throw r0
    }

    public final Qj.InterfaceC1832g<p452w6.c> cloudServiceFlow() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = r0.mlInstance()
            if (r0 == 0) goto L11
            Xh.b r0 = r0.A()
            if (r0 == 0) goto L11
            Qj.b r0 = p515z9.j.a(r0)
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final int getDefaultPageSize() {
            r0 = this;
            int r0 = r0.defaultPageSize
            return r0
    }

    public final java.lang.Object getLibraryContainerSize(M6.d r6, N6.g r7, kotlin.coroutines.Continuation<? super java.lang.Integer> r8) {
            r5 = this;
            boolean r0 = r8 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getLibraryContainerSize$1 r0 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getLibraryContainerSize$1 r0 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getLibraryContainerSize$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            p020ai.r.b(r8)
            goto L62
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            p020ai.r.b(r8)
            goto L81
        L36:
            p020ai.r.b(r8)
            com.apple.android.medialibrary.library.MediaLibrary$e r8 = r6.c()
            if (r8 != 0) goto L41
            r8 = -1
            goto L49
        L41:
            int[] r2 = com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r8 = r2[r8]
        L49:
            r2 = 0
            if (r8 == r4) goto L6e
            if (r8 == r3) goto L4f
            return r2
        L4f:
            com.apple.android.medialibrary.library.MediaLibrary r5 = r5.mlInstance()
            if (r5 == 0) goto L59
            zh.m r2 = r5.d(r6, r7)
        L59:
            r0.label = r3
            java.lang.Object r8 = p515z9.j.b(r2, r0)
            if (r8 != r1) goto L62
            goto L80
        L62:
            com.apple.android.medialibrary.results.l r8 = (com.apple.android.medialibrary.results.l) r8
            int r5 = r8.getItemCount()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
        L6e:
            com.apple.android.medialibrary.library.MediaLibrary r5 = r5.mlInstance()
            if (r5 == 0) goto L78
            zh.m r2 = r5.e(r6, r7)
        L78:
            r0.label = r4
            java.lang.Object r8 = p515z9.j.b(r2, r0)
            if (r8 != r1) goto L81
        L80:
            return r1
        L81:
            com.apple.android.medialibrary.results.l r8 = (com.apple.android.medialibrary.results.l) r8
            int r5 = r8.getItemCount()
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
    }

    public final Qj.InterfaceC1832g<p434v6.c> libraryEntityChangedFlow() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = r0.mlInstance()
            if (r0 == 0) goto L11
            Xh.b r0 = r0.y()
            if (r0 == 0) goto L11
            Qj.b r0 = p515z9.j.a(r0)
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> libraryLoadFlow() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = r0.mlInstance()
            if (r0 == 0) goto L11
            Xh.c r0 = r0.i()
            if (r0 == 0) goto L11
            Qj.b r0 = p515z9.j.a(r0)
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final com.apple.android.medialibrary.library.MediaLibrary mlInstance() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            return r0
    }

    public final Qj.InterfaceC1832g<com.apple.android.medialibrary.results.l> playbackHistoryFlow() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = r0.mlInstance()
            if (r0 == 0) goto L11
            Xh.b r0 = r0.S()
            if (r0 == 0) goto L11
            Qj.b r0 = p515z9.j.a(r0)
            return r0
        L11:
            r0 = 0
            return r0
    }

    public final java.lang.Object queryAlbumsFromArtist(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ALBUMS_FROM_ARTIST
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryAlbumsFromComposer(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ALBUMS_FROM_COMPOSER
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryAlbumsFromGenre(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ALBUMS_FROM_GENRE
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryAlbumsFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ALBUMS_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryArtistsFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ARTISTS_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryArtworkForItems(java.util.List<? extends M6.d> r1, com.apple.android.medialibrary.library.MediaLibrary.c r2, boolean r3, kotlin.coroutines.Continuation<? super p434v6.a> r4) {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = r0.mlInstance()
            if (r0 == 0) goto Lb
            zh.m r0 = r0.w(r1, r2, r3)
            goto Lc
        Lb:
            r0 = 0
        Lc:
            Dc.a r1 = new Dc.a
            r2 = 6
            r1.<init>(r2)
            java.lang.Object r0 = p515z9.j.c(r0, r1, r4)
            return r0
    }

    public final java.lang.Object queryArtworkForItems(java.util.List<? extends M6.d> r2, kotlin.coroutines.Continuation<? super p434v6.a> r3) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary r1 = r1.mlInstance()
            if (r1 == 0) goto Lb
            zh.m r1 = r1.q(r2)
            goto Lc
        Lb:
            r1 = 0
        Lc:
            S.z1 r2 = new S.z1
            r0 = 4
            r2.<init>(r0)
            java.lang.Object r1 = p515z9.j.c(r1, r2, r3)
            return r1
    }

    public final java.lang.Object queryByRelevance(java.util.List<? extends com.apple.android.medialibrary.library.MediaLibrary.e> r11, kotlin.coroutines.Continuation<? super java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, com.apple.android.music.mediaapi.repository.MediaApiResponse>> r12) {
            r10 = this;
            boolean r0 = r12 instanceof com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38241
            if (r0 == 0) goto L13
            r0 = r12
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$1 r0 = (com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C38241) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$1 r0 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$1
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r10 = r0.L$0
            kotlin.jvm.internal.F r10 = (kotlin.jvm.internal.F) r10
            p020ai.r.b(r12)
            goto L69
        L2b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L33:
            kotlin.jvm.internal.F r8 = J3.C1367y.a(r12)
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            r8.f62969a = r12
            kotlin.jvm.internal.F r6 = new kotlin.jvm.internal.F
            r6.<init>()
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            r6.f62969a = r12
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Set r11 = p042bi.v.R0(r11)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.List r5 = p042bi.v.M0(r11)
            com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2 r4 = new com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2
            r9 = 0
            r7 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            r0.L$0 = r8
            r0.label = r3
            java.lang.Object r10 = Nj.H.e(r4, r0)
            if (r10 != r1) goto L68
            return r1
        L68:
            r10 = r8
        L69:
            T r10 = r10.f62969a
            return r10
    }

    public final java.lang.Object queryComposersFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.COMPOSERS_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryEntitiesFromLibrary(java.util.Map<com.apple.android.medialibrary.library.MediaLibrary.e, ? extends N6.g> r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.NONE
            r8 = 46
            r9 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r0 = r10
            r5 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryGenresFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.GENRES_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryItemMetadata(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ITEM_METADATA
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryItemsFromAlbum(M6.d r11, N6.g r12, int r13, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r14) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ITEMS_FROM_ALBUM
            r8 = 24
            r9 = 0
            r4 = 0
            r5 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r6 = r13
            r7 = r14
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryItemsFromArtist(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ITEMS_FROM_ARTIST
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryItemsFromComposer(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ITEMS_FROM_COMPOSER
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryItemsFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ITEMS_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryItemsFromPlaylist(M6.d r11, N6.g r12, int r13, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r14) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ITEMS_FROM_PLAYLIST
            r8 = 24
            r9 = 0
            r4 = 0
            r5 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r6 = r13
            r7 = r14
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryItemsMetadata(java.util.List<? extends M6.d> r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.ITEMS_METADATA
            r8 = 52
            r9 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r4 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryPlaylistFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.PLAYLISTS_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryTVEpisodesFromSeason(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.TVEPISODES_FROM_SEASON
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryTVSeasonsFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.TVSEASONS_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryTVSeasonsFromShow(M6.d r11, N6.g r12, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r13) {
            r10 = this;
            N6.h$b r1 = N6.h.b.TVSEASONS_FROM_SHOW
            r8 = 56
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r3 = r11
            r2 = r12
            r7 = r13
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final java.lang.Object queryTVShowsFromLibrary(N6.g r11, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r12) {
            r10 = this;
            N6.h$b r1 = N6.h.b.TVSHOWS_FROM_LIBRARY
            r8 = 60
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r10
            r2 = r11
            r7 = r12
            java.lang.Object r10 = getMediaApiResponse$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }

    public final void setDefaultPageSize(int r1) {
            r0 = this;
            r0.defaultPageSize = r1
            return
    }

    public final void setPageSize(int r1) {
            r0 = this;
            r0.defaultPageSize = r1
            return
    }

    public final Qj.InterfaceC1832g<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> stateFlow() {
            r0 = this;
            com.apple.android.medialibrary.library.MediaLibrary r0 = r0.mlInstance()
            if (r0 == 0) goto L11
            Xh.c r0 = r0.f()
            if (r0 == 0) goto L11
            Qj.b r0 = p515z9.j.a(r0)
            return r0
        L11:
            r0 = 0
            return r0
    }
}
