package com.apple.android.music.mediaapi.repository;

import ai.C8541r;
import android.util.Log;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.library3.librarypin.C13017o;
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
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p032Ba.C0300X;
import p053C9.C0584G;
import p078Dc.C0844a;
import p1000zh.AbstractC25927m;
import p129G.C1477b;
import p195J3.C2535y;
import p259M6.C3651d;
import p280N6.AbstractC3920h;
import p280N6.C3913a;
import p280N6.C3914b;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p355Qj.InterfaceC4864g;
import p377S.C5649z1;
import p494Xh.C7846b;
import p494Xh.C7847c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p911v6.C23670a;
import p911v6.C23672c;
import p926w6.C24320c;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 ]2\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\n\u0010\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000b\u0010\bJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0011\u0010\bJ\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0012\u0010\bJ,\u0010\u0014\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0016\u0010\u0010J,\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0017\u0010\u0015J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\u0010J\"\u0010\u0019\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0019\u0010\u0010J\"\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001a\u0010\u0010J\"\u0010\u001b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001b\u0010\u0010J\"\u0010\u001c\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001c\u0010\u0010J(\u0010\u001f\u001a\u0004\u0018\u00010\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010!\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b!\u0010\bJ\u001a\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\"\u0010\bJ\"\u0010#\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b#\u0010\u0010J\"\u0010$\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b$\u0010\u0010J(\u0010(\u001a\u0004\u0018\u00010\u00062\u0014\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%H\u0086@¢\u0006\u0004\b(\u0010)J \u0010+\u001a\u0004\u0018\u00010*2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001dH\u0086@¢\u0006\u0004\b+\u0010,J0\u0010+\u001a\u0004\u0018\u00010*2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0\u001d2\u0006\u0010/\u001a\u00020.2\u0006\u00101\u001a\u000200H\u0086@¢\u0006\u0004\b+\u00102J*\u00104\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00060%2\f\u00103\u001a\b\u0012\u0004\u0012\u00020&0\u001dH\u0086@¢\u0006\u0004\b4\u0010,J\u0015\u00107\u001a\u0002062\u0006\u00105\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\n\u0012\u0004\u0012\u00020=\u0018\u000109¢\u0006\u0004\b>\u0010<J\u0015\u0010@\u001a\n\u0012\u0004\u0012\u00020?\u0018\u000109¢\u0006\u0004\b@\u0010<J\u0015\u0010B\u001a\n\u0012\u0004\u0012\u00020A\u0018\u000109¢\u0006\u0004\bB\u0010<J\u0015\u0010D\u001a\n\u0012\u0004\u0012\u00020C\u0018\u000109¢\u0006\u0004\bD\u0010<J\u000f\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bF\u0010GJ6\u0010M\u001a\u00020\u00062\u0006\u0010I\u001a\u00020H2\u001c\u0010L\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060K\u0012\u0006\u0012\u0004\u0018\u00010\u00010JH\u0082@¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bQ\u0010PJ\u0010\u0010R\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bR\u0010PJ\u0010\u0010S\u001a\u00020\u0006H\u0082@¢\u0006\u0004\bS\u0010PJf\u0010V\u001a\u0004\u0018\u00010\u00062\u0006\u0010U\u001a\u00020T2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001d2\u0016\b\u0002\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0004\u0018\u00010%2\b\b\u0002\u0010\u0013\u001a\u00020\u000eH\u0082@¢\u0006\u0004\bV\u0010WR\"\u0010X\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u00108¨\u0006^"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;", "", "<init>", "()V", "LN6/g;", "queryParams", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryItemsFromLibrary", "(LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAlbumsFromLibrary", "queryArtistsFromLibrary", "queryPlaylistFromLibrary", "LM6/d;", "itemInfo", "", "getLibraryContainerSize", "(LM6/d;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryGenresFromLibrary", "queryComposersFromLibrary", "offset", "queryItemsFromAlbum", "(LM6/d;LN6/g;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryItemsFromArtist", "queryItemsFromPlaylist", "queryAlbumsFromArtist", "queryAlbumsFromGenre", "queryAlbumsFromComposer", "queryItemsFromComposer", "queryItemMetadata", "", "itemInfoList", "queryItemsMetadata", "(Ljava/util/List;LN6/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryTVShowsFromLibrary", "queryTVSeasonsFromLibrary", "queryTVSeasonsFromShow", "queryTVEpisodesFromSeason", "", "Lcom/apple/android/medialibrary/library/MediaLibrary$e;", "queryParamsMap", "queryEntitiesFromLibrary", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv6/a;", "queryArtworkForItems", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "items", "Lcom/apple/android/medialibrary/library/MediaLibrary$c;", "artworkType", "", "withUrlsFromCloud", "(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entityTypes", "queryByRelevance", "pageSize", "", "setPageSize", "(I)V", "LQj/g;", "Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;", "stateFlow", "()LQj/g;", "Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;", "libraryLoadFlow", "Lw6/c;", "cloudServiceFlow", "Lcom/apple/android/medialibrary/results/l;", "playbackHistoryFlow", "Lv6/c;", "libraryEntityChangedFlow", "Lcom/apple/android/medialibrary/library/MediaLibrary;", "mlInstance", "()Lcom/apple/android/medialibrary/library/MediaLibrary;", "", "name", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "queryByRelevanceOrEmpty", "(Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryAlbumsByRelevance", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryContainersByRelevance", "queryArtistsByRelevance", "queryTracksByRelevance", "LN6/h$b;", "queryType", "getMediaApiResponse", "(LN6/h$b;LN6/g;LM6/d;Ljava/util/List;Ljava/util/Map;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultPageSize", "I", "getDefaultPageSize", "()I", "setDefaultPageSize", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaLibraryFacadeHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "MediaLibraryFacadeHolder";
    private static MediaLibraryFacadeHolder instance;
    private int defaultPageSize = 100;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder$Companion;", "", "<init>", "()V", "instance", "Lcom/apple/android/music/mediaapi/repository/MediaLibraryFacadeHolder;", "getInstance", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final MediaLibraryFacadeHolder getInstance() {
            if (MediaLibraryFacadeHolder.instance == null) {
                MediaLibraryFacadeHolder.instance = new MediaLibraryFacadeHolder();
            }
            MediaLibraryFacadeHolder mediaLibraryFacadeHolder = MediaLibraryFacadeHolder.instance;
            C19981l.m26522d(mediaLibraryFacadeHolder);
            return mediaLibraryFacadeHolder;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MediaLibrary.EnumC10500e.values().length];
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeContainer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeAlbum.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AbstractC3920h.b.values().length];
            try {
                iArr2[AbstractC3920h.b.ITEMS_FROM_LIBRARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[AbstractC3920h.b.ALBUMS_FROM_LIBRARY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AbstractC3920h.b.ARTISTS_FROM_LIBRARY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AbstractC3920h.b.PLAYLISTS_FROM_LIBRARY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AbstractC3920h.b.GENRES_FROM_LIBRARY.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AbstractC3920h.b.COMPOSERS_FROM_LIBRARY.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AbstractC3920h.b.ITEMS_FROM_ALBUM.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[AbstractC3920h.b.ITEMS_FROM_ARTIST.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[AbstractC3920h.b.ITEMS_FROM_PLAYLIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[AbstractC3920h.b.ALBUMS_FROM_ARTIST.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[AbstractC3920h.b.ALBUMS_FROM_GENRE.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[AbstractC3920h.b.ALBUMS_FROM_COMPOSER.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[AbstractC3920h.b.ITEMS_FROM_COMPOSER.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[AbstractC3920h.b.ITEM_METADATA.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[AbstractC3920h.b.ITEMS_METADATA.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[AbstractC3920h.b.TVSHOWS_FROM_LIBRARY.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[AbstractC3920h.b.TVSEASONS_FROM_LIBRARY.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[AbstractC3920h.b.TVSEASONS_FROM_SHOW.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[AbstractC3920h.b.TVEPISODES_FROM_SEASON.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[AbstractC3920h.b.NONE.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getLibraryContainerSize$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {67, 68}, m24906m = "getLibraryContainerSize")
    public static final class C132791 extends AbstractC18775c {
        int label;
        /* synthetic */ Object result;

        public C132791(Continuation<? super C132791> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.getLibraryContainerSize(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$getMediaApiResponse$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {556}, m24906m = "getMediaApiResponse")
    public static final class C132801 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132801(Continuation<? super C132801> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.getMediaApiResponse(null, null, null, null, null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {C13449BR.isDarkBackground, C13449BR.isDownloading, C13449BR.isExplicit}, m24906m = "queryAlbumsByRelevance")
    public static final class C132821 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C132821(Continuation<? super C132821> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryAlbumsByRelevance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {337, 341, 345, C13449BR.queueItem}, m24906m = "queryArtistsByRelevance")
    public static final class C132841 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C132841(Continuation<? super C132841> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryArtistsByRelevance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {C13449BR.horizontalMargin}, m24906m = "queryByRelevance")
    public static final class C132851 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132851(Continuation<? super C132851> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryByRelevance(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {C13449BR.impressionIds}, m24906m = "invokeSuspend")
    public static final class C132862 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ C19964F<Map<MediaLibrary.EnumC10500e, InterfaceC4066N<MediaApiResponse>>> $asyncOperationsMap;
        final /* synthetic */ List<MediaLibrary.EnumC10500e> $distinctEntityTypes;
        final /* synthetic */ C19964F<Map<MediaLibrary.EnumC10500e, MediaApiResponse>> $results;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ MediaLibraryFacadeHolder this$0;

        /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevance$2$WhenMappings */
        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[MediaLibrary.EnumC10500e.values().length];
                try {
                    iArr[MediaLibrary.EnumC10500e.EntityTypeAlbum.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MediaLibrary.EnumC10500e.EntityTypeContainer.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MediaLibrary.EnumC10500e.EntityTypeArtist.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MediaLibrary.EnumC10500e.EntityTypeTrack.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C132862(List<? extends MediaLibrary.EnumC10500e> list, C19964F<Map<MediaLibrary.EnumC10500e, InterfaceC4066N<MediaApiResponse>>> c19964f, MediaLibraryFacadeHolder mediaLibraryFacadeHolder, C19964F<Map<MediaLibrary.EnumC10500e, MediaApiResponse>> c19964f2, Continuation<? super C132862> continuation) {
            super(2, continuation);
            this.$distinctEntityTypes = list;
            this.$asyncOperationsMap = c19964f;
            this.this$0 = mediaLibraryFacadeHolder;
            this.$results = c19964f2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C132862 c132862 = new C132862(this.$distinctEntityTypes, this.$asyncOperationsMap, this.this$0, this.$results, continuation);
            c132862.L$0 = obj;
            return c132862;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C132862) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 265
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder.C132862.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryByRelevanceOrEmpty$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {C13449BR.hasOwnerRequestedToFollow}, m24906m = "queryByRelevanceOrEmpty")
    public static final class C132911 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C132911(Continuation<? super C132911> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryByRelevanceOrEmpty(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {C13449BR.lineSpacing, C13449BR.loaderMessage, C13449BR.margin, C13449BR.maskShapeAppearanceOverlayResource}, m24906m = "queryContainersByRelevance")
    public static final class C132931 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C132931(Continuation<? super C132931> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryContainersByRelevance(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder", m24904f = "MediaLibraryFacadeHolder.kt", m24905l = {402, C13449BR.softKeyboardHeight, 410, C13449BR.stationProviderName}, m24906m = "queryTracksByRelevance")
    public static final class C132951 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C132951(Continuation<? super C132951> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaLibraryFacadeHolder.this.queryTracksByRelevance(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMediaApiResponse(AbstractC3920h.b bVar, InterfaceC3919g interfaceC3919g, C3651d c3651d, List<? extends C3651d> list, Map<MediaLibrary.EnumC10500e, ? extends InterfaceC3919g> map, int i10, Continuation<? super MediaApiResponse> continuation) {
        C132801 c132801;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g;
        if (continuation instanceof C132801) {
            c132801 = (C132801) continuation;
            int i11 = c132801.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c132801.label = i11 - Integer.MIN_VALUE;
            } else {
                c132801 = new C132801(continuation);
            }
        } else {
            c132801 = new C132801(continuation);
        }
        Object objM32195c = c132801.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c132801.label;
        if (i12 == 0) {
            C8541r.m11034b(objM32195c);
            if (mlInstance() != null) {
                switch (WhenMappings.$EnumSwitchMapping$1[bVar.ordinal()]) {
                    case 1:
                        MediaLibrary mediaLibraryMlInstance = mlInstance();
                        if (mediaLibraryMlInstance == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance.mo15084g(interfaceC3919g);
                        }
                        break;
                    case 2:
                        MediaLibrary mediaLibraryMlInstance2 = mlInstance();
                        if (mediaLibraryMlInstance2 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance2.mo15098v(interfaceC3919g);
                        }
                        break;
                    case 3:
                        MediaLibrary mediaLibraryMlInstance3 = mlInstance();
                        if (mediaLibraryMlInstance3 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance3.mo15085h(interfaceC3919g);
                        }
                        break;
                    case 4:
                        MediaLibrary mediaLibraryMlInstance4 = mlInstance();
                        if (mediaLibraryMlInstance4 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance4.mo15076R(interfaceC3919g);
                        }
                        break;
                    case 5:
                        MediaLibrary mediaLibraryMlInstance5 = mlInstance();
                        if (mediaLibraryMlInstance5 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance5.mo15073O(interfaceC3919g);
                        }
                        break;
                    case 6:
                        MediaLibrary mediaLibraryMlInstance6 = mlInstance();
                        if (mediaLibraryMlInstance6 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance6.mo15070L(interfaceC3919g);
                        }
                        break;
                    case 7:
                        MediaLibrary mediaLibraryMlInstance7 = mlInstance();
                        if (mediaLibraryMlInstance7 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance7.mo15081d(c3651d, interfaceC3919g);
                        }
                        break;
                    case 8:
                        MediaLibrary mediaLibraryMlInstance8 = mlInstance();
                        if (mediaLibraryMlInstance8 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance8.mo15088k(c3651d, interfaceC3919g);
                        }
                        break;
                    case 9:
                        MediaLibrary mediaLibraryMlInstance9 = mlInstance();
                        if (mediaLibraryMlInstance9 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance9.mo15082e(c3651d, interfaceC3919g);
                        }
                        break;
                    case 10:
                        MediaLibrary mediaLibraryMlInstance10 = mlInstance();
                        abstractC25927mMo15084g = mediaLibraryMlInstance10 != null ? mediaLibraryMlInstance10.mo15096t(c3651d, interfaceC3919g) : null;
                        Type.LIBRARY_ALBUM.getType();
                        break;
                    case 11:
                        MediaLibrary mediaLibraryMlInstance11 = mlInstance();
                        abstractC25927mMo15084g = mediaLibraryMlInstance11 != null ? mediaLibraryMlInstance11.mo15071M(c3651d, interfaceC3919g) : null;
                        Type.LIBRARY_ALBUM.getType();
                        break;
                    case 12:
                        MediaLibrary mediaLibraryMlInstance12 = mlInstance();
                        abstractC25927mMo15084g = mediaLibraryMlInstance12 != null ? mediaLibraryMlInstance12.mo15067H(c3651d, interfaceC3919g) : null;
                        Type.LIBRARY_ALBUM.getType();
                        break;
                    case 13:
                        MediaLibrary mediaLibraryMlInstance13 = mlInstance();
                        if (mediaLibraryMlInstance13 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance13.mo15072N(c3651d, interfaceC3919g);
                        }
                        break;
                    case 14:
                        MediaLibrary mediaLibraryMlInstance14 = mlInstance();
                        if (mediaLibraryMlInstance14 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance14.mo15063C(c3651d, interfaceC3919g);
                        }
                        break;
                    case 15:
                        MediaLibrary mediaLibraryMlInstance15 = mlInstance();
                        if (mediaLibraryMlInstance15 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance15.mo15064D(list, interfaceC3919g);
                        }
                        break;
                    case 16:
                        MediaLibrary mediaLibraryMlInstance16 = mlInstance();
                        if (mediaLibraryMlInstance16 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance16.mo15069K(interfaceC3919g);
                        }
                        break;
                    case 17:
                        MediaLibrary mediaLibraryMlInstance17 = mlInstance();
                        if (mediaLibraryMlInstance17 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance17.mo15066G(interfaceC3919g);
                        }
                        break;
                    case 18:
                        MediaLibrary mediaLibraryMlInstance18 = mlInstance();
                        if (mediaLibraryMlInstance18 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance18.mo15065F(c3651d, interfaceC3919g);
                        }
                        break;
                    case 19:
                        MediaLibrary mediaLibraryMlInstance19 = mlInstance();
                        if (mediaLibraryMlInstance19 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance19.mo15075Q(c3651d, interfaceC3919g);
                        }
                        break;
                    case 20:
                        MediaLibrary mediaLibraryMlInstance20 = mlInstance();
                        if (mediaLibraryMlInstance20 == null) {
                            abstractC25927mMo15084g = null;
                        } else {
                            abstractC25927mMo15084g = mediaLibraryMlInstance20.mo15087j(map);
                        }
                        break;
                    default:
                        C4060K.m6151c(Log.e(TAG, "No query type supported " + bVar));
                        abstractC25927mMo15084g = null;
                        break;
                }
                if (abstractC25927mMo15084g != null) {
                    C0300X c0300x = new C0300X(bVar, 6);
                    c132801.L$0 = this;
                    c132801.label = 1;
                    objM32195c = C25772j.m32195c(abstractC25927mMo15084g, c0300x, c132801);
                    if (objM32195c == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return null;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (MediaLibraryFacadeHolder) c132801.L$0;
        C8541r.m11034b(objM32195c);
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM32195c;
        if (abstractC10525l != null) {
            MediaApiResponse mediaApiResponseM1157o = C0584G.m1157o(abstractC10525l, true, new MediaApiPage(0, this.defaultPageSize));
            if (mediaApiResponseM1157o != null) {
                mediaApiResponseM1157o.setSources(C1477b.m2539m(new Integer(2)));
            }
            return mediaApiResponseM1157o;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getMediaApiResponse$default(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, AbstractC3920h.b bVar, InterfaceC3919g interfaceC3919g, C3651d c3651d, List list, Map map, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC3919g = null;
        }
        if ((i11 & 4) != 0) {
            c3651d = null;
        }
        if ((i11 & 8) != 0) {
            list = C10085x.f36819a;
        }
        if ((i11 & 16) != 0) {
            map = C10086y.f36820a;
        }
        if ((i11 & 32) != 0) {
            i10 = 0;
        }
        return mediaLibraryFacadeHolder.getMediaApiResponse(bVar, interfaceC3919g, c3651d, list, map, i10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC10525l getMediaApiResponse$lambda$44(AbstractC3920h.b bVar, Throwable it) {
        C19981l.m26525g(it, "it");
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
        C132821 c132821;
        C3913a.b bVar;
        AbstractC10525l abstractC10525l;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        AbstractC10525l abstractC10525l2;
        MediaApiResponse mediaApiResponseM1158p;
        MediaLibrary mediaLibraryMlInstance;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        AbstractC10525l abstractC10525l3;
        MediaApiResponse mediaApiResponseM1158p2;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        Object[] objArrM26715F;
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
        if (continuation instanceof C132821) {
            c132821 = (C132821) continuation;
            int i11 = c132821.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c132821.label = i11 - Integer.MIN_VALUE;
            } else {
                c132821 = mediaLibraryFacadeHolder2.new C132821(continuation);
            }
        } else {
            c132821 = mediaLibraryFacadeHolder2.new C132821(continuation);
        }
        Object objM32194b = c132821.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c132821.label;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objM32194b);
                C3913a.b bVar2 = new C3913a.b();
                bVar2.m5994e(InterfaceC3919g.c.MediaTypeSong);
                bVar2.f13342a = new C3924l(C3924l.a.BY_RECENTLY_ADDED, C3924l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance2 = mediaLibraryFacadeHolder2.mlInstance();
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v2 = mediaLibraryMlInstance2 != null ? mediaLibraryMlInstance2.mo15098v(bVar2.mo5990a()) : null;
                c132821.L$0 = mediaLibraryFacadeHolder2;
                c132821.L$1 = bVar2;
                c132821.label = 1;
                Object objM32194b2 = C25772j.m32194b(abstractC25927mMo15098v2, c132821);
                if (objM32194b2 != enumC18475a) {
                    bVar = bVar2;
                    objM32194b = objM32194b2;
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                C3913a.b bVar3 = (C3913a.b) c132821.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c132821.L$0;
                C8541r.m11034b(objM32194b);
                bVar = bVar3;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c132821.L$2;
                    bVar = (C3913a.b) c132821.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c132821.L$0;
                    C8541r.m11034b(objM32194b);
                    C19981l.m26524f(objM32194b, "toSuspendable(...)");
                    abstractC10525l2 = (AbstractC10525l) objM32194b;
                    try {
                        mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                        abstractC10525l2.release();
                        bVar.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            abstractC25927mMo15098v = mediaLibraryMlInstance.mo15098v(bVar.mo5990a());
                        } else {
                            abstractC25927mMo15098v = null;
                        }
                        c132821.L$0 = mediaApiResponse;
                        c132821.L$1 = mediaApiResponseM1158p;
                        c132821.L$2 = null;
                        c132821.label = 3;
                        objM32194b = C25772j.m32194b(abstractC25927mMo15098v, c132821);
                        if (objM32194b != enumC18475a) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseM1158p;
                        }
                        return enumC18475a;
                    } catch (Throwable th2) {
                        abstractC10525l2.release();
                        throw th2;
                    }
                }
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c132821.L$1;
                mediaApiResponse2 = (MediaApiResponse) c132821.L$0;
                C8541r.m11034b(objM32194b);
            }
            C19981l.m26524f(objM32194b, "toSuspendable(...)");
            abstractC10525l3 = (AbstractC10525l) objM32194b;
            try {
                mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                abstractC10525l3.release();
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse3 != null || (data2 = mediaApiResponse3.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrM26715F2 = C20236f0.m26715F(data, data2);
                if (mediaApiResponseM1158p2 != null || (data3 = mediaApiResponseM1158p2.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                objArrM26715F = C20236f0.m26715F(objArrM26715F2, data3);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrM26715F) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes = ((Album) mediaEntity).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes).getLatestItemDateAdded();
                loop1: while (true) {
                    j10 = latestItemDateAdded;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        C19981l.m26523e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes2 = ((Album) mediaEntity2).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes2).getLatestItemDateAdded();
                    } while (j10 >= latestItemDateAdded);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                C19981l.m26523e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes3 = ((Album) mediaEntity3).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes3).getLatestItemDateAdded();
                loop3: while (true) {
                    j11 = latestItemDateAdded2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        C19981l.m26523e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes4 = ((Album) mediaEntity4).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes4).getLatestItemDateAdded();
                    } while (j11 <= latestItemDateAdded2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                C19981l.m26523e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes5 = ((Album) mediaEntity5).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes5).getLatestItemDatePlayed();
                loop5: while (true) {
                    j12 = latestItemDatePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        C19981l.m26523e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes6 = ((Album) mediaEntity6).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes6).getLatestItemDatePlayed();
                    } while (j12 >= latestItemDatePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                C19981l.m26523e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes7 = ((Album) mediaEntity7).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes7).getLatestItemDatePlayed();
                loop7: while (true) {
                    j13 = latestItemDatePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        C19981l.m26523e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes8 = ((Album) mediaEntity8).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes8).getLatestItemDatePlayed();
                    } while (j13 <= latestItemDatePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                C19981l.m26523e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes9 = ((Album) mediaEntity9).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes9).getItemPlayCount();
                loop9: while (true) {
                    j14 = itemPlayCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        C19981l.m26523e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes10 = ((Album) mediaEntity10).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes10).getItemPlayCount();
                    } while (j14 >= itemPlayCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                C19981l.m26523e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                LibraryAttributes libraryAttributes11 = ((Album) mediaEntity11).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes11).getItemPlayCount();
                while (true) {
                    j15 = itemPlayCount2;
                    do {
                        if (it6.hasNext()) {
                            List listM14418E0 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity12 = (MediaEntity) t10;
                                    Album album = mediaEntity12 instanceof Album ? (Album) mediaEntity12 : null;
                                    LibraryAttributes libraryAttributes12 = album != null ? album.getLibraryAttributes() : null;
                                    C19981l.m26523e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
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
                                    C19981l.m26523e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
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
                                    return C13017o.m16732g(dValueOf, Double.valueOf(albumLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listM14418E0.size();
                            MediaApiResponse mediaApiResponse4 = new MediaApiResponse();
                            mediaApiResponse4.setData((MediaEntity[]) listM14418E0.toArray(new MediaEntity[0]));
                            return mediaApiResponse4;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        C19981l.m26523e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                        LibraryAttributes libraryAttributes12 = ((Album) mediaEntity12).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                        itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes12).getItemPlayCount();
                    } while (j15 <= itemPlayCount2);
                }
            } catch (Throwable th3) {
                abstractC10525l3.release();
                throw th3;
            }
            MediaApiResponse mediaApiResponseM1158p3 = C0584G.m1158p(abstractC10525l, false, null, 6);
            abstractC10525l.release();
            bVar.f13342a = new C3924l(C3924l.a.BY_DATE_PLAYED, C3924l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.mo15098v(bVar.mo5990a()) : null;
            c132821.L$0 = mediaLibraryFacadeHolder2;
            c132821.L$1 = bVar;
            c132821.L$2 = mediaApiResponseM1158p3;
            c132821.label = 2;
            objM32194b = C25772j.m32194b(abstractC25927mMo15098v3, c132821);
            if (objM32194b != enumC18475a) {
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseM1158p3;
                C19981l.m26524f(objM32194b, "toSuspendable(...)");
                abstractC10525l2 = (AbstractC10525l) objM32194b;
                mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                abstractC10525l2.release();
                bVar.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    abstractC25927mMo15098v = mediaLibraryMlInstance.mo15098v(bVar.mo5990a());
                } else {
                    abstractC25927mMo15098v = null;
                }
                c132821.L$0 = mediaApiResponse;
                c132821.L$1 = mediaApiResponseM1158p;
                c132821.L$2 = null;
                c132821.label = 3;
                objM32194b = C25772j.m32194b(abstractC25927mMo15098v, c132821);
                if (objM32194b != enumC18475a) {
                    mediaApiResponse2 = mediaApiResponse;
                    mediaApiResponse3 = mediaApiResponseM1158p;
                    C19981l.m26524f(objM32194b, "toSuspendable(...)");
                    abstractC10525l3 = (AbstractC10525l) objM32194b;
                    mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                    abstractC10525l3.release();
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
                    Object[] objArrM26715F3 = C20236f0.m26715F(data, data2);
                    if (mediaApiResponseM1158p2 != null) {
                        data3 = new MediaEntity[0];
                    } else {
                        data3 = new MediaEntity[0];
                    }
                    objArrM26715F = C20236f0.m26715F(objArrM26715F3, data3);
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
                    C19981l.m26523e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes13 = ((Album) mediaEntity13).getLibraryAttributes();
                    C19981l.m26523e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes13).getLatestItemDateAdded();
                    loop1: while (true) {
                        j10 = latestItemDateAdded;
                        do {
                            if (it.hasNext()) {
                                break loop1;
                                break loop1;
                            }
                            MediaEntity mediaEntity14 = (MediaEntity) it.next();
                            C19981l.m26523e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes14 = ((Album) mediaEntity14).getLibraryAttributes();
                            C19981l.m26523e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDateAdded = ((AlbumLibraryAttributes) libraryAttributes14).getLatestItemDateAdded();
                        } while (j10 >= latestItemDateAdded);
                    }
                    it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity15 = (MediaEntity) it2.next();
                    C19981l.m26523e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes15 = ((Album) mediaEntity15).getLibraryAttributes();
                    C19981l.m26523e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes15).getLatestItemDateAdded();
                    loop3: while (true) {
                        j11 = latestItemDateAdded2;
                        do {
                            if (it2.hasNext()) {
                                break loop3;
                                break loop3;
                            }
                            MediaEntity mediaEntity16 = (MediaEntity) it2.next();
                            C19981l.m26523e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes16 = ((Album) mediaEntity16).getLibraryAttributes();
                            C19981l.m26523e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDateAdded2 = ((AlbumLibraryAttributes) libraryAttributes16).getLatestItemDateAdded();
                        } while (j11 <= latestItemDateAdded2);
                    }
                    it3 = arrayList.iterator();
                    if (it3.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity17 = (MediaEntity) it3.next();
                    C19981l.m26523e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes17 = ((Album) mediaEntity17).getLibraryAttributes();
                    C19981l.m26523e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes17).getLatestItemDatePlayed();
                    loop5: while (true) {
                        j12 = latestItemDatePlayed;
                        do {
                            if (it3.hasNext()) {
                                break loop5;
                                break loop5;
                            }
                            MediaEntity mediaEntity18 = (MediaEntity) it3.next();
                            C19981l.m26523e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes18 = ((Album) mediaEntity18).getLibraryAttributes();
                            C19981l.m26523e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDatePlayed = ((AlbumLibraryAttributes) libraryAttributes18).getLatestItemDatePlayed();
                        } while (j12 >= latestItemDatePlayed);
                    }
                    it4 = arrayList.iterator();
                    if (it4.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity19 = (MediaEntity) it4.next();
                    C19981l.m26523e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes19 = ((Album) mediaEntity19).getLibraryAttributes();
                    C19981l.m26523e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes19).getLatestItemDatePlayed();
                    loop7: while (true) {
                        j13 = latestItemDatePlayed2;
                        do {
                            if (it4.hasNext()) {
                                break loop7;
                                break loop7;
                            }
                            MediaEntity mediaEntity20 = (MediaEntity) it4.next();
                            C19981l.m26523e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes20 = ((Album) mediaEntity20).getLibraryAttributes();
                            C19981l.m26523e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            latestItemDatePlayed2 = ((AlbumLibraryAttributes) libraryAttributes20).getLatestItemDatePlayed();
                        } while (j13 <= latestItemDatePlayed2);
                    }
                    it5 = arrayList.iterator();
                    if (it5.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity21 = (MediaEntity) it5.next();
                    C19981l.m26523e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes21 = ((Album) mediaEntity21).getLibraryAttributes();
                    C19981l.m26523e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes21).getItemPlayCount();
                    loop9: while (true) {
                        j14 = itemPlayCount;
                        do {
                            if (it5.hasNext()) {
                                break loop9;
                                break loop9;
                            }
                            MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                            C19981l.m26523e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes110 = ((Album) mediaEntity110).getLibraryAttributes();
                            C19981l.m26523e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            itemPlayCount = ((AlbumLibraryAttributes) libraryAttributes110).getItemPlayCount();
                        } while (j14 >= itemPlayCount);
                    }
                    it6 = arrayList.iterator();
                    if (it6.hasNext()) {
                        throw new NoSuchElementException();
                    }
                    MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                    C19981l.m26523e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                    LibraryAttributes libraryAttributes111 = ((Album) mediaEntity111).getLibraryAttributes();
                    C19981l.m26523e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                    itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes111).getItemPlayCount();
                    while (true) {
                        j15 = itemPlayCount2;
                        do {
                            if (it6.hasNext()) {
                                List listM14418E1 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryAlbumsByRelevance$$inlined$sortedByDescending$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t9, T t10) {
                                        MediaEntity mediaEntity112 = (MediaEntity) t10;
                                        Album album = mediaEntity112 instanceof Album ? (Album) mediaEntity112 : null;
                                        LibraryAttributes libraryAttributes112 = album != null ? album.getLibraryAttributes() : null;
                                        C19981l.m26523e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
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
                                        C19981l.m26523e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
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
                                        return C13017o.m16732g(dValueOf, Double.valueOf(albumLibraryAttributes2.getRelevanceScore()));
                                    }
                                });
                                listM14418E1.size();
                                MediaApiResponse mediaApiResponse5 = new MediaApiResponse();
                                mediaApiResponse5.setData((MediaEntity[]) listM14418E1.toArray(new MediaEntity[0]));
                                return mediaApiResponse5;
                            }
                            MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                            C19981l.m26523e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Album");
                            LibraryAttributes libraryAttributes112 = ((Album) mediaEntity112).getLibraryAttributes();
                            C19981l.m26523e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes");
                            itemPlayCount2 = ((AlbumLibraryAttributes) libraryAttributes112).getItemPlayCount();
                        } while (j15 <= itemPlayCount2);
                    }
                }
            }
            return enumC18475a;
        } catch (Throwable th4) {
            abstractC10525l.release();
            throw th4;
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        abstractC10525l = (AbstractC10525l) objM32194b;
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
        C132841 c132841;
        C3914b.a aVar;
        Object objM32194b;
        AbstractC10525l abstractC10525l;
        C3914b.a aVar2;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        AbstractC10525l abstractC10525l2;
        MediaApiResponse mediaApiResponseM1158p;
        MediaLibrary mediaLibraryMlInstance;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15085h;
        C3914b.a aVar3;
        AbstractC10525l abstractC10525l3;
        MediaApiResponse mediaApiResponseM1158p2;
        MediaLibrary mediaLibraryMlInstance2;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15085h2;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        MediaApiResponse mediaApiResponse4;
        AbstractC10525l abstractC10525l4;
        MediaApiResponse mediaApiResponseM1158p3;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        MediaEntity[] data4;
        Object[] objArrM26715F;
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
        if (continuation instanceof C132841) {
            c132841 = (C132841) continuation;
            int i11 = c132841.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c132841.label = i11 - Integer.MIN_VALUE;
            } else {
                c132841 = mediaLibraryFacadeHolder2.new C132841(continuation);
            }
        } else {
            c132841 = mediaLibraryFacadeHolder2.new C132841(continuation);
        }
        Object objM32194b2 = c132841.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c132841.label;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objM32194b2);
                aVar = new C3914b.a();
                aVar.f13309m = InterfaceC3919g.c.MediaTypeSong.m6009a();
                aVar.f13342a = new C3924l(C3924l.a.BY_RECENTLY_ADDED, C3924l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15085h3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.mo15085h(new C3914b(aVar)) : null;
                c132841.L$0 = mediaLibraryFacadeHolder2;
                c132841.L$1 = aVar;
                c132841.label = 1;
                objM32194b = C25772j.m32194b(abstractC25927mMo15085h3, c132841);
                if (objM32194b != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                C3914b.a aVar4 = (C3914b.a) c132841.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c132841.L$0;
                C8541r.m11034b(objM32194b2);
                aVar = aVar4;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
                objM32194b = objM32194b2;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c132841.L$2;
                    aVar2 = (C3914b.a) c132841.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c132841.L$0;
                    C8541r.m11034b(objM32194b2);
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l2 = (AbstractC10525l) objM32194b2;
                    try {
                        mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                        abstractC10525l2.release();
                        Unit unit = Unit.f64582a;
                        aVar2.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            abstractC25927mMo15085h = mediaLibraryMlInstance.mo15085h(new C3914b(aVar2));
                        } else {
                            abstractC25927mMo15085h = null;
                        }
                        c132841.L$0 = mediaLibraryFacadeHolder;
                        c132841.L$1 = aVar2;
                        c132841.L$2 = mediaApiResponse;
                        c132841.L$3 = mediaApiResponseM1158p;
                        c132841.label = 3;
                        objM32194b2 = C25772j.m32194b(abstractC25927mMo15085h, c132841);
                        if (objM32194b2 != enumC18475a) {
                            aVar3 = aVar2;
                            C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                            abstractC10525l3 = (AbstractC10525l) objM32194b2;
                            mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                            abstractC10525l3.release();
                            Unit unit2 = Unit.f64582a;
                            aVar3.f13342a = new C3924l(C3924l.a.BY_RECENTLY_DOWNLOADED, C3924l.b.DESCENDING_ORDER);
                            aVar3.f13344c = InterfaceC3919g.a.Downloaded;
                            mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                            if (mediaLibraryMlInstance2 != null) {
                                abstractC25927mMo15085h2 = mediaLibraryMlInstance2.mo15085h(new C3914b(aVar3));
                            } else {
                                abstractC25927mMo15085h2 = null;
                            }
                            c132841.L$0 = mediaApiResponse;
                            c132841.L$1 = mediaApiResponseM1158p;
                            c132841.L$2 = mediaApiResponseM1158p2;
                            c132841.L$3 = null;
                            c132841.label = 4;
                            objM32194b2 = C25772j.m32194b(abstractC25927mMo15085h2, c132841);
                            if (objM32194b2 != enumC18475a) {
                                mediaApiResponse2 = mediaApiResponse;
                                mediaApiResponse3 = mediaApiResponseM1158p2;
                                mediaApiResponse4 = mediaApiResponseM1158p;
                            }
                        }
                        return enumC18475a;
                    } catch (Throwable th2) {
                        abstractC10525l2.release();
                        Unit unit3 = Unit.f64582a;
                        throw th2;
                    }
                }
                if (i12 == 3) {
                    MediaApiResponse mediaApiResponse5 = (MediaApiResponse) c132841.L$3;
                    MediaApiResponse mediaApiResponse6 = (MediaApiResponse) c132841.L$2;
                    aVar3 = (C3914b.a) c132841.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c132841.L$0;
                    C8541r.m11034b(objM32194b2);
                    mediaApiResponseM1158p = mediaApiResponse5;
                    mediaApiResponse = mediaApiResponse6;
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l3 = (AbstractC10525l) objM32194b2;
                    try {
                        mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                        abstractC10525l3.release();
                        Unit unit4 = Unit.f64582a;
                        aVar3.f13342a = new C3924l(C3924l.a.BY_RECENTLY_DOWNLOADED, C3924l.b.DESCENDING_ORDER);
                        aVar3.f13344c = InterfaceC3919g.a.Downloaded;
                        mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance2 != null) {
                            abstractC25927mMo15085h2 = mediaLibraryMlInstance2.mo15085h(new C3914b(aVar3));
                        } else {
                            abstractC25927mMo15085h2 = null;
                        }
                        c132841.L$0 = mediaApiResponse;
                        c132841.L$1 = mediaApiResponseM1158p;
                        c132841.L$2 = mediaApiResponseM1158p2;
                        c132841.L$3 = null;
                        c132841.label = 4;
                        objM32194b2 = C25772j.m32194b(abstractC25927mMo15085h2, c132841);
                        if (objM32194b2 != enumC18475a) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseM1158p2;
                            mediaApiResponse4 = mediaApiResponseM1158p;
                        }
                        return enumC18475a;
                    } catch (Throwable th3) {
                        abstractC10525l3.release();
                        Unit unit5 = Unit.f64582a;
                        throw th3;
                    }
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c132841.L$2;
                mediaApiResponse4 = (MediaApiResponse) c132841.L$1;
                mediaApiResponse2 = (MediaApiResponse) c132841.L$0;
                C8541r.m11034b(objM32194b2);
            }
            C19981l.m26524f(objM32194b2, "toSuspendable(...)");
            abstractC10525l4 = (AbstractC10525l) objM32194b2;
            try {
                mediaApiResponseM1158p3 = C0584G.m1158p(abstractC10525l4, false, null, 6);
                abstractC10525l4.release();
                Unit unit6 = Unit.f64582a;
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse4 != null || (data2 = mediaApiResponse4.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrM26715F2 = C20236f0.m26715F(data, data2);
                if (mediaApiResponse3 != null || (data3 = mediaApiResponse3.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                Object[] objArrM26715F3 = C20236f0.m26715F(objArrM26715F2, data3);
                if (mediaApiResponseM1158p3 != null || (data4 = mediaApiResponseM1158p3.getData()) == null) {
                    data4 = new MediaEntity[0];
                }
                objArrM26715F = C20236f0.m26715F(objArrM26715F3, data4);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrM26715F) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes = ((Artist) mediaEntity).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes).getLatestItemDateAdded();
                loop1: while (true) {
                    j10 = latestItemDateAdded;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        C19981l.m26523e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes2 = ((Artist) mediaEntity2).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes2).getLatestItemDateAdded();
                    } while (j10 >= latestItemDateAdded);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                C19981l.m26523e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes3 = ((Artist) mediaEntity3).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes3).getLatestItemDateAdded();
                loop3: while (true) {
                    j11 = latestItemDateAdded2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        C19981l.m26523e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes4 = ((Artist) mediaEntity4).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes4).getLatestItemDateAdded();
                    } while (j11 <= latestItemDateAdded2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                C19981l.m26523e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes5 = ((Artist) mediaEntity5).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes5).getLatestItemDatePlayed();
                loop5: while (true) {
                    j12 = latestItemDatePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        C19981l.m26523e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes6 = ((Artist) mediaEntity6).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes6).getLatestItemDatePlayed();
                    } while (j12 >= latestItemDatePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                C19981l.m26523e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes7 = ((Artist) mediaEntity7).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes7).getLatestItemDatePlayed();
                loop7: while (true) {
                    j13 = latestItemDatePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        C19981l.m26523e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes8 = ((Artist) mediaEntity8).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes8).getLatestItemDatePlayed();
                    } while (j13 <= latestItemDatePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                C19981l.m26523e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes9 = ((Artist) mediaEntity9).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes9).getItemPlayCount();
                loop9: while (true) {
                    j14 = itemPlayCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        C19981l.m26523e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes10 = ((Artist) mediaEntity10).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes10).getItemPlayCount();
                    } while (j14 >= itemPlayCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                C19981l.m26523e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes11 = ((Artist) mediaEntity11).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes11).getItemPlayCount();
                loop11: while (true) {
                    j15 = itemPlayCount2;
                    do {
                        if (it6.hasNext()) {
                            break loop11;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        C19981l.m26523e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes12 = ((Artist) mediaEntity12).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes12).getItemPlayCount();
                    } while (j15 <= itemPlayCount2);
                }
                it7 = arrayList.iterator();
                if (it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity13 = (MediaEntity) it7.next();
                C19981l.m26523e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes13 = ((Artist) mediaEntity13).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes13).getLatestItemDateDownloaded();
                loop13: while (true) {
                    j16 = latestItemDateDownloaded;
                    do {
                        if (it7.hasNext()) {
                            break loop13;
                        }
                        MediaEntity mediaEntity14 = (MediaEntity) it7.next();
                        C19981l.m26523e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes14 = ((Artist) mediaEntity14).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes14).getLatestItemDateDownloaded();
                    } while (j16 >= latestItemDateDownloaded);
                }
                it8 = arrayList.iterator();
                if (it8.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity15 = (MediaEntity) it8.next();
                C19981l.m26523e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                LibraryAttributes libraryAttributes15 = ((Artist) mediaEntity15).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes15).getLatestItemDateDownloaded();
                while (true) {
                    j17 = latestItemDateDownloaded2;
                    do {
                        if (it8.hasNext()) {
                            List listM14418E0 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity16 = (MediaEntity) t10;
                                    Artist artist = mediaEntity16 instanceof Artist ? (Artist) mediaEntity16 : null;
                                    LibraryAttributes libraryAttributes16 = artist != null ? artist.getLibraryAttributes() : null;
                                    C19981l.m26523e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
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
                                    C19981l.m26523e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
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
                                    return C13017o.m16732g(dValueOf, Double.valueOf(artistLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listM14418E0.size();
                            MediaApiResponse mediaApiResponse7 = new MediaApiResponse();
                            mediaApiResponse7.setData((MediaEntity[]) listM14418E0.toArray(new MediaEntity[0]));
                            return mediaApiResponse7;
                        }
                        MediaEntity mediaEntity16 = (MediaEntity) it8.next();
                        C19981l.m26523e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes16 = ((Artist) mediaEntity16).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes16).getLatestItemDateDownloaded();
                    } while (j17 <= latestItemDateDownloaded2);
                }
            } catch (Throwable th4) {
                abstractC10525l4.release();
                Unit unit7 = Unit.f64582a;
                throw th4;
            }
            MediaApiResponse mediaApiResponseM1158p4 = C0584G.m1158p(abstractC10525l, false, null, 6);
            abstractC10525l.release();
            Unit unit8 = Unit.f64582a;
            aVar.f13342a = new C3924l(C3924l.a.BY_DATE_PLAYED, C3924l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance4 = mediaLibraryFacadeHolder2.mlInstance();
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15085h4 = mediaLibraryMlInstance4 != null ? mediaLibraryMlInstance4.mo15085h(new C3914b(aVar)) : null;
            c132841.L$0 = mediaLibraryFacadeHolder2;
            c132841.L$1 = aVar;
            c132841.L$2 = mediaApiResponseM1158p4;
            c132841.label = 2;
            Object objM32194b3 = C25772j.m32194b(abstractC25927mMo15085h4, c132841);
            if (objM32194b3 != enumC18475a) {
                aVar2 = aVar;
                objM32194b2 = objM32194b3;
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseM1158p4;
                C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                abstractC10525l2 = (AbstractC10525l) objM32194b2;
                mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                abstractC10525l2.release();
                Unit unit9 = Unit.f64582a;
                aVar2.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    abstractC25927mMo15085h = mediaLibraryMlInstance.mo15085h(new C3914b(aVar2));
                } else {
                    abstractC25927mMo15085h = null;
                }
                c132841.L$0 = mediaLibraryFacadeHolder;
                c132841.L$1 = aVar2;
                c132841.L$2 = mediaApiResponse;
                c132841.L$3 = mediaApiResponseM1158p;
                c132841.label = 3;
                objM32194b2 = C25772j.m32194b(abstractC25927mMo15085h, c132841);
                if (objM32194b2 != enumC18475a) {
                    aVar3 = aVar2;
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l3 = (AbstractC10525l) objM32194b2;
                    mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                    abstractC10525l3.release();
                    Unit unit10 = Unit.f64582a;
                    aVar3.f13342a = new C3924l(C3924l.a.BY_RECENTLY_DOWNLOADED, C3924l.b.DESCENDING_ORDER);
                    aVar3.f13344c = InterfaceC3919g.a.Downloaded;
                    mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                    if (mediaLibraryMlInstance2 != null) {
                        abstractC25927mMo15085h2 = mediaLibraryMlInstance2.mo15085h(new C3914b(aVar3));
                    } else {
                        abstractC25927mMo15085h2 = null;
                    }
                    c132841.L$0 = mediaApiResponse;
                    c132841.L$1 = mediaApiResponseM1158p;
                    c132841.L$2 = mediaApiResponseM1158p2;
                    c132841.L$3 = null;
                    c132841.label = 4;
                    objM32194b2 = C25772j.m32194b(abstractC25927mMo15085h2, c132841);
                    if (objM32194b2 != enumC18475a) {
                        mediaApiResponse2 = mediaApiResponse;
                        mediaApiResponse3 = mediaApiResponseM1158p2;
                        mediaApiResponse4 = mediaApiResponseM1158p;
                        C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                        abstractC10525l4 = (AbstractC10525l) objM32194b2;
                        mediaApiResponseM1158p3 = C0584G.m1158p(abstractC10525l4, false, null, 6);
                        abstractC10525l4.release();
                        Unit unit11 = Unit.f64582a;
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
                        Object[] objArrM26715F4 = C20236f0.m26715F(data, data2);
                        if (mediaApiResponse3 != null) {
                            data3 = new MediaEntity[0];
                        } else {
                            data3 = new MediaEntity[0];
                        }
                        Object[] objArrM26715F5 = C20236f0.m26715F(objArrM26715F4, data3);
                        if (mediaApiResponseM1158p3 != null) {
                            data4 = new MediaEntity[0];
                        } else {
                            data4 = new MediaEntity[0];
                        }
                        objArrM26715F = C20236f0.m26715F(objArrM26715F5, data4);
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
                        C19981l.m26523e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes17 = ((Artist) mediaEntity17).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes17).getLatestItemDateAdded();
                        loop1: while (true) {
                            j10 = latestItemDateAdded;
                            do {
                                if (it.hasNext()) {
                                    break loop1;
                                    break loop1;
                                }
                                MediaEntity mediaEntity18 = (MediaEntity) it.next();
                                C19981l.m26523e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes18 = ((Artist) mediaEntity18).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateAdded = ((ArtistLibraryAttributes) libraryAttributes18).getLatestItemDateAdded();
                            } while (j10 >= latestItemDateAdded);
                        }
                        it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity19 = (MediaEntity) it2.next();
                        C19981l.m26523e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes19 = ((Artist) mediaEntity19).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes19).getLatestItemDateAdded();
                        loop3: while (true) {
                            j11 = latestItemDateAdded2;
                            do {
                                if (it2.hasNext()) {
                                    break loop3;
                                    break loop3;
                                }
                                MediaEntity mediaEntity20 = (MediaEntity) it2.next();
                                C19981l.m26523e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes20 = ((Artist) mediaEntity20).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateAdded2 = ((ArtistLibraryAttributes) libraryAttributes20).getLatestItemDateAdded();
                            } while (j11 <= latestItemDateAdded2);
                        }
                        it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity21 = (MediaEntity) it3.next();
                        C19981l.m26523e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes21 = ((Artist) mediaEntity21).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes21).getLatestItemDatePlayed();
                        loop5: while (true) {
                            j12 = latestItemDatePlayed;
                            do {
                                if (it3.hasNext()) {
                                    break loop5;
                                    break loop5;
                                }
                                MediaEntity mediaEntity22 = (MediaEntity) it3.next();
                                C19981l.m26523e(mediaEntity22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes22 = ((Artist) mediaEntity22).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDatePlayed = ((ArtistLibraryAttributes) libraryAttributes22).getLatestItemDatePlayed();
                            } while (j12 >= latestItemDatePlayed);
                        }
                        it4 = arrayList.iterator();
                        if (it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity23 = (MediaEntity) it4.next();
                        C19981l.m26523e(mediaEntity23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes23 = ((Artist) mediaEntity23).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes23).getLatestItemDatePlayed();
                        loop7: while (true) {
                            j13 = latestItemDatePlayed2;
                            do {
                                if (it4.hasNext()) {
                                    break loop7;
                                    break loop7;
                                }
                                MediaEntity mediaEntity24 = (MediaEntity) it4.next();
                                C19981l.m26523e(mediaEntity24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes24 = ((Artist) mediaEntity24).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDatePlayed2 = ((ArtistLibraryAttributes) libraryAttributes24).getLatestItemDatePlayed();
                            } while (j13 <= latestItemDatePlayed2);
                        }
                        it5 = arrayList.iterator();
                        if (it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity25 = (MediaEntity) it5.next();
                        C19981l.m26523e(mediaEntity25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes25 = ((Artist) mediaEntity25).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes25).getItemPlayCount();
                        loop9: while (true) {
                            j14 = itemPlayCount;
                            do {
                                if (it5.hasNext()) {
                                    break loop9;
                                    break loop9;
                                }
                                MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                                C19981l.m26523e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes110 = ((Artist) mediaEntity110).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                itemPlayCount = ((ArtistLibraryAttributes) libraryAttributes110).getItemPlayCount();
                            } while (j14 >= itemPlayCount);
                        }
                        it6 = arrayList.iterator();
                        if (it6.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                        C19981l.m26523e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes111 = ((Artist) mediaEntity111).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes111).getItemPlayCount();
                        loop11: while (true) {
                            j15 = itemPlayCount2;
                            do {
                                if (it6.hasNext()) {
                                    break loop11;
                                    break loop11;
                                }
                                MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                                C19981l.m26523e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes112 = ((Artist) mediaEntity112).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                itemPlayCount2 = ((ArtistLibraryAttributes) libraryAttributes112).getItemPlayCount();
                            } while (j15 <= itemPlayCount2);
                        }
                        it7 = arrayList.iterator();
                        if (it7.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity113 = (MediaEntity) it7.next();
                        C19981l.m26523e(mediaEntity113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes113 = ((Artist) mediaEntity113).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes113).getLatestItemDateDownloaded();
                        loop13: while (true) {
                            j16 = latestItemDateDownloaded;
                            do {
                                if (it7.hasNext()) {
                                    break loop13;
                                    break loop13;
                                }
                                MediaEntity mediaEntity114 = (MediaEntity) it7.next();
                                C19981l.m26523e(mediaEntity114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes114 = ((Artist) mediaEntity114).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateDownloaded = ((ArtistLibraryAttributes) libraryAttributes114).getLatestItemDateDownloaded();
                            } while (j16 >= latestItemDateDownloaded);
                        }
                        it8 = arrayList.iterator();
                        if (it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity115 = (MediaEntity) it8.next();
                        C19981l.m26523e(mediaEntity115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                        LibraryAttributes libraryAttributes115 = ((Artist) mediaEntity115).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                        latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes115).getLatestItemDateDownloaded();
                        while (true) {
                            j17 = latestItemDateDownloaded2;
                            do {
                                if (it8.hasNext()) {
                                    List listM14418E1 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryArtistsByRelevance$$inlined$sortedByDescending$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t9, T t10) {
                                            MediaEntity mediaEntity116 = (MediaEntity) t10;
                                            Artist artist = mediaEntity116 instanceof Artist ? (Artist) mediaEntity116 : null;
                                            LibraryAttributes libraryAttributes116 = artist != null ? artist.getLibraryAttributes() : null;
                                            C19981l.m26523e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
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
                                            C19981l.m26523e(libraryAttributes117, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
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
                                            return C13017o.m16732g(dValueOf, Double.valueOf(artistLibraryAttributes2.getRelevanceScore()));
                                        }
                                    });
                                    listM14418E1.size();
                                    MediaApiResponse mediaApiResponse8 = new MediaApiResponse();
                                    mediaApiResponse8.setData((MediaEntity[]) listM14418E1.toArray(new MediaEntity[0]));
                                    return mediaApiResponse8;
                                }
                                MediaEntity mediaEntity116 = (MediaEntity) it8.next();
                                C19981l.m26523e(mediaEntity116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Artist");
                                LibraryAttributes libraryAttributes116 = ((Artist) mediaEntity116).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ArtistLibraryAttributes");
                                latestItemDateDownloaded2 = ((ArtistLibraryAttributes) libraryAttributes116).getLatestItemDateDownloaded();
                            } while (j17 <= latestItemDateDownloaded2);
                        }
                    }
                }
            }
            return enumC18475a;
        } catch (Throwable th5) {
            abstractC10525l.release();
            Unit unit12 = Unit.f64582a;
            throw th5;
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        abstractC10525l = (AbstractC10525l) objM32194b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C23670a queryArtworkForItems$lambda$0(Throwable it) {
        C19981l.m26525g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C23670a queryArtworkForItems$lambda$1(Throwable it) {
        C19981l.m26525g(it, "it");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryByRelevanceOrEmpty(String str, InterfaceC21233l<? super Continuation<? super MediaApiResponse>, ? extends Object> interfaceC21233l, Continuation<? super MediaApiResponse> continuation) {
        C132911 c132911;
        if (continuation instanceof C132911) {
            c132911 = (C132911) continuation;
            int i10 = c132911.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132911.label = i10 - Integer.MIN_VALUE;
            } else {
                c132911 = new C132911(continuation);
            }
        } else {
            c132911 = new C132911(continuation);
        }
        Object objInvoke = c132911.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132911.label;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objInvoke);
                c132911.L$0 = str;
                c132911.label = 1;
                objInvoke = interfaceC21233l.invoke(c132911);
                if (objInvoke == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objInvoke);
            }
            return (MediaApiResponse) objInvoke;
        } catch (Exception unused) {
            C4130u0.m6265i(c132911.getContext());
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
        C132931 c132931;
        C3921i.a aVar;
        Object objM32194b;
        AbstractC10525l abstractC10525l;
        C3921i.a aVar2;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        AbstractC10525l abstractC10525l2;
        MediaApiResponse mediaApiResponseM1158p;
        MediaLibrary mediaLibraryMlInstance;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R;
        C3921i.a aVar3;
        AbstractC10525l abstractC10525l3;
        MediaApiResponse mediaApiResponseM1158p2;
        MediaLibrary mediaLibraryMlInstance2;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R2;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        MediaApiResponse mediaApiResponse4;
        AbstractC10525l abstractC10525l4;
        MediaApiResponse mediaApiResponseM1158p3;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        MediaEntity[] data4;
        Object[] objArrM26715F;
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
        if (continuation instanceof C132931) {
            c132931 = (C132931) continuation;
            int i11 = c132931.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c132931.label = i11 - Integer.MIN_VALUE;
            } else {
                c132931 = mediaLibraryFacadeHolder2.new C132931(continuation);
            }
        } else {
            c132931 = mediaLibraryFacadeHolder2.new C132931(continuation);
        }
        Object objM32194b2 = c132931.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c132931.label;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objM32194b2);
                aVar = new C3921i.a();
                aVar.f13364p = true;
                aVar.f13342a = new C3924l(C3924l.a.BY_DATE_ADDED, C3924l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.mo15076R(aVar.mo5990a()) : null;
                c132931.L$0 = mediaLibraryFacadeHolder2;
                c132931.L$1 = aVar;
                c132931.label = 1;
                objM32194b = C25772j.m32194b(abstractC25927mMo15076R3, c132931);
                if (objM32194b != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                C3921i.a aVar4 = (C3921i.a) c132931.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c132931.L$0;
                C8541r.m11034b(objM32194b2);
                aVar = aVar4;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
                objM32194b = objM32194b2;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c132931.L$2;
                    aVar2 = (C3921i.a) c132931.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c132931.L$0;
                    C8541r.m11034b(objM32194b2);
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l2 = (AbstractC10525l) objM32194b2;
                    try {
                        mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                        abstractC10525l2.release();
                        Unit unit = Unit.f64582a;
                        aVar2.f13342a = new C3924l(C3924l.a.BY_DATE_MODIFIED, C3924l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            abstractC25927mMo15076R = mediaLibraryMlInstance.mo15076R(aVar2.mo5990a());
                        } else {
                            abstractC25927mMo15076R = null;
                        }
                        c132931.L$0 = mediaLibraryFacadeHolder;
                        c132931.L$1 = aVar2;
                        c132931.L$2 = mediaApiResponse;
                        c132931.L$3 = mediaApiResponseM1158p;
                        c132931.label = 3;
                        objM32194b2 = C25772j.m32194b(abstractC25927mMo15076R, c132931);
                        if (objM32194b2 != enumC18475a) {
                            aVar3 = aVar2;
                            C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                            abstractC10525l3 = (AbstractC10525l) objM32194b2;
                            mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                            abstractC10525l3.release();
                            Unit unit2 = Unit.f64582a;
                            aVar3.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                            mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                            if (mediaLibraryMlInstance2 != null) {
                                abstractC25927mMo15076R2 = mediaLibraryMlInstance2.mo15076R(aVar3.mo5990a());
                            } else {
                                abstractC25927mMo15076R2 = null;
                            }
                            c132931.L$0 = mediaApiResponse;
                            c132931.L$1 = mediaApiResponseM1158p;
                            c132931.L$2 = mediaApiResponseM1158p2;
                            c132931.L$3 = null;
                            c132931.label = 4;
                            objM32194b2 = C25772j.m32194b(abstractC25927mMo15076R2, c132931);
                            if (objM32194b2 != enumC18475a) {
                                mediaApiResponse2 = mediaApiResponse;
                                mediaApiResponse3 = mediaApiResponseM1158p2;
                                mediaApiResponse4 = mediaApiResponseM1158p;
                            }
                        }
                        return enumC18475a;
                    } catch (Throwable th2) {
                        abstractC10525l2.release();
                        Unit unit3 = Unit.f64582a;
                        throw th2;
                    }
                }
                if (i12 == 3) {
                    MediaApiResponse mediaApiResponse5 = (MediaApiResponse) c132931.L$3;
                    MediaApiResponse mediaApiResponse6 = (MediaApiResponse) c132931.L$2;
                    aVar3 = (C3921i.a) c132931.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c132931.L$0;
                    C8541r.m11034b(objM32194b2);
                    mediaApiResponseM1158p = mediaApiResponse5;
                    mediaApiResponse = mediaApiResponse6;
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l3 = (AbstractC10525l) objM32194b2;
                    try {
                        mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                        abstractC10525l3.release();
                        Unit unit4 = Unit.f64582a;
                        aVar3.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance2 != null) {
                            abstractC25927mMo15076R2 = mediaLibraryMlInstance2.mo15076R(aVar3.mo5990a());
                        } else {
                            abstractC25927mMo15076R2 = null;
                        }
                        c132931.L$0 = mediaApiResponse;
                        c132931.L$1 = mediaApiResponseM1158p;
                        c132931.L$2 = mediaApiResponseM1158p2;
                        c132931.L$3 = null;
                        c132931.label = 4;
                        objM32194b2 = C25772j.m32194b(abstractC25927mMo15076R2, c132931);
                        if (objM32194b2 != enumC18475a) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseM1158p2;
                            mediaApiResponse4 = mediaApiResponseM1158p;
                        }
                        return enumC18475a;
                    } catch (Throwable th3) {
                        abstractC10525l3.release();
                        Unit unit5 = Unit.f64582a;
                        throw th3;
                    }
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c132931.L$2;
                mediaApiResponse4 = (MediaApiResponse) c132931.L$1;
                mediaApiResponse2 = (MediaApiResponse) c132931.L$0;
                C8541r.m11034b(objM32194b2);
            }
            C19981l.m26524f(objM32194b2, "toSuspendable(...)");
            abstractC10525l4 = (AbstractC10525l) objM32194b2;
            try {
                mediaApiResponseM1158p3 = C0584G.m1158p(abstractC10525l4, false, null, 6);
                abstractC10525l4.release();
                Unit unit6 = Unit.f64582a;
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse4 != null || (data2 = mediaApiResponse4.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrM26715F2 = C20236f0.m26715F(data, data2);
                if (mediaApiResponse3 != null || (data3 = mediaApiResponse3.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                Object[] objArrM26715F3 = C20236f0.m26715F(objArrM26715F2, data3);
                if (mediaApiResponseM1158p3 != null || (data4 = mediaApiResponseM1158p3.getData()) == null) {
                    data4 = new MediaEntity[0];
                }
                objArrM26715F = C20236f0.m26715F(objArrM26715F3, data4);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrM26715F) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes = ((Playlist) mediaEntity).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                dateCreated = ((PlaylistLibraryAttributes) libraryAttributes).getDateCreated();
                loop1: while (true) {
                    j10 = dateCreated;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        C19981l.m26523e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes2 = ((Playlist) mediaEntity2).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated = ((PlaylistLibraryAttributes) libraryAttributes2).getDateCreated();
                    } while (j10 >= dateCreated);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                C19981l.m26523e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes3 = ((Playlist) mediaEntity3).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes3).getDateCreated();
                loop3: while (true) {
                    j11 = dateCreated2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        C19981l.m26523e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes4 = ((Playlist) mediaEntity4).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes4).getDateCreated();
                    } while (j11 <= dateCreated2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                C19981l.m26523e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes5 = ((Playlist) mediaEntity5).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes5).getLastDatePlayed();
                loop5: while (true) {
                    j12 = lastDatePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        C19981l.m26523e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes6 = ((Playlist) mediaEntity6).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes6).getLastDatePlayed();
                    } while (j12 >= lastDatePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                C19981l.m26523e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes7 = ((Playlist) mediaEntity7).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes7).getLastDatePlayed();
                loop7: while (true) {
                    j13 = lastDatePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        C19981l.m26523e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes8 = ((Playlist) mediaEntity8).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes8).getLastDatePlayed();
                    } while (j13 <= lastDatePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                C19981l.m26523e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes9 = ((Playlist) mediaEntity9).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                playCount = ((PlaylistLibraryAttributes) libraryAttributes9).getPlayCount();
                loop9: while (true) {
                    j14 = playCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        C19981l.m26523e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes10 = ((Playlist) mediaEntity10).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount = ((PlaylistLibraryAttributes) libraryAttributes10).getPlayCount();
                    } while (j14 >= playCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                C19981l.m26523e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes11 = ((Playlist) mediaEntity11).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                playCount2 = ((PlaylistLibraryAttributes) libraryAttributes11).getPlayCount();
                loop11: while (true) {
                    j15 = playCount2;
                    do {
                        if (it6.hasNext()) {
                            break loop11;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        C19981l.m26523e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes12 = ((Playlist) mediaEntity12).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount2 = ((PlaylistLibraryAttributes) libraryAttributes12).getPlayCount();
                    } while (j15 <= playCount2);
                }
                it7 = arrayList.iterator();
                if (it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity13 = (MediaEntity) it7.next();
                C19981l.m26523e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes13 = ((Playlist) mediaEntity13).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes13).getLastModifiedDate();
                loop13: while (true) {
                    j16 = lastModifiedDate;
                    do {
                        if (it7.hasNext()) {
                            break loop13;
                        }
                        MediaEntity mediaEntity14 = (MediaEntity) it7.next();
                        C19981l.m26523e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes14 = ((Playlist) mediaEntity14).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes14).getLastModifiedDate();
                    } while (j16 >= lastModifiedDate);
                }
                it8 = arrayList.iterator();
                if (it8.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity15 = (MediaEntity) it8.next();
                C19981l.m26523e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                LibraryAttributes libraryAttributes15 = ((Playlist) mediaEntity15).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes15).getLastModifiedDate();
                while (true) {
                    j17 = lastModifiedDate2;
                    do {
                        if (it8.hasNext()) {
                            List listM14418E0 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity16 = (MediaEntity) t10;
                                    Playlist playlist = mediaEntity16 instanceof Playlist ? (Playlist) mediaEntity16 : null;
                                    LibraryAttributes libraryAttributes16 = playlist != null ? playlist.getLibraryAttributes() : null;
                                    C19981l.m26523e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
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
                                    C19981l.m26523e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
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
                                    return C13017o.m16732g(dValueOf, Double.valueOf(playlistLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listM14418E0.size();
                            MediaApiResponse mediaApiResponse7 = new MediaApiResponse();
                            mediaApiResponse7.setData((MediaEntity[]) listM14418E0.toArray(new MediaEntity[0]));
                            return mediaApiResponse7;
                        }
                        MediaEntity mediaEntity16 = (MediaEntity) it8.next();
                        C19981l.m26523e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes16 = ((Playlist) mediaEntity16).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes16).getLastModifiedDate();
                    } while (j17 <= lastModifiedDate2);
                }
            } catch (Throwable th4) {
                abstractC10525l4.release();
                Unit unit7 = Unit.f64582a;
                throw th4;
            }
            MediaApiResponse mediaApiResponseM1158p4 = C0584G.m1158p(abstractC10525l, false, null, 6);
            abstractC10525l.release();
            Unit unit8 = Unit.f64582a;
            aVar.f13342a = new C3924l(C3924l.a.BY_DATE_PLAYED, C3924l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance4 = mediaLibraryFacadeHolder2.mlInstance();
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15076R4 = mediaLibraryMlInstance4 != null ? mediaLibraryMlInstance4.mo15076R(aVar.mo5990a()) : null;
            c132931.L$0 = mediaLibraryFacadeHolder2;
            c132931.L$1 = aVar;
            c132931.L$2 = mediaApiResponseM1158p4;
            c132931.label = 2;
            Object objM32194b3 = C25772j.m32194b(abstractC25927mMo15076R4, c132931);
            if (objM32194b3 != enumC18475a) {
                aVar2 = aVar;
                objM32194b2 = objM32194b3;
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseM1158p4;
                C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                abstractC10525l2 = (AbstractC10525l) objM32194b2;
                mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                abstractC10525l2.release();
                Unit unit9 = Unit.f64582a;
                aVar2.f13342a = new C3924l(C3924l.a.BY_DATE_MODIFIED, C3924l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    abstractC25927mMo15076R = mediaLibraryMlInstance.mo15076R(aVar2.mo5990a());
                } else {
                    abstractC25927mMo15076R = null;
                }
                c132931.L$0 = mediaLibraryFacadeHolder;
                c132931.L$1 = aVar2;
                c132931.L$2 = mediaApiResponse;
                c132931.L$3 = mediaApiResponseM1158p;
                c132931.label = 3;
                objM32194b2 = C25772j.m32194b(abstractC25927mMo15076R, c132931);
                if (objM32194b2 != enumC18475a) {
                    aVar3 = aVar2;
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l3 = (AbstractC10525l) objM32194b2;
                    mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                    abstractC10525l3.release();
                    Unit unit10 = Unit.f64582a;
                    aVar3.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                    mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                    if (mediaLibraryMlInstance2 != null) {
                        abstractC25927mMo15076R2 = mediaLibraryMlInstance2.mo15076R(aVar3.mo5990a());
                    } else {
                        abstractC25927mMo15076R2 = null;
                    }
                    c132931.L$0 = mediaApiResponse;
                    c132931.L$1 = mediaApiResponseM1158p;
                    c132931.L$2 = mediaApiResponseM1158p2;
                    c132931.L$3 = null;
                    c132931.label = 4;
                    objM32194b2 = C25772j.m32194b(abstractC25927mMo15076R2, c132931);
                    if (objM32194b2 != enumC18475a) {
                        mediaApiResponse2 = mediaApiResponse;
                        mediaApiResponse3 = mediaApiResponseM1158p2;
                        mediaApiResponse4 = mediaApiResponseM1158p;
                        C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                        abstractC10525l4 = (AbstractC10525l) objM32194b2;
                        mediaApiResponseM1158p3 = C0584G.m1158p(abstractC10525l4, false, null, 6);
                        abstractC10525l4.release();
                        Unit unit11 = Unit.f64582a;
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
                        Object[] objArrM26715F4 = C20236f0.m26715F(data, data2);
                        if (mediaApiResponse3 != null) {
                            data3 = new MediaEntity[0];
                        } else {
                            data3 = new MediaEntity[0];
                        }
                        Object[] objArrM26715F5 = C20236f0.m26715F(objArrM26715F4, data3);
                        if (mediaApiResponseM1158p3 != null) {
                            data4 = new MediaEntity[0];
                        } else {
                            data4 = new MediaEntity[0];
                        }
                        objArrM26715F = C20236f0.m26715F(objArrM26715F5, data4);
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
                        C19981l.m26523e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes17 = ((Playlist) mediaEntity17).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated = ((PlaylistLibraryAttributes) libraryAttributes17).getDateCreated();
                        loop1: while (true) {
                            j10 = dateCreated;
                            do {
                                if (it.hasNext()) {
                                    break loop1;
                                    break loop1;
                                }
                                MediaEntity mediaEntity18 = (MediaEntity) it.next();
                                C19981l.m26523e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes18 = ((Playlist) mediaEntity18).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                dateCreated = ((PlaylistLibraryAttributes) libraryAttributes18).getDateCreated();
                            } while (j10 >= dateCreated);
                        }
                        it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity19 = (MediaEntity) it2.next();
                        C19981l.m26523e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes19 = ((Playlist) mediaEntity19).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes19).getDateCreated();
                        loop3: while (true) {
                            j11 = dateCreated2;
                            do {
                                if (it2.hasNext()) {
                                    break loop3;
                                    break loop3;
                                }
                                MediaEntity mediaEntity20 = (MediaEntity) it2.next();
                                C19981l.m26523e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes20 = ((Playlist) mediaEntity20).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                dateCreated2 = ((PlaylistLibraryAttributes) libraryAttributes20).getDateCreated();
                            } while (j11 <= dateCreated2);
                        }
                        it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity21 = (MediaEntity) it3.next();
                        C19981l.m26523e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes21 = ((Playlist) mediaEntity21).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes21).getLastDatePlayed();
                        loop5: while (true) {
                            j12 = lastDatePlayed;
                            do {
                                if (it3.hasNext()) {
                                    break loop5;
                                    break loop5;
                                }
                                MediaEntity mediaEntity22 = (MediaEntity) it3.next();
                                C19981l.m26523e(mediaEntity22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes22 = ((Playlist) mediaEntity22).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastDatePlayed = ((PlaylistLibraryAttributes) libraryAttributes22).getLastDatePlayed();
                            } while (j12 >= lastDatePlayed);
                        }
                        it4 = arrayList.iterator();
                        if (it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity23 = (MediaEntity) it4.next();
                        C19981l.m26523e(mediaEntity23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes23 = ((Playlist) mediaEntity23).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes23).getLastDatePlayed();
                        loop7: while (true) {
                            j13 = lastDatePlayed2;
                            do {
                                if (it4.hasNext()) {
                                    break loop7;
                                    break loop7;
                                }
                                MediaEntity mediaEntity24 = (MediaEntity) it4.next();
                                C19981l.m26523e(mediaEntity24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes24 = ((Playlist) mediaEntity24).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastDatePlayed2 = ((PlaylistLibraryAttributes) libraryAttributes24).getLastDatePlayed();
                            } while (j13 <= lastDatePlayed2);
                        }
                        it5 = arrayList.iterator();
                        if (it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity25 = (MediaEntity) it5.next();
                        C19981l.m26523e(mediaEntity25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes25 = ((Playlist) mediaEntity25).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount = ((PlaylistLibraryAttributes) libraryAttributes25).getPlayCount();
                        loop9: while (true) {
                            j14 = playCount;
                            do {
                                if (it5.hasNext()) {
                                    break loop9;
                                    break loop9;
                                }
                                MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                                C19981l.m26523e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes110 = ((Playlist) mediaEntity110).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                playCount = ((PlaylistLibraryAttributes) libraryAttributes110).getPlayCount();
                            } while (j14 >= playCount);
                        }
                        it6 = arrayList.iterator();
                        if (it6.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                        C19981l.m26523e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes111 = ((Playlist) mediaEntity111).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        playCount2 = ((PlaylistLibraryAttributes) libraryAttributes111).getPlayCount();
                        loop11: while (true) {
                            j15 = playCount2;
                            do {
                                if (it6.hasNext()) {
                                    break loop11;
                                    break loop11;
                                }
                                MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                                C19981l.m26523e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes112 = ((Playlist) mediaEntity112).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                playCount2 = ((PlaylistLibraryAttributes) libraryAttributes112).getPlayCount();
                            } while (j15 <= playCount2);
                        }
                        it7 = arrayList.iterator();
                        if (it7.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity113 = (MediaEntity) it7.next();
                        C19981l.m26523e(mediaEntity113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes113 = ((Playlist) mediaEntity113).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes113).getLastModifiedDate();
                        loop13: while (true) {
                            j16 = lastModifiedDate;
                            do {
                                if (it7.hasNext()) {
                                    break loop13;
                                    break loop13;
                                }
                                MediaEntity mediaEntity114 = (MediaEntity) it7.next();
                                C19981l.m26523e(mediaEntity114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes114 = ((Playlist) mediaEntity114).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastModifiedDate = ((PlaylistLibraryAttributes) libraryAttributes114).getLastModifiedDate();
                            } while (j16 >= lastModifiedDate);
                        }
                        it8 = arrayList.iterator();
                        if (it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity115 = (MediaEntity) it8.next();
                        C19981l.m26523e(mediaEntity115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                        LibraryAttributes libraryAttributes115 = ((Playlist) mediaEntity115).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                        lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes115).getLastModifiedDate();
                        while (true) {
                            j17 = lastModifiedDate2;
                            do {
                                if (it8.hasNext()) {
                                    List listM14418E1 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryContainersByRelevance$$inlined$sortedByDescending$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t9, T t10) {
                                            MediaEntity mediaEntity116 = (MediaEntity) t10;
                                            Playlist playlist = mediaEntity116 instanceof Playlist ? (Playlist) mediaEntity116 : null;
                                            LibraryAttributes libraryAttributes116 = playlist != null ? playlist.getLibraryAttributes() : null;
                                            C19981l.m26523e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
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
                                            C19981l.m26523e(libraryAttributes117, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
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
                                            return C13017o.m16732g(dValueOf, Double.valueOf(playlistLibraryAttributes2.getRelevanceScore()));
                                        }
                                    });
                                    listM14418E1.size();
                                    MediaApiResponse mediaApiResponse8 = new MediaApiResponse();
                                    mediaApiResponse8.setData((MediaEntity[]) listM14418E1.toArray(new MediaEntity[0]));
                                    return mediaApiResponse8;
                                }
                                MediaEntity mediaEntity116 = (MediaEntity) it8.next();
                                C19981l.m26523e(mediaEntity116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Playlist");
                                LibraryAttributes libraryAttributes116 = ((Playlist) mediaEntity116).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes");
                                lastModifiedDate2 = ((PlaylistLibraryAttributes) libraryAttributes116).getLastModifiedDate();
                            } while (j17 <= lastModifiedDate2);
                        }
                    }
                }
            }
            return enumC18475a;
        } catch (Throwable th5) {
            abstractC10525l.release();
            Unit unit12 = Unit.f64582a;
            throw th5;
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        abstractC10525l = (AbstractC10525l) objM32194b;
    }

    public static /* synthetic */ Object queryItemsFromAlbum$default(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, C3651d c3651d, InterfaceC3919g interfaceC3919g, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return mediaLibraryFacadeHolder.queryItemsFromAlbum(c3651d, interfaceC3919g, i10, continuation);
    }

    public static /* synthetic */ Object queryItemsFromPlaylist$default(MediaLibraryFacadeHolder mediaLibraryFacadeHolder, C3651d c3651d, InterfaceC3919g interfaceC3919g, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return mediaLibraryFacadeHolder.queryItemsFromPlaylist(c3651d, interfaceC3919g, i10, continuation);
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
        C132951 c132951;
        C3918f.a aVar;
        Object objM32194b;
        AbstractC10525l abstractC10525l;
        C3918f.a aVar2;
        MediaLibraryFacadeHolder mediaLibraryFacadeHolder;
        MediaApiResponse mediaApiResponse;
        AbstractC10525l abstractC10525l2;
        MediaApiResponse mediaApiResponseM1158p;
        MediaLibrary mediaLibraryMlInstance;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g;
        C3918f.a aVar3;
        AbstractC10525l abstractC10525l3;
        MediaApiResponse mediaApiResponseM1158p2;
        MediaLibrary mediaLibraryMlInstance2;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g2;
        MediaApiResponse mediaApiResponse2;
        MediaApiResponse mediaApiResponse3;
        MediaApiResponse mediaApiResponse4;
        AbstractC10525l abstractC10525l4;
        MediaApiResponse mediaApiResponseM1158p3;
        MediaEntity[] data;
        MediaEntity[] data2;
        MediaEntity[] data3;
        MediaEntity[] data4;
        Object[] objArrM26715F;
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
        if (continuation instanceof C132951) {
            c132951 = (C132951) continuation;
            int i11 = c132951.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c132951.label = i11 - Integer.MIN_VALUE;
            } else {
                c132951 = mediaLibraryFacadeHolder2.new C132951(continuation);
            }
        } else {
            c132951 = mediaLibraryFacadeHolder2.new C132951(continuation);
        }
        Object objM32194b2 = c132951.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c132951.label;
        try {
            if (i12 == 0) {
                C8541r.m11034b(objM32194b2);
                aVar = new C3918f.a();
                aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
                aVar.f13342a = new C3924l(C3924l.a.BY_RECENTLY_ADDED, C3924l.b.DESCENDING_ORDER);
                MediaLibrary mediaLibraryMlInstance3 = mediaLibraryFacadeHolder2.mlInstance();
                AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g3 = mediaLibraryMlInstance3 != null ? mediaLibraryMlInstance3.mo15084g(new C3918f(aVar)) : null;
                c132951.L$0 = mediaLibraryFacadeHolder2;
                c132951.L$1 = aVar;
                c132951.label = 1;
                objM32194b = C25772j.m32194b(abstractC25927mMo15084g3, c132951);
                if (objM32194b != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i12 == 1) {
                C3918f.a aVar4 = (C3918f.a) c132951.L$1;
                MediaLibraryFacadeHolder mediaLibraryFacadeHolder3 = (MediaLibraryFacadeHolder) c132951.L$0;
                C8541r.m11034b(objM32194b2);
                aVar = aVar4;
                mediaLibraryFacadeHolder2 = mediaLibraryFacadeHolder3;
                objM32194b = objM32194b2;
            } else {
                if (i12 == 2) {
                    mediaApiResponse = (MediaApiResponse) c132951.L$2;
                    aVar2 = (C3918f.a) c132951.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c132951.L$0;
                    C8541r.m11034b(objM32194b2);
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l2 = (AbstractC10525l) objM32194b2;
                    try {
                        mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                        abstractC10525l2.release();
                        Unit unit = Unit.f64582a;
                        aVar2.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                        mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance != null) {
                            abstractC25927mMo15084g = mediaLibraryMlInstance.mo15084g(new C3918f(aVar2));
                        } else {
                            abstractC25927mMo15084g = null;
                        }
                        c132951.L$0 = mediaLibraryFacadeHolder;
                        c132951.L$1 = aVar2;
                        c132951.L$2 = mediaApiResponse;
                        c132951.L$3 = mediaApiResponseM1158p;
                        c132951.label = 3;
                        objM32194b2 = C25772j.m32194b(abstractC25927mMo15084g, c132951);
                        if (objM32194b2 != enumC18475a) {
                            aVar3 = aVar2;
                            C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                            abstractC10525l3 = (AbstractC10525l) objM32194b2;
                            mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                            abstractC10525l3.release();
                            Unit unit2 = Unit.f64582a;
                            aVar3.f13342a = new C3924l(C3924l.a.BY_RECENTLY_DOWNLOADED, C3924l.b.DESCENDING_ORDER);
                            aVar3.f13344c = InterfaceC3919g.a.Downloaded;
                            mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                            if (mediaLibraryMlInstance2 != null) {
                                abstractC25927mMo15084g2 = mediaLibraryMlInstance2.mo15084g(new C3918f(aVar3));
                            } else {
                                abstractC25927mMo15084g2 = null;
                            }
                            c132951.L$0 = mediaApiResponse;
                            c132951.L$1 = mediaApiResponseM1158p;
                            c132951.L$2 = mediaApiResponseM1158p2;
                            c132951.L$3 = null;
                            c132951.label = 4;
                            objM32194b2 = C25772j.m32194b(abstractC25927mMo15084g2, c132951);
                            if (objM32194b2 != enumC18475a) {
                                mediaApiResponse2 = mediaApiResponse;
                                mediaApiResponse3 = mediaApiResponseM1158p2;
                                mediaApiResponse4 = mediaApiResponseM1158p;
                            }
                        }
                        return enumC18475a;
                    } catch (Throwable th2) {
                        abstractC10525l2.release();
                        Unit unit3 = Unit.f64582a;
                        throw th2;
                    }
                }
                if (i12 == 3) {
                    MediaApiResponse mediaApiResponse5 = (MediaApiResponse) c132951.L$3;
                    MediaApiResponse mediaApiResponse6 = (MediaApiResponse) c132951.L$2;
                    aVar3 = (C3918f.a) c132951.L$1;
                    mediaLibraryFacadeHolder = (MediaLibraryFacadeHolder) c132951.L$0;
                    C8541r.m11034b(objM32194b2);
                    mediaApiResponseM1158p = mediaApiResponse5;
                    mediaApiResponse = mediaApiResponse6;
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l3 = (AbstractC10525l) objM32194b2;
                    try {
                        mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                        abstractC10525l3.release();
                        Unit unit4 = Unit.f64582a;
                        aVar3.f13342a = new C3924l(C3924l.a.BY_RECENTLY_DOWNLOADED, C3924l.b.DESCENDING_ORDER);
                        aVar3.f13344c = InterfaceC3919g.a.Downloaded;
                        mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                        if (mediaLibraryMlInstance2 != null) {
                            abstractC25927mMo15084g2 = mediaLibraryMlInstance2.mo15084g(new C3918f(aVar3));
                        } else {
                            abstractC25927mMo15084g2 = null;
                        }
                        c132951.L$0 = mediaApiResponse;
                        c132951.L$1 = mediaApiResponseM1158p;
                        c132951.L$2 = mediaApiResponseM1158p2;
                        c132951.L$3 = null;
                        c132951.label = 4;
                        objM32194b2 = C25772j.m32194b(abstractC25927mMo15084g2, c132951);
                        if (objM32194b2 != enumC18475a) {
                            mediaApiResponse2 = mediaApiResponse;
                            mediaApiResponse3 = mediaApiResponseM1158p2;
                            mediaApiResponse4 = mediaApiResponseM1158p;
                        }
                        return enumC18475a;
                    } catch (Throwable th3) {
                        abstractC10525l3.release();
                        Unit unit5 = Unit.f64582a;
                        throw th3;
                    }
                }
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mediaApiResponse3 = (MediaApiResponse) c132951.L$2;
                mediaApiResponse4 = (MediaApiResponse) c132951.L$1;
                mediaApiResponse2 = (MediaApiResponse) c132951.L$0;
                C8541r.m11034b(objM32194b2);
            }
            C19981l.m26524f(objM32194b2, "toSuspendable(...)");
            abstractC10525l4 = (AbstractC10525l) objM32194b2;
            try {
                mediaApiResponseM1158p3 = C0584G.m1158p(abstractC10525l4, false, null, 6);
                abstractC10525l4.release();
                Unit unit6 = Unit.f64582a;
                if (mediaApiResponse2 != null || (data = mediaApiResponse2.getData()) == null) {
                    data = new MediaEntity[0];
                }
                if (mediaApiResponse4 != null || (data2 = mediaApiResponse4.getData()) == null) {
                    data2 = new MediaEntity[0];
                }
                Object[] objArrM26715F2 = C20236f0.m26715F(data, data2);
                if (mediaApiResponse3 != null || (data3 = mediaApiResponse3.getData()) == null) {
                    data3 = new MediaEntity[0];
                }
                Object[] objArrM26715F3 = C20236f0.m26715F(objArrM26715F2, data3);
                if (mediaApiResponseM1158p3 != null || (data4 = mediaApiResponseM1158p3.getData()) == null) {
                    data4 = new MediaEntity[0];
                }
                objArrM26715F = C20236f0.m26715F(objArrM26715F3, data4);
                hashSet = new HashSet();
                arrayList = new ArrayList();
                for (Object obj : objArrM26715F) {
                    if (hashSet.add(((MediaEntity) obj).getId())) {
                        arrayList.add(obj);
                    }
                }
                it = arrayList.iterator();
                if (it.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity = (MediaEntity) it.next();
                C19981l.m26523e(mediaEntity, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes = ((Song) mediaEntity).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateAdded = ((ItemLibraryAttributes) libraryAttributes).getDateAdded();
                loop1: while (true) {
                    j10 = dateAdded;
                    do {
                        if (it.hasNext()) {
                            break loop1;
                        }
                        MediaEntity mediaEntity2 = (MediaEntity) it.next();
                        C19981l.m26523e(mediaEntity2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes2 = ((Song) mediaEntity2).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes2, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded = ((ItemLibraryAttributes) libraryAttributes2).getDateAdded();
                    } while (j10 >= dateAdded);
                }
                it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity3 = (MediaEntity) it2.next();
                C19981l.m26523e(mediaEntity3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes3 = ((Song) mediaEntity3).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes3, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateAdded2 = ((ItemLibraryAttributes) libraryAttributes3).getDateAdded();
                loop3: while (true) {
                    j11 = dateAdded2;
                    do {
                        if (it2.hasNext()) {
                            break loop3;
                        }
                        MediaEntity mediaEntity4 = (MediaEntity) it2.next();
                        C19981l.m26523e(mediaEntity4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes4 = ((Song) mediaEntity4).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes4, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded2 = ((ItemLibraryAttributes) libraryAttributes4).getDateAdded();
                    } while (j11 <= dateAdded2);
                }
                it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity5 = (MediaEntity) it3.next();
                C19981l.m26523e(mediaEntity5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes5 = ((Song) mediaEntity5).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                datePlayed = ((ItemLibraryAttributes) libraryAttributes5).getDatePlayed();
                loop5: while (true) {
                    j12 = datePlayed;
                    do {
                        if (it3.hasNext()) {
                            break loop5;
                        }
                        MediaEntity mediaEntity6 = (MediaEntity) it3.next();
                        C19981l.m26523e(mediaEntity6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes6 = ((Song) mediaEntity6).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes6, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed = ((ItemLibraryAttributes) libraryAttributes6).getDatePlayed();
                    } while (j12 >= datePlayed);
                }
                it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity7 = (MediaEntity) it4.next();
                C19981l.m26523e(mediaEntity7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes7 = ((Song) mediaEntity7).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes7, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                datePlayed2 = ((ItemLibraryAttributes) libraryAttributes7).getDatePlayed();
                loop7: while (true) {
                    j13 = datePlayed2;
                    do {
                        if (it4.hasNext()) {
                            break loop7;
                        }
                        MediaEntity mediaEntity8 = (MediaEntity) it4.next();
                        C19981l.m26523e(mediaEntity8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes8 = ((Song) mediaEntity8).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes8, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed2 = ((ItemLibraryAttributes) libraryAttributes8).getDatePlayed();
                    } while (j13 <= datePlayed2);
                }
                it5 = arrayList.iterator();
                if (it5.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity9 = (MediaEntity) it5.next();
                C19981l.m26523e(mediaEntity9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes9 = ((Song) mediaEntity9).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes9, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                playCount = ((ItemLibraryAttributes) libraryAttributes9).getPlayCount();
                loop9: while (true) {
                    j14 = playCount;
                    do {
                        if (it5.hasNext()) {
                            break loop9;
                        }
                        MediaEntity mediaEntity10 = (MediaEntity) it5.next();
                        C19981l.m26523e(mediaEntity10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes10 = ((Song) mediaEntity10).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes10, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount = ((ItemLibraryAttributes) libraryAttributes10).getPlayCount();
                    } while (j14 >= playCount);
                }
                it6 = arrayList.iterator();
                if (it6.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity11 = (MediaEntity) it6.next();
                C19981l.m26523e(mediaEntity11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes11 = ((Song) mediaEntity11).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes11, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                playCount2 = ((ItemLibraryAttributes) libraryAttributes11).getPlayCount();
                loop11: while (true) {
                    j15 = playCount2;
                    do {
                        if (it6.hasNext()) {
                            break loop11;
                        }
                        MediaEntity mediaEntity12 = (MediaEntity) it6.next();
                        C19981l.m26523e(mediaEntity12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes12 = ((Song) mediaEntity12).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes12, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount2 = ((ItemLibraryAttributes) libraryAttributes12).getPlayCount();
                    } while (j15 <= playCount2);
                }
                it7 = arrayList.iterator();
                if (it7.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity13 = (MediaEntity) it7.next();
                C19981l.m26523e(mediaEntity13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes13 = ((Song) mediaEntity13).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes13, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateDownloaded = ((ItemLibraryAttributes) libraryAttributes13).getDateDownloaded();
                loop13: while (true) {
                    j16 = dateDownloaded;
                    do {
                        if (it7.hasNext()) {
                            break loop13;
                        }
                        MediaEntity mediaEntity14 = (MediaEntity) it7.next();
                        C19981l.m26523e(mediaEntity14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes14 = ((Song) mediaEntity14).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes14, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded = ((ItemLibraryAttributes) libraryAttributes14).getDateDownloaded();
                    } while (j16 >= dateDownloaded);
                }
                it8 = arrayList.iterator();
                if (it8.hasNext()) {
                    throw new NoSuchElementException();
                }
                MediaEntity mediaEntity15 = (MediaEntity) it8.next();
                C19981l.m26523e(mediaEntity15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                LibraryAttributes libraryAttributes15 = ((Song) mediaEntity15).getLibraryAttributes();
                C19981l.m26523e(libraryAttributes15, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes15).getDateDownloaded();
                while (true) {
                    j17 = dateDownloaded2;
                    do {
                        if (it8.hasNext()) {
                            List listM14418E0 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t9, T t10) {
                                    MediaEntity mediaEntity16 = (MediaEntity) t10;
                                    Song song = mediaEntity16 instanceof Song ? (Song) mediaEntity16 : null;
                                    LibraryAttributes libraryAttributes16 = song != null ? song.getLibraryAttributes() : null;
                                    C19981l.m26523e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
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
                                    C19981l.m26523e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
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
                                    return C13017o.m16732g(dValueOf, Double.valueOf(itemLibraryAttributes2.getRelevanceScore()));
                                }
                            });
                            listM14418E0.size();
                            MediaApiResponse mediaApiResponse7 = new MediaApiResponse();
                            mediaApiResponse7.setData((MediaEntity[]) listM14418E0.toArray(new MediaEntity[0]));
                            return mediaApiResponse7;
                        }
                        MediaEntity mediaEntity16 = (MediaEntity) it8.next();
                        C19981l.m26523e(mediaEntity16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes16 = ((Song) mediaEntity16).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes16, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes16).getDateDownloaded();
                    } while (j17 <= dateDownloaded2);
                }
            } catch (Throwable th4) {
                abstractC10525l4.release();
                Unit unit7 = Unit.f64582a;
                throw th4;
            }
            MediaApiResponse mediaApiResponseM1158p4 = C0584G.m1158p(abstractC10525l, false, null, 6);
            abstractC10525l.release();
            Unit unit8 = Unit.f64582a;
            aVar.f13342a = new C3924l(C3924l.a.BY_DATE_PLAYED, C3924l.b.DESCENDING_ORDER);
            MediaLibrary mediaLibraryMlInstance4 = mediaLibraryFacadeHolder2.mlInstance();
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g4 = mediaLibraryMlInstance4 != null ? mediaLibraryMlInstance4.mo15084g(new C3918f(aVar)) : null;
            c132951.L$0 = mediaLibraryFacadeHolder2;
            c132951.L$1 = aVar;
            c132951.L$2 = mediaApiResponseM1158p4;
            c132951.label = 2;
            Object objM32194b3 = C25772j.m32194b(abstractC25927mMo15084g4, c132951);
            if (objM32194b3 != enumC18475a) {
                aVar2 = aVar;
                objM32194b2 = objM32194b3;
                mediaLibraryFacadeHolder = mediaLibraryFacadeHolder2;
                mediaApiResponse = mediaApiResponseM1158p4;
                C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                abstractC10525l2 = (AbstractC10525l) objM32194b2;
                mediaApiResponseM1158p = C0584G.m1158p(abstractC10525l2, false, null, 6);
                abstractC10525l2.release();
                Unit unit9 = Unit.f64582a;
                aVar2.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
                mediaLibraryMlInstance = mediaLibraryFacadeHolder.mlInstance();
                if (mediaLibraryMlInstance != null) {
                    abstractC25927mMo15084g = mediaLibraryMlInstance.mo15084g(new C3918f(aVar2));
                } else {
                    abstractC25927mMo15084g = null;
                }
                c132951.L$0 = mediaLibraryFacadeHolder;
                c132951.L$1 = aVar2;
                c132951.L$2 = mediaApiResponse;
                c132951.L$3 = mediaApiResponseM1158p;
                c132951.label = 3;
                objM32194b2 = C25772j.m32194b(abstractC25927mMo15084g, c132951);
                if (objM32194b2 != enumC18475a) {
                    aVar3 = aVar2;
                    C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                    abstractC10525l3 = (AbstractC10525l) objM32194b2;
                    mediaApiResponseM1158p2 = C0584G.m1158p(abstractC10525l3, false, null, 6);
                    abstractC10525l3.release();
                    Unit unit10 = Unit.f64582a;
                    aVar3.f13342a = new C3924l(C3924l.a.BY_RECENTLY_DOWNLOADED, C3924l.b.DESCENDING_ORDER);
                    aVar3.f13344c = InterfaceC3919g.a.Downloaded;
                    mediaLibraryMlInstance2 = mediaLibraryFacadeHolder.mlInstance();
                    if (mediaLibraryMlInstance2 != null) {
                        abstractC25927mMo15084g2 = mediaLibraryMlInstance2.mo15084g(new C3918f(aVar3));
                    } else {
                        abstractC25927mMo15084g2 = null;
                    }
                    c132951.L$0 = mediaApiResponse;
                    c132951.L$1 = mediaApiResponseM1158p;
                    c132951.L$2 = mediaApiResponseM1158p2;
                    c132951.L$3 = null;
                    c132951.label = 4;
                    objM32194b2 = C25772j.m32194b(abstractC25927mMo15084g2, c132951);
                    if (objM32194b2 != enumC18475a) {
                        mediaApiResponse2 = mediaApiResponse;
                        mediaApiResponse3 = mediaApiResponseM1158p2;
                        mediaApiResponse4 = mediaApiResponseM1158p;
                        C19981l.m26524f(objM32194b2, "toSuspendable(...)");
                        abstractC10525l4 = (AbstractC10525l) objM32194b2;
                        mediaApiResponseM1158p3 = C0584G.m1158p(abstractC10525l4, false, null, 6);
                        abstractC10525l4.release();
                        Unit unit11 = Unit.f64582a;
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
                        Object[] objArrM26715F4 = C20236f0.m26715F(data, data2);
                        if (mediaApiResponse3 != null) {
                            data3 = new MediaEntity[0];
                        } else {
                            data3 = new MediaEntity[0];
                        }
                        Object[] objArrM26715F5 = C20236f0.m26715F(objArrM26715F4, data3);
                        if (mediaApiResponseM1158p3 != null) {
                            data4 = new MediaEntity[0];
                        } else {
                            data4 = new MediaEntity[0];
                        }
                        objArrM26715F = C20236f0.m26715F(objArrM26715F5, data4);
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
                        C19981l.m26523e(mediaEntity17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes17 = ((Song) mediaEntity17).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes17, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded = ((ItemLibraryAttributes) libraryAttributes17).getDateAdded();
                        loop1: while (true) {
                            j10 = dateAdded;
                            do {
                                if (it.hasNext()) {
                                    break loop1;
                                    break loop1;
                                }
                                MediaEntity mediaEntity18 = (MediaEntity) it.next();
                                C19981l.m26523e(mediaEntity18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes18 = ((Song) mediaEntity18).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes18, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateAdded = ((ItemLibraryAttributes) libraryAttributes18).getDateAdded();
                            } while (j10 >= dateAdded);
                        }
                        it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity19 = (MediaEntity) it2.next();
                        C19981l.m26523e(mediaEntity19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes19 = ((Song) mediaEntity19).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes19, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateAdded2 = ((ItemLibraryAttributes) libraryAttributes19).getDateAdded();
                        loop3: while (true) {
                            j11 = dateAdded2;
                            do {
                                if (it2.hasNext()) {
                                    break loop3;
                                    break loop3;
                                }
                                MediaEntity mediaEntity20 = (MediaEntity) it2.next();
                                C19981l.m26523e(mediaEntity20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes20 = ((Song) mediaEntity20).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes20, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateAdded2 = ((ItemLibraryAttributes) libraryAttributes20).getDateAdded();
                            } while (j11 <= dateAdded2);
                        }
                        it3 = arrayList.iterator();
                        if (it3.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity21 = (MediaEntity) it3.next();
                        C19981l.m26523e(mediaEntity21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes21 = ((Song) mediaEntity21).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes21, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed = ((ItemLibraryAttributes) libraryAttributes21).getDatePlayed();
                        loop5: while (true) {
                            j12 = datePlayed;
                            do {
                                if (it3.hasNext()) {
                                    break loop5;
                                    break loop5;
                                }
                                MediaEntity mediaEntity22 = (MediaEntity) it3.next();
                                C19981l.m26523e(mediaEntity22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes22 = ((Song) mediaEntity22).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes22, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                datePlayed = ((ItemLibraryAttributes) libraryAttributes22).getDatePlayed();
                            } while (j12 >= datePlayed);
                        }
                        it4 = arrayList.iterator();
                        if (it4.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity23 = (MediaEntity) it4.next();
                        C19981l.m26523e(mediaEntity23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes23 = ((Song) mediaEntity23).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes23, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        datePlayed2 = ((ItemLibraryAttributes) libraryAttributes23).getDatePlayed();
                        loop7: while (true) {
                            j13 = datePlayed2;
                            do {
                                if (it4.hasNext()) {
                                    break loop7;
                                    break loop7;
                                }
                                MediaEntity mediaEntity24 = (MediaEntity) it4.next();
                                C19981l.m26523e(mediaEntity24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes24 = ((Song) mediaEntity24).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes24, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                datePlayed2 = ((ItemLibraryAttributes) libraryAttributes24).getDatePlayed();
                            } while (j13 <= datePlayed2);
                        }
                        it5 = arrayList.iterator();
                        if (it5.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity25 = (MediaEntity) it5.next();
                        C19981l.m26523e(mediaEntity25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes25 = ((Song) mediaEntity25).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes25, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount = ((ItemLibraryAttributes) libraryAttributes25).getPlayCount();
                        loop9: while (true) {
                            j14 = playCount;
                            do {
                                if (it5.hasNext()) {
                                    break loop9;
                                    break loop9;
                                }
                                MediaEntity mediaEntity110 = (MediaEntity) it5.next();
                                C19981l.m26523e(mediaEntity110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes110 = ((Song) mediaEntity110).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes110, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                playCount = ((ItemLibraryAttributes) libraryAttributes110).getPlayCount();
                            } while (j14 >= playCount);
                        }
                        it6 = arrayList.iterator();
                        if (it6.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity111 = (MediaEntity) it6.next();
                        C19981l.m26523e(mediaEntity111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes111 = ((Song) mediaEntity111).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes111, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        playCount2 = ((ItemLibraryAttributes) libraryAttributes111).getPlayCount();
                        loop11: while (true) {
                            j15 = playCount2;
                            do {
                                if (it6.hasNext()) {
                                    break loop11;
                                    break loop11;
                                }
                                MediaEntity mediaEntity112 = (MediaEntity) it6.next();
                                C19981l.m26523e(mediaEntity112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes112 = ((Song) mediaEntity112).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes112, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                playCount2 = ((ItemLibraryAttributes) libraryAttributes112).getPlayCount();
                            } while (j15 <= playCount2);
                        }
                        it7 = arrayList.iterator();
                        if (it7.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity113 = (MediaEntity) it7.next();
                        C19981l.m26523e(mediaEntity113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes113 = ((Song) mediaEntity113).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes113, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded = ((ItemLibraryAttributes) libraryAttributes113).getDateDownloaded();
                        loop13: while (true) {
                            j16 = dateDownloaded;
                            do {
                                if (it7.hasNext()) {
                                    break loop13;
                                    break loop13;
                                }
                                MediaEntity mediaEntity114 = (MediaEntity) it7.next();
                                C19981l.m26523e(mediaEntity114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes114 = ((Song) mediaEntity114).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes114, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateDownloaded = ((ItemLibraryAttributes) libraryAttributes114).getDateDownloaded();
                            } while (j16 >= dateDownloaded);
                        }
                        it8 = arrayList.iterator();
                        if (it8.hasNext()) {
                            throw new NoSuchElementException();
                        }
                        MediaEntity mediaEntity115 = (MediaEntity) it8.next();
                        C19981l.m26523e(mediaEntity115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                        LibraryAttributes libraryAttributes115 = ((Song) mediaEntity115).getLibraryAttributes();
                        C19981l.m26523e(libraryAttributes115, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                        dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes115).getDateDownloaded();
                        while (true) {
                            j17 = dateDownloaded2;
                            do {
                                if (it8.hasNext()) {
                                    List listM14418E1 = C10083v.m14418E0(arrayList, new Comparator() { // from class: com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder$queryTracksByRelevance$$inlined$sortedByDescending$1
                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.util.Comparator
                                        public final int compare(T t9, T t10) {
                                            MediaEntity mediaEntity116 = (MediaEntity) t10;
                                            Song song = mediaEntity116 instanceof Song ? (Song) mediaEntity116 : null;
                                            LibraryAttributes libraryAttributes116 = song != null ? song.getLibraryAttributes() : null;
                                            C19981l.m26523e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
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
                                            C19981l.m26523e(libraryAttributes117, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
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
                                            return C13017o.m16732g(dValueOf, Double.valueOf(itemLibraryAttributes2.getRelevanceScore()));
                                        }
                                    });
                                    listM14418E1.size();
                                    MediaApiResponse mediaApiResponse8 = new MediaApiResponse();
                                    mediaApiResponse8.setData((MediaEntity[]) listM14418E1.toArray(new MediaEntity[0]));
                                    return mediaApiResponse8;
                                }
                                MediaEntity mediaEntity116 = (MediaEntity) it8.next();
                                C19981l.m26523e(mediaEntity116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.Song");
                                LibraryAttributes libraryAttributes116 = ((Song) mediaEntity116).getLibraryAttributes();
                                C19981l.m26523e(libraryAttributes116, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes");
                                dateDownloaded2 = ((ItemLibraryAttributes) libraryAttributes116).getDateDownloaded();
                            } while (j17 <= dateDownloaded2);
                        }
                    }
                }
            }
            return enumC18475a;
        } catch (Throwable th5) {
            abstractC10525l.release();
            Unit unit12 = Unit.f64582a;
            throw th5;
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        abstractC10525l = (AbstractC10525l) objM32194b;
    }

    public final InterfaceC4864g<C24320c> cloudServiceFlow() {
        C7846b c7846bMo15061A;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (c7846bMo15061A = mediaLibraryMlInstance.mo15061A()) == null) {
            return null;
        }
        return C25772j.m32193a(c7846bMo15061A);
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
    */
    public final Object getLibraryContainerSize(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super Integer> continuation) {
        C132791 c132791;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15082e;
        if (continuation instanceof C132791) {
            c132791 = (C132791) continuation;
            int i10 = c132791.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132791.label = i10 - Integer.MIN_VALUE;
            } else {
                c132791 = new C132791(continuation);
            }
        } else {
            c132791 = new C132791(continuation);
        }
        Object objM32194b = c132791.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132791.label;
        if (i11 != 0) {
            if (i11 == 1) {
                C8541r.m11034b(objM32194b);
                return new Integer(((AbstractC10525l) objM32194b).getItemCount());
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM32194b);
            return new Integer(((AbstractC10525l) objM32194b).getItemCount());
        }
        C8541r.m11034b(objM32194b);
        MediaLibrary.EnumC10500e enumC10500eM5648c = c3651d.m5648c();
        int i12 = enumC10500eM5648c == null ? -1 : WhenMappings.$EnumSwitchMapping$0[enumC10500eM5648c.ordinal()];
        if (i12 == 1) {
            MediaLibrary mediaLibraryMlInstance = mlInstance();
            abstractC25927mMo15082e = mediaLibraryMlInstance != null ? mediaLibraryMlInstance.mo15082e(c3651d, interfaceC3919g) : null;
            c132791.label = 1;
            objM32194b = C25772j.m32194b(abstractC25927mMo15082e, c132791);
        } else {
            if (i12 != 2) {
                return null;
            }
            MediaLibrary mediaLibraryMlInstance2 = mlInstance();
            abstractC25927mMo15082e = mediaLibraryMlInstance2 != null ? mediaLibraryMlInstance2.mo15081d(c3651d, interfaceC3919g) : null;
            c132791.label = 2;
            objM32194b = C25772j.m32194b(abstractC25927mMo15082e, c132791);
        }
        return enumC18475a;
    }

    public final InterfaceC4864g<C23672c> libraryEntityChangedFlow() {
        C7846b c7846bMo15101y;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (c7846bMo15101y = mediaLibraryMlInstance.mo15101y()) == null) {
            return null;
        }
        return C25772j.m32193a(c7846bMo15101y);
    }

    public final InterfaceC4864g<UpdateLibraryEvent> libraryLoadFlow() {
        C7847c c7847cMo15086i;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (c7847cMo15086i = mediaLibraryMlInstance.mo15086i()) == null) {
            return null;
        }
        return C25772j.m32193a(c7847cMo15086i);
    }

    public final MediaLibrary mlInstance() {
        return C10503a.m15114d0();
    }

    public final InterfaceC4864g<AbstractC10525l> playbackHistoryFlow() {
        C7846b c7846bMo15077S;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (c7846bMo15077S = mediaLibraryMlInstance.mo15077S()) == null) {
            return null;
        }
        return C25772j.m32193a(c7846bMo15077S);
    }

    public final Object queryAlbumsFromArtist(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ALBUMS_FROM_ARTIST, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryAlbumsFromComposer(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ALBUMS_FROM_COMPOSER, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryAlbumsFromGenre(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ALBUMS_FROM_GENRE, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryAlbumsFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ALBUMS_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryArtistsFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ARTISTS_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryArtworkForItems(List<? extends C3651d> list, Continuation<? super C23670a> continuation) {
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        return C25772j.m32195c(mediaLibraryMlInstance != null ? mediaLibraryMlInstance.mo15093q(list) : null, new C5649z1(4), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v2, types: [T, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r12v3, types: [T, java.util.LinkedHashMap] */
    public final Object queryByRelevance(List<? extends MediaLibrary.EnumC10500e> list, Continuation<? super Map<MediaLibrary.EnumC10500e, MediaApiResponse>> continuation) {
        C132851 c132851;
        C19964F c19964f;
        if (continuation instanceof C132851) {
            c132851 = (C132851) continuation;
            int i10 = c132851.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c132851.label = i10 - Integer.MIN_VALUE;
            } else {
                c132851 = new C132851(continuation);
            }
        } else {
            c132851 = new C132851(continuation);
        }
        Object obj = c132851.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c132851.label;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            c19964fM4050a.f64587a = new LinkedHashMap();
            C19964F c19964f2 = new C19964F();
            c19964f2.f64587a = new LinkedHashMap();
            C132862 c132862 = new C132862(C10083v.m14426M0(C10083v.m14433R0(list)), c19964f2, this, c19964fM4050a, null);
            c132851.L$0 = c19964fM4050a;
            c132851.label = 1;
            if (C4054H.m6146e(c132862, c132851) == enumC18475a) {
                return enumC18475a;
            }
            c19964f = c19964fM4050a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f = (C19964F) c132851.L$0;
            C8541r.m11034b(obj);
        }
        return c19964f.f64587a;
    }

    public final Object queryComposersFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.COMPOSERS_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryEntitiesFromLibrary(Map<MediaLibrary.EnumC10500e, ? extends InterfaceC3919g> map, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.NONE, null, null, null, map, 0, continuation, 46, null);
    }

    public final Object queryGenresFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.GENRES_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryItemMetadata(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ITEM_METADATA, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryItemsFromAlbum(C3651d c3651d, InterfaceC3919g interfaceC3919g, int i10, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ITEMS_FROM_ALBUM, interfaceC3919g, c3651d, null, null, i10, continuation, 24, null);
    }

    public final Object queryItemsFromArtist(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ITEMS_FROM_ARTIST, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryItemsFromComposer(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ITEMS_FROM_COMPOSER, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryItemsFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ITEMS_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryItemsFromPlaylist(C3651d c3651d, InterfaceC3919g interfaceC3919g, int i10, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ITEMS_FROM_PLAYLIST, interfaceC3919g, c3651d, null, null, i10, continuation, 24, null);
    }

    public final Object queryItemsMetadata(List<? extends C3651d> list, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.ITEMS_METADATA, interfaceC3919g, null, list, null, 0, continuation, 52, null);
    }

    public final Object queryPlaylistFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.PLAYLISTS_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryTVEpisodesFromSeason(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.TVEPISODES_FROM_SEASON, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryTVSeasonsFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.TVSEASONS_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final Object queryTVSeasonsFromShow(C3651d c3651d, InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.TVSEASONS_FROM_SHOW, interfaceC3919g, c3651d, null, null, 0, continuation, 56, null);
    }

    public final Object queryTVShowsFromLibrary(InterfaceC3919g interfaceC3919g, Continuation<? super MediaApiResponse> continuation) {
        return getMediaApiResponse$default(this, AbstractC3920h.b.TVSHOWS_FROM_LIBRARY, interfaceC3919g, null, null, null, 0, continuation, 60, null);
    }

    public final void setDefaultPageSize(int i10) {
        this.defaultPageSize = i10;
    }

    public final void setPageSize(int pageSize) {
        this.defaultPageSize = pageSize;
    }

    public final InterfaceC4864g<MediaLibrary.MediaLibraryState> stateFlow() {
        C7847c c7847cMo15083f;
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        if (mediaLibraryMlInstance == null || (c7847cMo15083f = mediaLibraryMlInstance.mo15083f()) == null) {
            return null;
        }
        return C25772j.m32193a(c7847cMo15083f);
    }

    public final Object queryArtworkForItems(List<? extends C3651d> list, MediaLibrary.EnumC10498c enumC10498c, boolean z10, Continuation<? super C23670a> continuation) {
        MediaLibrary mediaLibraryMlInstance = mlInstance();
        return C25772j.m32195c(mediaLibraryMlInstance != null ? mediaLibraryMlInstance.mo15099w(list, enumC10498c, z10) : null, new C0844a(6), continuation);
    }
}
