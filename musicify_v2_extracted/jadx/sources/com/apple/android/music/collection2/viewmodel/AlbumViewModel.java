package com.apple.android.music.collection2.viewmodel;

import C3.C0993k;
import C9.G;
import D7.s;
import D7.t;
import F7.C1122a;
import F7.C1123b;
import F7.C1124c;
import F7.C1125d;
import F7.C1126e;
import Gj.A;
import K.C1550o;
import N6.f;
import N6.g;
import N6.j;
import Nj.C1699g;
import Qj.C1829e;
import Qj.C1844t;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.u0;
import Qj.x0;
import Qj.z0;
import androidx.lifecycle.C2916n;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.c0;
import com.apple.android.music.collection.mediaapi.viewmodel.h;
import com.apple.android.music.collection.mediaapi.viewmodel.i;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent;
import com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.P0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.r;
import p042bi.H;
import p042bi.L;
import p042bi.n;
import p042bi.o;
import p042bi.p;
import p042bi.v;
import p042bi.x;
import p042bi.y;
import p202ja.T0;
import p513z7.a;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001{B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0%2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00104J\u0011\u00107\u001a\u0004\u0018\u000106H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020*2\u0006\u00102\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020*H\u0016¢\u0006\u0004\b<\u0010,J\u000f\u0010=\u001a\u00020*H\u0016¢\u0006\u0004\b=\u0010,J\u0017\u0010?\u001a\u00020*2\u0006\u0010>\u001a\u00020\u001eH\u0016¢\u0006\u0004\b?\u0010@J\"\u0010C\u001a\u00020*2\b\u0010A\u001a\u0004\u0018\u00010\u001c2\u0006\u0010B\u001a\u00020\u001eH\u0096@¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020*H\u0016¢\u0006\u0004\bE\u0010,J\u0012\u0010G\u001a\u0004\u0018\u00010FH\u0096@¢\u0006\u0004\bG\u0010HJ\u0017\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u0004\u0018\u00010\u000e2\u0006\u0010N\u001a\u00020IH\u0016¢\u0006\u0004\bO\u0010PJ\u001b\u0010S\u001a\u0004\u0018\u00010\u00022\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u000206H\u0002¢\u0006\u0004\bU\u00108J\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\bV\u0010)J\u000f\u0010W\u001a\u00020*H\u0002¢\u0006\u0004\bW\u0010,J\u0019\u0010Y\u001a\u00020\u000e2\b\u0010X\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020*2\b\u0010[\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0!2\b\u0010^\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b`\u0010$R \u0010b\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020I0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR!\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000e0i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR!\u0010s\u001a\b\u0012\u0004\u0012\u00020\u000e0o8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010rR'\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0!0o8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bt\u0010k\u001a\u0004\bu\u0010rR\u0013\u0010y\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006|"}, d2 = {"Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;", "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;", "Lcom/apple/android/music/mediaapi/models/Album;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "shouldLogPageEvent", "()Z", "Landroidx/lifecycle/H;", "loadDataFromRepo", "()Landroidx/lifecycle/H;", "entity", "LB7/d;", "transformToHeaderMetadata", "(Lcom/apple/android/music/mediaapi/models/Album;)LB7/d;", "LA7/a;", "transformToFooter", "(Lcom/apple/android/music/mediaapi/models/Album;)LA7/a;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entityTracks", "", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "LD7/h;", "transformToTrackList", "(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;", "Lkotlin/Pair;", "getLibraryItemCounts", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;", "hasPlayableTracks", "(Lcom/apple/android/music/mediaapi/models/Album;)Z", "", "onPageDataSourceInitiated", "()V", "playInAddMusicMode", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "onContainerRemovedFromLibrary", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "onTracksRemovedFromLibrary", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "buildResyncQueryCmd", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onTracksOfflineRemoved", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "onContainerOfflineRemoved", "onContainerDownloadsSettled", "likeState", "onContainerFavoriteUpdated", "(I)V", LookupType.ITEM, "pos", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCollectionAddedToMediaLibrary", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "fetchLibraryAttributesFromSource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "getViewRelationship", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponse", "handleAlbumResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;", "buildAlbumQueryCmd", "shouldShowCompleteAlbumRow", "publishShowCompleteAlbumRow", "contentType", "allowsFavoriteState", "(Ljava/lang/Integer;)Z", "adamId", "removeTracksFromData", "(Ljava/lang/String;)V", Relationship.ALBUM_RELATIONSHIP_KEY, "LC7/a;", "buildSortedViews", "", "extraMap", "Ljava/util/Map;", "hasLoggedPageEvent", "Z", "Lz7/a;", "mapper", "Lz7/a;", "LQj/j0;", "_showCompleteAlbumRowVisible$delegate", "Lai/k;", "get_showCompleteAlbumRowVisible", "()LQj/j0;", "_showCompleteAlbumRowVisible", "LQj/x0;", "showCompleteAlbumRowVisible$delegate", "getShowCompleteAlbumRowVisible", "()LQj/x0;", "showCompleteAlbumRowVisible", "sortedViews$delegate", "getSortedViews", "sortedViews", "getCurrentAlbum", "()Lcom/apple/android/music/mediaapi/models/Album;", "currentAlbum", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AlbumViewModel extends BaseCollectionViewModel<Album> {
    public static final int $stable = 8;
    private static final String TAG = "AlbumViewModel";

    /* JADX INFO: renamed from: _showCompleteAlbumRowVisible$delegate, reason: from kotlin metadata */
    private final k _showCompleteAlbumRowVisible;
    private final Map<String, String> extraMap;
    private boolean hasLoggedPageEvent;
    private final a mapper;

    /* JADX INFO: renamed from: showCompleteAlbumRowVisible$delegate, reason: from kotlin metadata */
    private final k showCompleteAlbumRowVisible;

    /* JADX INFO: renamed from: sortedViews$delegate, reason: from kotlin metadata */
    private final k sortedViews;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel", f = "AlbumViewModel.kt", l = {BR.showcaseFootnoteVisibility}, m = "fetchLibraryAttributesFromSource")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f39826a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f39828c;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39826a = obj;
            this.f39828c |= Integer.MIN_VALUE;
            return AlbumViewModel.this.fetchLibraryAttributesFromSource(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel", f = "AlbumViewModel.kt", l = {386}, m = "onTrackAddedToLibrary")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaEntity f39829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f39830b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f39832d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f39830b = obj;
            this.f39832d |= Integer.MIN_VALUE;
            return AlbumViewModel.this.onTrackAddedToLibrary(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC1832g<Album> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g f39833a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f39834a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel$sortedViews_delegate$lambda$14$$inlined$map$1$2", f = "AlbumViewModel.kt", l = {50}, m = "emit")
            public static final class C0467a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f39835a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39836b;

                public C0467a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f39835a = obj;
                    this.f39836b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h) {
                this.f39834a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0467a c0467a;
                if (continuation instanceof C0467a) {
                    c0467a = (C0467a) continuation;
                    int i10 = c0467a.f39836b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0467a.f39836b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0467a = new C0467a(continuation);
                    }
                } else {
                    c0467a = new C0467a(continuation);
                }
                Object obj2 = c0467a.f39835a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0467a.f39836b;
                if (i11 == 0) {
                    r.b(obj2);
                    Object first = ((Pair) obj).getFirst();
                    c0467a.f39836b = 1;
                    if (this.f39834a.emit(first, c0467a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public d(InterfaceC1832g interfaceC1832g) {
            this.f39833a = interfaceC1832g;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super Album> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f39833a.collect(new a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC1832g<List<? extends C7.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1829e f39838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AlbumViewModel f39839b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f39840a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AlbumViewModel f39841b;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel$sortedViews_delegate$lambda$14$$inlined$map$2$2", f = "AlbumViewModel.kt", l = {50}, m = "emit")
            public static final class C0468a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f39842a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f39843b;

                public C0468a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f39842a = obj;
                    this.f39843b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC1833h interfaceC1833h, AlbumViewModel albumViewModel) {
                this.f39840a = interfaceC1833h;
                this.f39841b = albumViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0468a c0468a;
                if (continuation instanceof C0468a) {
                    c0468a = (C0468a) continuation;
                    int i10 = c0468a.f39843b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0468a.f39843b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0468a = new C0468a(continuation);
                    }
                } else {
                    c0468a = new C0468a(continuation);
                }
                Object obj2 = c0468a.f39842a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0468a.f39843b;
                if (i11 == 0) {
                    r.b(obj2);
                    List listBuildSortedViews = this.f39841b.buildSortedViews((Album) obj);
                    c0468a.f39843b = 1;
                    if (this.f39840a.emit(listBuildSortedViews, c0468a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public e(C1829e c1829e, AlbumViewModel albumViewModel) {
            this.f39838a = c1829e;
            this.f39839b = albumViewModel;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super List<? extends C7.a>> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f39838a.collect(new a(interfaceC1833h, this.f39839b), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges, PageRenderEvent pageRenderEvent) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges, pageRenderEvent);
        l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.extraMap = H.s(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, v.j0(o.t("extendedAssetUrls", "popularity", "offers", "editorialArtwork", "editorialVideo"), ",", null, null, null, 62)), new Pair("include", v.j0(o.t(Relationship.RECORD_LABEL_RELATIONSHIP_KEY, Relationship.WORKS_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("relate[works]", "tracks"));
        this.mapper = new a();
        this._showCompleteAlbumRowVisible = p020ai.l.b(new C1122a(0));
        int i10 = 0;
        this.showCompleteAlbumRowVisible = p020ai.l.b(new C1123b(this, i10));
        this.sortedViews = p020ai.l.b(new C1124c(this, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 _showCompleteAlbumRowVisible_delegate$lambda$0() {
        return z0.a(Boolean.FALSE);
    }

    private final boolean allowsFavoriteState(Integer contentType) {
        if (contentType != null && contentType.intValue() == 4) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 6) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 3) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 1) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 36) {
            return true;
        }
        if (contentType != null && contentType.intValue() == 2) {
            return true;
        }
        return contentType != null && contentType.intValue() == 5;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0068  */
    private final MediaApiQueryCmd buildAlbumQueryCmd() {
        String strJ0;
        M6.d dVarC;
        LinkedHashMap linkedHashMapB = H.B(this.extraMap);
        if (isAddMusicMode().getValue().booleanValue()) {
            strJ0 = v.j0(C7.b.f1920b, ",", null, null, null, 62);
        } else {
            strJ0 = T0.d() ? v.j0(C7.b.f1921c, ",", null, null, null, 62) : v.j0(C7.b.f1919a, ",", null, null, null, 62);
        }
        linkedHashMapB.put("views", strJ0);
        Album album = new Album();
        String id2 = getId();
        if (id2 == null) {
            id2 = getCloudId();
        } else {
            if (id2.length() <= 0) {
                id2 = null;
            }
            if (id2 == null) {
                id2 = getCloudId();
            }
        }
        album.setId(id2);
        Long persistentId = getPersistentId();
        if (persistentId != null) {
            album.setPersistentId(persistentId.longValue());
        }
        album.setType(Type.ALBUMS.getType());
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = new MediaApiQueryCmd.Builder().forEntity(album).withUrlQueryParams(linkedHashMapB);
        f.a aVar = new f.a();
        aVar.f13177b = new j(500);
        if (getLaunchMode() != 1 || isAddMusicMode().getValue().booleanValue()) {
            aVar.f13181f = false;
            builderWithUrlQueryParams.withMediaLibraryQueryParams(new f(aVar)).withSources(L.q(1, 2)).withMergeStrategy(n.q0(new Integer[]{1, 2, 8})).withQueryResults(true);
        } else {
            if (getIsShowOfflineContentOnly()) {
                aVar.f13178c = g.a.Downloaded;
            }
            if (getFilterByEntity() != null && (dVarC = F9.o.c(getFilterByEntity())) != null) {
                List listSingletonList = Collections.singletonList(dVarC);
                l.f(listSingletonList, "singletonList(...)");
                aVar.f13159q = new M6.c(listSingletonList);
            }
            builderWithUrlQueryParams.withMediaLibraryQueryParams(new f(aVar)).withSources(L.q(2, 1)).withMergeStrategy(n.q0(new Integer[]{1, 8})).withQueryResults(true);
        }
        return builderWithUrlQueryParams.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List<C7.a>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final List<C7.a> buildSortedViews(Album album) {
        Map<String, Relationship> views;
        Meta meta;
        Views views2;
        String[] order;
        MediaEntity[] entities;
        ?? arrayList = x.f36258a;
        if (album != null && (views = album.getViews()) != null && (meta = album.getMeta()) != null && (views2 = meta.getViews()) != null && (order = views2.getOrder()) != null) {
            arrayList = new ArrayList();
            for (String str : order) {
                Relationship relationship = views.get(str);
                C7.a aVar = null;
                if (relationship != null && (entities = relationship.getEntities()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (MediaEntity mediaEntity : entities) {
                        if (mediaEntity.getAttributes() != null) {
                            arrayList2.add(mediaEntity);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        arrayList2 = null;
                    }
                    if (arrayList2 != null) {
                        if (isAddMusicMode().getValue().booleanValue() && !arrayList2.isEmpty()) {
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                if (((MediaEntity) it.next()).getContentType() == 6) {
                                    arrayList2 = null;
                                    break;
                                }
                            }
                        }
                        if (arrayList2 != null) {
                            String title = relationship.getTitle();
                            String next = relationship.getNext();
                            aVar = new C7.a(str, title, arrayList2, !(next == null || A.Q(next)));
                        }
                    }
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
        }
        return arrayList;
    }

    private final j0<Boolean> get_showCompleteAlbumRowVisible() {
        return (j0) this._showCompleteAlbumRowVisible.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Album handleAlbumResponse(MediaApiResponse mediaApiResponse) {
        h hVar;
        Error[] errors;
        Album data;
        Attributes attributes;
        Boolean hasExtendedUrls;
        Map<String, Relationship> relationships;
        Relationship relationship;
        if (mediaApiResponse != null) {
            recordPageResponse(mediaApiResponse);
        }
        MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        boolean zBooleanValue = false;
        if (data2 == null || data2.length == 0) {
            Album data3 = getData();
            String id2 = data3 != null ? data3.getId() : null;
            if (id2 == null || id2.length() == 0) {
                MutableLiveData<i> errorLiveData = getErrorLiveData();
                if (getLaunchMode() == 0 && mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    int length = errors.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            Integer status = errors[i10].getStatus();
                            int iIntValue = status != null ? status.intValue() : 0;
                            if (400 <= iIntValue && iIntValue < 500) {
                                hVar = h.CONTENT_NOT_AVAILABLE;
                                break;
                            }
                            i10++;
                        } else {
                            hVar = h.GENERIC_ERROR_WITH_RETRY;
                            break;
                        }
                    }
                } else {
                    hVar = h.GENERIC_ERROR_WITH_RETRY;
                    break;
                }
                errorLiveData.postValue(new i(hVar));
                setData(new Album());
            } else {
                C0993k.e();
            }
        } else {
            PageRenderEvent metricsPageRenderEvent = getMetricsPageRenderEvent();
            if (metricsPageRenderEvent != null) {
                Boolean fromCache = mediaApiResponse.getFromCache();
                metricsPageRenderEvent.setPrimaryDataResponseCached(fromCache != null ? fromCache.booleanValue() : false);
            }
            Object objS = n.S(data2);
            Album album = objS instanceof Album ? (Album) objS : null;
            setData(album);
            setIdsToIndex((album == null || (relationships = album.getRelationships()) == null || (relationship = relationships.get("tracks")) == null) ? null : relationship.getIdsToIndex());
            if (getUrl() == null) {
                Album data4 = getData();
                setUrl(data4 != null ? data4.getUrl() : null);
            }
            PageRenderEvent metricsPageRenderEvent2 = getMetricsPageRenderEvent();
            if (metricsPageRenderEvent2 != null) {
                metricsPageRenderEvent2.setPrimaryDataParseEndTime(System.currentTimeMillis());
            }
            onPageDataSourceInitiated();
            Album data5 = getData();
            if (data5 != null && (attributes = data5.getAttributes()) != null && (hasExtendedUrls = attributes.getHasExtendedUrls()) != null) {
                zBooleanValue = hasExtendedUrls.booleanValue();
            }
            if (zBooleanValue && getData() != null && (data = getData()) != null) {
                FastPlaybackCache fastPlaybackCache = W9.b.f24827a;
                W9.b.b(c0.a(this), data);
            }
        }
        return getData();
    }

    private final void publishShowCompleteAlbumRow() {
        j0<Boolean> j0Var = get_showCompleteAlbumRowVisible();
        Album data = getData();
        j0Var.setValue(Boolean.valueOf(data != null ? shouldShowCompleteAlbumRow(data) : false));
    }

    private final void removeTracksFromData(String adamId) {
        Album data;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Set<Integer> itemIndexesById = adamId != null ? getItemIndexesById(adamId) : null;
        Set<Integer> set = itemIndexesById;
        if (set == null || set.isEmpty() || (data = getData()) == null || (relationships = data.getRelationships()) == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int length = entities.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            MediaEntity mediaEntity = entities[i10];
            int i12 = i11 + 1;
            if (!itemIndexesById.contains(Integer.valueOf(i11))) {
                arrayList.add(mediaEntity);
            }
            i10++;
            i11 = i12;
        }
        MediaEntity[] mediaEntityArr = (MediaEntity[]) arrayList.toArray(new MediaEntity[0]);
        LinkedHashMap linkedHashMapH = G.h(mediaEntityArr, null);
        relationship.setEntities(mediaEntityArr);
        relationship.setIdsToIndex(linkedHashMapH);
        setIdsToIndex(linkedHashMapH);
        itemIndexesById.size();
        int length2 = mediaEntityArr.length;
    }

    private final boolean shouldShowCompleteAlbumRow(Album entity) {
        this.mapper.getClass();
        Pair pairA = a.a(entity);
        int iIntValue = ((Number) pairA.component1()).intValue();
        int iIntValue2 = ((Number) pairA.component2()).intValue();
        this.mapper.getClass();
        LibraryAttributes libraryAttributes = entity != null ? entity.getLibraryAttributes() : null;
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        return (iIntValue2 > (albumLibraryAttributes != null ? albumLibraryAttributes.getDownloadedItemCount() : 0) && getIsShowOfflineContentOnly()) || (iIntValue2 > iIntValue && getLaunchMode() == 1 && !isAddMusicMode().getValue().booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 showCompleteAlbumRowVisible_delegate$lambda$1(AlbumViewModel albumViewModel) {
        return Q0.f(albumViewModel.get_showCompleteAlbumRowVisible());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 sortedViews_delegate$lambda$14(AlbumViewModel albumViewModel) {
        d dVar = new d(C2916n.a(albumViewModel.getResult()));
        C1125d c1125d = new C1125d();
        C1550o c1550o = C1844t.f16209a;
        J.d(2, c1125d);
        return Q0.E(new e(C1844t.a(dVar, c1550o, c1125d), albumViewModel), c0.a(albumViewModel), u0.a.a(2), x.f36258a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sortedViews_delegate$lambda$14$lambda$12(Album album, Album album2) {
        return album == album2;
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public MediaApiQueryCmd buildResyncQueryCmd() {
        if (getData() == null || isAddMusicMode().getValue().booleanValue()) {
            return null;
        }
        return buildAlbumQueryCmd();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public Object fetchLibraryAttributesFromSource(Continuation<? super LibraryAttributes> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f39828c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f39828c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objQueryLibraryAttributesFromSource = bVar.f39826a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f39828c;
        if (i11 == 0) {
            r.b(objQueryLibraryAttributesFromSource);
            MediaEntity data = getData();
            bVar.f39828c = 1;
            objQueryLibraryAttributesFromSource = queryLibraryAttributesFromSource(data, bVar);
            if (objQueryLibraryAttributesFromSource == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objQueryLibraryAttributesFromSource);
        }
        if (objQueryLibraryAttributesFromSource instanceof AlbumLibraryAttributes) {
            return (AlbumLibraryAttributes) objQueryLibraryAttributesFromSource;
        }
        return null;
    }

    public final Album getCurrentAlbum() {
        return getData();
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public Pair<Integer, Integer> getLibraryItemCounts(MediaEntity entity) {
        this.mapper.getClass();
        return a.a(entity);
    }

    public final J9.a getPlaylistSession() {
        com.apple.android.music.viewmodel.a aVar = this.activityLevelAttributesReaderInterface;
        if (aVar != null) {
            return (J9.a) aVar.getAttributeValue(32, J9.a.class);
        }
        return null;
    }

    public final x0<Boolean> getShowCompleteAlbumRowVisible() {
        return (x0) this.showCompleteAlbumRowVisible.getValue();
    }

    public final x0<List<C7.a>> getSortedViews() {
        return (x0) this.sortedViews.getValue();
    }

    public final Relationship getViewRelationship(String key) {
        Map<String, Relationship> views;
        l.g(key, "key");
        Album data = getData();
        if (data == null || (views = data.getViews()) == null) {
            return null;
        }
        return views.get(key);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.g
    public Boolean isDirectlyRelatedContent(String viewKey) {
        l.g(viewKey, "viewKey");
        if (isAddMusicMode().getValue().booleanValue()) {
            return null;
        }
        if (C7.b.f1922d.contains(viewKey)) {
            return Boolean.TRUE;
        }
        if (C7.b.f1921c.contains(viewKey)) {
            return Boolean.FALSE;
        }
        return null;
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public androidx.lifecycle.H<Album> loadDataFromRepo() {
        MediaApiQueryCmd mediaApiQueryCmdBuildAlbumQueryCmd = buildAlbumQueryCmd();
        PageRenderEvent metricsPageRenderEvent = getMetricsPageRenderEvent();
        if (metricsPageRenderEvent != null) {
            metricsPageRenderEvent.setPrimaryDataRequestStartTime(System.currentTimeMillis());
        }
        return Transformations.a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuildAlbumQueryCmd), new C1126e(this, 0));
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.g
    public void onCollectionAddedToMediaLibrary() {
        Objects.toString(getData());
        updateLibraryAttributesForItem(getData());
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerDownloadsSettled() {
        if (getIsShowOfflineContentOnly()) {
            reloadData();
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerFavoriteUpdated(int likeState) {
        Album data = getData();
        LibraryAttributes libraryAttributes = data != null ? data.getLibraryAttributes() : null;
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes != null) {
            albumLibraryAttributes.setLikedState(likeState);
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerOfflineRemoved() {
        if (getLaunchMode() == 1 && getIsShowOfflineContentOnly()) {
            postError(new i(h.CONTAINER_REMOVED_FROM_LIB));
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onContainerRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        l.g(e10, "e");
        Album data = getData();
        CollectionItemView collectionItemView$default = data != null ? MediaEntity.toCollectionItemView$default(data, null, 1, null) : null;
        BaseContentItem baseContentItem = collectionItemView$default instanceof BaseContentItem ? (BaseContentItem) collectionItemView$default : null;
        if (com.apple.android.music.download.controller.a.l() && com.apple.android.music.download.controller.a.n(baseContentItem)) {
            com.apple.android.music.download.controller.a.p();
            try {
                com.apple.android.music.download.controller.a.b(baseContentItem);
                com.apple.android.music.download.controller.a.r();
            } catch (Throwable th2) {
                com.apple.android.music.download.controller.a.r();
                throw th2;
            }
        }
        if (getLaunchMode() == 1) {
            postError(new i(h.CONTAINER_REMOVED_FROM_LIB));
        } else {
            reloadData();
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public void onPageDataSourceInitiated() {
        super.onPageDataSourceInitiated();
        publishShowCompleteAlbumRow();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.g
    public Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation<? super Unit> continuation) throws Exception {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i11 = cVar.f39832d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f39832d = i11 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objA = cVar.f39830b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = cVar.f39832d;
        if (i12 == 0) {
            r.b(objA);
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
            BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
            if (baseContentItem == null) {
                if (mediaEntity != null) {
                    mediaEntity.getId();
                }
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                return Unit.f62964a;
            }
            m<Long> mVarN = F9.o.n(baseContentItem);
            cVar.f39829a = mediaEntity;
            cVar.f39832d = 1;
            objA = P0.a(mVarN, cVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaEntity = cVar.f39829a;
            r.b(objA);
        }
        l.f(objA, "toSuspendable(...)");
        long jLongValue = ((Number) objA).longValue();
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (libraryAttributes != null) {
            libraryAttributes.setPersistentId(jLongValue);
        }
        return Unit.f62964a;
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onTracksOfflineRemoved(RemoveOfflineAvailableSuccessMLEvent e10) {
        l.g(e10, "e");
        if (getIsShowOfflineContentOnly()) {
            reloadData();
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, F7.q
    public void onTracksRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        l.g(e10, "e");
        if (getLaunchMode() != 1) {
            return;
        }
        Album data = getData();
        LibraryAttributes libraryAttributes = data != null ? data.getLibraryAttributes() : null;
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        Integer numValueOf = albumLibraryAttributes != null ? Integer.valueOf(albumLibraryAttributes.getLibraryItemCount()) : null;
        if (numValueOf == null) {
            return;
        }
        if (numValueOf.intValue() <= 0) {
            postError(new i(h.CONTAINER_REMOVED_FROM_LIB));
        } else {
            removeTracksFromData(e10.f3287a);
            refreshData();
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public void playInAddMusicMode() {
        Album data = getData();
        if (data == null) {
            return;
        }
        E7.i playbackHelper = getPlaybackHelper();
        MediaEntity[] trackEntities = data.getTrackEntities();
        J9.a playlistSession = getPlaylistSession();
        p413u3.a aVarA = c0.a(this);
        playbackHelper.getClass();
        if (playlistSession == null || trackEntities == null || trackEntities.length == 0) {
            return;
        }
        C1699g.c(aVarA, null, null, new E7.h(playlistSession, trackEntities, data, null), 3);
    }

    public final boolean shouldLogPageEvent() {
        if (this.hasLoggedPageEvent) {
            return false;
        }
        Album currentAlbum = getCurrentAlbum();
        String id2 = currentAlbum != null ? currentAlbum.getId() : null;
        if (id2 == null || id2.length() == 0) {
            return false;
        }
        this.hasLoggedPageEvent = true;
        return true;
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public int getTrackCount(Album entity, MediaEntity[] entityTracks) {
        l.g(entity, "entity");
        a aVar = this.mapper;
        int launchMode = getLaunchMode();
        boolean zBooleanValue = isAddMusicMode().getValue().booleanValue();
        aVar.getClass();
        return a.b(entity, entityTracks, launchMode, zBooleanValue);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public boolean hasPlayableTracks(Album entity) {
        l.g(entity, "entity");
        MediaEntity[] trackEntities = entity.getTrackEntities();
        return !(trackEntities == null || trackEntities.length == 0);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public A7.a transformToFooter(Album entity) {
        Long durationInMillis;
        ArrayList arrayList;
        String str;
        Date releaseDate;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity[] entities;
        Attributes attributes;
        String name;
        Relationship relationship2;
        l.g(entity, "entity");
        a aVar = this.mapper;
        int launchMode = getLaunchMode();
        boolean zBooleanValue = isAddMusicMode().getValue().booleanValue();
        aVar.getClass();
        Map<String, Relationship> relationships2 = entity.getRelationships();
        int iB = a.b(entity, (relationships2 == null || (relationship2 = relationships2.get("tracks")) == null) ? null : relationship2.getEntities(), launchMode, zBooleanValue);
        long jLongValue = 0;
        if (launchMode == 1 && !zBooleanValue && (entity.getLibraryAttributes() instanceof AlbumLibraryAttributes)) {
            LibraryAttributes libraryAttributes = entity.getLibraryAttributes();
            AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
            if (albumLibraryAttributes != null) {
                jLongValue = albumLibraryAttributes.getLibraryDurationInMillis();
            }
        } else {
            Attributes attributes2 = entity.getAttributes();
            if (attributes2 != null && (durationInMillis = attributes2.getDurationInMillis()) != null) {
                jLongValue = durationInMillis.longValue();
            }
        }
        if (zBooleanValue || (!(launchMode == 0 || launchMode == 1) || (relationships = entity.getRelationships()) == null || (relationship = relationships.get(Relationship.RECORD_LABEL_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null)) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (MediaEntity mediaEntity : entities) {
                String id2 = mediaEntity.getId();
                A7.b bVar = (id2 == null || (attributes = mediaEntity.getAttributes()) == null || (name = attributes.getName()) == null) ? null : new A7.b(id2, name);
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            arrayList = arrayList2;
        }
        Attributes attributes3 = entity.getAttributes();
        boolean zC = attributes3 != null ? l.c(attributes3.getIsMasteredForItunes(), Boolean.TRUE) : false;
        Attributes attributes4 = entity.getAttributes();
        if (attributes4 == null || (releaseDate = attributes4.getReleaseDate()) == null) {
            str = null;
        } else {
            String str2 = DateFormat.getDateInstance(1, Locale.getDefault()).format(releaseDate);
            l.f(str2, "format(...)");
            str = str2;
        }
        Attributes attributes5 = entity.getAttributes();
        return new A7.a.C0004a(iB, jLongValue, zC, str, attributes5 != null ? attributes5.getCopyright() : null, arrayList);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public B7.d transformToHeaderMetadata(Album entity) {
        String strValueOf;
        EditorialNotes editorialNotes;
        String[] genreNames;
        String str;
        String artistName;
        String name;
        l.g(entity, "entity");
        this.mapper.getClass();
        Attributes attributes = entity.getAttributes();
        Date releaseDate = attributes != null ? attributes.getReleaseDate() : null;
        Attributes attributes2 = entity.getAttributes();
        String str2 = (attributes2 == null || (name = attributes2.getName()) == null) ? "" : name;
        Attributes attributes3 = entity.getAttributes();
        String str3 = (attributes3 == null || (artistName = attributes3.getArtistName()) == null) ? "" : artistName;
        Attributes attributes4 = entity.getAttributes();
        String str4 = (attributes4 == null || (genreNames = attributes4.getGenreNames()) == null || (str = (String) n.W(0, genreNames)) == null || A.Q(str)) ? null : str;
        if (releaseDate != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(releaseDate);
            strValueOf = String.valueOf(calendar.get(1));
        } else {
            strValueOf = null;
        }
        boolean z10 = releaseDate != null && releaseDate.after(new Date());
        Attributes attributes5 = entity.getAttributes();
        String standard = (attributes5 == null || (editorialNotes = attributes5.getEditorialNotes()) == null) ? null : editorialNotes.getStandard();
        Attributes attributes6 = entity.getAttributes();
        return new B7.d.a(str2, str3, str4, strValueOf, z10, standard, attributes6 != null ? attributes6.getAudioTraits() : null, entity.isExplicit());
    }

    /* JADX WARN: Code duplicated, block: B:105:0x023c  */
    /* JADX WARN: Code duplicated, block: B:112:0x0262  */
    /* JADX WARN: Code duplicated, block: B:116:0x027b  */
    /* JADX WARN: Code duplicated, block: B:117:0x027e  */
    /* JADX WARN: Code duplicated, block: B:144:0x030e  */
    /* JADX WARN: Code duplicated, block: B:147:0x0315  */
    /* JADX WARN: Code duplicated, block: B:156:0x032d  */
    /* JADX WARN: Code duplicated, block: B:159:0x034f  */
    /* JADX WARN: Code duplicated, block: B:160:0x0352  */
    /* JADX WARN: Code duplicated, block: B:166:0x036f  */
    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public List<D7.h> transformToTrackList(Album entity) {
        Relationship relationship;
        MediaEntity[] entities;
        LinkedHashMap linkedHashMap;
        Object it;
        Map mapA;
        Attributes attributes;
        Integer discNumber;
        String name;
        String str;
        String str2;
        String artistName;
        String str3;
        boolean z10;
        boolean z11;
        D7.h hVar;
        String str4;
        String artistName2;
        String composerName;
        String workName;
        l.g(entity, "entity");
        a aVar = this.mapper;
        String highlightedTrackId = getHighlightedTrackId();
        aVar.getClass();
        Map<String, Relationship> relationships = entity.getRelationships();
        if (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return x.f36258a;
        }
        Attributes attributes2 = entity.getAttributes();
        String artistName3 = attributes2 != null ? attributes2.getArtistName() : null;
        HashMap map = new HashMap();
        p064ci.c cVar = new p064ci.c();
        for (MediaEntity mediaEntity : entities) {
            String id2 = mediaEntity.getId();
            if (id2 != null) {
                Integer num = (Integer) map.get(id2);
                int iIntValue = num != null ? num.intValue() : 0;
                map.put(id2, Integer.valueOf(iIntValue + 1));
                cVar.put(new s(id2, iIntValue), mediaEntity);
            }
        }
        p064ci.c cVarB = cVar.b();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Object it2 = ((p064ci.d) cVarB.entrySet()).iterator();
        D7.b bVar = null;
        while (((ci.c.d) it2).hasNext()) {
            Map.Entry entry = (Map.Entry) ((ci.c.b) it2).next();
            s sVar = (s) entry.getKey();
            MediaEntity mediaEntity2 = (MediaEntity) entry.getValue();
            Attributes attributes3 = mediaEntity2.getAttributes();
            if (attributes3 == null || (workName = attributes3.getWorkName()) == null || A.Q(workName)) {
                workName = null;
            }
            if (workName != null) {
                if (!workName.equals(bVar != null ? bVar.f2678a : null)) {
                    bVar = new D7.b(workName, (bVar != null ? bVar.f2679b : -1) + 1);
                }
            }
            if (bVar != null) {
                Object linkedHashMap3 = linkedHashMap2.get(bVar);
                if (linkedHashMap3 == null) {
                    linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap2.put(bVar, linkedHashMap3);
                }
                ((Map) linkedHashMap3).put(sVar, mediaEntity2);
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            D7.b bVar2 = (D7.b) entry2.getKey();
            Map map2 = (Map) entry2.getValue();
            Collection collectionValues = map2.values();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(bVar2.f2679b);
            sb2.append(":");
            String str5 = bVar2.f2678a;
            sb2.append(str5);
            String string = sb2.toString();
            Collection collection = collectionValues;
            Iterator it3 = collection.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    str4 = null;
                    break;
                }
                Attributes attributes4 = ((MediaEntity) it3.next()).getAttributes();
                if (attributes4 == null || (composerName = attributes4.getComposerName()) == null || A.Q(composerName)) {
                    composerName = null;
                }
                if (composerName != null) {
                    str4 = composerName;
                    break;
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it4 = collection.iterator();
            while (it4.hasNext()) {
                Attributes attributes5 = ((MediaEntity) it4.next()).getAttributes();
                if (attributes5 == null || (artistName2 = attributes5.getArtistName()) == null || A.Q(artistName2)) {
                    artistName2 = null;
                }
                if (artistName2 != null) {
                    arrayList.add(artistName2);
                }
            }
            D7.a aVar2 = new D7.a(string, str5, str4, artistName3, v.U(arrayList));
            Iterator it5 = map2.keySet().iterator();
            while (it5.hasNext()) {
                linkedHashMap4.put((s) it5.next(), aVar2);
            }
        }
        p064ci.e eVar = (p064ci.e) cVarB.keySet();
        if (eVar.f37339a.isEmpty()) {
            linkedHashMap = new LinkedHashMap(p042bi.G.n(cVarB.f37327j));
            it = ((p064ci.d) cVarB.entrySet()).iterator();
            while (((ci.c.d) it).hasNext()) {
                Map.Entry entry3 = (Map.Entry) ((ci.c.b) it).next();
                Object key = entry3.getKey();
                attributes = ((MediaEntity) entry3.getValue()).getAttributes();
                if (attributes != null || (discNumber = attributes.getDiscNumber()) == null || discNumber.intValue() < 1) {
                    discNumber = null;
                }
                linkedHashMap.put(key, discNumber);
            }
            if (v.U(v.Z(linkedHashMap.values())).size() <= 1) {
                mapA = y.f36259a;
            } else {
                mapA = D7.m.a(linkedHashMap, new D7.k(0));
            }
        } else {
            Object it6 = eVar.iterator();
            while (true) {
                if (!((ci.c.d) it6).hasNext()) {
                    linkedHashMap = new LinkedHashMap(p042bi.G.n(cVarB.f37327j));
                    it = ((p064ci.d) cVarB.entrySet()).iterator();
                    while (((ci.c.d) it).hasNext()) {
                        Map.Entry entry4 = (Map.Entry) ((ci.c.b) it).next();
                        Object key2 = entry4.getKey();
                        attributes = ((MediaEntity) entry4.getValue()).getAttributes();
                        if (attributes != null) {
                            discNumber = null;
                        } else {
                            discNumber = null;
                        }
                        linkedHashMap.put(key2, discNumber);
                    }
                    if (v.U(v.Z(linkedHashMap.values())).size() <= 1) {
                        mapA = y.f36259a;
                    } else {
                        mapA = D7.m.a(linkedHashMap, new D7.k(0));
                    }
                } else if (linkedHashMap4.containsKey((s) ((ci.c.e) it6).next())) {
                    Set setKeySet = cVarB.keySet();
                    int iN = p042bi.G.n(p.A(setKeySet, 10));
                    if (iN < 16) {
                        iN = 16;
                    }
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(iN);
                    Object it7 = ((p064ci.e) setKeySet).iterator();
                    while (((ci.c.d) it7).hasNext()) {
                        Object next = ((ci.c.e) it7).next();
                        linkedHashMap5.put(next, (D7.a) linkedHashMap4.get((s) next));
                    }
                    mapA = D7.m.a(linkedHashMap5, new D7.l(0));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Object it8 = ((p064ci.d) cVarB.entrySet()).iterator();
        while (((ci.c.d) it8).hasNext()) {
            Map.Entry entry5 = (Map.Entry) ((ci.c.b) it8).next();
            s sVar2 = (s) entry5.getKey();
            MediaEntity mediaEntity3 = (MediaEntity) entry5.getValue();
            Attributes attributes6 = mediaEntity3.getAttributes();
            if (attributes6 == null || (name = attributes6.getName()) == null) {
                hVar = null;
            } else {
                D7.a aVar3 = (D7.a) linkedHashMap4.get(sVar2);
                String str6 = sVar2.f2742a;
                Long persistentId = mediaEntity3.getPersistentId();
                Long l = (persistentId == null || persistentId.longValue() == 0) ? null : persistentId;
                if (aVar3 == null) {
                    str = null;
                } else {
                    str = null;
                    String strV = A.V(name, aVar3.f2674b.concat(": "));
                    if (A.Q(strV)) {
                        strV = null;
                    }
                    if (strV != null) {
                        str2 = strV;
                    }
                    artistName = attributes6.getArtistName();
                    if (artistName == null) {
                        str3 = str;
                    } else {
                        if (A.Q(artistName)) {
                            artistName = str;
                        }
                        if (artistName != null || (aVar3 == null ? artistName.equals(artistName3) : aVar3.f2677e.size() <= 1)) {
                            str3 = str;
                        } else {
                            str3 = artistName;
                        }
                    }
                    Long durationInMillis = attributes6.getDurationInMillis();
                    boolean zC = l.c(mediaEntity3.getType(), Type.MUSIC_VIDEOS.getType());
                    int contentType = mediaEntity3.getContentType();
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    boolean zIsPopular = mediaEntity3.isPopular();
                    if (aVar3 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    D7.n nVar = new D7.n(str6, l, str2, str3, contentType, durationInMillis, zC, zIsExplicit, zIsPopular, z10);
                    if (sVar2.f2742a.equals(highlightedTrackId) || sVar2.f2743b != 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    hVar = new D7.h(sVar2, z11, nVar, new t.c(attributes6.getTrackNumber()), (D7.j) mapA.get(sVar2), false);
                }
                str2 = name;
                artistName = attributes6.getArtistName();
                if (artistName == null) {
                    str3 = str;
                } else {
                    if (A.Q(artistName)) {
                        artistName = str;
                    }
                    if (artistName != null) {
                        str3 = str;
                    } else {
                        str3 = str;
                    }
                }
                Long durationInMillis2 = attributes6.getDurationInMillis();
                boolean zC2 = l.c(mediaEntity3.getType(), Type.MUSIC_VIDEOS.getType());
                int contentType2 = mediaEntity3.getContentType();
                boolean zIsExplicit2 = mediaEntity3.isExplicit();
                boolean zIsPopular2 = mediaEntity3.isPopular();
                if (aVar3 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                D7.n nVar2 = new D7.n(str6, l, str2, str3, contentType2, durationInMillis2, zC2, zIsExplicit2, zIsPopular2, z10);
                if (sVar2.f2742a.equals(highlightedTrackId)) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                hVar = new D7.h(sVar2, z11, nVar2, new t.c(attributes6.getTrackNumber()), (D7.j) mapA.get(sVar2), false);
            }
            if (hVar != null) {
                arrayList2.add(hVar);
            }
        }
        ArrayList arrayList3 = new ArrayList(p.A(arrayList2, 10));
        int i10 = 0;
        for (Object obj : arrayList2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                o.z();
                throw null;
            }
            D7.h hVar2 = (D7.h) obj;
            D7.h hVar3 = (D7.h) v.e0(i11, arrayList2);
            if ((hVar3 != null ? hVar3.f2695e : null) != null) {
                hVar2 = new D7.h(hVar2.f2691a, hVar2.f2692b, hVar2.f2693c, hVar2.f2694d, hVar2.f2695e, true);
            }
            arrayList3.add(hVar2);
            i10 = i11;
        }
        return arrayList3;
    }
}
