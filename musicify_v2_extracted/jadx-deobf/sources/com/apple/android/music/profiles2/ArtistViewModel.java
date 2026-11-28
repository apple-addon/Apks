package com.apple.android.music.profiles2;

import ai.C8531h;
import ai.C8537n;
import ai.C8541r;
import android.os.SystemClock;
import androidx.lifecycle.C9161c0;
import bi.C10056H;
import bi.C10060L;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepository;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import la.C20228d0;
import la.C20232e0;
import la.C20236f0;
import p053C9.C0584G;
import p1000zh.AbstractC25927m;
import p118F9.C1369o;
import p201J9.InterfaceC2854a;
import p234L0.C3414g;
import p259M6.C3651d;
import p280N6.C3914b;
import p292Nj.C4059J0;
import p292Nj.C4075S;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p324P9.C4591c;
import p324P9.C4594f;
import p355Qj.C4873k0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p361R4.C5012i;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p710j8.C19328B;
import p710j8.C19336J;
import p712ja.C19458r;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p993z9.C25772j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 ~2\u00020\u0001:\u0003\u007f\u0080\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0014¢\u0006\u0004\b&\u0010\u0018J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010)J$\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+2\u0006\u0010*\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u0010.\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b.\u00101J\u0018\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b3\u0010-J\"\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b?\u0010;J\u000f\u0010@\u001a\u00020\u000eH\u0002¢\u0006\u0004\b@\u0010\u0018J\u0019\u0010B\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\bD\u0010EJ$\u0010J\u001a\u0004\u0018\u00010I2\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\tH\u0082@¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020\u000e2\b\u0010N\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bO\u0010\u001cJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u0019H\u0002¢\u0006\u0004\bQ\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010RR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020 0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0016\u0010d\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bj\u0010lR\u0018\u0010m\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010hR\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190i8\u0006¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010lR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010hR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bs\u0010k\u001a\u0004\bs\u0010lR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010hR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bu\u0010k\u001a\u0004\bu\u0010lR\u0018\u0010v\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010RR\u0018\u0010y\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010{\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010}\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010|¨\u0006\u0081\u0001"}, m26487d2 = {"Lcom/apple/android/music/profiles2/ArtistViewModel;", "Lcom/apple/android/music/profiles2/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "", "isTabletDevice", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Z)V", "hidden", "", "setHostHidden", "(Z)V", EditorialElement.DisplayStyle.EXPANDED, "setPlayerExpanded", "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;", "requestProfileType", "getPageResponse", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V", "reloadFromCloudServiceEvent", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "getArtistInFavorites", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/profiles2/c;", "toggleArtistFavorite", "()Lcom/apple/android/music/profiles2/c;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "onCleared", "id", "isOnPage", "(Ljava/lang/String;)Z", "profileRequestType", "", "getQueryParams", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueryEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "getQueryCmd", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/D;", "getErrorHandler", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)LNj/D;", "Lcom/apple/android/music/profiles2/ArtistViewModel$d;", "urgency", "schedulePageRefresh", "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V", "", "refreshDelayMs", "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)J", "deferRefresh", "runDeferredRefresh", "forArtistId", "fetchDefaultPlayableContent", "(Ljava/lang/String;)V", "getArtistID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM6/d;", "itemInfo", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCmdForArtistDetailPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "libraryArtistEntity", "mergeFavoriteAttributes", "entity", "seedFavoriteStateFrom", "Z", "", "addedSongsLimitedViews", "Ljava/util/List;", "artistParams", "Ljava/util/Map;", "addedSongsArtistParams", "defaultPlayableContentParams", "LNj/r0;", "artistPageRequestJob", "LNj/r0;", "isArtistFavoriteJob", "setFavoriteJob", "defaultPlayableContentJob", "pageRefreshJob", "deferredRefresh", "Lcom/apple/android/music/profiles2/ArtistViewModel$d;", "scheduledRefreshUrgency", "pageQueryAt", "J", "LQj/j0;", "_isArtistFavorite", "LQj/j0;", "LQj/x0;", "isArtistFavoriteFlow", "LQj/x0;", "()LQj/x0;", "pendingFavoriteWrite", "Ljava/lang/Boolean;", "_defaultPlayableContent", "defaultPlayableContentFlow", "getDefaultPlayableContentFlow", "_isHostHidden", "isHostHiddenFlow", "_isPlayerExpanded", "isPlayerExpandedFlow", "lastSeenArtistId", "Ljava/lang/String;", "defaultPlayableContentFetched", "pageEntity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "artistDefaultPlayableErrorHandler", "LNj/D;", "pageRefreshErrorHandler", "Companion", "c", "d", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistViewModel extends GenericProfileViewModel {
    public static final int $stable = 8;
    private static final int ARTISTS_TOP_SONGS_VIEW_LIMIT = 24;
    private static final int PHONE_ADAPTIVE_HORIZONTAL_SQUARE_LOCKUP_MEDIUM_LIMIT = 5;
    private static final int PHONE_CALENDAR_EVENT_LOCKUP_LIMIT = 5;
    private static final int PHONE_FEATURED_TRACK_LOCKUP_LIMIT = 24;
    private static final int PHONE_HORIZONTAL_LOCKUP_LIMIT = 5;
    private static final int PHONE_SQUARE_LOCKUP_LIMIT = 13;
    private static final long REFRESH_DEBOUNCE_MS = 300;
    private static final long ROUTINE_REFRESH_MIN_INTERVAL_MS = 5000;
    private static final int TABLET_ADAPTIVE_HORIZONTAL_SQUARE_LOCKUP_MEDIUM_LIMIT = 8;
    private static final int TABLET_CALENDAR_EVENT_LOCKUP_LIMIT = 8;
    private static final int TABLET_FEATURED_TRACK_LOCKUP_LIMIT = 24;
    private static final int TABLET_HORIZONTAL_LOCKUP_LIMIT = 9;
    private static final int TABLET_SQUARE_LOCKUP_LIMIT = 13;
    private static final String TAG = "ArtistViewModel";
    private final InterfaceC4871j0<MediaEntity> _defaultPlayableContent;
    private final InterfaceC4871j0<Boolean> _isArtistFavorite;
    private final InterfaceC4871j0<Boolean> _isHostHidden;
    private final InterfaceC4871j0<Boolean> _isPlayerExpanded;
    private final Map<String, String> addedSongsArtistParams;
    private final List<String> addedSongsLimitedViews;
    private final InterfaceC4046D artistDefaultPlayableErrorHandler;
    private InterfaceC4124r0 artistPageRequestJob;
    private final Map<String, String> artistParams;
    private boolean defaultPlayableContentFetched;
    private final InterfaceC4899x0<MediaEntity> defaultPlayableContentFlow;
    private InterfaceC4124r0 defaultPlayableContentJob;
    private final Map<String, String> defaultPlayableContentParams;
    private EnumC14133d deferredRefresh;
    private final InterfaceC4899x0<Boolean> isArtistFavoriteFlow;
    private InterfaceC4124r0 isArtistFavoriteJob;
    private final InterfaceC4899x0<Boolean> isHostHiddenFlow;
    private final InterfaceC4899x0<Boolean> isPlayerExpandedFlow;
    private final boolean isTabletDevice;
    private String lastSeenArtistId;
    private MediaEntity pageEntity;
    private long pageQueryAt;
    private final InterfaceC4046D pageRefreshErrorHandler;
    private InterfaceC4124r0 pageRefreshJob;
    private Boolean pendingFavoriteWrite;
    private EnumC14133d scheduledRefreshUrgency;
    private InterfaceC4124r0 setFavoriteJob;
    private static final String limitsForPhoneLayout = C10083v.m14454j0(C10076o.m14390t("artist-featured-track-lockup:24", "square-lockup:13", "horizontal-lockup:5", "calendar-event-lockup:5", "adaptive-horizontal-square-lockup-medium:5"), ",", null, null, null, 62);
    private static final String limitsForTabletLayout = C10083v.m14454j0(C10076o.m14390t("artist-featured-track-lockup:24", "square-lockup:13", "horizontal-lockup:9", "calendar-event-lockup:8", "adaptive-horizontal-square-lockup-medium:8"), ",", null, null, null, 62);

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$1", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.lineSpacing}, m24906m = "invokeSuspend")
    public static final class C14130a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49178a;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ArtistViewModel f49180a;

            public a(ArtistViewModel artistViewModel) {
                this.f49180a = artistViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                AbstractC14154d abstractC14154d = (AbstractC14154d) obj;
                ArtistViewModel artistViewModel = this.f49180a;
                try {
                    if (abstractC14154d instanceof AbstractC14154d.d) {
                        artistViewModel.pageEntity = ((AbstractC14154d.d) abstractC14154d).f49248e;
                        artistViewModel.seedFavoriteStateFrom(((AbstractC14154d.d) abstractC14154d).f49248e);
                        String id2 = ((AbstractC14154d.d) abstractC14154d).f49248e.getId();
                        boolean zM26521c = C19981l.m26521c(id2, artistViewModel.lastSeenArtistId);
                        if (!zM26521c) {
                            artistViewModel.lastSeenArtistId = id2;
                            artistViewModel._defaultPlayableContent.setValue(null);
                            artistViewModel.defaultPlayableContentFetched = false;
                        }
                        if (!zM26521c || !artistViewModel.defaultPlayableContentFetched) {
                            artistViewModel.fetchDefaultPlayableContent(id2);
                        }
                    }
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception unused) {
                    String unused2 = ArtistViewModel.TAG;
                }
                return Unit.f64582a;
            }
        }

        public C14130a(Continuation<? super C14130a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new C14130a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14130a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49178a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                ArtistViewModel artistViewModel = ArtistViewModel.this;
                InterfaceC4899x0<AbstractC14154d> uiStateFlow = artistViewModel.getUiStateFlow();
                a aVar = new a(artistViewModel);
                this.f49178a = 1;
                if (uiStateFlow.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$2", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.onHeaderClickListener}, m24906m = "invokeSuspend")
    public static final class C14131b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49181a;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ArtistViewModel f49183a;

            public a(ArtistViewModel artistViewModel) {
                this.f49183a = artistViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                try {
                    C11954v0 c11954v0 = ((C4591c) obj).f15518a;
                    String str = c11954v0.f42984a;
                    String unused = ArtistViewModel.TAG;
                    ArtistViewModel artistViewModel = this.f49183a;
                    if (str != null && str.equals(artistViewModel.getId())) {
                        boolean z10 = c11954v0.f42985b == 2;
                        if (artistViewModel.pendingFavoriteWrite != null && !C19981l.m26521c(artistViewModel.pendingFavoriteWrite, Boolean.valueOf(z10))) {
                            String unused2 = ArtistViewModel.TAG;
                            artistViewModel.pendingFavoriteWrite = null;
                        }
                    }
                    if (str != null && artistViewModel.isOnPage(str)) {
                        artistViewModel.schedulePageRefresh(EnumC14133d.URGENT);
                        return Unit.f64582a;
                    }
                    String unused3 = ArtistViewModel.TAG;
                    return Unit.f64582a;
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception unused4) {
                    String unused5 = ArtistViewModel.TAG;
                }
            }
        }

        public C14131b(Continuation<? super C14131b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new C14131b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14131b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49181a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C4594f.f15522a.getClass();
                C4873k0 c4873k0 = C4594f.f15533l;
                a aVar = new a(ArtistViewModel.this);
                this.f49181a = 1;
                if (c4873k0.f16331a.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            throw new C8531h();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC14133d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC14133d[] $VALUES;
        public static final EnumC14133d ROUTINE;
        public static final EnumC14133d URGENT;

        static {
            EnumC14133d enumC14133d = new EnumC14133d("URGENT", 0);
            URGENT = enumC14133d;
            EnumC14133d enumC14133d2 = new EnumC14133d("ROUTINE", 1);
            ROUTINE = enumC14133d2;
            EnumC14133d[] enumC14133dArr = {enumC14133d, enumC14133d2};
            $VALUES = enumC14133dArr;
            $ENTRIES = C17167h0.m21477e(enumC14133dArr);
        }

        public EnumC14133d() {
            throw null;
        }

        public static EnumC14133d valueOf(String str) {
            return (EnumC14133d) Enum.valueOf(EnumC14133d.class, str);
        }

        public static EnumC14133d[] values() {
            return (EnumC14133d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14134e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49184a;

        static {
            int[] iArr = new int[GenericProfileViewModel.EnumC14147a.values().length];
            try {
                iArr[GenericProfileViewModel.EnumC14147a.GENERIC_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GenericProfileViewModel.EnumC14147a.PLAYABLE_DEFAULT_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GenericProfileViewModel.EnumC14147a.SIMPLIFIED_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49184a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$fetchDefaultPlayableContent$1", m24904f = "ArtistViewModel.kt", m24905l = {608, 609}, m24906m = "invokeSuspend")
    public static final class C14135f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49185a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f49187c;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f49188a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ArtistViewModel f49189b;

            public a(ArtistViewModel artistViewModel, String str) {
                this.f49188a = str;
                this.f49189b = artistViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse == null || !mediaApiResponse.isCommandCompleted()) {
                    return Unit.f64582a;
                }
                C7858c c7858c = C4087Y.f13770a;
                Object objM6224f = C4101g.m6224f(C6890q.f23247a, new C14152b(this.f49188a, this.f49189b, mediaApiResponse, null), continuation);
                return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14135f(String str, Continuation<? super C14135f> continuation) {
            super(2, continuation);
            this.f49187c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new C14135f(this.f49187c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14135f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (r7.collect(r1, r6) == r0) goto L15;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49185a;
            String str = this.f49187c;
            ArtistViewModel artistViewModel = ArtistViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            GenericProfileViewModel.EnumC14147a enumC14147a = GenericProfileViewModel.EnumC14147a.PLAYABLE_DEFAULT_CONTENT;
            this.f49185a = 1;
            obj = artistViewModel.getQueryCmd(enumC14147a, str, this);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
            a aVar = new a(artistViewModel, str);
            this.f49185a = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {642}, m24906m = "getArtistID")
    public static final class C14136g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f49190a;

        /* JADX INFO: renamed from: c */
        public int f49192c;

        public C14136g(Continuation<? super C14136g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f49190a = obj;
            this.f49192c |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getArtistID(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$getArtistInFavorites$1", m24904f = "ArtistViewModel.kt", m24905l = {668}, m24906m = "invokeSuspend")
    public static final class C14137h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49193a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f49195c;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ArtistViewModel f49196a;

            public a(ArtistViewModel artistViewModel) {
                this.f49196a = artistViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
                String unused = ArtistViewModel.TAG;
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    mediaEntity.isFavorite();
                }
                this.f49196a.mergeFavoriteAttributes(mediaEntity);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14137h(MediaEntity mediaEntity, Continuation<? super C14137h> continuation) {
            super(2, continuation);
            this.f49195c = mediaEntity;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new C14137h(this.f49195c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14137h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49193a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                MediaEntity mediaEntity = this.f49195c;
                ArtistViewModel artistViewModel = ArtistViewModel.this;
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(artistViewModel.queryCmdForArtistDetailPage(mediaEntity).build());
                a aVar = new a(artistViewModel);
                this.f49193a = 1;
                if (interfaceC4864gQueryEntityWithFlow.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$getPageResponse$1", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.tracklistGradientVisible, 467, 469}, m24906m = "invokeSuspend")
    public static final class C14138i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public MediaApiRepository f49197a;

        /* JADX INFO: renamed from: b */
        public int f49198b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ GenericProfileViewModel.EnumC14147a f49200d;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$i$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ArtistViewModel f49201a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ GenericProfileViewModel.EnumC14147a f49202b;

            public a(ArtistViewModel artistViewModel, GenericProfileViewModel.EnumC14147a enumC14147a) {
                this.f49201a = artistViewModel;
                this.f49202b = enumC14147a;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    this.f49201a.handleProfileRequestResponse(mediaApiResponse, this.f49202b);
                }
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14138i(GenericProfileViewModel.EnumC14147a enumC14147a, Continuation<? super C14138i> continuation) {
            super(2, continuation);
            this.f49200d = enumC14147a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new C14138i(this.f49200d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14138i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00b2 A[PHI: r1 r9
          0x00b2: PHI (r1v7 com.apple.android.music.mediaapi.repository.MediaApiRepository) = 
          (r1v2 com.apple.android.music.mediaapi.repository.MediaApiRepository)
          (r1v10 com.apple.android.music.mediaapi.repository.MediaApiRepository)
         binds: [B:30:0x00af, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]
          0x00b2: PHI (r9v11 java.lang.Object) = (r9v4 java.lang.Object), (r9v0 java.lang.Object) binds: [B:30:0x00af, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r9 == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00c9, code lost:
        
            if (r9.collect(r1, r8) == r0) goto L34;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MediaApiRepository companion;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49198b;
            GenericProfileViewModel.EnumC14147a enumC14147a = this.f49200d;
            ArtistViewModel artistViewModel = ArtistViewModel.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    companion = this.f49197a;
                    C8541r.m11034b(obj);
                } else if (i10 == 2) {
                    companion = this.f49197a;
                    C8541r.m11034b(obj);
                    InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = companion.queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                    a aVar = new a(artistViewModel, enumC14147a);
                    this.f49197a = null;
                    this.f49198b = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            companion = MediaApiRepositoryHolder.INSTANCE.getInstance();
            if (artistViewModel.getId() == null) {
                this.f49197a = companion;
                this.f49198b = 1;
                obj = artistViewModel.getArtistID(this);
            } else {
                this.f49197a = companion;
                this.f49198b = 2;
                obj = artistViewModel.getQueryCmd(enumC14147a, this);
                if (obj != enumC18475a) {
                    InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow2 = companion.queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                    a aVar2 = new a(artistViewModel, enumC14147a);
                    this.f49197a = null;
                    this.f49198b = 3;
                }
            }
            return enumC18475a;
            String str = (String) obj;
            if (str != null) {
                artistViewModel.setId(str);
                this.f49197a = companion;
                this.f49198b = 2;
                obj = artistViewModel.getQueryCmd(enumC14147a, this);
                if (obj != enumC18475a) {
                    InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow3 = companion.queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                    a aVar3 = new a(artistViewModel, enumC14147a);
                    this.f49197a = null;
                    this.f49198b = 3;
                }
                return enumC18475a;
            }
            if (enumC14147a == GenericProfileViewModel.EnumC14147a.GENERIC_PROFILE || enumC14147a == GenericProfileViewModel.EnumC14147a.SIMPLIFIED_RESPONSE) {
                artistViewModel.getMGenericProfileResult().postValue(new C11590T0<>(EnumC11592U0.FAIL, null, new Exception("Unable to get Artist Id from persistentID " + artistViewModel.getPersistentId() + " ")));
                return Unit.f64582a;
            }
            new Exception("Unable to get Default Playable Content for Artist Id from persistentID " + artistViewModel.getPersistentId() + " ");
            String unused = ArtistViewModel.TAG;
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.subImageUrl}, m24906m = "getQueryCmd")
    public static final class C14139j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public MediaApiQueryCmd.Builder f49203a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f49204b;

        /* JADX INFO: renamed from: d */
        public int f49206d;

        public C14139j(Continuation<? super C14139j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f49204b = obj;
            this.f49206d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryCmd(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {C13449BR.seekable}, m24906m = "getQueryParams")
    public static final class C14140k extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ArtistViewModel f49207a;

        /* JADX INFO: renamed from: b */
        public GenericProfileViewModel.EnumC14147a f49208b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f49209c;

        /* JADX INFO: renamed from: e */
        public int f49211e;

        public C14140k(Continuation<? super C14140k> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f49209c = obj;
            this.f49211e |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryParams(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$l */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel", m24904f = "ArtistViewModel.kt", m24905l = {656}, m24906m = "queryLibraryEntityMetadata")
    public static final class C14141l extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public boolean f49212a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f49213b;

        /* JADX INFO: renamed from: d */
        public int f49215d;

        public C14141l(Continuation<? super C14141l> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f49213b = obj;
            this.f49215d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$m */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$runDeferredRefresh$1", m24904f = "ArtistViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14142m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C14142m(Continuation<? super C14142m> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new C14142m(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14142m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            ArtistViewModel artistViewModel = ArtistViewModel.this;
            EnumC14133d enumC14133d = artistViewModel.deferredRefresh;
            if (enumC14133d == null) {
                return Unit.f64582a;
            }
            artistViewModel.deferredRefresh = null;
            String unused = ArtistViewModel.TAG;
            enumC14133d.toString();
            artistViewModel.schedulePageRefresh(enumC14133d);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$n */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$schedulePageRefresh$1", m24904f = "ArtistViewModel.kt", m24905l = {546, 547, 548}, m24906m = "invokeSuspend")
    public static final class C14143n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f49217a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f49218b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ArtistViewModel f49219c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f49220d;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$n$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ArtistViewModel f49221a;

            public a(ArtistViewModel artistViewModel) {
                this.f49221a = artistViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse == null || !mediaApiResponse.isCommandCompleted()) {
                    return Unit.f64582a;
                }
                MediaEntity[] data = mediaApiResponse.getData();
                if (data == null || data.length == 0) {
                    String unused = ArtistViewModel.TAG;
                    return Unit.f64582a;
                }
                this.f49221a.handleProfileRequestResponse(mediaApiResponse, GenericProfileViewModel.EnumC14147a.GENERIC_PROFILE);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14143n(long j10, ArtistViewModel artistViewModel, String str, Continuation<? super C14143n> continuation) {
            super(2, continuation);
            this.f49218b = j10;
            this.f49219c = artistViewModel;
            this.f49220d = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14143n(this.f49218b, this.f49219c, this.f49220d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14143n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L20;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f49217a;
            ArtistViewModel artistViewModel = this.f49219c;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f49217a = 1;
                if (C4075S.m6178b(this.f49218b, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else if (i10 == 2) {
                C8541r.m11034b(obj);
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                a aVar = new a(artistViewModel);
                this.f49217a = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
            GenericProfileViewModel.EnumC14147a enumC14147a = GenericProfileViewModel.EnumC14147a.GENERIC_PROFILE;
            this.f49217a = 2;
            obj = artistViewModel.getQueryCmd(enumC14147a, this.f49220d, this);
            if (obj != enumC18475a) {
                InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow2 = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(((MediaApiQueryCmd.Builder) obj).build());
                a aVar2 = new a(artistViewModel);
                this.f49217a = 3;
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14144o extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArtistViewModel f49222a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C14144o(ArtistViewModel artistViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f49222a = artistViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ArtistViewModel.TAG;
            this.f49222a.getId();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14145p extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = ArtistViewModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$q */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.profiles2.ArtistViewModel$toggleArtistFavorite$1", m24904f = "ArtistViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14146q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f49223a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f49224b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ArtistViewModel f49225c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ boolean f49226d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14146q(MediaEntity mediaEntity, int i10, ArtistViewModel artistViewModel, boolean z10, Continuation<? super C14146q> continuation) {
            super(2, continuation);
            this.f49223a = mediaEntity;
            this.f49224b = i10;
            this.f49225c = artistViewModel;
            this.f49226d = z10;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14146q(this.f49223a, this.f49224b, this.f49225c, this.f49226d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14146q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            LibraryAttributes libraryAttributes;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f49223a;
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            Integer num = libraryAttributes2 != null ? new Integer(libraryAttributes2.getLikeState()) : null;
            try {
                LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
                int i10 = this.f49224b;
                if (libraryAttributes3 != null) {
                    libraryAttributes3.setLikeState(i10);
                }
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                BaseContentItem baseContentItem = collectionItemView$default instanceof BaseContentItem ? (BaseContentItem) collectionItemView$default : null;
                if (baseContentItem == null) {
                    return Unit.f64582a;
                }
                C1369o.m2325v(baseContentItem, MediaLibrary.EnumC10501f.m15109a(i10), i10, true);
                return Unit.f64582a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = ArtistViewModel.TAG;
                if (num != null && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null) {
                    libraryAttributes.setLikeState(num.intValue());
                }
                ArtistViewModel artistViewModel = this.f49225c;
                artistViewModel._isArtistFavorite.setValue(Boolean.valueOf(!this.f49226d));
                artistViewModel.pendingFavoriteWrite = null;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArtistViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges) {
        this(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges, false, 16, null);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
    }

    private final void deferRefresh(EnumC14133d urgency) {
        EnumC14133d enumC14133d = EnumC14133d.URGENT;
        if (urgency != enumC14133d && this.deferredRefresh != enumC14133d) {
            enumC14133d = EnumC14133d.ROUTINE;
        }
        this.deferredRefresh = enumC14133d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchDefaultPlayableContent(String forArtistId) {
        InterfaceC4124r0 interfaceC4124r0 = this.defaultPlayableContentJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        if (forArtistId == null) {
            return;
        }
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.defaultPlayableContentJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.artistDefaultPlayableErrorHandler), null, new C14135f(forArtistId, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getArtistID(Continuation<? super String> continuation) {
        C14136g c14136g;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        if (continuation instanceof C14136g) {
            c14136g = (C14136g) continuation;
            int i10 = c14136g.f49192c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14136g.f49192c = i10 - Integer.MIN_VALUE;
            } else {
                c14136g = new C14136g(continuation);
            }
        } else {
            c14136g = new C14136g(continuation);
        }
        Object objQueryLibraryEntityMetadata = c14136g.f49190a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14136g.f49192c;
        boolean z10 = true;
        if (i11 == 0) {
            C8541r.m11034b(objQueryLibraryEntityMetadata);
            getPersistentId();
            Artist artist = new Artist();
            Long persistentId = getPersistentId();
            if (persistentId != null) {
                artist.setPersistentId(persistentId.longValue());
                artist.setType(Type.ARTISTS.getType());
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                if (mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15094r() : false) {
                    ArrayList arrayListM1163u = C0584G.m1163u(artist);
                    C3651d c3651d = arrayListM1163u != null ? (C3651d) C10083v.m14446b0(arrayListM1163u) : null;
                    c14136g.f49192c = 1;
                    objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(c3651d, false, c14136g);
                    if (objQueryLibraryEntityMetadata == obj) {
                        return obj;
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objQueryLibraryEntityMetadata);
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objQueryLibraryEntityMetadata;
        MediaEntity[] data2 = mediaApiResponse != null ? mediaApiResponse.getData() : null;
        if (data2 != null) {
            if (!(data2.length == 0)) {
                z10 = false;
            }
        }
        if (!z10 && mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && (mediaEntity = data[0]) != null) {
            return mediaEntity.getId();
        }
        return null;
    }

    private final InterfaceC4046D getErrorHandler(GenericProfileViewModel.EnumC14147a requestProfileType) {
        int i10 = C14134e.f49184a[requestProfileType.ordinal()];
        if (i10 == 1) {
            return getGenericProfileErrorHandler();
        }
        if (i10 == 2) {
            return this.artistDefaultPlayableErrorHandler;
        }
        if (i10 == 3) {
            return getGenericProfileErrorHandler();
        }
        throw new C8537n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPageResponse$lambda$8(ArtistViewModel artistViewModel, Throwable th2) {
        artistViewModel.runDeferredRefresh();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryCmd(GenericProfileViewModel.EnumC14147a enumC14147a, String str, Continuation<? super MediaApiQueryCmd.Builder> continuation) {
        C14139j c14139j;
        MediaApiQueryCmd.Builder builder;
        if (continuation instanceof C14139j) {
            c14139j = (C14139j) continuation;
            int i10 = c14139j.f49206d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14139j.f49206d = i10 - Integer.MIN_VALUE;
            } else {
                c14139j = new C14139j(continuation);
            }
        } else {
            c14139j = new C14139j(continuation);
        }
        Object queryParams = c14139j.f49204b;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14139j.f49206d;
        if (i11 == 0) {
            C8541r.m11034b(queryParams);
            MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(getQueryEntity(str));
            c14139j.f49203a = builderForEntity;
            c14139j.f49206d = 1;
            queryParams = getQueryParams(enumC14147a, c14139j);
            if (queryParams == obj) {
                return obj;
            }
            builder = builderForEntity;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            builder = c14139j.f49203a;
            C8541r.m11034b(queryParams);
        }
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = builder.withUrlQueryParams((Map) queryParams);
        builderWithUrlQueryParams.withSources(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(C10075n.m14383q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8), new Integer(32)}));
        return builderWithUrlQueryParams;
    }

    private final MediaEntity getQueryEntity() {
        return getQueryEntity(getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryParams(GenericProfileViewModel.EnumC14147a enumC14147a, Continuation<? super Map<String, String>> continuation) {
        C14140k c14140k;
        String strM25651f;
        if (continuation instanceof C14140k) {
            c14140k = (C14140k) continuation;
            int i10 = c14140k.f49211e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14140k.f49211e = i10 - Integer.MIN_VALUE;
            } else {
                c14140k = new C14140k(continuation);
            }
        } else {
            c14140k = new C14140k(continuation);
        }
        Object objM25807a = c14140k.f49209c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14140k.f49211e;
        if (i11 == 0) {
            C8541r.m11034b(objM25807a);
            c14140k.f49207a = this;
            c14140k.f49208b = enumC14147a;
            c14140k.f49211e = 1;
            objM25807a = C19458r.m25807a(c14140k);
            if (objM25807a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            enumC14147a = c14140k.f49208b;
            this = c14140k.f49207a;
            C8541r.m11034b(objM25807a);
        }
        C19328B c19328b = (C19328B) objM25807a;
        int i12 = C14134e.f49184a[enumC14147a.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                return C10056H.m14321B(this.defaultPlayableContentParams);
            }
            if (i12 == 3) {
                return C10056H.m14321B(this.addedSongsArtistParams);
            }
            throw new C8537n();
        }
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(this.artistParams);
        if (c19328b != null && (strM25651f = C19336J.m25651f(c19328b)) != null) {
            linkedHashMapM14321B.put("geoHashLocation", strM25651f);
        }
        linkedHashMapM14321B.put("limit[canvas-shelves-collection:contents{displayStyle}]", this.isTabletDevice ? limitsForTabletLayout : limitsForPhoneLayout);
        return linkedHashMapM14321B;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isOnPage(String id2) {
        Relationship relationship;
        MediaEntity[] entities;
        Collection<Relationship> collectionValues;
        Collection<Relationship> collectionValues2;
        MediaEntity mediaEntity = this.pageEntity;
        if (mediaEntity != null) {
            if (C19981l.m26521c(mediaEntity.getId(), id2)) {
                return true;
            }
            MediaEntity[] mediaEntityArrM26737s = C20236f0.m26737s(mediaEntity, C20228d0.f65545a);
            if (mediaEntityArrM26737s != null) {
                for (MediaEntity mediaEntity2 : mediaEntityArrM26737s) {
                    if (C19981l.m26521c(mediaEntity2.getId(), id2)) {
                        return true;
                    }
                }
            }
            MediaEntity[] mediaEntityArrM26737s2 = C20236f0.m26737s(mediaEntity, C20232e0.f65559a);
            if (mediaEntityArrM26737s2 != null) {
                for (MediaEntity mediaEntity3 : mediaEntityArrM26737s2) {
                    if (C19981l.m26521c(mediaEntity3.getId(), id2)) {
                        return true;
                    }
                }
            }
            Map<String, Relationship> views = mediaEntity.getViews();
            if (views != null && (relationship = views.get(Relationship.CANVAS_RELATIONSHIP_KEY)) != null && (entities = relationship.getEntities()) != null) {
                for (MediaEntity mediaEntity4 : entities) {
                    Map<String, Relationship> relationships = mediaEntity4.getRelationships();
                    if (relationships != null && (collectionValues2 = relationships.values()) != null) {
                        Collection<Relationship> collection = collectionValues2;
                        if (!(collection instanceof Collection) || !collection.isEmpty()) {
                            Iterator<T> it = collection.iterator();
                            while (it.hasNext()) {
                                MediaEntity[] entities2 = ((Relationship) it.next()).getEntities();
                                if (entities2 != null) {
                                    for (MediaEntity mediaEntity5 : entities2) {
                                        if (C19981l.m26521c(mediaEntity5.getId(), id2)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Map<String, Relationship> views2 = mediaEntity4.getViews();
                    if (views2 != null && (collectionValues = views2.values()) != null) {
                        Collection<Relationship> collection2 = collectionValues;
                        if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                            Iterator<T> it2 = collection2.iterator();
                            while (it2.hasNext()) {
                                MediaEntity[] entities3 = ((Relationship) it2.next()).getEntities();
                                if (entities3 != null) {
                                    for (MediaEntity mediaEntity6 : entities3) {
                                        if (C19981l.m26521c(mediaEntity6.getId(), id2)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mergeFavoriteAttributes(MediaEntity libraryArtistEntity) {
        Objects.toString(libraryArtistEntity);
        MediaEntity data = getData();
        if (data != null) {
            data.setLibraryAttributes(libraryArtistEntity != null ? libraryArtistEntity.getLibraryAttributes() : null);
        }
        InterfaceC4871j0<Boolean> interfaceC4871j0 = this._isArtistFavorite;
        MediaEntity data2 = getData();
        boolean z10 = false;
        if (data2 != null && data2.isFavorite()) {
            z10 = true;
        }
        interfaceC4871j0.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiQueryCmd.Builder queryCmdForArtistDetailPage(MediaEntity mediaEntity) {
        Artist artist = new Artist();
        artist.setId(mediaEntity.getId());
        artist.setType(Type.ARTISTS.getType());
        MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(artist);
        builderForEntity.withMediaLibraryQueryParams(new C3914b(new C3914b.a())).withSources(C10060L.m14334q(2)).withQueryOnlyEntityMetadata(true).withQueryResults(true);
        return builderForEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryEntityMetadata(C3651d c3651d, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        C14141l c14141l;
        if (continuation instanceof C14141l) {
            c14141l = (C14141l) continuation;
            int i10 = c14141l.f49215d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14141l.f49215d = i10 - Integer.MIN_VALUE;
            } else {
                c14141l = new C14141l(continuation);
            }
        } else {
            c14141l = new C14141l(continuation);
        }
        Object objM32194b = c14141l.f49213b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14141l.f49215d;
        if (i11 == 0) {
            C8541r.m11034b(objM32194b);
            Objects.toString(c3651d);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).mo15063C(c3651d, null) : null;
            c14141l.f49212a = z10;
            c14141l.f49215d = 1;
            objM32194b = C25772j.m32194b(abstractC25927mMo15063C, c14141l);
            if (objM32194b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = c14141l.f49212a;
            C8541r.m11034b(objM32194b);
        }
        C19981l.m26524f(objM32194b, "toSuspendable(...)");
        return C0584G.m1158p((AbstractC10525l) objM32194b, z10, null, 4);
    }

    private final long refreshDelayMs(EnumC14133d urgency) {
        return urgency == EnumC14133d.URGENT ? REFRESH_DEBOUNCE_MS : Math.max(REFRESH_DEBOUNCE_MS, 5000 - (SystemClock.elapsedRealtime() - this.pageQueryAt));
    }

    private final void runDeferredRefresh() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, C6890q.f23247a, null, new C14142m(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void schedulePageRefresh(EnumC14133d urgency) {
        InterfaceC4124r0 interfaceC4124r0 = this.artistPageRequestJob;
        if (interfaceC4124r0 != null && interfaceC4124r0.isActive()) {
            deferRefresh(urgency);
            return;
        }
        String id2 = getId();
        if (id2 == null) {
            deferRefresh(urgency);
            return;
        }
        InterfaceC4124r0 interfaceC4124r1 = this.pageRefreshJob;
        if (interfaceC4124r1 != null && interfaceC4124r1.isActive()) {
            if (SystemClock.elapsedRealtime() >= this.pageQueryAt) {
                deferRefresh(urgency);
                return;
            } else {
                if (urgency == EnumC14133d.ROUTINE || this.scheduledRefreshUrgency == EnumC14133d.URGENT) {
                    return;
                }
                this.deferredRefresh = null;
                InterfaceC4124r0 interfaceC4124r2 = this.pageRefreshJob;
                if (interfaceC4124r2 != null) {
                    interfaceC4124r2.mo6132a(null);
                }
            }
        }
        long jRefreshDelayMs = refreshDelayMs(urgency);
        Objects.toString(urgency);
        this.deferredRefresh = null;
        this.scheduledRefreshUrgency = urgency;
        this.pageQueryAt = SystemClock.elapsedRealtime() + jRefreshDelayMs;
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4059J0 c4059j0M6221c = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.pageRefreshErrorHandler), null, new C14143n(jRefreshDelayMs, this, id2, null), 2);
        this.pageRefreshJob = c4059j0M6221c;
        c4059j0M6221c.mo6129G(new C5012i(this, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schedulePageRefresh$lambda$10(ArtistViewModel artistViewModel, Throwable th2) {
        artistViewModel.runDeferredRefresh();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void seedFavoriteStateFrom(MediaEntity entity) {
        boolean zIsFavorite = entity.isFavorite();
        Boolean bool = this.pendingFavoriteWrite;
        if (bool == null || bool.equals(Boolean.valueOf(zIsFavorite))) {
            this.pendingFavoriteWrite = null;
            this._isArtistFavorite.setValue(Boolean.valueOf(zIsFavorite));
        }
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public void getArtistInFavorites(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        mediaEntity.getTitle();
        mediaEntity.getId();
        InterfaceC4124r0 interfaceC4124r0 = this.isArtistFavoriteJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.isArtistFavoriteJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14137h(mediaEntity, null), 3);
    }

    public final InterfaceC4899x0<MediaEntity> getDefaultPlayableContentFlow() {
        return this.defaultPlayableContentFlow;
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.EnumC14147a requestProfileType) {
        C19981l.m26525g(requestProfileType, "requestProfileType");
        InterfaceC4124r0 interfaceC4124r0 = this.artistPageRequestJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r1 = this.pageRefreshJob;
        if (interfaceC4124r1 != null) {
            interfaceC4124r1.mo6132a(null);
        }
        InterfaceC4046D errorHandler = getErrorHandler(requestProfileType);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        this.artistPageRequestJob = C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(errorHandler), null, new C14138i(requestProfileType, null), 2);
        this.pageQueryAt = SystemClock.elapsedRealtime();
        InterfaceC4124r0 interfaceC4124r2 = this.artistPageRequestJob;
        if (interfaceC4124r2 != null) {
            interfaceC4124r2.mo6129G(new C3414g(this, 8));
        }
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "artist_detail";
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public InterfaceC2854a getPlaylistSession() {
        InterfaceC15614a interfaceC15614a = this.activityLevelAttributesReaderInterface;
        if (interfaceC15614a != null) {
            return (InterfaceC2854a) interfaceC15614a.getAttributeValue(32, InterfaceC2854a.class);
        }
        return null;
    }

    public final InterfaceC4899x0<Boolean> isArtistFavoriteFlow() {
        return this.isArtistFavoriteFlow;
    }

    public final InterfaceC4899x0<Boolean> isHostHiddenFlow() {
        return this.isHostHiddenFlow;
    }

    public final InterfaceC4899x0<Boolean> isPlayerExpandedFlow() {
        return this.isPlayerExpandedFlow;
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        InterfaceC4124r0 interfaceC4124r0 = this.artistPageRequestJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r1 = this.isArtistFavoriteJob;
        if (interfaceC4124r1 != null) {
            interfaceC4124r1.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r2 = this.setFavoriteJob;
        if (interfaceC4124r2 != null) {
            interfaceC4124r2.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r3 = this.defaultPlayableContentJob;
        if (interfaceC4124r3 != null) {
            interfaceC4124r3.mo6132a(null);
        }
        InterfaceC4124r0 interfaceC4124r4 = this.pageRefreshJob;
        if (interfaceC4124r4 != null) {
            interfaceC4124r4.mo6132a(null);
        }
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        schedulePageRefresh(EnumC14133d.ROUTINE);
    }

    public final void setHostHidden(boolean hidden) {
        this._isHostHidden.setValue(Boolean.valueOf(hidden));
    }

    public final void setPlayerExpanded(boolean expanded) {
        this._isPlayerExpanded.setValue(Boolean.valueOf(expanded));
    }

    public final InterfaceC14153c toggleArtistFavorite() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) {
            return InterfaceC14153c.b.f49238a;
        }
        MediaEntity data = getData();
        if (data == null) {
            return InterfaceC14153c.a.f49237a;
        }
        boolean zBooleanValue = this._isArtistFavorite.getValue().booleanValue();
        boolean z10 = !zBooleanValue;
        int i10 = !zBooleanValue ? 2 : 1;
        this._isArtistFavorite.setValue(Boolean.valueOf(z10));
        this.pendingFavoriteWrite = Boolean.valueOf(z10);
        InterfaceC4124r0 interfaceC4124r0 = this.setFavoriteJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.setFavoriteJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14146q(data, i10, this, z10, null), 3);
        return !zBooleanValue ? InterfaceC14153c.c.f49239a : InterfaceC14153c.d.f49240a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ArtistViewModel(InterfaceC15614a interfaceC15614a, InterfaceC15614a interfaceC15614a2, LibraryViewModel libraryViewModel, InterfaceC15616c interfaceC15616c, boolean z10, int i10, C19976g c19976g) {
        if ((i10 & 16) != 0) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            z10 = AppleMusicApplication.C10541a.m15193a().getResources().getBoolean(R.bool.is_tablet);
        }
        this(interfaceC15614a, interfaceC15614a2, libraryViewModel, interfaceC15616c, z10);
    }

    private final MediaEntity getQueryEntity(String artistId) {
        Artist artist = new Artist();
        artist.setId(artistId);
        artist.setType(Type.ARTISTS.getType());
        return artist;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistViewModel(InterfaceC15614a activityLevelAttributesReaderInterface, InterfaceC15614a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, InterfaceC15616c notifyActivityOfChanges, boolean z10) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        C19981l.m26525g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        C19981l.m26525g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.isTabletDevice = z10;
        List<String> listM14390t = C10076o.m14390t(BaseProfileEpoxyController.TOP_SONGS, BaseProfileEpoxyController.FULL_ALBUMS, BaseProfileEpoxyController.FEATURED_ALBUMS, BaseProfileEpoxyController.FEATURED_PLAYLISTS, BaseProfileEpoxyController.LATEST_RELEASE, BaseProfileEpoxyController.SINGLES, BaseProfileEpoxyController.LIVE_ALBUMS, BaseProfileEpoxyController.COMPILATION_ALBUMS, BaseProfileEpoxyController.APPEARS_ON_ALBUMS, BaseProfileEpoxyController.FEATURED_RELEASE);
        this.addedSongsLimitedViews = listM14390t;
        this.artistParams = C10056H.m14325t(new Pair("views", "canvas,artist-biography-canvas"), new Pair("include[canvas-shelves-collection]", "contents"), new Pair("include[canvas-shelves-group]", "children"), new Pair("include[uploaded-videos]", "curator"), new Pair("extend[canvas-shelves-header]", "badge"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, C10083v.m14454j0(C10076o.m14390t("keyColor", "hero", "bornOrFormed", "artistBio", "isGroup", "editorialArtwork", TtmlNode.ATTR_TTS_ORIGIN, "editorialNotes"), ",", null, null, null, 62)), new Pair("extend[artists]", "editorialVideo"), new Pair("extend[albums]", "editorialVideo"), new Pair("art[artists:url]", "c,f"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"), new Pair("include[concerts]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets"), new Pair("relate[canvas-shelves-collection]", Relationship.SEE_ALL_RELATIONSHIP_KEY), new Pair("platform", "android"));
        this.addedSongsArtistParams = C10056H.m14325t(new Pair("extend[artists]", "editorialVideo"), new Pair("art[artists:url]", "c"), new Pair("views", C10083v.m14454j0(listM14390t, ",", null, null, null, 62)), new Pair("limit[artists:view.top-songs]", "24"), new Pair("limit[artists:view.nearby-upcoming-concerts]", "4"), new Pair("relate[songs]", C10083v.m14454j0(C10076o.m14390t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.ALBUMS_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        this.defaultPlayableContentParams = C10056H.m14325t(new Pair("art[artists:url]", "c"), new Pair("include", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        Boolean bool = Boolean.FALSE;
        C4901y0 c4901y0M7132a = C4903z0.m7132a(bool);
        this._isArtistFavorite = c4901y0M7132a;
        this.isArtistFavoriteFlow = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(null);
        this._defaultPlayableContent = c4901y0M7132a2;
        this.defaultPlayableContentFlow = C12947Q0.m16676f(c4901y0M7132a2);
        C4901y0 c4901y0M7132a3 = C4903z0.m7132a(bool);
        this._isHostHidden = c4901y0M7132a3;
        this.isHostHiddenFlow = C12947Q0.m16676f(c4901y0M7132a3);
        C4901y0 c4901y0M7132a4 = C4903z0.m7132a(bool);
        this._isPlayerExpanded = c4901y0M7132a4;
        this.isPlayerExpandedFlow = C12947Q0.m16676f(c4901y0M7132a4);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14130a(null), 3);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14131b(null), 3);
        InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
        this.artistDefaultPlayableErrorHandler = new C14144o(this);
        this.pageRefreshErrorHandler = new C14145p(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getQueryCmd(GenericProfileViewModel.EnumC14147a enumC14147a, Continuation<? super MediaApiQueryCmd.Builder> continuation) {
        return getQueryCmd(enumC14147a, getId(), continuation);
    }
}
