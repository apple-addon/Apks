package com.apple.android.music.mediaapi.repository;

import Ba.X;
import J3.C1367y;
import M6.d;
import N6.f;
import N6.g;
import N6.h;
import Nj.C1727u0;
import Nj.G;
import Nj.H;
import Nj.K;
import Nj.N;
import Qj.InterfaceC1832g;
import S.z1;
import android.util.Log;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p042bi.x;
import p042bi.y;
import p150gi.e;
import p150gi.i;
import p242la.C5335f0;
import p308oi.p;
import p515z9.j;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\n\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000b\u0010\bJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0012\u0010\bJ,\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0010J,\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0017\u0010\u0015J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\u0010J\"\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0019\u0010\u0010J\"\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001a\u0010\u0010J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001b\u0010\u0010J\"\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001c\u0010\u0010J(\u0010\u001f\u001a\u0004\u0018\u00010\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b!\u0010\bJ\u001a\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\"\u0010\bJ\"\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b#\u0010\u0010J\"\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b$\u0010\u0010J(\u0010(\u001a\u0004\u0018\u00010\u00062\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\b(\u0010)J \u0010+\u001a\u0004\u0018\u00010*2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0086@¢\u0006\u0004\b+\u0010,J0\u0010+\u001a\u0004\u0018\u00010*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0086@¢\u0006\u0004\b+\u00102J*\u00104\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00060%2\f\u00103\u001a\b\u0012\u0004\u0012\u00020&0\u001dH\u0086@¢\u0006\u0004\b4\u0010,J\u0015\u00107\u001a\u0002062\u0006\u00105\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u000109¢\u0006\u0004\b>\u0010<J\u0015\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u000109¢\u0006\u0004\b@\u0010<J\u0015\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u000109¢\u0006\u0004\bB\u0010<J\u0015\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u000109¢\u0006\u0004\bD\u0010<J\u000f\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bF\u0010GJ6\u0010M\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\u001c\u0010L\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060K\u0012\u0006\u0012\u0004\u0018\u00010\u00010JH\u0082@¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bQ\u0010PJ\u0010\u0010R\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bR\u0010PJ\u0010\u0010S\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bS\u0010PJf\u0010V\u001a\u0004\u0018\u00010\u00062\u0006\u0010U\u001a\u00020T2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001d2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%2\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u00108¨\u0006^"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;", "", "<init>", "()V", "LN6/g;", "queryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryItemsFromLibrary", "(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAlbumsFromLibrary", "queryArtistsFromLibrary", "queryPlaylistFromLibrary", "LM6/d;", "itemInfo", "", "getLibraryContainerSize", "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryGenresFromLibrary", "queryComposersFromLibrary", "offset", "queryItemsFromAlbum", "(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryItemsFromArtist", "queryItemsFromPlaylist", "queryAlbumsFromArtist", "queryAlbumsFromGenre", "queryAlbumsFromComposer", "queryItemsFromComposer", "queryItemMetadata", "", "itemInfoList", "queryItemsMetadata", "(Ljava/util/List;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTVShowsFromLibrary", "queryTVSeasonsFromLibrary", "queryTVSeasonsFromShow", "queryTVEpisodesFromSeason", "", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "queryParamsMap", "queryEntitiesFromLibrary", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv6/a;", "queryArtworkForItems", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "items", "Lcom/apple/android/medialibrary/library/MediaLibrary$c;", "artworkType", "", "withUrlsFromCloud", "(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entityTypes", "queryByRelevance", "pageSize", "", "setPageSize", "(I)V", "LQj/g;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "stateFlow", "()LQj/g;", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "libraryLoadFlow", "Lw6/c;", "cloudServiceFlow", "Lcom/apple/android/medialibrary/results/l;", "playbackHistoryFlow", "Lv6/c;", "libraryEntityChangedFlow", "Lcom/apple/android/medialibrary/library/MediaLibrary;", "mlInstance", "()Lcom/apple/android/medialibrary/library/MediaLibrary;", "", "name", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "queryByRelevanceOrEmpty", "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAlbumsByRelevance", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryContainersByRelevance", "queryArtistsByRelevance", "queryTracksByRelevance", "LN6/h$b;", "queryType", "getMediaApiResponse", "(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultPageSize", "I", "getDefaultPageSize", "()I", "setDefaultPageSize", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaLibraryFacadeHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MediaLibraryFacadeHolder";
    private static MediaLibraryFacadeHolder instance;
    private int defaultPageSize = 100;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;", "", "<init>", "()V", "instance", "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;", "getInstance", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final MediaLibraryFacadeHolder getInstance() {
            if (MediaLibraryFacadeHolder.instance == null) {
                MediaLibraryFacadeHolder.instance = new MediaLibraryFacadeHolder();
            }
            MediaLibraryFacadeHolder mediaLibraryFacadeHolder = MediaLibraryFacadeHolder.instance;
            l.d(mediaLibraryFacadeHolder);
            return mediaLibraryFacadeHolder;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MediaLibrary.e.values().length];
            try {
                iArr[MediaLibrary.e.EntityTypeContainer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaLibrary.e.EntityTypeAlbum.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[h.b.values().length];
            try {
                iArr2[h.b.ITEMS_FROM_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[h.b.ALBUMS_FROM_LIBRARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[h.b.ARTISTS_FROM_LIBRARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[h.b.PLAYLISTS_FROM_LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[h.b.GENRES_FROM_LIBRARY.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[h.b.COMPOSERS_FROM_LIBRARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[h.b.ITEMS_FROM_ALBUM.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[h.b.ITEMS_FROM_ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[h.b.ITEMS_FROM_PLAYLIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[h.b.ALBUMS_FROM_ARTIST.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[h.b.ALBUMS_FROM_GENRE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[h.b.ALBUMS_FROM_COMPOSER.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[h.b.ITEMS_FROM_COMPOSER.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[h.b.ITEM_METADATA.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[h.b.ITEMS_METADATA.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[h.b.TVSHOWS_FROM_LIBRARY.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[h.b.TVSEASONS_FROM_LIBRARY.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[h.b.TVSEASONS_FROM_SHOW.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[h.b.TVEPISODES_FROM_SEASON.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[h.b.NONE.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getLibraryContainerSize$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {67, 68}, m = "getLibraryContainerSize")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.getLibraryContainerSize(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getMediaApiResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {556}, m = "getMediaApiResponse")
    public static final class C38211 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C38211(Continuation<? super C38211> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.getMediaApiResponse(null, null, null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {BR.isDarkBackground, BR.isDownloading, BR.isExplicit}, m = "queryAlbumsByRelevance")
    public static final class C38221 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C38221(Continuation<? super C38221> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryAlbumsByRelevance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {337, 341, 345, BR.queueItem}, m = "queryArtistsByRelevance")
    public static final class C38231 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C38231(Continuation<? super C38231> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryArtistsByRelevance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {BR.horizontalMargin}, m = "queryByRelevance")
    public static final class C38241 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C38241(Continuation<? super C38241> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryByRelevance(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2", f = "MediaLibraryFacadeHolder.kt", l = {BR.impressionIds}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ F<Map<MediaLibrary.e, N<MediaApiResponse>>> $asyncOperationsMap;
        final /* synthetic */ List<MediaLibrary.e> $distinctEntityTypes;
        final /* synthetic */ F<Map<MediaLibrary.e, MediaApiResponse>> $results;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ MediaLibraryFacadeHolder this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MediaLibrary.e.values().length];
                try {
                    iArr[MediaLibrary.e.EntityTypeAlbum.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MediaLibrary.e.EntityTypeContainer.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MediaLibrary.e.EntityTypeArtist.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MediaLibrary.e.EntityTypeTrack.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(List<? extends MediaLibrary.e> list, F<Map<MediaLibrary.e, N<MediaApiResponse>>> f10, MediaLibraryFacadeHolder mediaLibraryFacadeHolder, F<Map<MediaLibrary.e, MediaApiResponse>> f11, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$distinctEntityTypes = list;
            this.$asyncOperationsMap = f10;
            this.this$0 = mediaLibraryFacadeHolder;
            this.$results = f11;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$distinctEntityTypes, this.$asyncOperationsMap, this.this$0, this.$results, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:28:0x00f7 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00f5 -> B:29:0x00f8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 265
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {BR.hasOwnerRequestedToFollow}, m = "queryByRelevanceOrEmpty")
    public static final class C38251 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C38251(Continuation<? super C38251> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryByRelevanceOrEmpty(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {BR.lineSpacing, BR.loaderMessage, BR.margin, BR.maskShapeAppearanceOverlayResource}, m = "queryContainersByRelevance")
    public static final class C38261 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C38261(Continuation<? super C38261> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryContainersByRelevance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", f = "MediaLibraryFacadeHolder.kt", l = {402, BR.softKeyboardHeight, 410, BR.stationProviderName}, m = "queryTracksByRelevance")
    public static final class C38271 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C38271(Continuation<? super C38271> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryTracksByRelevance(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMediaApiResponse(h.b bVar, g gVar, d dVar, List<? extends d> list, Map<MediaLibrary.e, ? extends g> map, int i10, Continuation<? super MediaApiResponse> continuation) {
        C38211 c38211;
        m<com.apple.android.medialibrary.results.l> mVarG;
        if (continuation instanceof C38211) {
            c38211 = (C38211) continuation;
            int i11 = c38211.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c38211.label = i11 - Integer.MIN_VALUE;
            } else {
                c38211 = new C38211(continuation);
            }
        } else {
            c38211 = new C38211(continuation);
        }
        Object objC = c38211.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = c38211.label;
        if (i12 == 0) {
            r.b(objC);
            if (mlInstance() != null) {
                switch (WhenMappings.$EnumSwitchMapping$1[bVar.ordinal()]) {
                    case 1:
                        MediaLibrary mediaLibraryMlInstance = mlInstance();
                        if (mediaLibraryMlInstance == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance.g(gVar);
                        }
                        break;
                    case 2:
                        MediaLibrary mediaLibraryMlInstance2 = mlInstance();
                        if (mediaLibraryMlInstance2 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance2.v(gVar);
                        }
                        break;
                    case 3:
                        MediaLibrary mediaLibraryMlInstance3 = mlInstance();
                        if (mediaLibraryMlInstance3 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance3.h(gVar);
                        }
                        break;
                    case 4:
                        MediaLibrary mediaLibraryMlInstance4 = mlInstance();
                        if (mediaLibraryMlInstance4 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance4.R(gVar);
                        }
                        break;
                    case 5:
                        MediaLibrary mediaLibraryMlInstance5 = mlInstance();
                        if (mediaLibraryMlInstance5 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance5.O(gVar);
                        }
                        break;
                    case 6:
                        MediaLibrary mediaLibraryMlInstance6 = mlInstance();
                        if (mediaLibraryMlInstance6 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance6.L(gVar);
                        }
                        break;
                    case 7:
                        MediaLibrary mediaLibraryMlInstance7 = mlInstance();
                        if (mediaLibraryMlInstance7 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance7.d(dVar, gVar);
                        }
                        break;
                    case 8:
                        MediaLibrary mediaLibraryMlInstance8 = mlInstance();
                        if (mediaLibraryMlInstance8 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance8.k(dVar, gVar);
                        }
                        break;
                    case 9:
                        MediaLibrary mediaLibraryMlInstance9 = mlInstance();
                        if (mediaLibraryMlInstance9 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance9.e(dVar, gVar);
                        }
                        break;
                    case 10:
                        MediaLibrary mediaLibraryMlInstance10 = mlInstance();
                        mVarG = mediaLibraryMlInstance10 != null ? mediaLibraryMlInstance10.t(dVar, gVar) : null;
                        Type.LIBRARY_ALBUM.getType();
                        break;
                    case 11:
                        MediaLibrary mediaLibraryMlInstance11 = mlInstance();
                        mVarG = mediaLibraryMlInstance11 != null ? mediaLibraryMlInstance11.M(dVar, gVar) : null;
                        Type.LIBRARY_ALBUM.getType();
                        break;
                    case 12:
                        MediaLibrary mediaLibraryMlInstance12 = mlInstance();
                        mVarG = mediaLibraryMlInstance12 != null ? mediaLibraryMlInstance12.H(dVar, gVar) : null;
                        Type.LIBRARY_ALBUM.getType();
                        break;
                    case 13:
                        MediaLibrary mediaLibraryMlInstance13 = mlInstance();
                        if (mediaLibraryMlInstance13 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance13.N(dVar, gVar);
                        }
                        break;
                    case 14:
                        MediaLibrary mediaLibraryMlInstance14 = mlInstance();
                        if (mediaLibraryMlInstance14 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance14.C(dVar, gVar);
                        }
                        break;
                    case 15:
                        MediaLibrary mediaLibraryMlInstance15 = mlInstance();
                        if (mediaLibraryMlInstance15 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance15.D(list, gVar);
                        }
                        break;
                    case 16:
                        MediaLibrary mediaLibraryMlInstance16 = mlInstance();
                        if (mediaLibraryMlInstance16 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance16.K(gVar);
                        }
                        break;
                    case 17:
                        MediaLibrary mediaLibraryMlInstance17 = mlInstance();
                        if (mediaLibraryMlInstance17 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance17.G(gVar);
                        }
                        break;
                    case 18:
                        MediaLibrary mediaLibraryMlInstance18 = mlInstance();
                        if (mediaLibraryMlInstance18 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance18.F(dVar, gVar);
                        }
                        break;
                    case 19:
                        MediaLibrary mediaLibraryMlInstance19 = mlInstance();
                        if (mediaLibraryMlInstance19 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance19.Q(dVar, gVar);
                        }
                        break;
                    case 20:
                        MediaLibrary mediaLibraryMlInstance20 = mlInstance();
                        if (mediaLibraryMlInstance20 == null) {
                            mVarG = null;
                        } else {
                            mVarG = mediaLibraryMlInstance20.j(map);
                        }
                        break;
                    default:
                        K.c(Log.e(TAG, "No query type supported " + bVar));
                        mVarG = null;
                        break;
                }
                if (mVarG != null) {
                    X x10 = new X(bVar, 6);
                    c38211.L$0 = this;
                    c38211.label = 1;
                    objC = j.c(mVarG, x10, c38211);
                    if (objC == aVar) {
                        return aVar;
                    }
                }
            }
            return null;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (MediaLibraryFacadeHolder) c38211.L$0;
        r.b(objC);
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objC;
        if (lVar != null) {
            MediaApiResponse mediaApiResponseO = C9.G.o(lVar, true, new MediaApiPage(0, this.defaultPageSize));
            if (mediaApiResponseO != null) {
                mediaApiResponseO.setSources(G.b.m(new Integer(2)));
            }
            return mediaApiResponseO;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getMediaApiResponse$default(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, h.b bVar, g gVar, d dVar, List list, Map map, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            gVar = null;
        }
        if ((i11 & 4) != 0) {
            dVar = null;
        }
        if ((i11 & 8) != 0) {
            list = x.f36258a;
        }
        if ((i11 & 16) != 0) {
            map = y.f36259a;
        }
        if ((i11 & 32) != 0) {
            i10 = 0;
        }
        return mediaLibraryFacadeHolder.getMediaApiResponse(bVar, gVar, dVar, list, map, i10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.apple.android.medialibrary.results.l getMediaApiResponse$lambda$44(h.b bVar, Throwable it) {
        l.g(it, "it");
        Objects.toString(bVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x026d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0294  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02db  */
    /* JADX WARN: Code duplicated, block: B:119:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:124:0x0337  */
    /* JADX WARN: Code duplicated, block: B:126:0x033d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0343  */
    /* JADX WARN: Code duplicated, block: B:130:0x0349  */
    /* JADX WARN: Code duplicated, block: B:132:0x034f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0355  */
    /* JADX WARN: Code duplicated, block: B:153:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x01b6 A[EDGE_INSN: B:154:0x01b6->B:77:0x01b6 BREAK  A[LOOP:1: B:71:0x0192->B:155:?, LOOP_LABEL: LOOP:1: B:71:0x0192->B:155:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x01fc A[EDGE_INSN: B:157:0x01fc->B:86:0x01fc BREAK  A[LOOP:3: B:80:0x01d8->B:158:?, LOOP_LABEL: LOOP:3: B:80:0x01d8->B:158:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x0243 A[EDGE_INSN: B:160:0x0243->B:95:0x0243 BREAK  A[LOOP:5: B:89:0x021e->B:161:?, LOOP_LABEL: LOOP:5: B:89:0x021e->B:161:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x028a A[EDGE_INSN: B:163:0x028a->B:104:0x028a BREAK  A[LOOP:7: B:98:0x0265->B:164:?, LOOP_LABEL: LOOP:7: B:98:0x0265->B:164:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x02d1 A[EDGE_INSN: B:166:0x02d1->B:113:0x02d1 BREAK  A[LOOP:9: B:107:0x02ac->B:167:?, LOOP_LABEL: LOOP:9: B:107:0x02ac->B:167:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0105  */
    /* JADX WARN: Code duplicated, block: B:45:0x0115  */
    /* JADX WARN: Code duplicated, block: B:52:0x012b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0135  */
    /* JADX WARN: Code duplicated, block: B:61:0x0143  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    /* JADX WARN: Code duplicated, block: B:70:0x0176  */
    /* JADX WARN: Code duplicated, block: B:74:0x0199  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x01df  */
    /* JADX WARN: Code duplicated, block: B:88:0x0206  */
    /* JADX WARN: Code duplicated, block: B:92:0x0226  */
    /* JADX WARN: Code duplicated, block: B:97:0x024d  */
    public final Object queryAlbumsByRelevance(Continuation<? super MediaApiResponse> continuation) {
        C38221 c38221;
        N6.a.b bVar;
        com.apple.android.medialibrary.results.l lVar;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        com.apple.android.medialibrary.results.l lVar2;
        MediaApiResponse mediaApiResponseP;
        MediaLibrary mediaLibraryMlInstance;
        m<com.apple.android.medialibrary.results.l> mVarV;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        com.apple.android.medialibrary.results.l lVar3;
        MediaApiResponse mediaApiResponseP2;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        Object[] objArrF;
        HashSet hashSet;
        ArrayList arrayList;
        int i10;
        Iterator it;
        long latestItemDateAdded;
        final long j10;
        Iterator it2;
        long latestItemDateAdded2;
        final long j11;
        Iterator it3;
        long latestItemDatePlayed;
        final long j12;
        Iterator it4;
        long latestItemDatePlayed2;
        final long j13;
        Iterator it5;
        long itemPlayCount;
        final long j14;
        Iterator it6;
        long itemPlayCount2;
        final long j15;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder2 = this;
        if (continuation instanceof C38221) {
            c38221 = (C38221) continuation;
            int i11 = c38221.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c38221.label = i11 - Integer.MIN_VALUE;
            } else {
                c38221 = mediaLibraryFacadeHolder2.new C38221(continuation);
            }
        } else {
            c38221 = mediaLibraryFacadeHolder2.new C38221(continuation);
        }
        Object objB = c38221.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = c38221.label;
        try {
            if (i12 == 0) {
                r.b(objB);
                N6.a.b bVar2 = new N6.a.b();
                bVar2.e(g.c.MediaTypeSong);
                bVar2.f13176a = new N6.l(N6.l.a.BY_RECENTLY_ADDED, N6.l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance2 = mediaLibraryFacadeHolder2.mlInstance();
                m<com.apple.android.medialibrary.results.l> mVarV2 = mediaLibraryMlInstance2 != null ? mediaLibraryMlInstance2.v(bVar2.a()) : null;
                c38221.L$0 = mediaLibraryFacadeHolder2;
                c38221.L$1 = bVar2;
                c38221.label = 1;
                Object objB2 = j.b(mVarV2, c38221);
                if (objB2 != aVar) {
                    bVar = bVar2;
                    objB = objB2;
                }
                return aVar;
            }
            if (i12 == 1) {
                N6.a.b bVar3 = (N6.a.b) c38221.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c38221.L$0;
                r.b(objB);
                bVar = bVar3;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c38221.L$2;
                    bVar = (N6.a.b) c38221.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c38221.L$0;
                    r.b(objB);
                    l.f(objB, "toSuspendable(...)");
                    lVar2 = (com.apple.android.medialibrary.results.l) objB;
                    try {
                        mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                        lVar2.release();
                        bVar.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            mVarV = mediaLibraryMlInstance.v(bVar.a());
                        } else {
                            mVarV = null;
                        }
                        c38221.L$0 = mediaApiResponse;
                        c38221.L$1 = mediaApiResponseP;
                        c38221.L$2 = null;
                        c38221.label = 3;
                        objB = j.b(mVarV, c38221);
                        if (objB != aVar) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseP;
                        }
                        return aVar;
                    } catch (Throwable th2) {
                        lVar2.release();
                        throw th2;
                    }
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c38221.L$1;
                mediaApiResponse2 = (MediaApiResponse) c38221.L$0;
                r.b(objB);
            }
            l.f(objB, "toSuspendable(...)");
            lVar3 = (com.apple.android.medialibrary.results.l) objB;
            try {
                mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                lVar3.release();
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse3 != null || (data2 = mediaApiResponse3.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrF2 = C5335f0.F(data, data2);
                if (mediaApiResponseP2 != null || (data3 = mediaApiResponseP2.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                objArrF = C5335f0.F(objArrF2, data3);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrF) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes = ((Album) mediaEntity).getLibraryAttributes();
                l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes).getLatestItemDateAdded();
                loop1: while (true) {
                    j10 = latestItemDateAdded;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        l.e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes2 = ((Album) mediaEntity2).getLibraryAttributes();
                        l.e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes2).getLatestItemDateAdded();
                    } while (j10 >= latestItemDateAdded);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                l.e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes3 = ((Album) mediaEntity3).getLibraryAttributes();
                l.e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes3).getLatestItemDateAdded();
                loop3: while (true) {
                    j11 = latestItemDateAdded2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        l.e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes4 = ((Album) mediaEntity4).getLibraryAttributes();
                        l.e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes4).getLatestItemDateAdded();
                    } while (j11 <= latestItemDateAdded2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                l.e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes5 = ((Album) mediaEntity5).getLibraryAttributes();
                l.e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes5).getLatestItemDatePlayed();
                loop5: while (true) {
                    j12 = latestItemDatePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        l.e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes6 = ((Album) mediaEntity6).getLibraryAttributes();
                        l.e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes6).getLatestItemDatePlayed();
                    } while (j12 >= latestItemDatePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                l.e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes7 = ((Album) mediaEntity7).getLibraryAttributes();
                l.e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes7).getLatestItemDatePlayed();
                loop7: while (true) {
                    j13 = latestItemDatePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        l.e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes8 = ((Album) mediaEntity8).getLibraryAttributes();
                        l.e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes8).getLatestItemDatePlayed();
                    } while (j13 <= latestItemDatePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                l.e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes9 = ((Album) mediaEntity9).getLibraryAttributes();
                l.e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes9).getItemPlayCount();
                loop9: while (true) {
                    j14 = itemPlayCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        l.e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes10 = ((Album) mediaEntity10).getLibraryAttributes();
                        l.e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes10).getItemPlayCount();
                    } while (j14 >= itemPlayCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                l.e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes11 = ((Album) mediaEntity11).getLibraryAttributes();
                l.e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes11).getItemPlayCount();
                while (true) {
                    j15 = itemPlayCount2;
                    do {
                        if (it6.hasNext()) {
                            List listE0 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity12 = (MediaEntity) t10;
                                    Album album = mediaEntity12 instanceof Album ? (Album) mediaEntity12 : null;
                                    LibraryAttributes libraryAttributes12 = album != null ? album.getLibraryAttributes() : null;
                                    l.e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                                    AlbumLibraryAttributes albumLibraryAttributes = (AlbumLibraryAttributes) libraryAttributes12;
                                    long latestItemDateAdded3 = albumLibraryAttributes.getLatestItemDateAdded();
                                    long j16 = j11;
                                    double d10 = ((latestItemDateAdded3 - j16) * 1.0d) / (j10 - j16);
                                    long latestItemDatePlayed3 = albumLibraryAttributes.getLatestItemDatePlayed();
                                    long j17 = j13;
                                    double d11 = ((latestItemDatePlayed3 - j17) * 1.0d) / (j12 - j17);
                                    long itemPlayCount3 = albumLibraryAttributes.getItemPlayCount();
                                    long j18 = j15;
                                    albumLibraryAttributes.setRelevanceScore(d10 + d11 + (((itemPlayCount3 - j18) * 1.0d) / (j14 - j18)));
                                    Double dValueOf = Double.valueOf(albumLibraryAttributes.getRelevanceScore());
                                    MediaEntity mediaEntity13 = (MediaEntity) t9;
                                    Album album2 = mediaEntity13 instanceof Album ? (Album) mediaEntity13 : null;
                                    LibraryAttributes libraryAttributes13 = album2 != null ? album2.getLibraryAttributes() : null;
                                    l.e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                                    AlbumLibraryAttributes albumLibraryAttributes2 = (AlbumLibraryAttributes) libraryAttributes13;
                                    long latestItemDateAdded4 = albumLibraryAttributes2.getLatestItemDateAdded();
                                    long j19 = j11;
                                    double d12 = ((latestItemDateAdded4 - j19) * 1.0d) / (j10 - j19);
                                    long latestItemDatePlayed4 = albumLibraryAttributes2.getLatestItemDatePlayed();
                                    long j20 = j13;
                                    double d13 = ((latestItemDatePlayed4 - j20) * 1.0d) / (j12 - j20);
                                    long itemPlayCount4 = albumLibraryAttributes2.getItemPlayCount();
                                    long j21 = j15;
                                    albumLibraryAttributes2.setRelevanceScore(d12 + d13 + (((itemPlayCount4 - j21) * 1.0d) / (j14 - j21)));
                                    return o.g(dValueOf, Double.valueOf(albumLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listE0.size();
                            MediaApiResponse mediaApiResponse4 = new MediaApiResponse();
                            mediaApiResponse4.setData((MediaEntity[]) listE0.toArray(new MediaEntity[0]));
                            return mediaApiResponse4;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        l.e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes12 = ((Album) mediaEntity12).getLibraryAttributes();
                        l.e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes12).getItemPlayCount();
                    } while (j15 <= itemPlayCount2);
                }
            } catch (Throwable th3) {
                lVar3.release();
                throw th3;
            }
            MediaApiResponse mediaApiResponseP3 = C9.G.p(lVar, false, null, 6);
            lVar.release();
            bVar.f13176a = new N6.l(N6.l.a.BY_DATE_PLAYED, N6.l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
            m<com.apple.android.medialibrary.results.l> mVarV3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.v(bVar.a()) : null;
            c38221.L$0 = mediaLibraryFacadeHolder2;
            c38221.L$1 = bVar;
            c38221.L$2 = mediaApiResponseP3;
            c38221.label = 2;
            objB = j.b(mVarV3, c38221);
            if (objB != aVar) {
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseP3;
                l.f(objB, "toSuspendable(...)");
                lVar2 = (com.apple.android.medialibrary.results.l) objB;
                mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                lVar2.release();
                bVar.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    mVarV = mediaLibraryMlInstance.v(bVar.a());
                } else {
                    mVarV = null;
                }
                c38221.L$0 = mediaApiResponse;
                c38221.L$1 = mediaApiResponseP;
                c38221.L$2 = null;
                c38221.label = 3;
                objB = j.b(mVarV, c38221);
                if (objB != aVar) {
                    mediaApiResponse2 = mediaApiResponse;
                    mediaApiResponse3 = mediaApiResponseP;
                    l.f(objB, "toSuspendable(...)");
                    lVar3 = (com.apple.android.medialibrary.results.l) objB;
                    mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                    lVar3.release();
                    if (mediaApiResponse2 != null) {
                        data = new MediaEntity[0];
                    } else {
                        data = new MediaEntity[0];
                    }
                    if (mediaApiResponse3 != null) {
                        data2 = new MediaEntity[0];
                    } else {
                        data2 = new MediaEntity[0];
                    }
                    Object[] objArrF3 = C5335f0.F(data, data2);
                    if (mediaApiResponseP2 != null) {
                        data3 = new MediaEntity[0];
                    } else {
                        data3 = new MediaEntity[0];
                    }
                    objArrF = C5335f0.F(objArrF3, data3);
                    hashSet = new HashSet();
                    arrayList = new ArrayList();
                    while (i10 < r3) {
                        if (hashSet.add(((MediaEntity) obj).getId())) {
                            arrayList.add(obj);
                        }
                    }
                    it = arrayList.iterator();
                    if (it.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity13 = (MediaEntity) it.next();
                    l.e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes13 = ((Album) mediaEntity13).getLibraryAttributes();
                    l.e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes13).getLatestItemDateAdded();
                    loop1: while (true) {
                        j10 = latestItemDateAdded;
                        do {
                            if (it.hasNext()) {
                                break loop1;
                                break loop1;
                            }
                            MediaEntity mediaEntity14 = (MediaEntity) it.next();
                            l.e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes14 = ((Album) mediaEntity14).getLibraryAttributes();
                            l.e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes14).getLatestItemDateAdded();
                        } while (j10 >= latestItemDateAdded);
                    }
                    it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity15 = (MediaEntity) it2.next();
                    l.e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes15 = ((Album) mediaEntity15).getLibraryAttributes();
                    l.e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes15).getLatestItemDateAdded();
                    loop3: while (true) {
                        j11 = latestItemDateAdded2;
                        do {
                            if (it2.hasNext()) {
                                break loop3;
                                break loop3;
                            }
                            MediaEntity mediaEntity16 = (MediaEntity) it2.next();
                            l.e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes16 = ((Album) mediaEntity16).getLibraryAttributes();
                            l.e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes16).getLatestItemDateAdded();
                        } while (j11 <= latestItemDateAdded2);
                    }
                    it3 = arrayList.iterator();
                    if (it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity17 = (MediaEntity) it3.next();
                    l.e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes17 = ((Album) mediaEntity17).getLibraryAttributes();
                    l.e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes17).getLatestItemDatePlayed();
                    loop5: while (true) {
                        j12 = latestItemDatePlayed;
                        do {
                            if (it3.hasNext()) {
                                break loop5;
                                break loop5;
                            }
                            MediaEntity mediaEntity18 = (MediaEntity) it3.next();
                            l.e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes18 = ((Album) mediaEntity18).getLibraryAttributes();
                            l.e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes18).getLatestItemDatePlayed();
                        } while (j12 >= latestItemDatePlayed);
                    }
                    it4 = arrayList.iterator();
                    if (it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity19 = (MediaEntity) it4.next();
                    l.e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes19 = ((Album) mediaEntity19).getLibraryAttributes();
                    l.e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes19).getLatestItemDatePlayed();
                    loop7: while (true) {
                        j13 = latestItemDatePlayed2;
                        do {
                            if (it4.hasNext()) {
                                break loop7;
                                break loop7;
                            }
                            MediaEntity mediaEntity20 = (MediaEntity) it4.next();
                            l.e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes20 = ((Album) mediaEntity20).getLibraryAttributes();
                            l.e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes20).getLatestItemDatePlayed();
                        } while (j13 <= latestItemDatePlayed2);
                    }
                    it5 = arrayList.iterator();
                    if (it5.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity21 = (MediaEntity) it5.next();
                    l.e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes21 = ((Album) mediaEntity21).getLibraryAttributes();
                    l.e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes21).getItemPlayCount();
                    loop9: while (true) {
                        j14 = itemPlayCount;
                        do {
                            if (it5.hasNext()) {
                                break loop9;
                                break loop9;
                            }
                            MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                            l.e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes110 = ((Album) mediaEntity110).getLibraryAttributes();
                            l.e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes110).getItemPlayCount();
                        } while (j14 >= itemPlayCount);
                    }
                    it6 = arrayList.iterator();
                    if (it6.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                    l.e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes111 = ((Album) mediaEntity111).getLibraryAttributes();
                    l.e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes111).getItemPlayCount();
                    while (true) {
                        j15 = itemPlayCount2;
                        do {
                            if (it6.hasNext()) {
                                List listE1 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t9, T t10) {
                                        MediaEntity mediaEntity112 = (MediaEntity) t10;
                                        Album album = mediaEntity112 instanceof Album ? (Album) mediaEntity112 : null;
                                        LibraryAttributes libraryAttributes112 = album != null ? album.getLibraryAttributes() : null;
                                        l.e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                                        AlbumLibraryAttributes albumLibraryAttributes = (AlbumLibraryAttributes) libraryAttributes112;
                                        long latestItemDateAdded3 = albumLibraryAttributes.getLatestItemDateAdded();
                                        long j16 = j11;
                                        double d10 = ((latestItemDateAdded3 - j16) * 1.0d) / (j10 - j16);
                                        long latestItemDatePlayed3 = albumLibraryAttributes.getLatestItemDatePlayed();
                                        long j17 = j13;
                                        double d11 = ((latestItemDatePlayed3 - j17) * 1.0d) / (j12 - j17);
                                        long itemPlayCount3 = albumLibraryAttributes.getItemPlayCount();
                                        long j18 = j15;
                                        albumLibraryAttributes.setRelevanceScore(d10 + d11 + (((itemPlayCount3 - j18) * 1.0d) / (j14 - j18)));
                                        Double dValueOf = Double.valueOf(albumLibraryAttributes.getRelevanceScore());
                                        MediaEntity mediaEntity113 = (MediaEntity) t9;
                                        Album album2 = mediaEntity113 instanceof Album ? (Album) mediaEntity113 : null;
                                        LibraryAttributes libraryAttributes113 = album2 != null ? album2.getLibraryAttributes() : null;
                                        l.e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                                        AlbumLibraryAttributes albumLibraryAttributes2 = (AlbumLibraryAttributes) libraryAttributes113;
                                        long latestItemDateAdded4 = albumLibraryAttributes2.getLatestItemDateAdded();
                                        long j19 = j11;
                                        double d12 = ((latestItemDateAdded4 - j19) * 1.0d) / (j10 - j19);
                                        long latestItemDatePlayed4 = albumLibraryAttributes2.getLatestItemDatePlayed();
                                        long j20 = j13;
                                        double d13 = ((latestItemDatePlayed4 - j20) * 1.0d) / (j12 - j20);
                                        long itemPlayCount4 = albumLibraryAttributes2.getItemPlayCount();
                                        long j21 = j15;
                                        albumLibraryAttributes2.setRelevanceScore(d12 + d13 + (((itemPlayCount4 - j21) * 1.0d) / (j14 - j21)));
                                        return o.g(dValueOf, Double.valueOf(albumLibraryAttributes2.getRelevanceScore()));
                                    }
                                });
                                listE1.size();
                                MediaApiResponse mediaApiResponse5 = new MediaApiResponse();
                                mediaApiResponse5.setData((MediaEntity[]) listE1.toArray(new MediaEntity[0]));
                                return mediaApiResponse5;
                            }
                            MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                            l.e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes112 = ((Album) mediaEntity112).getLibraryAttributes();
                            l.e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes112).getItemPlayCount();
                        } while (j15 <= itemPlayCount2);
                    }
                }
            }
            return aVar;
        } catch (Throwable th4) {
            lVar.release();
            throw th4;
        }
        l.f(objB, "toSuspendable(...)");
        lVar = (com.apple.android.medialibrary.results.l) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x027d  */
    /* JADX WARN: Code duplicated, block: B:108:0x029d  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:122:0x030b  */
    /* JADX WARN: Code duplicated, block: B:126:0x032b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0352  */
    /* JADX WARN: Code duplicated, block: B:135:0x0372  */
    /* JADX WARN: Code duplicated, block: B:140:0x0399  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:149:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:153:0x0400  */
    /* JADX WARN: Code duplicated, block: B:158:0x043c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0442  */
    /* JADX WARN: Code duplicated, block: B:162:0x0448  */
    /* JADX WARN: Code duplicated, block: B:164:0x044e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0454  */
    /* JADX WARN: Code duplicated, block: B:168:0x045a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0460  */
    /* JADX WARN: Code duplicated, block: B:172:0x0466  */
    /* JADX WARN: Code duplicated, block: B:196:0x01e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x022d A[EDGE_INSN: B:197:0x022d->B:93:0x022d BREAK  A[LOOP:1: B:87:0x0209->B:198:?, LOOP_LABEL: LOOP:1: B:87:0x0209->B:198:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0273 A[EDGE_INSN: B:200:0x0273->B:102:0x0273 BREAK  A[LOOP:3: B:96:0x024f->B:201:?, LOOP_LABEL: LOOP:3: B:96:0x024f->B:201:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x02ba A[EDGE_INSN: B:203:0x02ba->B:111:0x02ba BREAK  A[LOOP:5: B:105:0x0295->B:204:?, LOOP_LABEL: LOOP:5: B:105:0x0295->B:204:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0301 A[EDGE_INSN: B:206:0x0301->B:120:0x0301 BREAK  A[LOOP:7: B:114:0x02dc->B:207:?, LOOP_LABEL: LOOP:7: B:114:0x02dc->B:207:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0348 A[EDGE_INSN: B:209:0x0348->B:129:0x0348 BREAK  A[LOOP:9: B:123:0x0323->B:210:?, LOOP_LABEL: LOOP:9: B:123:0x0323->B:210:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x038f A[EDGE_INSN: B:212:0x038f->B:138:0x038f BREAK  A[LOOP:11: B:132:0x036a->B:213:?, LOOP_LABEL: LOOP:11: B:132:0x036a->B:213:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x03d6 A[EDGE_INSN: B:215:0x03d6->B:147:0x03d6 BREAK  A[LOOP:13: B:141:0x03b1->B:216:?, LOOP_LABEL: LOOP:13: B:141:0x03b1->B:216:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x041d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0120  */
    /* JADX WARN: Code duplicated, block: B:42:0x012a  */
    /* JADX WARN: Code duplicated, block: B:46:0x013c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160  */
    /* JADX WARN: Code duplicated, block: B:52:0x016a  */
    /* JADX WARN: Code duplicated, block: B:56:0x017c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0195  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x01de  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x0210  */
    /* JADX WARN: Code duplicated, block: B:95:0x0237  */
    /* JADX WARN: Code duplicated, block: B:99:0x0256  */
    public final Object queryArtistsByRelevance(Continuation<? super MediaApiResponse> continuation) {
        C38231 c38231;
        N6.b.a aVar;
        Object objB;
        com.apple.android.medialibrary.results.l lVar;
        N6.b.a aVar2;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        com.apple.android.medialibrary.results.l lVar2;
        MediaApiResponse mediaApiResponseP;
        MediaLibrary mediaLibraryMlInstance;
        m<com.apple.android.medialibrary.results.l> mVarH;
        N6.b.a aVar3;
        com.apple.android.medialibrary.results.l lVar3;
        MediaApiResponse mediaApiResponseP2;
        MediaLibrary mediaLibraryMlInstance2;
        m<com.apple.android.medialibrary.results.l> mVarH2;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        MediaApiResponse mediaApiResponse4;
        com.apple.android.medialibrary.results.l lVar4;
        MediaApiResponse mediaApiResponseP3;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        MediaEntity[] data4;
        Object[] objArrF;
        HashSet hashSet;
        ArrayList arrayList;
        int i10;
        Iterator it;
        long latestItemDateAdded;
        final long j10;
        Iterator it2;
        long latestItemDateAdded2;
        final long j11;
        Iterator it3;
        long latestItemDatePlayed;
        final long j12;
        Iterator it4;
        long latestItemDatePlayed2;
        final long j13;
        Iterator it5;
        long itemPlayCount;
        final long j14;
        Iterator it6;
        long itemPlayCount2;
        final long j15;
        Iterator it7;
        long latestItemDateDownloaded;
        final long j16;
        Iterator it8;
        long latestItemDateDownloaded2;
        final long j17;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder2 = this;
        if (continuation instanceof C38231) {
            c38231 = (C38231) continuation;
            int i11 = c38231.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c38231.label = i11 - Integer.MIN_VALUE;
            } else {
                c38231 = mediaLibraryFacadeHolder2.new C38231(continuation);
            }
        } else {
            c38231 = mediaLibraryFacadeHolder2.new C38231(continuation);
        }
        Object objB2 = c38231.result;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = c38231.label;
        try {
            if (i12 == 0) {
                r.b(objB2);
                aVar = new N6.b.a();
                aVar.f13144m = g.c.MediaTypeSong.a();
                aVar.f13176a = new N6.l(N6.l.a.BY_RECENTLY_ADDED, N6.l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
                m<com.apple.android.medialibrary.results.l> mVarH3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.h(new N6.b(aVar)) : null;
                c38231.L$0 = mediaLibraryFacadeHolder2;
                c38231.L$1 = aVar;
                c38231.label = 1;
                objB = j.b(mVarH3, c38231);
                if (objB != aVar4) {
                }
                return aVar4;
            }
            if (i12 == 1) {
                N6.b.a aVar5 = (N6.b.a) c38231.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c38231.L$0;
                r.b(objB2);
                aVar = aVar5;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
                objB = objB2;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c38231.L$2;
                    aVar2 = (N6.b.a) c38231.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c38231.L$0;
                    r.b(objB2);
                    l.f(objB2, "toSuspendable(...)");
                    lVar2 = (com.apple.android.medialibrary.results.l) objB2;
                    try {
                        mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                        lVar2.release();
                        Unit unit = Unit.f62964a;
                        aVar2.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            mVarH = mediaLibraryMlInstance.h(new N6.b(aVar2));
                        } else {
                            mVarH = null;
                        }
                        c38231.L$0 = mediaLibraryFacadeHolder;
                        c38231.L$1 = aVar2;
                        c38231.L$2 = mediaApiResponse;
                        c38231.L$3 = mediaApiResponseP;
                        c38231.label = 3;
                        objB2 = j.b(mVarH, c38231);
                        if (objB2 != aVar4) {
                            aVar3 = aVar2;
                            l.f(objB2, "toSuspendable(...)");
                            lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                            mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                            lVar3.release();
                            Unit unit2 = Unit.f62964a;
                            aVar3.f13176a = new N6.l(N6.l.a.BY_RECENTLY_DOWNLOADED, N6.l.b.DESCENDING_ORDER);
                            aVar3.f13178c = g.a.Downloaded;
                            mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                            if (mediaLibraryMlInstance2 != null) {
                                mVarH2 = mediaLibraryMlInstance2.h(new N6.b(aVar3));
                            } else {
                                mVarH2 = null;
                            }
                            c38231.L$0 = mediaApiResponse;
                            c38231.L$1 = mediaApiResponseP;
                            c38231.L$2 = mediaApiResponseP2;
                            c38231.L$3 = null;
                            c38231.label = 4;
                            objB2 = j.b(mVarH2, c38231);
                            if (objB2 != aVar4) {
                                mediaApiResponse2 = mediaApiResponse;
                                mediaApiResponse3 = mediaApiResponseP2;
                                mediaApiResponse4 = mediaApiResponseP;
                            }
                        }
                        return aVar4;
                    } catch (Throwable th2) {
                        lVar2.release();
                        Unit unit3 = Unit.f62964a;
                        throw th2;
                    }
                }
                if (i12 == 3) {
                    MediaApiResponse mediaApiResponse5 = (MediaApiResponse) c38231.L$3;
                    MediaApiResponse mediaApiResponse6 = (MediaApiResponse) c38231.L$2;
                    aVar3 = (N6.b.a) c38231.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c38231.L$0;
                    r.b(objB2);
                    mediaApiResponseP = mediaApiResponse5;
                    mediaApiResponse = mediaApiResponse6;
                    l.f(objB2, "toSuspendable(...)");
                    lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                    try {
                        mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                        lVar3.release();
                        Unit unit4 = Unit.f62964a;
                        aVar3.f13176a = new N6.l(N6.l.a.BY_RECENTLY_DOWNLOADED, N6.l.b.DESCENDING_ORDER);
                        aVar3.f13178c = g.a.Downloaded;
                        mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance2 != null) {
                            mVarH2 = mediaLibraryMlInstance2.h(new N6.b(aVar3));
                        } else {
                            mVarH2 = null;
                        }
                        c38231.L$0 = mediaApiResponse;
                        c38231.L$1 = mediaApiResponseP;
                        c38231.L$2 = mediaApiResponseP2;
                        c38231.L$3 = null;
                        c38231.label = 4;
                        objB2 = j.b(mVarH2, c38231);
                        if (objB2 != aVar4) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseP2;
                            mediaApiResponse4 = mediaApiResponseP;
                        }
                        return aVar4;
                    } catch (Throwable th3) {
                        lVar3.release();
                        Unit unit5 = Unit.f62964a;
                        throw th3;
                    }
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c38231.L$2;
                mediaApiResponse4 = (MediaApiResponse) c38231.L$1;
                mediaApiResponse2 = (MediaApiResponse) c38231.L$0;
                r.b(objB2);
            }
            l.f(objB2, "toSuspendable(...)");
            lVar4 = (com.apple.android.medialibrary.results.l) objB2;
            try {
                mediaApiResponseP3 = C9.G.p(lVar4, false, null, 6);
                lVar4.release();
                Unit unit6 = Unit.f62964a;
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse4 != null || (data2 = mediaApiResponse4.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrF2 = C5335f0.F(data, data2);
                if (mediaApiResponse3 != null || (data3 = mediaApiResponse3.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                Object[] objArrF3 = C5335f0.F(objArrF2, data3);
                if (mediaApiResponseP3 != null || (data4 = mediaApiResponseP3.getData()) == null) {
                    data4 = new MediaEntity[0];
                }
                objArrF = C5335f0.F(objArrF3, data4);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrF) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes = ((Artist) mediaEntity).getLibraryAttributes();
                l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes).getLatestItemDateAdded();
                loop1: while (true) {
                    j10 = latestItemDateAdded;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        l.e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes2 = ((Artist) mediaEntity2).getLibraryAttributes();
                        l.e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes2).getLatestItemDateAdded();
                    } while (j10 >= latestItemDateAdded);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                l.e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes3 = ((Artist) mediaEntity3).getLibraryAttributes();
                l.e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes3).getLatestItemDateAdded();
                loop3: while (true) {
                    j11 = latestItemDateAdded2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        l.e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes4 = ((Artist) mediaEntity4).getLibraryAttributes();
                        l.e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes4).getLatestItemDateAdded();
                    } while (j11 <= latestItemDateAdded2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                l.e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes5 = ((Artist) mediaEntity5).getLibraryAttributes();
                l.e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes5).getLatestItemDatePlayed();
                loop5: while (true) {
                    j12 = latestItemDatePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        l.e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes6 = ((Artist) mediaEntity6).getLibraryAttributes();
                        l.e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes6).getLatestItemDatePlayed();
                    } while (j12 >= latestItemDatePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                l.e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes7 = ((Artist) mediaEntity7).getLibraryAttributes();
                l.e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes7).getLatestItemDatePlayed();
                loop7: while (true) {
                    j13 = latestItemDatePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        l.e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes8 = ((Artist) mediaEntity8).getLibraryAttributes();
                        l.e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes8).getLatestItemDatePlayed();
                    } while (j13 <= latestItemDatePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                l.e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes9 = ((Artist) mediaEntity9).getLibraryAttributes();
                l.e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes9).getItemPlayCount();
                loop9: while (true) {
                    j14 = itemPlayCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        l.e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes10 = ((Artist) mediaEntity10).getLibraryAttributes();
                        l.e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes10).getItemPlayCount();
                    } while (j14 >= itemPlayCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                l.e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes11 = ((Artist) mediaEntity11).getLibraryAttributes();
                l.e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes11).getItemPlayCount();
                loop11: while (true) {
                    j15 = itemPlayCount2;
                    do {
                        if (it6.hasNext()) {
                            break loop11;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        l.e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes12 = ((Artist) mediaEntity12).getLibraryAttributes();
                        l.e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes12).getItemPlayCount();
                    } while (j15 <= itemPlayCount2);
                }
                it7 = arrayList.iterator();
                if (it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity13 = (MediaEntity) it7.next();
                l.e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes13 = ((Artist) mediaEntity13).getLibraryAttributes();
                l.e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes13).getLatestItemDateDownloaded();
                loop13: while (true) {
                    j16 = latestItemDateDownloaded;
                    do {
                        if (it7.hasNext()) {
                            break loop13;
                        }
                        MediaEntity mediaEntity14 = (MediaEntity) it7.next();
                        l.e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes14 = ((Artist) mediaEntity14).getLibraryAttributes();
                        l.e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes14).getLatestItemDateDownloaded();
                    } while (j16 >= latestItemDateDownloaded);
                }
                it8 = arrayList.iterator();
                if (it8.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity15 = (MediaEntity) it8.next();
                l.e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes15 = ((Artist) mediaEntity15).getLibraryAttributes();
                l.e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes15).getLatestItemDateDownloaded();
                while (true) {
                    j17 = latestItemDateDownloaded2;
                    do {
                        if (it8.hasNext()) {
                            List listE0 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity16 = (MediaEntity) t10;
                                    Artist artist = mediaEntity16 instanceof Artist ? (Artist) mediaEntity16 : null;
                                    LibraryAttributes libraryAttributes16 = artist != null ? artist.getLibraryAttributes() : null;
                                    l.e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                    ArtistLibraryAttributes artistLibraryAttributes = (ArtistLibraryAttributes) libraryAttributes16;
                                    long latestItemDateAdded3 = artistLibraryAttributes.getLatestItemDateAdded();
                                    long j18 = j11;
                                    double d10 = ((latestItemDateAdded3 - j18) * 1.0d) / (j10 - j18);
                                    long latestItemDatePlayed3 = artistLibraryAttributes.getLatestItemDatePlayed();
                                    long j19 = j13;
                                    double d11 = ((latestItemDatePlayed3 - j19) * 1.0d) / (j12 - j19);
                                    long itemPlayCount3 = artistLibraryAttributes.getItemPlayCount();
                                    long j20 = j15;
                                    double d12 = ((itemPlayCount3 - j20) * 1.0d) / (j14 - j20);
                                    long latestItemDateDownloaded3 = artistLibraryAttributes.getLatestItemDateDownloaded();
                                    long j21 = j17;
                                    artistLibraryAttributes.setRelevanceScore(d10 + d11 + (((latestItemDateDownloaded3 - j21) * 1.0d) / (j16 - j21)) + d12);
                                    Double dValueOf = Double.valueOf(artistLibraryAttributes.getRelevanceScore());
                                    MediaEntity mediaEntity17 = (MediaEntity) t9;
                                    Artist artist2 = mediaEntity17 instanceof Artist ? (Artist) mediaEntity17 : null;
                                    LibraryAttributes libraryAttributes17 = artist2 != null ? artist2.getLibraryAttributes() : null;
                                    l.e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                    ArtistLibraryAttributes artistLibraryAttributes2 = (ArtistLibraryAttributes) libraryAttributes17;
                                    long latestItemDateAdded4 = artistLibraryAttributes2.getLatestItemDateAdded();
                                    long j22 = j11;
                                    double d13 = ((latestItemDateAdded4 - j22) * 1.0d) / (j10 - j22);
                                    long latestItemDatePlayed4 = artistLibraryAttributes2.getLatestItemDatePlayed();
                                    long j23 = j13;
                                    double d14 = ((latestItemDatePlayed4 - j23) * 1.0d) / (j12 - j23);
                                    long itemPlayCount4 = artistLibraryAttributes2.getItemPlayCount();
                                    long j24 = j15;
                                    double d15 = ((itemPlayCount4 - j24) * 1.0d) / (j14 - j24);
                                    long latestItemDateDownloaded4 = artistLibraryAttributes2.getLatestItemDateDownloaded();
                                    long j25 = j17;
                                    artistLibraryAttributes2.setRelevanceScore(d13 + d14 + (((latestItemDateDownloaded4 - j25) * 1.0d) / (j16 - j25)) + d15);
                                    return o.g(dValueOf, Double.valueOf(artistLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listE0.size();
                            MediaApiResponse mediaApiResponse7 = new MediaApiResponse();
                            mediaApiResponse7.setData((MediaEntity[]) listE0.toArray(new MediaEntity[0]));
                            return mediaApiResponse7;
                        }
                        MediaEntity mediaEntity16 = (MediaEntity) it8.next();
                        l.e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes16 = ((Artist) mediaEntity16).getLibraryAttributes();
                        l.e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes16).getLatestItemDateDownloaded();
                    } while (j17 <= latestItemDateDownloaded2);
                }
            } catch (Throwable th4) {
                lVar4.release();
                Unit unit7 = Unit.f62964a;
                throw th4;
            }
            MediaApiResponse mediaApiResponseP4 = C9.G.p(lVar, false, null, 6);
            lVar.release();
            Unit unit8 = Unit.f62964a;
            aVar.f13176a = new N6.l(N6.l.a.BY_DATE_PLAYED, N6.l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance4 = mediaLibraryFacadeHolder2.mlInstance();
            m<com.apple.android.medialibrary.results.l> mVarH4 = mediaLibraryMlInstance4 != null ? mediaLibraryMlInstance4.h(new N6.b(aVar)) : null;
            c38231.L$0 = mediaLibraryFacadeHolder2;
            c38231.L$1 = aVar;
            c38231.L$2 = mediaApiResponseP4;
            c38231.label = 2;
            Object objB3 = j.b(mVarH4, c38231);
            if (objB3 != aVar4) {
                aVar2 = aVar;
                objB2 = objB3;
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseP4;
                l.f(objB2, "toSuspendable(...)");
                lVar2 = (com.apple.android.medialibrary.results.l) objB2;
                mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                lVar2.release();
                Unit unit9 = Unit.f62964a;
                aVar2.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    mVarH = mediaLibraryMlInstance.h(new N6.b(aVar2));
                } else {
                    mVarH = null;
                }
                c38231.L$0 = mediaLibraryFacadeHolder;
                c38231.L$1 = aVar2;
                c38231.L$2 = mediaApiResponse;
                c38231.L$3 = mediaApiResponseP;
                c38231.label = 3;
                objB2 = j.b(mVarH, c38231);
                if (objB2 != aVar4) {
                    aVar3 = aVar2;
                    l.f(objB2, "toSuspendable(...)");
                    lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                    mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                    lVar3.release();
                    Unit unit10 = Unit.f62964a;
                    aVar3.f13176a = new N6.l(N6.l.a.BY_RECENTLY_DOWNLOADED, N6.l.b.DESCENDING_ORDER);
                    aVar3.f13178c = g.a.Downloaded;
                    mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                    if (mediaLibraryMlInstance2 != null) {
                        mVarH2 = mediaLibraryMlInstance2.h(new N6.b(aVar3));
                    } else {
                        mVarH2 = null;
                    }
                    c38231.L$0 = mediaApiResponse;
                    c38231.L$1 = mediaApiResponseP;
                    c38231.L$2 = mediaApiResponseP2;
                    c38231.L$3 = null;
                    c38231.label = 4;
                    objB2 = j.b(mVarH2, c38231);
                    if (objB2 != aVar4) {
                        mediaApiResponse2 = mediaApiResponse;
                        mediaApiResponse3 = mediaApiResponseP2;
                        mediaApiResponse4 = mediaApiResponseP;
                        l.f(objB2, "toSuspendable(...)");
                        lVar4 = (com.apple.android.medialibrary.results.l) objB2;
                        mediaApiResponseP3 = C9.G.p(lVar4, false, null, 6);
                        lVar4.release();
                        Unit unit11 = Unit.f62964a;
                        if (mediaApiResponse2 != null) {
                            data = new MediaEntity[0];
                        } else {
                            data = new MediaEntity[0];
                        }
                        if (mediaApiResponse4 != null) {
                            data2 = new MediaEntity[0];
                        } else {
                            data2 = new MediaEntity[0];
                        }
                        Object[] objArrF4 = C5335f0.F(data, data2);
                        if (mediaApiResponse3 != null) {
                            data3 = new MediaEntity[0];
                        } else {
                            data3 = new MediaEntity[0];
                        }
                        Object[] objArrF5 = C5335f0.F(objArrF4, data3);
                        if (mediaApiResponseP3 != null) {
                            data4 = new MediaEntity[0];
                        } else {
                            data4 = new MediaEntity[0];
                        }
                        objArrF = C5335f0.F(objArrF5, data4);
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (i10 < r4) {
                            if (hashSet.add(((MediaEntity) obj).getId())) {
                                arrayList.add(obj);
                            }
                        }
                        it = arrayList.iterator();
                        if (it.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity17 = (MediaEntity) it.next();
                        l.e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes17 = ((Artist) mediaEntity17).getLibraryAttributes();
                        l.e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes17).getLatestItemDateAdded();
                        loop1: while (true) {
                            j10 = latestItemDateAdded;
                            do {
                                if (it.hasNext()) {
                                    break loop1;
                                    break loop1;
                                }
                                MediaEntity mediaEntity18 = (MediaEntity) it.next();
                                l.e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes18 = ((Artist) mediaEntity18).getLibraryAttributes();
                                l.e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes18).getLatestItemDateAdded();
                            } while (j10 >= latestItemDateAdded);
                        }
                        it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity19 = (MediaEntity) it2.next();
                        l.e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes19 = ((Artist) mediaEntity19).getLibraryAttributes();
                        l.e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes19).getLatestItemDateAdded();
                        loop3: while (true) {
                            j11 = latestItemDateAdded2;
                            do {
                                if (it2.hasNext()) {
                                    break loop3;
                                    break loop3;
                                }
                                MediaEntity mediaEntity20 = (MediaEntity) it2.next();
                                l.e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes20 = ((Artist) mediaEntity20).getLibraryAttributes();
                                l.e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes20).getLatestItemDateAdded();
                            } while (j11 <= latestItemDateAdded2);
                        }
                        it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity21 = (MediaEntity) it3.next();
                        l.e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes21 = ((Artist) mediaEntity21).getLibraryAttributes();
                        l.e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes21).getLatestItemDatePlayed();
                        loop5: while (true) {
                            j12 = latestItemDatePlayed;
                            do {
                                if (it3.hasNext()) {
                                    break loop5;
                                    break loop5;
                                }
                                MediaEntity mediaEntity22 = (MediaEntity) it3.next();
                                l.e(mediaEntity22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes22 = ((Artist) mediaEntity22).getLibraryAttributes();
                                l.e(libraryAttributes22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes22).getLatestItemDatePlayed();
                            } while (j12 >= latestItemDatePlayed);
                        }
                        it4 = arrayList.iterator();
                        if (it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity23 = (MediaEntity) it4.next();
                        l.e(mediaEntity23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes23 = ((Artist) mediaEntity23).getLibraryAttributes();
                        l.e(libraryAttributes23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes23).getLatestItemDatePlayed();
                        loop7: while (true) {
                            j13 = latestItemDatePlayed2;
                            do {
                                if (it4.hasNext()) {
                                    break loop7;
                                    break loop7;
                                }
                                MediaEntity mediaEntity24 = (MediaEntity) it4.next();
                                l.e(mediaEntity24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes24 = ((Artist) mediaEntity24).getLibraryAttributes();
                                l.e(libraryAttributes24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes24).getLatestItemDatePlayed();
                            } while (j13 <= latestItemDatePlayed2);
                        }
                        it5 = arrayList.iterator();
                        if (it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity25 = (MediaEntity) it5.next();
                        l.e(mediaEntity25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes25 = ((Artist) mediaEntity25).getLibraryAttributes();
                        l.e(libraryAttributes25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes25).getItemPlayCount();
                        loop9: while (true) {
                            j14 = itemPlayCount;
                            do {
                                if (it5.hasNext()) {
                                    break loop9;
                                    break loop9;
                                }
                                MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                                l.e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes110 = ((Artist) mediaEntity110).getLibraryAttributes();
                                l.e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes110).getItemPlayCount();
                            } while (j14 >= itemPlayCount);
                        }
                        it6 = arrayList.iterator();
                        if (it6.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                        l.e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes111 = ((Artist) mediaEntity111).getLibraryAttributes();
                        l.e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes111).getItemPlayCount();
                        loop11: while (true) {
                            j15 = itemPlayCount2;
                            do {
                                if (it6.hasNext()) {
                                    break loop11;
                                    break loop11;
                                }
                                MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                                l.e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes112 = ((Artist) mediaEntity112).getLibraryAttributes();
                                l.e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes112).getItemPlayCount();
                            } while (j15 <= itemPlayCount2);
                        }
                        it7 = arrayList.iterator();
                        if (it7.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity113 = (MediaEntity) it7.next();
                        l.e(mediaEntity113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes113 = ((Artist) mediaEntity113).getLibraryAttributes();
                        l.e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes113).getLatestItemDateDownloaded();
                        loop13: while (true) {
                            j16 = latestItemDateDownloaded;
                            do {
                                if (it7.hasNext()) {
                                    break loop13;
                                    break loop13;
                                }
                                MediaEntity mediaEntity114 = (MediaEntity) it7.next();
                                l.e(mediaEntity114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes114 = ((Artist) mediaEntity114).getLibraryAttributes();
                                l.e(libraryAttributes114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes114).getLatestItemDateDownloaded();
                            } while (j16 >= latestItemDateDownloaded);
                        }
                        it8 = arrayList.iterator();
                        if (it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity115 = (MediaEntity) it8.next();
                        l.e(mediaEntity115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes115 = ((Artist) mediaEntity115).getLibraryAttributes();
                        l.e(libraryAttributes115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes115).getLatestItemDateDownloaded();
                        while (true) {
                            j17 = latestItemDateDownloaded2;
                            do {
                                if (it8.hasNext()) {
                                    List listE1 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t9, T t10) {
                                            MediaEntity mediaEntity116 = (MediaEntity) t10;
                                            Artist artist = mediaEntity116 instanceof Artist ? (Artist) mediaEntity116 : null;
                                            LibraryAttributes libraryAttributes116 = artist != null ? artist.getLibraryAttributes() : null;
                                            l.e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                            ArtistLibraryAttributes artistLibraryAttributes = (ArtistLibraryAttributes) libraryAttributes116;
                                            long latestItemDateAdded3 = artistLibraryAttributes.getLatestItemDateAdded();
                                            long j18 = j11;
                                            double d10 = ((latestItemDateAdded3 - j18) * 1.0d) / (j10 - j18);
                                            long latestItemDatePlayed3 = artistLibraryAttributes.getLatestItemDatePlayed();
                                            long j19 = j13;
                                            double d11 = ((latestItemDatePlayed3 - j19) * 1.0d) / (j12 - j19);
                                            long itemPlayCount3 = artistLibraryAttributes.getItemPlayCount();
                                            long j20 = j15;
                                            double d12 = ((itemPlayCount3 - j20) * 1.0d) / (j14 - j20);
                                            long latestItemDateDownloaded3 = artistLibraryAttributes.getLatestItemDateDownloaded();
                                            long j21 = j17;
                                            artistLibraryAttributes.setRelevanceScore(d10 + d11 + (((latestItemDateDownloaded3 - j21) * 1.0d) / (j16 - j21)) + d12);
                                            Double dValueOf = Double.valueOf(artistLibraryAttributes.getRelevanceScore());
                                            MediaEntity mediaEntity117 = (MediaEntity) t9;
                                            Artist artist2 = mediaEntity117 instanceof Artist ? (Artist) mediaEntity117 : null;
                                            LibraryAttributes libraryAttributes117 = artist2 != null ? artist2.getLibraryAttributes() : null;
                                            l.e(libraryAttributes117, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                            ArtistLibraryAttributes artistLibraryAttributes2 = (ArtistLibraryAttributes) libraryAttributes117;
                                            long latestItemDateAdded4 = artistLibraryAttributes2.getLatestItemDateAdded();
                                            long j22 = j11;
                                            double d13 = ((latestItemDateAdded4 - j22) * 1.0d) / (j10 - j22);
                                            long latestItemDatePlayed4 = artistLibraryAttributes2.getLatestItemDatePlayed();
                                            long j23 = j13;
                                            double d14 = ((latestItemDatePlayed4 - j23) * 1.0d) / (j12 - j23);
                                            long itemPlayCount4 = artistLibraryAttributes2.getItemPlayCount();
                                            long j24 = j15;
                                            double d15 = ((itemPlayCount4 - j24) * 1.0d) / (j14 - j24);
                                            long latestItemDateDownloaded4 = artistLibraryAttributes2.getLatestItemDateDownloaded();
                                            long j25 = j17;
                                            artistLibraryAttributes2.setRelevanceScore(d13 + d14 + (((latestItemDateDownloaded4 - j25) * 1.0d) / (j16 - j25)) + d15);
                                            return o.g(dValueOf, Double.valueOf(artistLibraryAttributes2.getRelevanceScore()));
                                        }
                                    });
                                    listE1.size();
                                    MediaApiResponse mediaApiResponse8 = new MediaApiResponse();
                                    mediaApiResponse8.setData((MediaEntity[]) listE1.toArray(new MediaEntity[0]));
                                    return mediaApiResponse8;
                                }
                                MediaEntity mediaEntity116 = (MediaEntity) it8.next();
                                l.e(mediaEntity116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes116 = ((Artist) mediaEntity116).getLibraryAttributes();
                                l.e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes116).getLatestItemDateDownloaded();
                            } while (j17 <= latestItemDateDownloaded2);
                        }
                    }
                }
            }
            return aVar4;
        } catch (Throwable th5) {
            lVar.release();
            Unit unit12 = Unit.f62964a;
            throw th5;
        }
        l.f(objB, "toSuspendable(...)");
        lVar = (com.apple.android.medialibrary.results.l) objB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p434v6.a queryArtworkForItems$lambda$0(Throwable it) {
        l.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p434v6.a queryArtworkForItems$lambda$1(Throwable it) {
        l.g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryByRelevanceOrEmpty(String str, p308oi.l<? super Continuation<? super MediaApiResponse>, ? extends Object> lVar, Continuation<? super MediaApiResponse> continuation) {
        C38251 c38251;
        if (continuation instanceof C38251) {
            c38251 = (C38251) continuation;
            int i10 = c38251.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38251.label = i10 - Integer.MIN_VALUE;
            } else {
                c38251 = new C38251(continuation);
            }
        } else {
            c38251 = new C38251(continuation);
        }
        Object objInvoke = c38251.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c38251.label;
        try {
            if (i11 == 0) {
                r.b(objInvoke);
                c38251.L$0 = str;
                c38251.label = 1;
                objInvoke = lVar.invoke(c38251);
                if (objInvoke == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objInvoke);
            }
            return (MediaApiResponse) objInvoke;
        } catch (Exception unused) {
            C1727u0.i(c38251.getContext());
            return new MediaApiResponse();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x026f  */
    /* JADX WARN: Code duplicated, block: B:108:0x028f  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:126:0x031d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0344  */
    /* JADX WARN: Code duplicated, block: B:135:0x0364  */
    /* JADX WARN: Code duplicated, block: B:140:0x038b  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:149:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:158:0x042e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0434  */
    /* JADX WARN: Code duplicated, block: B:162:0x043a  */
    /* JADX WARN: Code duplicated, block: B:164:0x0440  */
    /* JADX WARN: Code duplicated, block: B:166:0x0446  */
    /* JADX WARN: Code duplicated, block: B:168:0x044c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0452  */
    /* JADX WARN: Code duplicated, block: B:172:0x0458  */
    /* JADX WARN: Code duplicated, block: B:196:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x021f A[EDGE_INSN: B:197:0x021f->B:93:0x021f BREAK  A[LOOP:1: B:87:0x01fb->B:198:?, LOOP_LABEL: LOOP:1: B:87:0x01fb->B:198:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0265 A[EDGE_INSN: B:200:0x0265->B:102:0x0265 BREAK  A[LOOP:3: B:96:0x0241->B:201:?, LOOP_LABEL: LOOP:3: B:96:0x0241->B:201:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x02ac A[EDGE_INSN: B:203:0x02ac->B:111:0x02ac BREAK  A[LOOP:5: B:105:0x0287->B:204:?, LOOP_LABEL: LOOP:5: B:105:0x0287->B:204:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x02f3 A[EDGE_INSN: B:206:0x02f3->B:120:0x02f3 BREAK  A[LOOP:7: B:114:0x02ce->B:207:?, LOOP_LABEL: LOOP:7: B:114:0x02ce->B:207:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x033a A[EDGE_INSN: B:209:0x033a->B:129:0x033a BREAK  A[LOOP:9: B:123:0x0315->B:210:?, LOOP_LABEL: LOOP:9: B:123:0x0315->B:210:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0381 A[EDGE_INSN: B:212:0x0381->B:138:0x0381 BREAK  A[LOOP:11: B:132:0x035c->B:213:?, LOOP_LABEL: LOOP:11: B:132:0x035c->B:213:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x03c8 A[EDGE_INSN: B:215:0x03c8->B:147:0x03c8 BREAK  A[LOOP:13: B:141:0x03a3->B:216:?, LOOP_LABEL: LOOP:13: B:141:0x03a3->B:216:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x040f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0118  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:51:0x0153  */
    /* JADX WARN: Code duplicated, block: B:52:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0187  */
    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Code duplicated, block: B:72:0x019f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01df  */
    /* JADX WARN: Code duplicated, block: B:90:0x0202  */
    /* JADX WARN: Code duplicated, block: B:95:0x0229  */
    /* JADX WARN: Code duplicated, block: B:99:0x0248  */
    public final Object queryContainersByRelevance(Continuation<? super MediaApiResponse> continuation) {
        C38261 c38261;
        N6.i.a aVar;
        Object objB;
        com.apple.android.medialibrary.results.l lVar;
        N6.i.a aVar2;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        com.apple.android.medialibrary.results.l lVar2;
        MediaApiResponse mediaApiResponseP;
        MediaLibrary mediaLibraryMlInstance;
        m<com.apple.android.medialibrary.results.l> mVarR;
        N6.i.a aVar3;
        com.apple.android.medialibrary.results.l lVar3;
        MediaApiResponse mediaApiResponseP2;
        MediaLibrary mediaLibraryMlInstance2;
        m<com.apple.android.medialibrary.results.l> mVarR2;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        MediaApiResponse mediaApiResponse4;
        com.apple.android.medialibrary.results.l lVar4;
        MediaApiResponse mediaApiResponseP3;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        MediaEntity[] data4;
        Object[] objArrF;
        HashSet hashSet;
        ArrayList arrayList;
        int i10;
        Iterator it;
        long dateCreated;
        final long j10;
        Iterator it2;
        long dateCreated2;
        final long j11;
        Iterator it3;
        long lastDatePlayed;
        final long j12;
        Iterator it4;
        long lastDatePlayed2;
        final long j13;
        Iterator it5;
        long playCount;
        final long j14;
        Iterator it6;
        long playCount2;
        final long j15;
        Iterator it7;
        long lastModifiedDate;
        final long j16;
        Iterator it8;
        long lastModifiedDate2;
        final long j17;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder2 = this;
        if (continuation instanceof C38261) {
            c38261 = (C38261) continuation;
            int i11 = c38261.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c38261.label = i11 - Integer.MIN_VALUE;
            } else {
                c38261 = mediaLibraryFacadeHolder2.new C38261(continuation);
            }
        } else {
            c38261 = mediaLibraryFacadeHolder2.new C38261(continuation);
        }
        Object objB2 = c38261.result;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = c38261.label;
        try {
            if (i12 == 0) {
                r.b(objB2);
                aVar = new N6.i.a();
                aVar.f13197p = true;
                aVar.f13176a = new N6.l(N6.l.a.BY_DATE_ADDED, N6.l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
                m<com.apple.android.medialibrary.results.l> mVarR3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.R(aVar.a()) : null;
                c38261.L$0 = mediaLibraryFacadeHolder2;
                c38261.L$1 = aVar;
                c38261.label = 1;
                objB = j.b(mVarR3, c38261);
                if (objB != aVar4) {
                }
                return aVar4;
            }
            if (i12 == 1) {
                N6.i.a aVar5 = (N6.i.a) c38261.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c38261.L$0;
                r.b(objB2);
                aVar = aVar5;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
                objB = objB2;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c38261.L$2;
                    aVar2 = (N6.i.a) c38261.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c38261.L$0;
                    r.b(objB2);
                    l.f(objB2, "toSuspendable(...)");
                    lVar2 = (com.apple.android.medialibrary.results.l) objB2;
                    try {
                        mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                        lVar2.release();
                        Unit unit = Unit.f62964a;
                        aVar2.f13176a = new N6.l(N6.l.a.BY_DATE_MODIFIED, N6.l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            mVarR = mediaLibraryMlInstance.R(aVar2.a());
                        } else {
                            mVarR = null;
                        }
                        c38261.L$0 = mediaLibraryFacadeHolder;
                        c38261.L$1 = aVar2;
                        c38261.L$2 = mediaApiResponse;
                        c38261.L$3 = mediaApiResponseP;
                        c38261.label = 3;
                        objB2 = j.b(mVarR, c38261);
                        if (objB2 != aVar4) {
                            aVar3 = aVar2;
                            l.f(objB2, "toSuspendable(...)");
                            lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                            mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                            lVar3.release();
                            Unit unit2 = Unit.f62964a;
                            aVar3.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                            mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                            if (mediaLibraryMlInstance2 != null) {
                                mVarR2 = mediaLibraryMlInstance2.R(aVar3.a());
                            } else {
                                mVarR2 = null;
                            }
                            c38261.L$0 = mediaApiResponse;
                            c38261.L$1 = mediaApiResponseP;
                            c38261.L$2 = mediaApiResponseP2;
                            c38261.L$3 = null;
                            c38261.label = 4;
                            objB2 = j.b(mVarR2, c38261);
                            if (objB2 != aVar4) {
                                mediaApiResponse2 = mediaApiResponse;
                                mediaApiResponse3 = mediaApiResponseP2;
                                mediaApiResponse4 = mediaApiResponseP;
                            }
                        }
                        return aVar4;
                    } catch (Throwable th2) {
                        lVar2.release();
                        Unit unit3 = Unit.f62964a;
                        throw th2;
                    }
                }
                if (i12 == 3) {
                    MediaApiResponse mediaApiResponse5 = (MediaApiResponse) c38261.L$3;
                    MediaApiResponse mediaApiResponse6 = (MediaApiResponse) c38261.L$2;
                    aVar3 = (N6.i.a) c38261.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c38261.L$0;
                    r.b(objB2);
                    mediaApiResponseP = mediaApiResponse5;
                    mediaApiResponse = mediaApiResponse6;
                    l.f(objB2, "toSuspendable(...)");
                    lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                    try {
                        mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                        lVar3.release();
                        Unit unit4 = Unit.f62964a;
                        aVar3.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance2 != null) {
                            mVarR2 = mediaLibraryMlInstance2.R(aVar3.a());
                        } else {
                            mVarR2 = null;
                        }
                        c38261.L$0 = mediaApiResponse;
                        c38261.L$1 = mediaApiResponseP;
                        c38261.L$2 = mediaApiResponseP2;
                        c38261.L$3 = null;
                        c38261.label = 4;
                        objB2 = j.b(mVarR2, c38261);
                        if (objB2 != aVar4) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseP2;
                            mediaApiResponse4 = mediaApiResponseP;
                        }
                        return aVar4;
                    } catch (Throwable th3) {
                        lVar3.release();
                        Unit unit5 = Unit.f62964a;
                        throw th3;
                    }
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c38261.L$2;
                mediaApiResponse4 = (MediaApiResponse) c38261.L$1;
                mediaApiResponse2 = (MediaApiResponse) c38261.L$0;
                r.b(objB2);
            }
            l.f(objB2, "toSuspendable(...)");
            lVar4 = (com.apple.android.medialibrary.results.l) objB2;
            try {
                mediaApiResponseP3 = C9.G.p(lVar4, false, null, 6);
                lVar4.release();
                Unit unit6 = Unit.f62964a;
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse4 != null || (data2 = mediaApiResponse4.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrF2 = C5335f0.F(data, data2);
                if (mediaApiResponse3 != null || (data3 = mediaApiResponse3.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                Object[] objArrF3 = C5335f0.F(objArrF2, data3);
                if (mediaApiResponseP3 != null || (data4 = mediaApiResponseP3.getData()) == null) {
                    data4 = new MediaEntity[0];
                }
                objArrF = C5335f0.F(objArrF3, data4);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrF) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes = ((Playlist) mediaEntity).getLibraryAttributes();
                l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                dateCreated = ((PlaylistLibraryAttributes) libraryAttributes).getDateCreated();
                loop1: while (true) {
                    j10 = dateCreated;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        l.e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes2 = ((Playlist) mediaEntity2).getLibraryAttributes();
                        l.e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated = ((PlaylistLibraryAttributes) libraryAttributes2).getDateCreated();
                    } while (j10 >= dateCreated);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                l.e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes3 = ((Playlist) mediaEntity3).getLibraryAttributes();
                l.e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes3).getDateCreated();
                loop3: while (true) {
                    j11 = dateCreated2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        l.e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes4 = ((Playlist) mediaEntity4).getLibraryAttributes();
                        l.e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes4).getDateCreated();
                    } while (j11 <= dateCreated2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                l.e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes5 = ((Playlist) mediaEntity5).getLibraryAttributes();
                l.e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes5).getLastDatePlayed();
                loop5: while (true) {
                    j12 = lastDatePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        l.e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes6 = ((Playlist) mediaEntity6).getLibraryAttributes();
                        l.e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes6).getLastDatePlayed();
                    } while (j12 >= lastDatePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                l.e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes7 = ((Playlist) mediaEntity7).getLibraryAttributes();
                l.e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes7).getLastDatePlayed();
                loop7: while (true) {
                    j13 = lastDatePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        l.e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes8 = ((Playlist) mediaEntity8).getLibraryAttributes();
                        l.e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes8).getLastDatePlayed();
                    } while (j13 <= lastDatePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                l.e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes9 = ((Playlist) mediaEntity9).getLibraryAttributes();
                l.e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                playCount = ((PlaylistLibraryAttributes) libraryAttributes9).getPlayCount();
                loop9: while (true) {
                    j14 = playCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        l.e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes10 = ((Playlist) mediaEntity10).getLibraryAttributes();
                        l.e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount = ((PlaylistLibraryAttributes) libraryAttributes10).getPlayCount();
                    } while (j14 >= playCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                l.e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes11 = ((Playlist) mediaEntity11).getLibraryAttributes();
                l.e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                playCount2 = ((PlaylistLibraryAttributes) libraryAttributes11).getPlayCount();
                loop11: while (true) {
                    j15 = playCount2;
                    do {
                        if (it6.hasNext()) {
                            break loop11;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        l.e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes12 = ((Playlist) mediaEntity12).getLibraryAttributes();
                        l.e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount2 = ((PlaylistLibraryAttributes) libraryAttributes12).getPlayCount();
                    } while (j15 <= playCount2);
                }
                it7 = arrayList.iterator();
                if (it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity13 = (MediaEntity) it7.next();
                l.e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes13 = ((Playlist) mediaEntity13).getLibraryAttributes();
                l.e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes13).getLastModifiedDate();
                loop13: while (true) {
                    j16 = lastModifiedDate;
                    do {
                        if (it7.hasNext()) {
                            break loop13;
                        }
                        MediaEntity mediaEntity14 = (MediaEntity) it7.next();
                        l.e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes14 = ((Playlist) mediaEntity14).getLibraryAttributes();
                        l.e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes14).getLastModifiedDate();
                    } while (j16 >= lastModifiedDate);
                }
                it8 = arrayList.iterator();
                if (it8.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity15 = (MediaEntity) it8.next();
                l.e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes15 = ((Playlist) mediaEntity15).getLibraryAttributes();
                l.e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes15).getLastModifiedDate();
                while (true) {
                    j17 = lastModifiedDate2;
                    do {
                        if (it8.hasNext()) {
                            List listE0 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity16 = (MediaEntity) t10;
                                    Playlist playlist = mediaEntity16 instanceof Playlist ? (Playlist) mediaEntity16 : null;
                                    LibraryAttributes libraryAttributes16 = playlist != null ? playlist.getLibraryAttributes() : null;
                                    l.e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                    PlaylistLibraryAttributes playlistLibraryAttributes = (PlaylistLibraryAttributes) libraryAttributes16;
                                    long dateCreated3 = playlistLibraryAttributes.getDateCreated();
                                    long j18 = j11;
                                    double d10 = ((dateCreated3 - j18) * 1.0d) / (j10 - j18);
                                    long lastDatePlayed3 = playlistLibraryAttributes.getLastDatePlayed();
                                    long j19 = j13;
                                    double d11 = ((lastDatePlayed3 - j19) * 1.0d) / (j12 - j19);
                                    long playCount3 = playlistLibraryAttributes.getPlayCount();
                                    long j20 = j15;
                                    double d12 = ((playCount3 - j20) * 1.0d) / (j14 - j20);
                                    long lastModifiedDate3 = playlistLibraryAttributes.getLastModifiedDate();
                                    long j21 = j17;
                                    playlistLibraryAttributes.setRelevanceScore(d10 + d11 + (((lastModifiedDate3 - j21) * 1.0d) / (j16 - j21)) + d12);
                                    Double dValueOf = Double.valueOf(playlistLibraryAttributes.getRelevanceScore());
                                    MediaEntity mediaEntity17 = (MediaEntity) t9;
                                    Playlist playlist2 = mediaEntity17 instanceof Playlist ? (Playlist) mediaEntity17 : null;
                                    LibraryAttributes libraryAttributes17 = playlist2 != null ? playlist2.getLibraryAttributes() : null;
                                    l.e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                    PlaylistLibraryAttributes playlistLibraryAttributes2 = (PlaylistLibraryAttributes) libraryAttributes17;
                                    long dateCreated4 = playlistLibraryAttributes2.getDateCreated();
                                    long j22 = j11;
                                    double d13 = ((dateCreated4 - j22) * 1.0d) / (j10 - j22);
                                    long lastDatePlayed4 = playlistLibraryAttributes2.getLastDatePlayed();
                                    long j23 = j13;
                                    double d14 = ((lastDatePlayed4 - j23) * 1.0d) / (j12 - j23);
                                    long playCount4 = playlistLibraryAttributes2.getPlayCount();
                                    long j24 = j15;
                                    double d15 = ((playCount4 - j24) * 1.0d) / (j14 - j24);
                                    long lastModifiedDate4 = playlistLibraryAttributes2.getLastModifiedDate();
                                    long j25 = j17;
                                    playlistLibraryAttributes2.setRelevanceScore(d13 + d14 + (((lastModifiedDate4 - j25) * 1.0d) / (j16 - j25)) + d15);
                                    return o.g(dValueOf, Double.valueOf(playlistLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listE0.size();
                            MediaApiResponse mediaApiResponse7 = new MediaApiResponse();
                            mediaApiResponse7.setData((MediaEntity[]) listE0.toArray(new MediaEntity[0]));
                            return mediaApiResponse7;
                        }
                        MediaEntity mediaEntity16 = (MediaEntity) it8.next();
                        l.e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes16 = ((Playlist) mediaEntity16).getLibraryAttributes();
                        l.e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes16).getLastModifiedDate();
                    } while (j17 <= lastModifiedDate2);
                }
            } catch (Throwable th4) {
                lVar4.release();
                Unit unit7 = Unit.f62964a;
                throw th4;
            }
            MediaApiResponse mediaApiResponseP4 = C9.G.p(lVar, false, null, 6);
            lVar.release();
            Unit unit8 = Unit.f62964a;
            aVar.f13176a = new N6.l(N6.l.a.BY_DATE_PLAYED, N6.l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance4 = mediaLibraryFacadeHolder2.mlInstance();
            m<com.apple.android.medialibrary.results.l> mVarR4 = mediaLibraryMlInstance4 != null ? mediaLibraryMlInstance4.R(aVar.a()) : null;
            c38261.L$0 = mediaLibraryFacadeHolder2;
            c38261.L$1 = aVar;
            c38261.L$2 = mediaApiResponseP4;
            c38261.label = 2;
            Object objB3 = j.b(mVarR4, c38261);
            if (objB3 != aVar4) {
                aVar2 = aVar;
                objB2 = objB3;
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseP4;
                l.f(objB2, "toSuspendable(...)");
                lVar2 = (com.apple.android.medialibrary.results.l) objB2;
                mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                lVar2.release();
                Unit unit9 = Unit.f62964a;
                aVar2.f13176a = new N6.l(N6.l.a.BY_DATE_MODIFIED, N6.l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    mVarR = mediaLibraryMlInstance.R(aVar2.a());
                } else {
                    mVarR = null;
                }
                c38261.L$0 = mediaLibraryFacadeHolder;
                c38261.L$1 = aVar2;
                c38261.L$2 = mediaApiResponse;
                c38261.L$3 = mediaApiResponseP;
                c38261.label = 3;
                objB2 = j.b(mVarR, c38261);
                if (objB2 != aVar4) {
                    aVar3 = aVar2;
                    l.f(objB2, "toSuspendable(...)");
                    lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                    mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                    lVar3.release();
                    Unit unit10 = Unit.f62964a;
                    aVar3.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                    mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                    if (mediaLibraryMlInstance2 != null) {
                        mVarR2 = mediaLibraryMlInstance2.R(aVar3.a());
                    } else {
                        mVarR2 = null;
                    }
                    c38261.L$0 = mediaApiResponse;
                    c38261.L$1 = mediaApiResponseP;
                    c38261.L$2 = mediaApiResponseP2;
                    c38261.L$3 = null;
                    c38261.label = 4;
                    objB2 = j.b(mVarR2, c38261);
                    if (objB2 != aVar4) {
                        mediaApiResponse2 = mediaApiResponse;
                        mediaApiResponse3 = mediaApiResponseP2;
                        mediaApiResponse4 = mediaApiResponseP;
                        l.f(objB2, "toSuspendable(...)");
                        lVar4 = (com.apple.android.medialibrary.results.l) objB2;
                        mediaApiResponseP3 = C9.G.p(lVar4, false, null, 6);
                        lVar4.release();
                        Unit unit11 = Unit.f62964a;
                        if (mediaApiResponse2 != null) {
                            data = new MediaEntity[0];
                        } else {
                            data = new MediaEntity[0];
                        }
                        if (mediaApiResponse4 != null) {
                            data2 = new MediaEntity[0];
                        } else {
                            data2 = new MediaEntity[0];
                        }
                        Object[] objArrF4 = C5335f0.F(data, data2);
                        if (mediaApiResponse3 != null) {
                            data3 = new MediaEntity[0];
                        } else {
                            data3 = new MediaEntity[0];
                        }
                        Object[] objArrF5 = C5335f0.F(objArrF4, data3);
                        if (mediaApiResponseP3 != null) {
                            data4 = new MediaEntity[0];
                        } else {
                            data4 = new MediaEntity[0];
                        }
                        objArrF = C5335f0.F(objArrF5, data4);
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (i10 < r4) {
                            if (hashSet.add(((MediaEntity) obj).getId())) {
                                arrayList.add(obj);
                            }
                        }
                        it = arrayList.iterator();
                        if (it.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity17 = (MediaEntity) it.next();
                        l.e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes17 = ((Playlist) mediaEntity17).getLibraryAttributes();
                        l.e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated = ((PlaylistLibraryAttributes) libraryAttributes17).getDateCreated();
                        loop1: while (true) {
                            j10 = dateCreated;
                            do {
                                if (it.hasNext()) {
                                    break loop1;
                                    break loop1;
                                }
                                MediaEntity mediaEntity18 = (MediaEntity) it.next();
                                l.e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes18 = ((Playlist) mediaEntity18).getLibraryAttributes();
                                l.e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                dateCreated = ((PlaylistLibraryAttributes) libraryAttributes18).getDateCreated();
                            } while (j10 >= dateCreated);
                        }
                        it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity19 = (MediaEntity) it2.next();
                        l.e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes19 = ((Playlist) mediaEntity19).getLibraryAttributes();
                        l.e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes19).getDateCreated();
                        loop3: while (true) {
                            j11 = dateCreated2;
                            do {
                                if (it2.hasNext()) {
                                    break loop3;
                                    break loop3;
                                }
                                MediaEntity mediaEntity20 = (MediaEntity) it2.next();
                                l.e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes20 = ((Playlist) mediaEntity20).getLibraryAttributes();
                                l.e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes20).getDateCreated();
                            } while (j11 <= dateCreated2);
                        }
                        it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity21 = (MediaEntity) it3.next();
                        l.e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes21 = ((Playlist) mediaEntity21).getLibraryAttributes();
                        l.e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes21).getLastDatePlayed();
                        loop5: while (true) {
                            j12 = lastDatePlayed;
                            do {
                                if (it3.hasNext()) {
                                    break loop5;
                                    break loop5;
                                }
                                MediaEntity mediaEntity22 = (MediaEntity) it3.next();
                                l.e(mediaEntity22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes22 = ((Playlist) mediaEntity22).getLibraryAttributes();
                                l.e(libraryAttributes22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes22).getLastDatePlayed();
                            } while (j12 >= lastDatePlayed);
                        }
                        it4 = arrayList.iterator();
                        if (it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity23 = (MediaEntity) it4.next();
                        l.e(mediaEntity23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes23 = ((Playlist) mediaEntity23).getLibraryAttributes();
                        l.e(libraryAttributes23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes23).getLastDatePlayed();
                        loop7: while (true) {
                            j13 = lastDatePlayed2;
                            do {
                                if (it4.hasNext()) {
                                    break loop7;
                                    break loop7;
                                }
                                MediaEntity mediaEntity24 = (MediaEntity) it4.next();
                                l.e(mediaEntity24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes24 = ((Playlist) mediaEntity24).getLibraryAttributes();
                                l.e(libraryAttributes24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes24).getLastDatePlayed();
                            } while (j13 <= lastDatePlayed2);
                        }
                        it5 = arrayList.iterator();
                        if (it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity25 = (MediaEntity) it5.next();
                        l.e(mediaEntity25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes25 = ((Playlist) mediaEntity25).getLibraryAttributes();
                        l.e(libraryAttributes25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount = ((PlaylistLibraryAttributes) libraryAttributes25).getPlayCount();
                        loop9: while (true) {
                            j14 = playCount;
                            do {
                                if (it5.hasNext()) {
                                    break loop9;
                                    break loop9;
                                }
                                MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                                l.e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes110 = ((Playlist) mediaEntity110).getLibraryAttributes();
                                l.e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                playCount = ((PlaylistLibraryAttributes) libraryAttributes110).getPlayCount();
                            } while (j14 >= playCount);
                        }
                        it6 = arrayList.iterator();
                        if (it6.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                        l.e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes111 = ((Playlist) mediaEntity111).getLibraryAttributes();
                        l.e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount2 = ((PlaylistLibraryAttributes) libraryAttributes111).getPlayCount();
                        loop11: while (true) {
                            j15 = playCount2;
                            do {
                                if (it6.hasNext()) {
                                    break loop11;
                                    break loop11;
                                }
                                MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                                l.e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes112 = ((Playlist) mediaEntity112).getLibraryAttributes();
                                l.e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                playCount2 = ((PlaylistLibraryAttributes) libraryAttributes112).getPlayCount();
                            } while (j15 <= playCount2);
                        }
                        it7 = arrayList.iterator();
                        if (it7.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity113 = (MediaEntity) it7.next();
                        l.e(mediaEntity113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes113 = ((Playlist) mediaEntity113).getLibraryAttributes();
                        l.e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes113).getLastModifiedDate();
                        loop13: while (true) {
                            j16 = lastModifiedDate;
                            do {
                                if (it7.hasNext()) {
                                    break loop13;
                                    break loop13;
                                }
                                MediaEntity mediaEntity114 = (MediaEntity) it7.next();
                                l.e(mediaEntity114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes114 = ((Playlist) mediaEntity114).getLibraryAttributes();
                                l.e(libraryAttributes114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes114).getLastModifiedDate();
                            } while (j16 >= lastModifiedDate);
                        }
                        it8 = arrayList.iterator();
                        if (it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity115 = (MediaEntity) it8.next();
                        l.e(mediaEntity115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes115 = ((Playlist) mediaEntity115).getLibraryAttributes();
                        l.e(libraryAttributes115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes115).getLastModifiedDate();
                        while (true) {
                            j17 = lastModifiedDate2;
                            do {
                                if (it8.hasNext()) {
                                    List listE1 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t9, T t10) {
                                            MediaEntity mediaEntity116 = (MediaEntity) t10;
                                            Playlist playlist = mediaEntity116 instanceof Playlist ? (Playlist) mediaEntity116 : null;
                                            LibraryAttributes libraryAttributes116 = playlist != null ? playlist.getLibraryAttributes() : null;
                                            l.e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                            PlaylistLibraryAttributes playlistLibraryAttributes = (PlaylistLibraryAttributes) libraryAttributes116;
                                            long dateCreated3 = playlistLibraryAttributes.getDateCreated();
                                            long j18 = j11;
                                            double d10 = ((dateCreated3 - j18) * 1.0d) / (j10 - j18);
                                            long lastDatePlayed3 = playlistLibraryAttributes.getLastDatePlayed();
                                            long j19 = j13;
                                            double d11 = ((lastDatePlayed3 - j19) * 1.0d) / (j12 - j19);
                                            long playCount3 = playlistLibraryAttributes.getPlayCount();
                                            long j20 = j15;
                                            double d12 = ((playCount3 - j20) * 1.0d) / (j14 - j20);
                                            long lastModifiedDate3 = playlistLibraryAttributes.getLastModifiedDate();
                                            long j21 = j17;
                                            playlistLibraryAttributes.setRelevanceScore(d10 + d11 + (((lastModifiedDate3 - j21) * 1.0d) / (j16 - j21)) + d12);
                                            Double dValueOf = Double.valueOf(playlistLibraryAttributes.getRelevanceScore());
                                            MediaEntity mediaEntity117 = (MediaEntity) t9;
                                            Playlist playlist2 = mediaEntity117 instanceof Playlist ? (Playlist) mediaEntity117 : null;
                                            LibraryAttributes libraryAttributes117 = playlist2 != null ? playlist2.getLibraryAttributes() : null;
                                            l.e(libraryAttributes117, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                            PlaylistLibraryAttributes playlistLibraryAttributes2 = (PlaylistLibraryAttributes) libraryAttributes117;
                                            long dateCreated4 = playlistLibraryAttributes2.getDateCreated();
                                            long j22 = j11;
                                            double d13 = ((dateCreated4 - j22) * 1.0d) / (j10 - j22);
                                            long lastDatePlayed4 = playlistLibraryAttributes2.getLastDatePlayed();
                                            long j23 = j13;
                                            double d14 = ((lastDatePlayed4 - j23) * 1.0d) / (j12 - j23);
                                            long playCount4 = playlistLibraryAttributes2.getPlayCount();
                                            long j24 = j15;
                                            double d15 = ((playCount4 - j24) * 1.0d) / (j14 - j24);
                                            long lastModifiedDate4 = playlistLibraryAttributes2.getLastModifiedDate();
                                            long j25 = j17;
                                            playlistLibraryAttributes2.setRelevanceScore(d13 + d14 + (((lastModifiedDate4 - j25) * 1.0d) / (j16 - j25)) + d15);
                                            return o.g(dValueOf, Double.valueOf(playlistLibraryAttributes2.getRelevanceScore()));
                                        }
                                    });
                                    listE1.size();
                                    MediaApiResponse mediaApiResponse8 = new MediaApiResponse();
                                    mediaApiResponse8.setData((MediaEntity[]) listE1.toArray(new MediaEntity[0]));
                                    return mediaApiResponse8;
                                }
                                MediaEntity mediaEntity116 = (MediaEntity) it8.next();
                                l.e(mediaEntity116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes116 = ((Playlist) mediaEntity116).getLibraryAttributes();
                                l.e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes116).getLastModifiedDate();
                            } while (j17 <= lastModifiedDate2);
                        }
                    }
                }
            }
            return aVar4;
        } catch (Throwable th5) {
            lVar.release();
            Unit unit12 = Unit.f62964a;
            throw th5;
        }
        l.f(objB, "toSuspendable(...)");
        lVar = (com.apple.android.medialibrary.results.l) objB;
    }

    public static /* synthetic */ Object queryItemsFromAlbum$default(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, d dVar, g gVar, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return mediaLibraryFacadeHolder.queryItemsFromAlbum(dVar, gVar, i10, continuation);
    }

    public static /* synthetic */ Object queryItemsFromPlaylist$default(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, d dVar, g gVar, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return mediaLibraryFacadeHolder.queryItemsFromPlaylist(dVar, gVar, i10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x027a  */
    /* JADX WARN: Code duplicated, block: B:108:0x029a  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:122:0x0308  */
    /* JADX WARN: Code duplicated, block: B:126:0x0328  */
    /* JADX WARN: Code duplicated, block: B:131:0x034f  */
    /* JADX WARN: Code duplicated, block: B:135:0x036f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0396  */
    /* JADX WARN: Code duplicated, block: B:144:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:149:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:153:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:158:0x0439  */
    /* JADX WARN: Code duplicated, block: B:160:0x043f  */
    /* JADX WARN: Code duplicated, block: B:162:0x0445  */
    /* JADX WARN: Code duplicated, block: B:164:0x044b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0451  */
    /* JADX WARN: Code duplicated, block: B:168:0x0457  */
    /* JADX WARN: Code duplicated, block: B:170:0x045d  */
    /* JADX WARN: Code duplicated, block: B:172:0x0463  */
    /* JADX WARN: Code duplicated, block: B:196:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x022a A[EDGE_INSN: B:197:0x022a->B:93:0x022a BREAK  A[LOOP:1: B:87:0x0206->B:198:?, LOOP_LABEL: LOOP:1: B:87:0x0206->B:198:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0270 A[EDGE_INSN: B:200:0x0270->B:102:0x0270 BREAK  A[LOOP:3: B:96:0x024c->B:201:?, LOOP_LABEL: LOOP:3: B:96:0x024c->B:201:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x02b7 A[EDGE_INSN: B:203:0x02b7->B:111:0x02b7 BREAK  A[LOOP:5: B:105:0x0292->B:204:?, LOOP_LABEL: LOOP:5: B:105:0x0292->B:204:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x02fe A[EDGE_INSN: B:206:0x02fe->B:120:0x02fe BREAK  A[LOOP:7: B:114:0x02d9->B:207:?, LOOP_LABEL: LOOP:7: B:114:0x02d9->B:207:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0345 A[EDGE_INSN: B:209:0x0345->B:129:0x0345 BREAK  A[LOOP:9: B:123:0x0320->B:210:?, LOOP_LABEL: LOOP:9: B:123:0x0320->B:210:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x038c A[EDGE_INSN: B:212:0x038c->B:138:0x038c BREAK  A[LOOP:11: B:132:0x0367->B:213:?, LOOP_LABEL: LOOP:11: B:132:0x0367->B:213:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x03d3 A[EDGE_INSN: B:215:0x03d3->B:147:0x03d3 BREAK  A[LOOP:13: B:141:0x03ae->B:216:?, LOOP_LABEL: LOOP:13: B:141:0x03ae->B:216:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x011d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0127  */
    /* JADX WARN: Code duplicated, block: B:46:0x0139  */
    /* JADX WARN: Code duplicated, block: B:51:0x015d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0167  */
    /* JADX WARN: Code duplicated, block: B:56:0x0179  */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:67:0x019c  */
    /* JADX WARN: Code duplicated, block: B:72:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01db  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0234  */
    /* JADX WARN: Code duplicated, block: B:99:0x0253  */
    public final Object queryTracksByRelevance(Continuation<? super MediaApiResponse> continuation) {
        C38271 c38271;
        f.a aVar;
        Object objB;
        com.apple.android.medialibrary.results.l lVar;
        f.a aVar2;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        com.apple.android.medialibrary.results.l lVar2;
        MediaApiResponse mediaApiResponseP;
        MediaLibrary mediaLibraryMlInstance;
        m<com.apple.android.medialibrary.results.l> mVarG;
        f.a aVar3;
        com.apple.android.medialibrary.results.l lVar3;
        MediaApiResponse mediaApiResponseP2;
        MediaLibrary mediaLibraryMlInstance2;
        m<com.apple.android.medialibrary.results.l> mVarG2;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        MediaApiResponse mediaApiResponse4;
        com.apple.android.medialibrary.results.l lVar4;
        MediaApiResponse mediaApiResponseP3;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        MediaEntity[] data4;
        Object[] objArrF;
        HashSet hashSet;
        ArrayList arrayList;
        int i10;
        Iterator it;
        long dateAdded;
        final long j10;
        Iterator it2;
        long dateAdded2;
        final long j11;
        Iterator it3;
        long datePlayed;
        final long j12;
        Iterator it4;
        long datePlayed2;
        final long j13;
        Iterator it5;
        long playCount;
        final long j14;
        Iterator it6;
        long playCount2;
        final long j15;
        Iterator it7;
        long dateDownloaded;
        final long j16;
        Iterator it8;
        long dateDownloaded2;
        final long j17;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder2 = this;
        if (continuation instanceof C38271) {
            c38271 = (C38271) continuation;
            int i11 = c38271.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c38271.label = i11 - Integer.MIN_VALUE;
            } else {
                c38271 = mediaLibraryFacadeHolder2.new C38271(continuation);
            }
        } else {
            c38271 = mediaLibraryFacadeHolder2.new C38271(continuation);
        }
        Object objB2 = c38271.result;
        p129fi.a aVar4 = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = c38271.label;
        try {
            if (i12 == 0) {
                r.b(objB2);
                aVar = new f.a();
                aVar.c(g.c.MediaTypeSong);
                aVar.f13176a = new N6.l(N6.l.a.BY_RECENTLY_ADDED, N6.l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
                m<com.apple.android.medialibrary.results.l> mVarG3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.g(new f(aVar)) : null;
                c38271.L$0 = mediaLibraryFacadeHolder2;
                c38271.L$1 = aVar;
                c38271.label = 1;
                objB = j.b(mVarG3, c38271);
                if (objB != aVar4) {
                }
                return aVar4;
            }
            if (i12 == 1) {
                f.a aVar5 = (f.a) c38271.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c38271.L$0;
                r.b(objB2);
                aVar = aVar5;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
                objB = objB2;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c38271.L$2;
                    aVar2 = (f.a) c38271.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c38271.L$0;
                    r.b(objB2);
                    l.f(objB2, "toSuspendable(...)");
                    lVar2 = (com.apple.android.medialibrary.results.l) objB2;
                    try {
                        mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                        lVar2.release();
                        Unit unit = Unit.f62964a;
                        aVar2.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            mVarG = mediaLibraryMlInstance.g(new f(aVar2));
                        } else {
                            mVarG = null;
                        }
                        c38271.L$0 = mediaLibraryFacadeHolder;
                        c38271.L$1 = aVar2;
                        c38271.L$2 = mediaApiResponse;
                        c38271.L$3 = mediaApiResponseP;
                        c38271.label = 3;
                        objB2 = j.b(mVarG, c38271);
                        if (objB2 != aVar4) {
                            aVar3 = aVar2;
                            l.f(objB2, "toSuspendable(...)");
                            lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                            mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                            lVar3.release();
                            Unit unit2 = Unit.f62964a;
                            aVar3.f13176a = new N6.l(N6.l.a.BY_RECENTLY_DOWNLOADED, N6.l.b.DESCENDING_ORDER);
                            aVar3.f13178c = g.a.Downloaded;
                            mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                            if (mediaLibraryMlInstance2 != null) {
                                mVarG2 = mediaLibraryMlInstance2.g(new f(aVar3));
                            } else {
                                mVarG2 = null;
                            }
                            c38271.L$0 = mediaApiResponse;
                            c38271.L$1 = mediaApiResponseP;
                            c38271.L$2 = mediaApiResponseP2;
                            c38271.L$3 = null;
                            c38271.label = 4;
                            objB2 = j.b(mVarG2, c38271);
                            if (objB2 != aVar4) {
                                mediaApiResponse2 = mediaApiResponse;
                                mediaApiResponse3 = mediaApiResponseP2;
                                mediaApiResponse4 = mediaApiResponseP;
                            }
                        }
                        return aVar4;
                    } catch (Throwable th2) {
                        lVar2.release();
                        Unit unit3 = Unit.f62964a;
                        throw th2;
                    }
                }
                if (i12 == 3) {
                    MediaApiResponse mediaApiResponse5 = (MediaApiResponse) c38271.L$3;
                    MediaApiResponse mediaApiResponse6 = (MediaApiResponse) c38271.L$2;
                    aVar3 = (f.a) c38271.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c38271.L$0;
                    r.b(objB2);
                    mediaApiResponseP = mediaApiResponse5;
                    mediaApiResponse = mediaApiResponse6;
                    l.f(objB2, "toSuspendable(...)");
                    lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                    try {
                        mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                        lVar3.release();
                        Unit unit4 = Unit.f62964a;
                        aVar3.f13176a = new N6.l(N6.l.a.BY_RECENTLY_DOWNLOADED, N6.l.b.DESCENDING_ORDER);
                        aVar3.f13178c = g.a.Downloaded;
                        mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance2 != null) {
                            mVarG2 = mediaLibraryMlInstance2.g(new f(aVar3));
                        } else {
                            mVarG2 = null;
                        }
                        c38271.L$0 = mediaApiResponse;
                        c38271.L$1 = mediaApiResponseP;
                        c38271.L$2 = mediaApiResponseP2;
                        c38271.L$3 = null;
                        c38271.label = 4;
                        objB2 = j.b(mVarG2, c38271);
                        if (objB2 != aVar4) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseP2;
                            mediaApiResponse4 = mediaApiResponseP;
                        }
                        return aVar4;
                    } catch (Throwable th3) {
                        lVar3.release();
                        Unit unit5 = Unit.f62964a;
                        throw th3;
                    }
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c38271.L$2;
                mediaApiResponse4 = (MediaApiResponse) c38271.L$1;
                mediaApiResponse2 = (MediaApiResponse) c38271.L$0;
                r.b(objB2);
            }
            l.f(objB2, "toSuspendable(...)");
            lVar4 = (com.apple.android.medialibrary.results.l) objB2;
            try {
                mediaApiResponseP3 = C9.G.p(lVar4, false, null, 6);
                lVar4.release();
                Unit unit6 = Unit.f62964a;
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse4 != null || (data2 = mediaApiResponse4.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrF2 = C5335f0.F(data, data2);
                if (mediaApiResponse3 != null || (data3 = mediaApiResponse3.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                Object[] objArrF3 = C5335f0.F(objArrF2, data3);
                if (mediaApiResponseP3 != null || (data4 = mediaApiResponseP3.getData()) == null) {
                    data4 = new MediaEntity[0];
                }
                objArrF = C5335f0.F(objArrF3, data4);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrF) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                l.e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes = ((Song) mediaEntity).getLibraryAttributes();
                l.e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateAdded = ((ItemLibraryAttributes) libraryAttributes).getDateAdded();
                loop1: while (true) {
                    j10 = dateAdded;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        l.e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes2 = ((Song) mediaEntity2).getLibraryAttributes();
                        l.e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded = ((ItemLibraryAttributes) libraryAttributes2).getDateAdded();
                    } while (j10 >= dateAdded);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                l.e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes3 = ((Song) mediaEntity3).getLibraryAttributes();
                l.e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateAdded2 = ((ItemLibraryAttributes) libraryAttributes3).getDateAdded();
                loop3: while (true) {
                    j11 = dateAdded2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        l.e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes4 = ((Song) mediaEntity4).getLibraryAttributes();
                        l.e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded2 = ((ItemLibraryAttributes) libraryAttributes4).getDateAdded();
                    } while (j11 <= dateAdded2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                l.e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes5 = ((Song) mediaEntity5).getLibraryAttributes();
                l.e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                datePlayed = ((ItemLibraryAttributes) libraryAttributes5).getDatePlayed();
                loop5: while (true) {
                    j12 = datePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        l.e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes6 = ((Song) mediaEntity6).getLibraryAttributes();
                        l.e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed = ((ItemLibraryAttributes) libraryAttributes6).getDatePlayed();
                    } while (j12 >= datePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                l.e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes7 = ((Song) mediaEntity7).getLibraryAttributes();
                l.e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                datePlayed2 = ((ItemLibraryAttributes) libraryAttributes7).getDatePlayed();
                loop7: while (true) {
                    j13 = datePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        l.e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes8 = ((Song) mediaEntity8).getLibraryAttributes();
                        l.e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed2 = ((ItemLibraryAttributes) libraryAttributes8).getDatePlayed();
                    } while (j13 <= datePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                l.e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes9 = ((Song) mediaEntity9).getLibraryAttributes();
                l.e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                playCount = ((ItemLibraryAttributes) libraryAttributes9).getPlayCount();
                loop9: while (true) {
                    j14 = playCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        l.e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes10 = ((Song) mediaEntity10).getLibraryAttributes();
                        l.e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount = ((ItemLibraryAttributes) libraryAttributes10).getPlayCount();
                    } while (j14 >= playCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                l.e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes11 = ((Song) mediaEntity11).getLibraryAttributes();
                l.e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                playCount2 = ((ItemLibraryAttributes) libraryAttributes11).getPlayCount();
                loop11: while (true) {
                    j15 = playCount2;
                    do {
                        if (it6.hasNext()) {
                            break loop11;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        l.e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes12 = ((Song) mediaEntity12).getLibraryAttributes();
                        l.e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount2 = ((ItemLibraryAttributes) libraryAttributes12).getPlayCount();
                    } while (j15 <= playCount2);
                }
                it7 = arrayList.iterator();
                if (it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity13 = (MediaEntity) it7.next();
                l.e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes13 = ((Song) mediaEntity13).getLibraryAttributes();
                l.e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateDownloaded = ((ItemLibraryAttributes) libraryAttributes13).getDateDownloaded();
                loop13: while (true) {
                    j16 = dateDownloaded;
                    do {
                        if (it7.hasNext()) {
                            break loop13;
                        }
                        MediaEntity mediaEntity14 = (MediaEntity) it7.next();
                        l.e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes14 = ((Song) mediaEntity14).getLibraryAttributes();
                        l.e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded = ((ItemLibraryAttributes) libraryAttributes14).getDateDownloaded();
                    } while (j16 >= dateDownloaded);
                }
                it8 = arrayList.iterator();
                if (it8.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity15 = (MediaEntity) it8.next();
                l.e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes15 = ((Song) mediaEntity15).getLibraryAttributes();
                l.e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes15).getDateDownloaded();
                while (true) {
                    j17 = dateDownloaded2;
                    do {
                        if (it8.hasNext()) {
                            List listE0 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity16 = (MediaEntity) t10;
                                    Song song = mediaEntity16 instanceof Song ? (Song) mediaEntity16 : null;
                                    LibraryAttributes libraryAttributes16 = song != null ? song.getLibraryAttributes() : null;
                                    l.e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                    ItemLibraryAttributes itemLibraryAttributes = (ItemLibraryAttributes) libraryAttributes16;
                                    long dateAdded3 = itemLibraryAttributes.getDateAdded();
                                    long j18 = j11;
                                    double d10 = ((dateAdded3 - j18) * 1.0d) / (j10 - j18);
                                    long datePlayed3 = itemLibraryAttributes.getDatePlayed();
                                    long j19 = j13;
                                    double d11 = ((datePlayed3 - j19) * 1.0d) / (j12 - j19);
                                    long playCount3 = itemLibraryAttributes.getPlayCount();
                                    long j20 = j15;
                                    double d12 = ((playCount3 - j20) * 1.0d) / (j14 - j20);
                                    long dateDownloaded3 = itemLibraryAttributes.getDateDownloaded();
                                    long j21 = j17;
                                    itemLibraryAttributes.setRelevanceScore(d10 + d11 + (((dateDownloaded3 - j21) * 1.0d) / (j16 - j21)) + d12);
                                    Double dValueOf = Double.valueOf(itemLibraryAttributes.getRelevanceScore());
                                    MediaEntity mediaEntity17 = (MediaEntity) t9;
                                    Song song2 = mediaEntity17 instanceof Song ? (Song) mediaEntity17 : null;
                                    LibraryAttributes libraryAttributes17 = song2 != null ? song2.getLibraryAttributes() : null;
                                    l.e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                    ItemLibraryAttributes itemLibraryAttributes2 = (ItemLibraryAttributes) libraryAttributes17;
                                    long dateAdded4 = itemLibraryAttributes2.getDateAdded();
                                    long j22 = j11;
                                    double d13 = ((dateAdded4 - j22) * 1.0d) / (j10 - j22);
                                    long datePlayed4 = itemLibraryAttributes2.getDatePlayed();
                                    long j23 = j13;
                                    double d14 = ((datePlayed4 - j23) * 1.0d) / (j12 - j23);
                                    long playCount4 = itemLibraryAttributes2.getPlayCount();
                                    long j24 = j15;
                                    double d15 = ((playCount4 - j24) * 1.0d) / (j14 - j24);
                                    long dateDownloaded4 = itemLibraryAttributes2.getDateDownloaded();
                                    long j25 = j17;
                                    itemLibraryAttributes2.setRelevanceScore(d13 + d14 + (((dateDownloaded4 - j25) * 1.0d) / (j16 - j25)) + d15);
                                    return o.g(dValueOf, Double.valueOf(itemLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listE0.size();
                            MediaApiResponse mediaApiResponse7 = new MediaApiResponse();
                            mediaApiResponse7.setData((MediaEntity[]) listE0.toArray(new MediaEntity[0]));
                            return mediaApiResponse7;
                        }
                        MediaEntity mediaEntity16 = (MediaEntity) it8.next();
                        l.e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes16 = ((Song) mediaEntity16).getLibraryAttributes();
                        l.e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes16).getDateDownloaded();
                    } while (j17 <= dateDownloaded2);
                }
            } catch (Throwable th4) {
                lVar4.release();
                Unit unit7 = Unit.f62964a;
                throw th4;
            }
            MediaApiResponse mediaApiResponseP4 = C9.G.p(lVar, false, null, 6);
            lVar.release();
            Unit unit8 = Unit.f62964a;
            aVar.f13176a = new N6.l(N6.l.a.BY_DATE_PLAYED, N6.l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance4 = mediaLibraryFacadeHolder2.mlInstance();
            m<com.apple.android.medialibrary.results.l> mVarG4 = mediaLibraryMlInstance4 != null ? mediaLibraryMlInstance4.g(new f(aVar)) : null;
            c38271.L$0 = mediaLibraryFacadeHolder2;
            c38271.L$1 = aVar;
            c38271.L$2 = mediaApiResponseP4;
            c38271.label = 2;
            Object objB3 = j.b(mVarG4, c38271);
            if (objB3 != aVar4) {
                aVar2 = aVar;
                objB2 = objB3;
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseP4;
                l.f(objB2, "toSuspendable(...)");
                lVar2 = (com.apple.android.medialibrary.results.l) objB2;
                mediaApiResponseP = C9.G.p(lVar2, false, null, 6);
                lVar2.release();
                Unit unit9 = Unit.f62964a;
                aVar2.f13176a = new N6.l(N6.l.a.BY_PLAYBACK_INFO, N6.l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    mVarG = mediaLibraryMlInstance.g(new f(aVar2));
                } else {
                    mVarG = null;
                }
                c38271.L$0 = mediaLibraryFacadeHolder;
                c38271.L$1 = aVar2;
                c38271.L$2 = mediaApiResponse;
                c38271.L$3 = mediaApiResponseP;
                c38271.label = 3;
                objB2 = j.b(mVarG, c38271);
                if (objB2 != aVar4) {
                    aVar3 = aVar2;
                    l.f(objB2, "toSuspendable(...)");
                    lVar3 = (com.apple.android.medialibrary.results.l) objB2;
                    mediaApiResponseP2 = C9.G.p(lVar3, false, null, 6);
                    lVar3.release();
                    Unit unit10 = Unit.f62964a;
                    aVar3.f13176a = new N6.l(N6.l.a.BY_RECENTLY_DOWNLOADED, N6.l.b.DESCENDING_ORDER);
                    aVar3.f13178c = g.a.Downloaded;
                    mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                    if (mediaLibraryMlInstance2 != null) {
                        mVarG2 = mediaLibraryMlInstance2.g(new f(aVar3));
                    } else {
                        mVarG2 = null;
                    }
                    c38271.L$0 = mediaApiResponse;
                    c38271.L$1 = mediaApiResponseP;
                    c38271.L$2 = mediaApiResponseP2;
                    c38271.L$3 = null;
                    c38271.label = 4;
                    objB2 = j.b(mVarG2, c38271);
                    if (objB2 != aVar4) {
                        mediaApiResponse2 = mediaApiResponse;
                        mediaApiResponse3 = mediaApiResponseP2;
                        mediaApiResponse4 = mediaApiResponseP;
                        l.f(objB2, "toSuspendable(...)");
                        lVar4 = (com.apple.android.medialibrary.results.l) objB2;
                        mediaApiResponseP3 = C9.G.p(lVar4, false, null, 6);
                        lVar4.release();
                        Unit unit11 = Unit.f62964a;
                        if (mediaApiResponse2 != null) {
                            data = new MediaEntity[0];
                        } else {
                            data = new MediaEntity[0];
                        }
                        if (mediaApiResponse4 != null) {
                            data2 = new MediaEntity[0];
                        } else {
                            data2 = new MediaEntity[0];
                        }
                        Object[] objArrF4 = C5335f0.F(data, data2);
                        if (mediaApiResponse3 != null) {
                            data3 = new MediaEntity[0];
                        } else {
                            data3 = new MediaEntity[0];
                        }
                        Object[] objArrF5 = C5335f0.F(objArrF4, data3);
                        if (mediaApiResponseP3 != null) {
                            data4 = new MediaEntity[0];
                        } else {
                            data4 = new MediaEntity[0];
                        }
                        objArrF = C5335f0.F(objArrF5, data4);
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (i10 < r4) {
                            if (hashSet.add(((MediaEntity) obj).getId())) {
                                arrayList.add(obj);
                            }
                        }
                        it = arrayList.iterator();
                        if (it.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity17 = (MediaEntity) it.next();
                        l.e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes17 = ((Song) mediaEntity17).getLibraryAttributes();
                        l.e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded = ((ItemLibraryAttributes) libraryAttributes17).getDateAdded();
                        loop1: while (true) {
                            j10 = dateAdded;
                            do {
                                if (it.hasNext()) {
                                    break loop1;
                                    break loop1;
                                }
                                MediaEntity mediaEntity18 = (MediaEntity) it.next();
                                l.e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes18 = ((Song) mediaEntity18).getLibraryAttributes();
                                l.e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateAdded = ((ItemLibraryAttributes) libraryAttributes18).getDateAdded();
                            } while (j10 >= dateAdded);
                        }
                        it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity19 = (MediaEntity) it2.next();
                        l.e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes19 = ((Song) mediaEntity19).getLibraryAttributes();
                        l.e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded2 = ((ItemLibraryAttributes) libraryAttributes19).getDateAdded();
                        loop3: while (true) {
                            j11 = dateAdded2;
                            do {
                                if (it2.hasNext()) {
                                    break loop3;
                                    break loop3;
                                }
                                MediaEntity mediaEntity20 = (MediaEntity) it2.next();
                                l.e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes20 = ((Song) mediaEntity20).getLibraryAttributes();
                                l.e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateAdded2 = ((ItemLibraryAttributes) libraryAttributes20).getDateAdded();
                            } while (j11 <= dateAdded2);
                        }
                        it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity21 = (MediaEntity) it3.next();
                        l.e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes21 = ((Song) mediaEntity21).getLibraryAttributes();
                        l.e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed = ((ItemLibraryAttributes) libraryAttributes21).getDatePlayed();
                        loop5: while (true) {
                            j12 = datePlayed;
                            do {
                                if (it3.hasNext()) {
                                    break loop5;
                                    break loop5;
                                }
                                MediaEntity mediaEntity22 = (MediaEntity) it3.next();
                                l.e(mediaEntity22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes22 = ((Song) mediaEntity22).getLibraryAttributes();
                                l.e(libraryAttributes22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                datePlayed = ((ItemLibraryAttributes) libraryAttributes22).getDatePlayed();
                            } while (j12 >= datePlayed);
                        }
                        it4 = arrayList.iterator();
                        if (it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity23 = (MediaEntity) it4.next();
                        l.e(mediaEntity23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes23 = ((Song) mediaEntity23).getLibraryAttributes();
                        l.e(libraryAttributes23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed2 = ((ItemLibraryAttributes) libraryAttributes23).getDatePlayed();
                        loop7: while (true) {
                            j13 = datePlayed2;
                            do {
                                if (it4.hasNext()) {
                                    break loop7;
                                    break loop7;
                                }
                                MediaEntity mediaEntity24 = (MediaEntity) it4.next();
                                l.e(mediaEntity24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes24 = ((Song) mediaEntity24).getLibraryAttributes();
                                l.e(libraryAttributes24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                datePlayed2 = ((ItemLibraryAttributes) libraryAttributes24).getDatePlayed();
                            } while (j13 <= datePlayed2);
                        }
                        it5 = arrayList.iterator();
                        if (it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity25 = (MediaEntity) it5.next();
                        l.e(mediaEntity25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes25 = ((Song) mediaEntity25).getLibraryAttributes();
                        l.e(libraryAttributes25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount = ((ItemLibraryAttributes) libraryAttributes25).getPlayCount();
                        loop9: while (true) {
                            j14 = playCount;
                            do {
                                if (it5.hasNext()) {
                                    break loop9;
                                    break loop9;
                                }
                                MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                                l.e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes110 = ((Song) mediaEntity110).getLibraryAttributes();
                                l.e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                playCount = ((ItemLibraryAttributes) libraryAttributes110).getPlayCount();
                            } while (j14 >= playCount);
                        }
                        it6 = arrayList.iterator();
                        if (it6.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                        l.e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes111 = ((Song) mediaEntity111).getLibraryAttributes();
                        l.e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount2 = ((ItemLibraryAttributes) libraryAttributes111).getPlayCount();
                        loop11: while (true) {
                            j15 = playCount2;
                            do {
                                if (it6.hasNext()) {
                                    break loop11;
                                    break loop11;
                                }
                                MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                                l.e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes112 = ((Song) mediaEntity112).getLibraryAttributes();
                                l.e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                playCount2 = ((ItemLibraryAttributes) libraryAttributes112).getPlayCount();
                            } while (j15 <= playCount2);
                        }
                        it7 = arrayList.iterator();
                        if (it7.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity113 = (MediaEntity) it7.next();
                        l.e(mediaEntity113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes113 = ((Song) mediaEntity113).getLibraryAttributes();
                        l.e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded = ((ItemLibraryAttributes) libraryAttributes113).getDateDownloaded();
                        loop13: while (true) {
                            j16 = dateDownloaded;
                            do {
                                if (it7.hasNext()) {
                                    break loop13;
                                    break loop13;
                                }
                                MediaEntity mediaEntity114 = (MediaEntity) it7.next();
                                l.e(mediaEntity114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes114 = ((Song) mediaEntity114).getLibraryAttributes();
                                l.e(libraryAttributes114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateDownloaded = ((ItemLibraryAttributes) libraryAttributes114).getDateDownloaded();
                            } while (j16 >= dateDownloaded);
                        }
                        it8 = arrayList.iterator();
                        if (it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity115 = (MediaEntity) it8.next();
                        l.e(mediaEntity115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes115 = ((Song) mediaEntity115).getLibraryAttributes();
                        l.e(libraryAttributes115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes115).getDateDownloaded();
                        while (true) {
                            j17 = dateDownloaded2;
                            do {
                                if (it8.hasNext()) {
                                    List listE1 = v.E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t9, T t10) {
                                            MediaEntity mediaEntity116 = (MediaEntity) t10;
                                            Song song = mediaEntity116 instanceof Song ? (Song) mediaEntity116 : null;
                                            LibraryAttributes libraryAttributes116 = song != null ? song.getLibraryAttributes() : null;
                                            l.e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                            ItemLibraryAttributes itemLibraryAttributes = (ItemLibraryAttributes) libraryAttributes116;
                                            long dateAdded3 = itemLibraryAttributes.getDateAdded();
                                            long j18 = j11;
                                            double d10 = ((dateAdded3 - j18) * 1.0d) / (j10 - j18);
                                            long datePlayed3 = itemLibraryAttributes.getDatePlayed();
                                            long j19 = j13;
                                            double d11 = ((datePlayed3 - j19) * 1.0d) / (j12 - j19);
                                            long playCount3 = itemLibraryAttributes.getPlayCount();
                                            long j20 = j15;
                                            double d12 = ((playCount3 - j20) * 1.0d) / (j14 - j20);
                                            long dateDownloaded3 = itemLibraryAttributes.getDateDownloaded();
                                            long j21 = j17;
                                            itemLibraryAttributes.setRelevanceScore(d10 + d11 + (((dateDownloaded3 - j21) * 1.0d) / (j16 - j21)) + d12);
                                            Double dValueOf = Double.valueOf(itemLibraryAttributes.getRelevanceScore());
                                            MediaEntity mediaEntity117 = (MediaEntity) t9;
                                            Song song2 = mediaEntity117 instanceof Song ? (Song) mediaEntity117 : null;
                                            LibraryAttributes libraryAttributes117 = song2 != null ? song2.getLibraryAttributes() : null;
                                            l.e(libraryAttributes117, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                            ItemLibraryAttributes itemLibraryAttributes2 = (ItemLibraryAttributes) libraryAttributes117;
                                            long dateAdded4 = itemLibraryAttributes2.getDateAdded();
                                            long j22 = j11;
                                            double d13 = ((dateAdded4 - j22) * 1.0d) / (j10 - j22);
                                            long datePlayed4 = itemLibraryAttributes2.getDatePlayed();
                                            long j23 = j13;
                                            double d14 = ((datePlayed4 - j23) * 1.0d) / (j12 - j23);
                                            long playCount4 = itemLibraryAttributes2.getPlayCount();
                                            long j24 = j15;
                                            double d15 = ((playCount4 - j24) * 1.0d) / (j14 - j24);
                                            long dateDownloaded4 = itemLibraryAttributes2.getDateDownloaded();
                                            long j25 = j17;
                                            itemLibraryAttributes2.setRelevanceScore(d13 + d14 + (((dateDownloaded4 - j25) * 1.0d) / (j16 - j25)) + d15);
                                            return o.g(dValueOf, Double.valueOf(itemLibraryAttributes2.getRelevanceScore()));
                                        }
                                    });
                                    listE1.size();
                                    MediaApiResponse mediaApiResponse8 = new MediaApiResponse();
                                    mediaApiResponse8.setData((MediaEntity[]) listE1.toArray(new MediaEntity[0]));
                                    return mediaApiResponse8;
                                }
                                MediaEntity mediaEntity116 = (MediaEntity) it8.next();
                                l.e(mediaEntity116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes116 = ((Song) mediaEntity116).getLibraryAttributes();
                                l.e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes116).getDateDownloaded();
                            } while (j17 <= dateDownloaded2);
                        }
                    }
                }
            }
            return aVar4;
        } catch (Throwable th5) {
            lVar.release();
            Unit unit12 = Unit.f62964a;
            throw th5;
        }
        l.f(objB, "toSuspendable(...)");
        lVar = (com.apple.android.medialibrary.results.l) objB;
    }

    public final InterfaceC1832g<p452w6.c> cloudServiceFlow() {
        Xh.b bVarA;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (bVarA = mediaLibraryMlInstance.A()) == null) {
            return null;
        }
        return j.a(bVarA);
    }

    public final int getDefaultPageSize() {
        return this.defaultPageSize;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        if (r8 == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getLibraryContainerSize(M6.d r6, N6.g r7, kotlin.coroutines.Continuation<? super java.lang.Integer> r8) {
        /*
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
            r0.<init>(r8)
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
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.getLibraryContainerSize(M6.d, N6.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final InterfaceC1832g<p434v6.c> libraryEntityChangedFlow() {
        Xh.b bVarY;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (bVarY = mediaLibraryMlInstance.y()) == null) {
            return null;
        }
        return j.a(bVarY);
    }

    public final InterfaceC1832g<UpdateLibraryEvent> libraryLoadFlow() {
        Xh.c cVarI;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (cVarI = mediaLibraryMlInstance.i()) == null) {
            return null;
        }
        return j.a(cVarI);
    }

    public final MediaLibrary mlInstance() {
        return com.apple.android.medialibrary.library.a.d0();
    }

    public final InterfaceC1832g<com.apple.android.medialibrary.results.l> playbackHistoryFlow() {
        Xh.b bVarS;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (bVarS = mediaLibraryMlInstance.S()) == null) {
            return null;
        }
        return j.a(bVarS);
    }

    public final Object queryAlbumsFromArtist(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ALBUMS_FROM_ARTIST, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryAlbumsFromComposer(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ALBUMS_FROM_COMPOSER, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryAlbumsFromGenre(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ALBUMS_FROM_GENRE, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryAlbumsFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ALBUMS_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryArtistsFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ARTISTS_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryArtworkForItems(List<? extends d> list, Continuation<? super p434v6.a> continuation) {
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        return j.c(mediaLibraryMlInstance != null ? mediaLibraryMlInstance.q(list) : null, new z1(4), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v2, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r12v3, types: [T, java.util.LinkedHashMap] */
    public final Object queryByRelevance(List<? extends MediaLibrary.e> list, Continuation<? super Map<MediaLibrary.e, MediaApiResponse>> continuation) {
        C38241 c38241;
        F f10;
        if (continuation instanceof C38241) {
            c38241 = (C38241) continuation;
            int i10 = c38241.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38241.label = i10 - Integer.MIN_VALUE;
            } else {
                c38241 = new C38241(continuation);
            }
        } else {
            c38241 = new C38241(continuation);
        }
        Object obj = c38241.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c38241.label;
        if (i11 == 0) {
            F fA = C1367y.a(obj);
            fA.f62969a = new LinkedHashMap();
            F f11 = new F();
            f11.f62969a = new LinkedHashMap();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(v.M0(v.R0(list)), f11, this, fA, null);
            c38241.L$0 = fA;
            c38241.label = 1;
            if (H.e(anonymousClass2, c38241) == aVar) {
                return aVar;
            }
            f10 = fA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = (F) c38241.L$0;
            r.b(obj);
        }
        return f10.f62969a;
    }

    public final Object queryComposersFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.COMPOSERS_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryEntitiesFromLibrary(Map<MediaLibrary.e, ? extends g> map, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.NONE, null, null, null, map, 0, continuation, 46, null);
    }

    public final Object queryGenresFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.GENRES_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryItemMetadata(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ITEM_METADATA, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryItemsFromAlbum(d dVar, g gVar, int i10, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ITEMS_FROM_ALBUM, gVar, dVar, null, null, i10, continuation, 24, null);
    }

    public final Object queryItemsFromArtist(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ITEMS_FROM_ARTIST, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryItemsFromComposer(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ITEMS_FROM_COMPOSER, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryItemsFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ITEMS_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryItemsFromPlaylist(d dVar, g gVar, int i10, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ITEMS_FROM_PLAYLIST, gVar, dVar, null, null, i10, continuation, 24, null);
    }

    public final Object queryItemsMetadata(List<? extends d> list, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.ITEMS_METADATA, gVar, null, list, null, 0, continuation, 52, null);
    }

    public final Object queryPlaylistFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.PLAYLISTS_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryTVEpisodesFromSeason(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.TVEPISODES_FROM_SEASON, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryTVSeasonsFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.TVSEASONS_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryTVSeasonsFromShow(d dVar, g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.TVSEASONS_FROM_SHOW, gVar, dVar, null, null, 0, continuation, 56, null);
    }

    public final Object queryTVShowsFromLibrary(g gVar, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, h.b.TVSHOWS_FROM_LIBRARY, gVar, null, null, null, 0, continuation, 60, null);
    }

    public final void setDefaultPageSize(int i10) {
        this.defaultPageSize = i10;
    }

    public final void setPageSize(int pageSize) {
        this.defaultPageSize = pageSize;
    }

    public final InterfaceC1832g<MediaLibrary.MediaLibraryState> stateFlow() {
        Xh.c cVarF;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (cVarF = mediaLibraryMlInstance.f()) == null) {
            return null;
        }
        return j.a(cVarF);
    }

    public final Object queryArtworkForItems(List<? extends d> list, MediaLibrary.c cVar, boolean z10, Continuation<? super p434v6.a> continuation) {
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        return j.c(mediaLibraryMlInstance != null ? mediaLibraryMlInstance.w(list, cVar, z10) : null, new Dc.a(6), continuation);
    }
}
