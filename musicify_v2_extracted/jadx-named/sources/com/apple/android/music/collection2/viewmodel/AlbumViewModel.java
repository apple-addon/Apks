package com.apple.android.music.collection2.viewmodel;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import bi.C10055G;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import ci.C10360c;
import ci.C10361d;
import ci.C10362e;
import com.apple.android.music.collection.mediaapi.viewmodel.C11155i;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11154h;
import com.apple.android.music.download.controller.C12357a;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12947Q0;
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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.fastplayback.FastPlaybackCache;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p007A7.C0089b;
import p007A7.InterfaceC0088a;
import p029B7.InterfaceC0259d;
import p047C3.C0532k;
import p051C7.C0564a;
import p051C7.C0565b;
import p053C9.C0584G;
import p073D7.C0795a;
import p073D7.C0796b;
import p073D7.C0802h;
import p073D7.C0805k;
import p073D7.C0806l;
import p073D7.C0807m;
import p073D7.C0808n;
import p073D7.C0813s;
import p073D7.InterfaceC0804j;
import p073D7.InterfaceC0814t;
import p095E7.C1011h;
import p095E7.C1012i;
import p1000zh.AbstractC25927m;
import p116F7.C1318a;
import p116F7.C1319b;
import p116F7.C1320c;
import p116F7.C1321d;
import p116F7.C1322e;
import p118F9.C1369o;
import p149Gj.C1708A;
import p201J9.InterfaceC2854a;
import p212K.C3034o;
import p259M6.C3650c;
import p259M6.C3651d;
import p280N6.C3918f;
import p280N6.C3922j;
import p280N6.InterfaceC3919g;
import p292Nj.C4101g;
import p355Qj.C4860e;
import p355Qj.C4890t;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4893u0;
import p355Qj.InterfaceC4899x0;
import p467W9.C7430b;
import p712ja.C19403T0;
import p890u3.C23408a;
import p991z7.C25754a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 z2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001{B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0014\u001a\u00020\u00022\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J%\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e0%2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020*2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00104J\u0011\u00107\u001a\u0004\u0018\u000106H\u0014¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020*2\u0006\u00102\u001a\u000209H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020*H\u0016¢\u0006\u0004\b<\u0010,J\u000f\u0010=\u001a\u00020*H\u0016¢\u0006\u0004\b=\u0010,J\u0017\u0010?\u001a\u00020*2\u0006\u0010>\u001a\u00020\u001eH\u0016¢\u0006\u0004\b?\u0010@J\"\u0010C\u001a\u00020*2\b\u0010A\u001a\u0004\u0018\u00010\u001c2\u0006\u0010B\u001a\u00020\u001eH\u0096@¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020*H\u0016¢\u0006\u0004\bE\u0010,J\u0012\u0010G\u001a\u0004\u0018\u00010FH\u0096@¢\u0006\u0004\bG\u0010HJ\u0017\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u0004\u0018\u00010\u000e2\u0006\u0010N\u001a\u00020IH\u0016¢\u0006\u0004\bO\u0010PJ\u001b\u0010S\u001a\u0004\u0018\u00010\u00022\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u000206H\u0002¢\u0006\u0004\bU\u00108J\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\bV\u0010)J\u000f\u0010W\u001a\u00020*H\u0002¢\u0006\u0004\bW\u0010,J\u0019\u0010Y\u001a\u00020\u000e2\b\u0010X\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020*2\b\u0010[\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\b\\\u0010]J\u001f\u0010`\u001a\b\u0012\u0004\u0012\u00020_0!2\b\u0010^\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b`\u0010$R \u0010b\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020I0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR!\u0010n\u001a\b\u0012\u0004\u0012\u00020\u000e0i8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR!\u0010s\u001a\b\u0012\u0004\u0012\u00020\u000e0o8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010rR'\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020_0!0o8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bt\u0010k\u001a\u0004\bu\u0010rR\u0013\u0010y\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\bw\u0010x¨\u0006|"}, m26487d2 = {"Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;", "Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;", "Lcom/apple/android/music/mediaapi/models/Album;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lcom/apple/android/music/figarometrics/events/PageRenderEvent;", "pageRenderEvent", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V", "", "shouldLogPageEvent", "()Z", "Landroidx/lifecycle/H;", "loadDataFromRepo", "()Landroidx/lifecycle/H;", "entity", "LB7/d;", "transformToHeaderMetadata", "(Lcom/apple/android/music/mediaapi/models/Album;)LB7/d;", "LA7/a;", "transformToFooter", "(Lcom/apple/android/music/mediaapi/models/Album;)LA7/a;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entityTracks", "", "getTrackCount", "(Lcom/apple/android/music/mediaapi/models/Album;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)I", "", "LD7/h;", "transformToTrackList", "(Lcom/apple/android/music/mediaapi/models/Album;)Ljava/util/List;", "Lkotlin/Pair;", "getLibraryItemCounts", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lkotlin/Pair;", "hasPlayableTracks", "(Lcom/apple/android/music/mediaapi/models/Album;)Z", "", "onPageDataSourceInitiated", "()V", "playInAddMusicMode", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;", "e", "onContainerRemovedFromLibrary", "(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V", "onTracksRemovedFromLibrary", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "buildResyncQueryCmd", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;", "Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;", "onTracksOfflineRemoved", "(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V", "onContainerOfflineRemoved", "onContainerDownloadsSettled", "likeState", "onContainerFavoriteUpdated", "(I)V", LookupType.ITEM, "pos", "onTrackAddedToLibrary", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCollectionAddedToMediaLibrary", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "fetchLibraryAttributesFromSource", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "key", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "getViewRelationship", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "viewKey", "isDirectlyRelatedContent", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "mediaApiResponse", "handleAlbumResponse", "(Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Lcom/apple/android/music/mediaapi/models/Album;", "buildAlbumQueryCmd", "shouldShowCompleteAlbumRow", "publishShowCompleteAlbumRow", "contentType", "allowsFavoriteState", "(Ljava/lang/Integer;)Z", "adamId", "removeTracksFromData", "(Ljava/lang/String;)V", Relationship.ALBUM_RELATIONSHIP_KEY, "LC7/a;", "buildSortedViews", "", "extraMap", "Ljava/util/Map;", "hasLoggedPageEvent", "Z", "Lz7/a;", "mapper", "Lz7/a;", "LQj/j0;", "_showCompleteAlbumRowVisible$delegate", "Lai/k;", "get_showCompleteAlbumRowVisible", "()LQj/j0;", "_showCompleteAlbumRowVisible", "LQj/x0;", "showCompleteAlbumRowVisible$delegate", "getShowCompleteAlbumRowVisible", "()LQj/x0;", "showCompleteAlbumRowVisible", "sortedViews$delegate", "getSortedViews", "sortedViews", "getCurrentAlbum", "()Lcom/apple/android/music/mediaapi/models/Album;", "currentAlbum", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AlbumViewModel extends BaseCollectionViewModel<Album> {
    public static final int $stable = 8;
    private static final String TAG = "AlbumViewModel";

    /* JADX INFO: renamed from: _showCompleteAlbumRowVisible$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k _showCompleteAlbumRowVisible;
    private final Map<String, String> extraMap;
    private boolean hasLoggedPageEvent;
    private final C25754a mapper;

    /* JADX INFO: renamed from: showCompleteAlbumRowVisible$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k showCompleteAlbumRowVisible;

    /* JADX INFO: renamed from: sortedViews$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k sortedViews;

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel", m24904f = "AlbumViewModel.kt", m24905l = {C13449BR.showcaseFootnoteVisibility}, m24906m = "fetchLibraryAttributesFromSource")
    public static final class C11218b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f41006a;

        /* JADX INFO: renamed from: c */
        public int f41008c;

        public C11218b(Continuation<? super C11218b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f41006a = obj;
            this.f41008c |= Integer.MIN_VALUE;
            return AlbumViewModel.this.fetchLibraryAttributesFromSource(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel", m24904f = "AlbumViewModel.kt", m24905l = {386}, m24906m = "onTrackAddedToLibrary")
    public static final class C11219c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public MediaEntity f41009a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f41010b;

        /* JADX INFO: renamed from: d */
        public int f41012d;

        public C11219c(Continuation<? super C11219c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f41010b = obj;
            this.f41012d |= Integer.MIN_VALUE;
            return AlbumViewModel.this.onTrackAddedToLibrary(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11220d implements InterfaceC4864g<Album> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4864g f41013a;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f41014a;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel$sortedViews_delegate$lambda$14$$inlined$map$1$2", m24904f = "AlbumViewModel.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26140a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f41015a;

                /* JADX INFO: renamed from: b */
                public int f41016b;

                public C26140a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f41015a = obj;
                    this.f41016b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h) {
                this.f41014a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26140a c26140a;
                if (continuation instanceof C26140a) {
                    c26140a = (C26140a) continuation;
                    int i10 = c26140a.f41016b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26140a.f41016b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26140a = new C26140a(continuation);
                    }
                } else {
                    c26140a = new C26140a(continuation);
                }
                Object obj2 = c26140a.f41015a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26140a.f41016b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    Object first = ((Pair) obj).getFirst();
                    c26140a.f41016b = 1;
                    if (this.f41014a.emit(first, c26140a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public C11220d(InterfaceC4864g interfaceC4864g) {
            this.f41013a = interfaceC4864g;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super Album> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f41013a.collect(new a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C11221e implements InterfaceC4864g<List<? extends C0564a>> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4860e f41018a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AlbumViewModel f41019b;

        /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f41020a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ AlbumViewModel f41021b;

            /* JADX INFO: renamed from: com.apple.android.music.collection2.viewmodel.AlbumViewModel$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.viewmodel.AlbumViewModel$sortedViews_delegate$lambda$14$$inlined$map$2$2", m24904f = "AlbumViewModel.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26141a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f41022a;

                /* JADX INFO: renamed from: b */
                public int f41023b;

                public C26141a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f41022a = obj;
                    this.f41023b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC4866h interfaceC4866h, AlbumViewModel albumViewModel) {
                this.f41020a = interfaceC4866h;
                this.f41021b = albumViewModel;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26141a c26141a;
                if (continuation instanceof C26141a) {
                    c26141a = (C26141a) continuation;
                    int i10 = c26141a.f41023b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26141a.f41023b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26141a = new C26141a(continuation);
                    }
                } else {
                    c26141a = new C26141a(continuation);
                }
                Object obj2 = c26141a.f41022a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26141a.f41023b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    List listBuildSortedViews = this.f41021b.buildSortedViews((Album) obj);
                    c26141a.f41023b = 1;
                    if (this.f41020a.emit(listBuildSortedViews, c26141a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public C11221e(C4860e c4860e, AlbumViewModel albumViewModel) {
            this.f41018a = c4860e;
            this.f41019b = albumViewModel;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super List<? extends C0564a>> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f41018a.collect(new a(interfaceC4866h, this.f41019b), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlbumViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges, PageRenderEvent pageRenderEvent) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges, pageRenderEvent);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.extraMap = C10056H.m14324s(new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, C10083v.m14454j0(C10076o.m14390t("extendedAssetUrls", "popularity", "offers", "editorialArtwork", "editorialVideo"), ",", null, null, null, 62)), new Pair("include", C10083v.m14454j0(C10076o.m14390t(Relationship.RECORD_LABEL_RELATIONSHIP_KEY, Relationship.WORKS_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("relate[works]", "tracks"));
        this.mapper = new C25754a();
        this._showCompleteAlbumRowVisible = C8535l.m11031b(new C1318a(0));
        int i10 = 0;
        this.showCompleteAlbumRowVisible = C8535l.m11031b(new C1319b(this, i10));
        this.sortedViews = C8535l.m11031b(new C1320c(this, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4871j0 _showCompleteAlbumRowVisible_delegate$lambda$0() {
        return C4903z0.m7132a(Boolean.FALSE);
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
        String strM14454j0;
        C3651d c3651dM2306c;
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(this.extraMap);
        if (isAddMusicMode().getValue().booleanValue()) {
            strM14454j0 = C10083v.m14454j0(C0565b.f1916b, ",", null, null, null, 62);
        } else {
            strM14454j0 = C19403T0.m25716d() ? C10083v.m14454j0(C0565b.f1917c, ",", null, null, null, 62) : C10083v.m14454j0(C0565b.f1915a, ",", null, null, null, 62);
        }
        linkedHashMapM14321B.put("views", strM14454j0);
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
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = new MediaApiQueryCmd.Builder().forEntity(album).withUrlQueryParams(linkedHashMapM14321B);
        C3918f.a aVar = new C3918f.a();
        aVar.f13343b = new C3922j(500);
        if (getLaunchMode() != 1 || isAddMusicMode().getValue().booleanValue()) {
            aVar.f13347f = false;
            builderWithUrlQueryParams.withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C10060L.m14334q(1, 2)).withMergeStrategy(C10075n.m14383q0(new Integer[]{1, 2, 8})).withQueryResults(true);
        } else {
            if (getIsShowOfflineContentOnly()) {
                aVar.f13344c = InterfaceC3919g.a.Downloaded;
            }
            if (getFilterByEntity() != null && (c3651dM2306c = C1369o.m2306c(getFilterByEntity())) != null) {
                List listSingletonList = Collections.singletonList(c3651dM2306c);
                C19981l.m26524f(listSingletonList, "singletonList(...)");
                aVar.f13324q = new C3650c(listSingletonList);
            }
            builderWithUrlQueryParams.withMediaLibraryQueryParams(new C3918f(aVar)).withSources(C10060L.m14334q(2, 1)).withMergeStrategy(C10075n.m14383q0(new Integer[]{1, 8})).withQueryResults(true);
        }
        return builderWithUrlQueryParams.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List<C7.a>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final List<C0564a> buildSortedViews(Album album) {
        Map<String, Relationship> views;
        Meta meta;
        Views views2;
        String[] order;
        MediaEntity[] entities;
        ?? arrayList = C10085x.f36819a;
        if (album != null && (views = album.getViews()) != null && (meta = album.getMeta()) != null && (views2 = meta.getViews()) != null && (order = views2.getOrder()) != null) {
            arrayList = new ArrayList();
            for (String str : order) {
                Relationship relationship = views.get(str);
                C0564a c0564a = null;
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
                            c0564a = new C0564a(str, title, arrayList2, !(next == null || C1708A.m2860Q(next)));
                        }
                    }
                }
                if (c0564a != null) {
                    arrayList.add(c0564a);
                }
            }
        }
        return arrayList;
    }

    private final InterfaceC4871j0<Boolean> get_showCompleteAlbumRowVisible() {
        return (InterfaceC4871j0) this._showCompleteAlbumRowVisible.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Album handleAlbumResponse(MediaApiResponse mediaApiResponse) {
        EnumC11154h enumC11154h;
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
                MutableLiveData<C11155i> errorLiveData = getErrorLiveData();
                if (getLaunchMode() == 0 && mediaApiResponse != null && (errors = mediaApiResponse.getErrors()) != null) {
                    int length = errors.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 < length) {
                            Integer status = errors[i10].getStatus();
                            int iIntValue = status != null ? status.intValue() : 0;
                            if (400 <= iIntValue && iIntValue < 500) {
                                enumC11154h = EnumC11154h.CONTENT_NOT_AVAILABLE;
                                break;
                            }
                            i10++;
                        } else {
                            enumC11154h = EnumC11154h.GENERIC_ERROR_WITH_RETRY;
                            break;
                        }
                    }
                } else {
                    enumC11154h = EnumC11154h.GENERIC_ERROR_WITH_RETRY;
                    break;
                }
                errorLiveData.postValue(new C11155i(enumC11154h));
                setData(new Album());
            } else {
                C0532k.m1028e();
            }
        } else {
            PageRenderEvent metricsPageRenderEvent = getMetricsPageRenderEvent();
            if (metricsPageRenderEvent != null) {
                Boolean fromCache = mediaApiResponse.getFromCache();
                metricsPageRenderEvent.setPrimaryDataResponseCached(fromCache != null ? fromCache.booleanValue() : false);
            }
            Object objM14359S = C10075n.m14359S(data2);
            Album album = objM14359S instanceof Album ? (Album) objM14359S : null;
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
                FastPlaybackCache fastPlaybackCache = C7430b.f25161a;
                C7430b.m9877b(C9161c0.m12808a(this), data);
            }
        }
        return getData();
    }

    private final void publishShowCompleteAlbumRow() {
        InterfaceC4871j0<Boolean> interfaceC4871j0 = get_showCompleteAlbumRowVisible();
        Album data = getData();
        interfaceC4871j0.setValue(Boolean.valueOf(data != null ? shouldShowCompleteAlbumRow(data) : false));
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
        LinkedHashMap linkedHashMapM1150h = C0584G.m1150h(mediaEntityArr, null);
        relationship.setEntities(mediaEntityArr);
        relationship.setIdsToIndex(linkedHashMapM1150h);
        setIdsToIndex(linkedHashMapM1150h);
        itemIndexesById.size();
        int length2 = mediaEntityArr.length;
    }

    private final boolean shouldShowCompleteAlbumRow(Album entity) {
        this.mapper.getClass();
        Pair pairM32178a = C25754a.m32178a(entity);
        int iIntValue = ((Number) pairM32178a.component1()).intValue();
        int iIntValue2 = ((Number) pairM32178a.component2()).intValue();
        this.mapper.getClass();
        LibraryAttributes libraryAttributes = entity != null ? entity.getLibraryAttributes() : null;
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        return (iIntValue2 > (albumLibraryAttributes != null ? albumLibraryAttributes.getDownloadedItemCount() : 0) && getIsShowOfflineContentOnly()) || (iIntValue2 > iIntValue && getLaunchMode() == 1 && !isAddMusicMode().getValue().booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4899x0 showCompleteAlbumRowVisible_delegate$lambda$1(AlbumViewModel albumViewModel) {
        return C12947Q0.m16676f(albumViewModel.get_showCompleteAlbumRowVisible());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC4899x0 sortedViews_delegate$lambda$14(AlbumViewModel albumViewModel) {
        C11220d c11220d = new C11220d(C9180n.m12818a(albumViewModel.getResult()));
        C1321d c1321d = new C1321d();
        C3034o c3034o = C4890t.f16409a;
        C19968J.m26506d(2, c1321d);
        return C12947Q0.m16667E(new C11221e(C4890t.m7128a(c11220d, c3034o, c1321d), albumViewModel), C9161c0.m12808a(albumViewModel), InterfaceC4893u0.a.m7129a(2), C10085x.f36819a);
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
    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, p116F7.InterfaceC1334q
    public Object fetchLibraryAttributesFromSource(Continuation<? super LibraryAttributes> continuation) {
        C11218b c11218b;
        if (continuation instanceof C11218b) {
            c11218b = (C11218b) continuation;
            int i10 = c11218b.f41008c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c11218b.f41008c = i10 - Integer.MIN_VALUE;
            } else {
                c11218b = new C11218b(continuation);
            }
        } else {
            c11218b = new C11218b(continuation);
        }
        Object objQueryLibraryAttributesFromSource = c11218b.f41006a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c11218b.f41008c;
        if (i11 == 0) {
            C8541r.m11034b(objQueryLibraryAttributesFromSource);
            MediaEntity data = getData();
            c11218b.f41008c = 1;
            objQueryLibraryAttributesFromSource = queryLibraryAttributesFromSource(data, c11218b);
            if (objQueryLibraryAttributesFromSource == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objQueryLibraryAttributesFromSource);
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
        return C25754a.m32178a(entity);
    }

    public final InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    public final InterfaceC4899x0<Boolean> getShowCompleteAlbumRowVisible() {
        return (InterfaceC4899x0) this.showCompleteAlbumRowVisible.getValue();
    }

    public final InterfaceC4899x0<List<C0564a>> getSortedViews() {
        return (InterfaceC4899x0) this.sortedViews.getValue();
    }

    public final Relationship getViewRelationship(String key) {
        Map<String, Relationship> views;
        C19981l.m26525g(key, "key");
        Album data = getData();
        if (data == null || (views = data.getViews()) == null) {
            return null;
        }
        return views.get(key);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Boolean isDirectlyRelatedContent(String viewKey) {
        C19981l.m26525g(viewKey, "viewKey");
        if (isAddMusicMode().getValue().booleanValue()) {
            return null;
        }
        if (C0565b.f1918d.contains(viewKey)) {
            return Boolean.TRUE;
        }
        if (C0565b.f1917c.contains(viewKey)) {
            return Boolean.FALSE;
        }
        return null;
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public AbstractC9138H<Album> loadDataFromRepo() {
        MediaApiQueryCmd mediaApiQueryCmdBuildAlbumQueryCmd = buildAlbumQueryCmd();
        PageRenderEvent metricsPageRenderEvent = getMetricsPageRenderEvent();
        if (metricsPageRenderEvent != null) {
            metricsPageRenderEvent.setPrimaryDataRequestStartTime(System.currentTimeMillis());
        }
        return Transformations.m12794a(MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntity(mediaApiQueryCmdBuildAlbumQueryCmd), new C1322e(this, 0));
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public void onCollectionAddedToMediaLibrary() {
        Objects.toString(getData());
        updateLibraryAttributesForItem(getData());
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, p116F7.InterfaceC1334q
    public void onContainerDownloadsSettled() {
        if (getIsShowOfflineContentOnly()) {
            reloadData();
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, p116F7.InterfaceC1334q
    public void onContainerFavoriteUpdated(int likeState) {
        Album data = getData();
        LibraryAttributes libraryAttributes = data != null ? data.getLibraryAttributes() : null;
        AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
        if (albumLibraryAttributes != null) {
            albumLibraryAttributes.setLikedState(likeState);
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, p116F7.InterfaceC1334q
    public void onContainerOfflineRemoved() {
        if (getLaunchMode() == 1 && getIsShowOfflineContentOnly()) {
            postError(new C11155i(EnumC11154h.CONTAINER_REMOVED_FROM_LIB));
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, p116F7.InterfaceC1334q
    public void onContainerRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        Album data = getData();
        CollectionItemView collectionItemView$default = data != null ? MediaEntity.toCollectionItemView$default(data, null, 1, null) : null;
        BaseContentItem baseContentItem = collectionItemView$default instanceof BaseContentItem ? (BaseContentItem) collectionItemView$default : null;
        if (C12357a.m16316l() && C12357a.m16318n(baseContentItem)) {
            C12357a.m16320p();
            try {
                C12357a.m16306b(baseContentItem);
                C12357a.m16322r();
            } catch (Throwable th2) {
                C12357a.m16322r();
                throw th2;
            }
        }
        if (getLaunchMode() == 1) {
            postError(new C11155i(EnumC11154h.CONTAINER_REMOVED_FROM_LIB));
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
    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g
    public Object onTrackAddedToLibrary(MediaEntity mediaEntity, int i10, Continuation<? super Unit> continuation) throws Exception {
        C11219c c11219c;
        if (continuation instanceof C11219c) {
            c11219c = (C11219c) continuation;
            int i11 = c11219c.f41012d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c11219c.f41012d = i11 - Integer.MIN_VALUE;
            } else {
                c11219c = new C11219c(continuation);
            }
        } else {
            c11219c = new C11219c(continuation);
        }
        Object objM19376a = c11219c.f41010b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c11219c.f41012d;
        if (i12 == 0) {
            C8541r.m11034b(objM19376a);
            CollectionItemView collectionItemView = mediaEntity != null ? mediaEntity.toCollectionItemView(null, false) : null;
            BaseContentItem baseContentItem = collectionItemView instanceof BaseContentItem ? (BaseContentItem) collectionItemView : null;
            if (baseContentItem == null) {
                if (mediaEntity != null) {
                    mediaEntity.getId();
                }
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                return Unit.f64582a;
            }
            AbstractC25927m<Long> abstractC25927mM2317n = C1369o.m2317n(baseContentItem);
            c11219c.f41009a = mediaEntity;
            c11219c.f41012d = 1;
            objM19376a = C15515P0.m19376a(abstractC25927mM2317n, c11219c);
            if (objM19376a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediaEntity = c11219c.f41009a;
            C8541r.m11034b(objM19376a);
        }
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        long jLongValue = ((Number) objM19376a).longValue();
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        if (libraryAttributes != null) {
            libraryAttributes.setPersistentId(jLongValue);
        }
        return Unit.f64582a;
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, p116F7.InterfaceC1334q
    public void onTracksOfflineRemoved(RemoveOfflineAvailableSuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
        if (getIsShowOfflineContentOnly()) {
            reloadData();
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel, p116F7.InterfaceC1334q
    public void onTracksRemovedFromLibrary(RemoveFromLibrarySuccessMLEvent e10) {
        C19981l.m26525g(e10, "e");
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
            postError(new C11155i(EnumC11154h.CONTAINER_REMOVED_FROM_LIB));
        } else {
            removeTracksFromData(e10.f3293a);
            refreshData();
        }
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public void playInAddMusicMode() {
        Album data = getData();
        if (data == null) {
            return;
        }
        C1012i playbackHelper = getPlaybackHelper();
        MediaEntity[] trackEntities = data.getTrackEntities();
        InterfaceC2854a playlistSession = getPlaylistSession();
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        playbackHelper.getClass();
        if (playlistSession == null || trackEntities == null || trackEntities.length == 0) {
            return;
        }
        C4101g.m6221c(c23408aM12808a, null, null, new C1011h(playlistSession, trackEntities, data, null), 3);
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
        C19981l.m26525g(entity, "entity");
        C25754a c25754a = this.mapper;
        int launchMode = getLaunchMode();
        boolean zBooleanValue = isAddMusicMode().getValue().booleanValue();
        c25754a.getClass();
        return C25754a.m32179b(entity, entityTracks, launchMode, zBooleanValue);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public boolean hasPlayableTracks(Album entity) {
        C19981l.m26525g(entity, "entity");
        MediaEntity[] trackEntities = entity.getTrackEntities();
        return !(trackEntities == null || trackEntities.length == 0);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public InterfaceC0088a transformToFooter(Album entity) {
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
        C19981l.m26525g(entity, "entity");
        C25754a c25754a = this.mapper;
        int launchMode = getLaunchMode();
        boolean zBooleanValue = isAddMusicMode().getValue().booleanValue();
        c25754a.getClass();
        Map<String, Relationship> relationships2 = entity.getRelationships();
        int iM32179b = C25754a.m32179b(entity, (relationships2 == null || (relationship2 = relationships2.get("tracks")) == null) ? null : relationship2.getEntities(), launchMode, zBooleanValue);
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
                C0089b c0089b = (id2 == null || (attributes = mediaEntity.getAttributes()) == null || (name = attributes.getName()) == null) ? null : new C0089b(id2, name);
                if (c0089b != null) {
                    arrayList2.add(c0089b);
                }
            }
            arrayList = arrayList2;
        }
        Attributes attributes3 = entity.getAttributes();
        boolean zM26521c = attributes3 != null ? C19981l.m26521c(attributes3.getIsMasteredForItunes(), Boolean.TRUE) : false;
        Attributes attributes4 = entity.getAttributes();
        if (attributes4 == null || (releaseDate = attributes4.getReleaseDate()) == null) {
            str = null;
        } else {
            String str2 = DateFormat.getDateInstance(1, Locale.getDefault()).format(releaseDate);
            C19981l.m26524f(str2, "format(...)");
            str = str2;
        }
        Attributes attributes5 = entity.getAttributes();
        return new InterfaceC0088a.a(iM32179b, jLongValue, zM26521c, str, attributes5 != null ? attributes5.getCopyright() : null, arrayList);
    }

    @Override // com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel
    public InterfaceC0259d transformToHeaderMetadata(Album entity) {
        String strValueOf;
        EditorialNotes editorialNotes;
        String[] genreNames;
        String str;
        String artistName;
        String name;
        C19981l.m26525g(entity, "entity");
        this.mapper.getClass();
        Attributes attributes = entity.getAttributes();
        Date releaseDate = attributes != null ? attributes.getReleaseDate() : null;
        Attributes attributes2 = entity.getAttributes();
        String str2 = (attributes2 == null || (name = attributes2.getName()) == null) ? "" : name;
        Attributes attributes3 = entity.getAttributes();
        String str3 = (attributes3 == null || (artistName = attributes3.getArtistName()) == null) ? "" : artistName;
        Attributes attributes4 = entity.getAttributes();
        String str4 = (attributes4 == null || (genreNames = attributes4.getGenreNames()) == null || (str = (String) C10075n.m14363W(0, genreNames)) == null || C1708A.m2860Q(str)) ? null : str;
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
        return new InterfaceC0259d.a(str2, str3, str4, strValueOf, z10, standard, attributes6 != null ? attributes6.getAudioTraits() : null, entity.isExplicit());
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
    public List<C0802h> transformToTrackList(Album entity) {
        Relationship relationship;
        MediaEntity[] entities;
        LinkedHashMap linkedHashMap;
        Object it;
        Map mapM1459a;
        Attributes attributes;
        Integer discNumber;
        String name;
        String str;
        String str2;
        String artistName;
        String str3;
        boolean z10;
        boolean z11;
        C0802h c0802h;
        String str4;
        String artistName2;
        String composerName;
        String workName;
        C19981l.m26525g(entity, "entity");
        C25754a c25754a = this.mapper;
        String highlightedTrackId = getHighlightedTrackId();
        c25754a.getClass();
        Map<String, Relationship> relationships = entity.getRelationships();
        if (relationships == null || (relationship = relationships.get("tracks")) == null || (entities = relationship.getEntities()) == null) {
            return C10085x.f36819a;
        }
        Attributes attributes2 = entity.getAttributes();
        String artistName3 = attributes2 != null ? attributes2.getArtistName() : null;
        HashMap map = new HashMap();
        C10360c c10360c = new C10360c();
        for (MediaEntity mediaEntity : entities) {
            String id2 = mediaEntity.getId();
            if (id2 != null) {
                Integer num = (Integer) map.get(id2);
                int iIntValue = num != null ? num.intValue() : 0;
                map.put(id2, Integer.valueOf(iIntValue + 1));
                c10360c.put(new C0813s(id2, iIntValue), mediaEntity);
            }
        }
        C10360c c10360cM14842b = c10360c.m14842b();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Object it2 = ((C10361d) c10360cM14842b.entrySet()).iterator();
        C0796b c0796b = null;
        while (((C10360c.d) it2).hasNext()) {
            Map.Entry entry = (Map.Entry) ((C10360c.b) it2).next();
            C0813s c0813s = (C0813s) entry.getKey();
            MediaEntity mediaEntity2 = (MediaEntity) entry.getValue();
            Attributes attributes3 = mediaEntity2.getAttributes();
            if (attributes3 == null || (workName = attributes3.getWorkName()) == null || C1708A.m2860Q(workName)) {
                workName = null;
            }
            if (workName != null) {
                if (!workName.equals(c0796b != null ? c0796b.f2680a : null)) {
                    c0796b = new C0796b(workName, (c0796b != null ? c0796b.f2681b : -1) + 1);
                }
            }
            if (c0796b != null) {
                Object linkedHashMap3 = linkedHashMap2.get(c0796b);
                if (linkedHashMap3 == null) {
                    linkedHashMap3 = new LinkedHashMap();
                    linkedHashMap2.put(c0796b, linkedHashMap3);
                }
                ((Map) linkedHashMap3).put(c0813s, mediaEntity2);
            }
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            C0796b c0796b2 = (C0796b) entry2.getKey();
            Map map2 = (Map) entry2.getValue();
            Collection collectionValues = map2.values();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(c0796b2.f2681b);
            sb2.append(":");
            String str5 = c0796b2.f2680a;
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
                if (attributes4 == null || (composerName = attributes4.getComposerName()) == null || C1708A.m2860Q(composerName)) {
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
                if (attributes5 == null || (artistName2 = attributes5.getArtistName()) == null || C1708A.m2860Q(artistName2)) {
                    artistName2 = null;
                }
                if (artistName2 != null) {
                    arrayList.add(artistName2);
                }
            }
            C0795a c0795a = new C0795a(string, str5, str4, artistName3, C10083v.m14438U(arrayList));
            Iterator it5 = map2.keySet().iterator();
            while (it5.hasNext()) {
                linkedHashMap4.put((C0813s) it5.next(), c0795a);
            }
        }
        C10362e c10362e = (C10362e) c10360cM14842b.keySet();
        if (c10362e.f37922a.isEmpty()) {
            linkedHashMap = new LinkedHashMap(C10055G.m14317n(c10360cM14842b.f37909j));
            it = ((C10361d) c10360cM14842b.entrySet()).iterator();
            while (((C10360c.d) it).hasNext()) {
                Map.Entry entry3 = (Map.Entry) ((C10360c.b) it).next();
                Object key = entry3.getKey();
                attributes = ((MediaEntity) entry3.getValue()).getAttributes();
                if (attributes != null || (discNumber = attributes.getDiscNumber()) == null || discNumber.intValue() < 1) {
                    discNumber = null;
                }
                linkedHashMap.put(key, discNumber);
            }
            if (C10083v.m14438U(C10083v.m14444Z(linkedHashMap.values())).size() <= 1) {
                mapM1459a = C10086y.f36820a;
            } else {
                mapM1459a = C0807m.m1459a(linkedHashMap, new C0805k(0));
            }
        } else {
            Object it6 = c10362e.iterator();
            while (true) {
                if (!((C10360c.d) it6).hasNext()) {
                    linkedHashMap = new LinkedHashMap(C10055G.m14317n(c10360cM14842b.f37909j));
                    it = ((C10361d) c10360cM14842b.entrySet()).iterator();
                    while (((C10360c.d) it).hasNext()) {
                        Map.Entry entry4 = (Map.Entry) ((C10360c.b) it).next();
                        Object key2 = entry4.getKey();
                        attributes = ((MediaEntity) entry4.getValue()).getAttributes();
                        if (attributes != null) {
                            discNumber = null;
                        } else {
                            discNumber = null;
                        }
                        linkedHashMap.put(key2, discNumber);
                    }
                    if (C10083v.m14438U(C10083v.m14444Z(linkedHashMap.values())).size() <= 1) {
                        mapM1459a = C10086y.f36820a;
                    } else {
                        mapM1459a = C0807m.m1459a(linkedHashMap, new C0805k(0));
                    }
                } else if (linkedHashMap4.containsKey((C0813s) ((C10360c.e) it6).next())) {
                    Set setKeySet = c10360cM14842b.keySet();
                    int iM14317n = C10055G.m14317n(C10077p.m14397A(setKeySet, 10));
                    if (iM14317n < 16) {
                        iM14317n = 16;
                    }
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(iM14317n);
                    Object it7 = ((C10362e) setKeySet).iterator();
                    while (((C10360c.d) it7).hasNext()) {
                        Object next = ((C10360c.e) it7).next();
                        linkedHashMap5.put(next, (C0795a) linkedHashMap4.get((C0813s) next));
                    }
                    mapM1459a = C0807m.m1459a(linkedHashMap5, new C0806l(0));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Object it8 = ((C10361d) c10360cM14842b.entrySet()).iterator();
        while (((C10360c.d) it8).hasNext()) {
            Map.Entry entry5 = (Map.Entry) ((C10360c.b) it8).next();
            C0813s c0813s2 = (C0813s) entry5.getKey();
            MediaEntity mediaEntity3 = (MediaEntity) entry5.getValue();
            Attributes attributes6 = mediaEntity3.getAttributes();
            if (attributes6 == null || (name = attributes6.getName()) == null) {
                c0802h = null;
            } else {
                C0795a c0795a2 = (C0795a) linkedHashMap4.get(c0813s2);
                String str6 = c0813s2.f2744a;
                Long persistentId = mediaEntity3.getPersistentId();
                Long l = (persistentId == null || persistentId.longValue() == 0) ? null : persistentId;
                if (c0795a2 == null) {
                    str = null;
                } else {
                    str = null;
                    String strM2865V = C1708A.m2865V(name, c0795a2.f2676b.concat(": "));
                    if (C1708A.m2860Q(strM2865V)) {
                        strM2865V = null;
                    }
                    if (strM2865V != null) {
                        str2 = strM2865V;
                    }
                    artistName = attributes6.getArtistName();
                    if (artistName == null) {
                        str3 = str;
                    } else {
                        if (C1708A.m2860Q(artistName)) {
                            artistName = str;
                        }
                        if (artistName != null || (c0795a2 == null ? artistName.equals(artistName3) : c0795a2.f2679e.size() <= 1)) {
                            str3 = str;
                        } else {
                            str3 = artistName;
                        }
                    }
                    Long durationInMillis = attributes6.getDurationInMillis();
                    boolean zM26521c = C19981l.m26521c(mediaEntity3.getType(), Type.MUSIC_VIDEOS.getType());
                    int contentType = mediaEntity3.getContentType();
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    boolean zIsPopular = mediaEntity3.isPopular();
                    if (c0795a2 != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    C0808n c0808n = new C0808n(str6, l, str2, str3, contentType, durationInMillis, zM26521c, zIsExplicit, zIsPopular, z10);
                    if (c0813s2.f2744a.equals(highlightedTrackId) || c0813s2.f2745b != 0) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    c0802h = new C0802h(c0813s2, z11, c0808n, new InterfaceC0814t.c(attributes6.getTrackNumber()), (InterfaceC0804j) mapM1459a.get(c0813s2), false);
                }
                str2 = name;
                artistName = attributes6.getArtistName();
                if (artistName == null) {
                    str3 = str;
                } else {
                    if (C1708A.m2860Q(artistName)) {
                        artistName = str;
                    }
                    if (artistName != null) {
                        str3 = str;
                    } else {
                        str3 = str;
                    }
                }
                Long durationInMillis2 = attributes6.getDurationInMillis();
                boolean zM26521c2 = C19981l.m26521c(mediaEntity3.getType(), Type.MUSIC_VIDEOS.getType());
                int contentType2 = mediaEntity3.getContentType();
                boolean zIsExplicit2 = mediaEntity3.isExplicit();
                boolean zIsPopular2 = mediaEntity3.isPopular();
                if (c0795a2 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                C0808n c0808n2 = new C0808n(str6, l, str2, str3, contentType2, durationInMillis2, zM26521c2, zIsExplicit2, zIsPopular2, z10);
                if (c0813s2.f2744a.equals(highlightedTrackId)) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                c0802h = new C0802h(c0813s2, z11, c0808n2, new InterfaceC0814t.c(attributes6.getTrackNumber()), (InterfaceC0804j) mapM1459a.get(c0813s2), false);
            }
            if (c0802h != null) {
                arrayList2.add(c0802h);
            }
        }
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        int i10 = 0;
        for (Object obj : arrayList2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C0802h c0802h2 = (C0802h) obj;
            C0802h c0802h3 = (C0802h) C10083v.m14449e0(i11, arrayList2);
            if ((c0802h3 != null ? c0802h3.f2697e : null) != null) {
                c0802h2 = new C0802h(c0802h2.f2693a, c0802h2.f2694b, c0802h2.f2695c, c0802h2.f2696d, c0802h2.f2697e, true);
            }
            arrayList3.add(c0802h2);
            i10 = i11;
        }
        return arrayList3;
    }
}
