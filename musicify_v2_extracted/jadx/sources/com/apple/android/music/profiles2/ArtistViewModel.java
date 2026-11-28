package com.apple.android.music.profiles2;

import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.J0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.k0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.os.SystemClock;
import androidx.lifecycle.c0;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.v0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.Q0;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C4609h0;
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
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p042bi.H;
import p042bi.L;
import p042bi.v;
import p200j8.B;
import p200j8.J;
import p242la.C5329d0;
import p242la.C5332e0;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 ~2\u00020\u0001:\u0003\u007f\u0080\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0014¢\u0006\u0004\b&\u0010\u0018J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010)J$\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+2\u0006\u0010*\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0019H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u0010.\u001a\u00020\u00192\b\u00100\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b.\u00101J\u0018\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b3\u0010-J\"\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u00132\b\u00100\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107J\u0017\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010?\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b?\u0010;J\u000f\u0010@\u001a\u00020\u000eH\u0002¢\u0006\u0004\b@\u0010\u0018J\u0019\u0010B\u001a\u00020\u000e2\b\u0010A\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\bD\u0010EJ$\u0010J\u001a\u0004\u0018\u00010I2\b\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\tH\u0082@¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010O\u001a\u00020\u000e2\b\u0010N\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bO\u0010\u001cJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u0019H\u0002¢\u0006\u0004\bQ\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010RR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020 0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010c\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010bR\u0016\u0010d\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bj\u0010lR\u0018\u0010m\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010hR\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190i8\u0006¢\u0006\f\n\u0004\bp\u0010k\u001a\u0004\bq\u0010lR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010hR\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bs\u0010k\u001a\u0004\bs\u0010lR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010hR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020\t0i8\u0006¢\u0006\f\n\u0004\bu\u0010k\u001a\u0004\bu\u0010lR\u0018\u0010v\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010RR\u0018\u0010y\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010{\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010}\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010|¨\u0006\u0081\u0001"}, d2 = {"Lcom/apple/android/music/profiles2/ArtistViewModel;", "Lcom/apple/android/music/profiles2/GenericProfileViewModel;", "Lcom/apple/android/music/viewmodel/a;", "activityLevelAttributesReaderInterface", "playerLevelAttributesReaderInterface", "Lcom/apple/android/music/library2/LibraryViewModel;", "libraryViewModel", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "", "isTabletDevice", "<init>", "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Z)V", "hidden", "", "setHostHidden", "(Z)V", EditorialElement.DisplayStyle.EXPANDED, "setPlayerExpanded", "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;", "requestProfileType", "getPageResponse", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V", "reloadFromCloudServiceEvent", "()V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "mediaEntity", "getArtistInFavorites", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Lcom/apple/android/music/profiles2/c;", "toggleArtistFavorite", "()Lcom/apple/android/music/profiles2/c;", "", "getPlayActivityFeatureName", "()Ljava/lang/String;", "LJ9/a;", "getPlaylistSession", "()LJ9/a;", "onCleared", "id", "isOnPage", "(Ljava/lang/String;)Z", "profileRequestType", "", "getQueryParams", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueryEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID, "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "getQueryCmd", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LNj/D;", "getErrorHandler", "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)LNj/D;", "Lcom/apple/android/music/profiles2/ArtistViewModel$d;", "urgency", "schedulePageRefresh", "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V", "", "refreshDelayMs", "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)J", "deferRefresh", "runDeferredRefresh", "forArtistId", "fetchDefaultPlayableContent", "(Ljava/lang/String;)V", "getArtistID", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LM6/d;", "itemInfo", "withQueryResults", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "queryLibraryEntityMetadata", "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queryCmdForArtistDetailPage", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;", "libraryArtistEntity", "mergeFavoriteAttributes", "entity", "seedFavoriteStateFrom", "Z", "", "addedSongsLimitedViews", "Ljava/util/List;", "artistParams", "Ljava/util/Map;", "addedSongsArtistParams", "defaultPlayableContentParams", "LNj/r0;", "artistPageRequestJob", "LNj/r0;", "isArtistFavoriteJob", "setFavoriteJob", "defaultPlayableContentJob", "pageRefreshJob", "deferredRefresh", "Lcom/apple/android/music/profiles2/ArtistViewModel$d;", "scheduledRefreshUrgency", "pageQueryAt", "J", "LQj/j0;", "_isArtistFavorite", "LQj/j0;", "LQj/x0;", "isArtistFavoriteFlow", "LQj/x0;", "()LQj/x0;", "pendingFavoriteWrite", "Ljava/lang/Boolean;", "_defaultPlayableContent", "defaultPlayableContentFlow", "getDefaultPlayableContentFlow", "_isHostHidden", "isHostHiddenFlow", "_isPlayerExpanded", "isPlayerExpandedFlow", "lastSeenArtistId", "Ljava/lang/String;", "defaultPlayableContentFetched", "pageEntity", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "artistDefaultPlayableErrorHandler", "LNj/D;", "pageRefreshErrorHandler", "Companion", "c", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    private final j0<MediaEntity> _defaultPlayableContent;
    private final j0<Boolean> _isArtistFavorite;
    private final j0<Boolean> _isHostHidden;
    private final j0<Boolean> _isPlayerExpanded;
    private final Map<String, String> addedSongsArtistParams;
    private final List<String> addedSongsLimitedViews;
    private final D artistDefaultPlayableErrorHandler;
    private InterfaceC1721r0 artistPageRequestJob;
    private final Map<String, String> artistParams;
    private boolean defaultPlayableContentFetched;
    private final x0<MediaEntity> defaultPlayableContentFlow;
    private InterfaceC1721r0 defaultPlayableContentJob;
    private final Map<String, String> defaultPlayableContentParams;
    private d deferredRefresh;
    private final x0<Boolean> isArtistFavoriteFlow;
    private InterfaceC1721r0 isArtistFavoriteJob;
    private final x0<Boolean> isHostHiddenFlow;
    private final x0<Boolean> isPlayerExpandedFlow;
    private final boolean isTabletDevice;
    private String lastSeenArtistId;
    private MediaEntity pageEntity;
    private long pageQueryAt;
    private final D pageRefreshErrorHandler;
    private InterfaceC1721r0 pageRefreshJob;
    private Boolean pendingFavoriteWrite;
    private d scheduledRefreshUrgency;
    private InterfaceC1721r0 setFavoriteJob;
    private static final String limitsForPhoneLayout = v.j0(p042bi.o.t("artist-featured-track-lockup:24", "square-lockup:13", "horizontal-lockup:5", "calendar-event-lockup:5", "adaptive-horizontal-square-lockup-medium:5"), ",", null, null, null, 62);
    private static final String limitsForTabletLayout = v.j0(p042bi.o.t("artist-featured-track-lockup:24", "square-lockup:13", "horizontal-lockup:9", "calendar-event-lockup:8", "adaptive-horizontal-square-lockup-medium:8"), ",", null, null, null, 62);

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$1", f = "ArtistViewModel.kt", l = {BR.lineSpacing}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47888a;

        /* JADX INFO: renamed from: com.apple.android.music.profiles2.ArtistViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0557a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47890a;

            public C0557a(ArtistViewModel artistViewModel) {
                this.f47890a = artistViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                com.apple.android.music.profiles2.d dVar = (com.apple.android.music.profiles2.d) obj;
                ArtistViewModel artistViewModel = this.f47890a;
                try {
                    if (dVar instanceof com.apple.android.music.profiles2.d.C0559d) {
                        artistViewModel.pageEntity = ((com.apple.android.music.profiles2.d.C0559d) dVar).f47958e;
                        artistViewModel.seedFavoriteStateFrom(((com.apple.android.music.profiles2.d.C0559d) dVar).f47958e);
                        String id2 = ((com.apple.android.music.profiles2.d.C0559d) dVar).f47958e.getId();
                        boolean zC = kotlin.jvm.internal.l.c(id2, artistViewModel.lastSeenArtistId);
                        if (!zC) {
                            artistViewModel.lastSeenArtistId = id2;
                            artistViewModel._defaultPlayableContent.setValue(null);
                            artistViewModel.defaultPlayableContentFetched = false;
                        }
                        if (!zC || !artistViewModel.defaultPlayableContentFetched) {
                            artistViewModel.fetchDefaultPlayableContent(id2);
                        }
                    }
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception unused) {
                    String unused2 = ArtistViewModel.TAG;
                }
                return Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47888a;
            if (i10 == 0) {
                r.b(obj);
                ArtistViewModel artistViewModel = ArtistViewModel.this;
                x0<com.apple.android.music.profiles2.d> uiStateFlow = artistViewModel.getUiStateFlow();
                C0557a c0557a = new C0557a(artistViewModel);
                this.f47888a = 1;
                if (uiStateFlow.collect(c0557a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$2", f = "ArtistViewModel.kt", l = {BR.onHeaderClickListener}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47891a;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47893a;

            public a(ArtistViewModel artistViewModel) {
                this.f47893a = artistViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                try {
                    v0 v0Var = ((P9.c) obj).f15329a;
                    String str = v0Var.f41790a;
                    String unused = ArtistViewModel.TAG;
                    ArtistViewModel artistViewModel = this.f47893a;
                    if (str != null && str.equals(artistViewModel.getId())) {
                        boolean z10 = v0Var.f41791b == 2;
                        if (artistViewModel.pendingFavoriteWrite != null && !kotlin.jvm.internal.l.c(artistViewModel.pendingFavoriteWrite, Boolean.valueOf(z10))) {
                            String unused2 = ArtistViewModel.TAG;
                            artistViewModel.pendingFavoriteWrite = null;
                        }
                    }
                    if (str != null && artistViewModel.isOnPage(str)) {
                        artistViewModel.schedulePageRefresh(d.URGENT);
                        return Unit.f62964a;
                    }
                    String unused3 = ArtistViewModel.TAG;
                    return Unit.f62964a;
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception unused4) {
                    String unused5 = ArtistViewModel.TAG;
                }
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47891a;
            if (i10 == 0) {
                r.b(obj);
                P9.f.f15333a.getClass();
                k0 k0Var = P9.f.l;
                a aVar2 = new a(ArtistViewModel.this);
                this.f47891a = 1;
                if (k0Var.f16132a.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            throw new p020ai.h();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d ROUTINE;
        public static final d URGENT;

        static {
            d dVar = new d("URGENT", 0);
            URGENT = dVar;
            d dVar2 = new d("ROUTINE", 1);
            ROUTINE = dVar2;
            d[] dVarArr = {dVar, dVar2};
            $VALUES = dVarArr;
            $ENTRIES = C4609h0.e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f47894a;

        static {
            int[] iArr = new int[GenericProfileViewModel.a.values().length];
            try {
                iArr[GenericProfileViewModel.a.GENERIC_PROFILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GenericProfileViewModel.a.PLAYABLE_DEFAULT_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GenericProfileViewModel.a.SIMPLIFIED_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f47894a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$fetchDefaultPlayableContent$1", f = "ArtistViewModel.kt", l = {608, 609}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47895a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f47897c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f47898a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47899b;

            public a(ArtistViewModel artistViewModel, String str) {
                this.f47898a = str;
                this.f47899b = artistViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) throws Throwable {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse == null || !mediaApiResponse.isCommandCompleted()) {
                    return Unit.f62964a;
                }
                Xj.c cVar = Y.f13596a;
                Object objF = C1699g.f(Uj.q.f22955a, new com.apple.android.music.profiles2.b(this.f47898a, this.f47899b, mediaApiResponse, null), continuation);
                return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f47897c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new f(this.f47897c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (r7.collect(r1, r6) == r0) goto L15;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f47895a
                java.lang.String r2 = r6.f47897c
                com.apple.android.music.profiles2.ArtistViewModel r3 = com.apple.android.music.profiles2.ArtistViewModel.this
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L20
                if (r1 == r5) goto L1c
                if (r1 != r4) goto L14
                p020ai.r.b(r7)
                goto L4c
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1c:
                p020ai.r.b(r7)
                goto L2e
            L20:
                p020ai.r.b(r7)
                com.apple.android.music.profiles2.GenericProfileViewModel$a r7 = com.apple.android.music.profiles2.GenericProfileViewModel.a.PLAYABLE_DEFAULT_CONTENT
                r6.f47895a = r5
                java.lang.Object r7 = com.apple.android.music.profiles2.ArtistViewModel.access$getQueryCmd(r3, r7, r2, r6)
                if (r7 != r0) goto L2e
                goto L4b
            L2e:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r7 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder) r7
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r7 = r7.build()
                Qj.g r7 = r1.queryEntityWithFlow(r7)
                com.apple.android.music.profiles2.ArtistViewModel$f$a r1 = new com.apple.android.music.profiles2.ArtistViewModel$f$a
                r1.<init>(r3, r2)
                r6.f47895a = r4
                java.lang.Object r6 = r7.collect(r1, r6)
                if (r6 != r0) goto L4c
            L4b:
                return r0
            L4c:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles2.ArtistViewModel.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {642}, m = "getArtistID")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f47900a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f47902c;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47900a = obj;
            this.f47902c |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getArtistID(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$getArtistInFavorites$1", f = "ArtistViewModel.kt", l = {668}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47903a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f47905c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47906a;

            public a(ArtistViewModel artistViewModel) {
                this.f47906a = artistViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaEntity[] data;
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data);
                String unused = ArtistViewModel.TAG;
                if (mediaEntity != null) {
                    mediaEntity.getTitle();
                }
                if (mediaEntity != null) {
                    mediaEntity.isFavorite();
                }
                this.f47906a.mergeFavoriteAttributes(mediaEntity);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MediaEntity mediaEntity, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f47905c = mediaEntity;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new h(this.f47905c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f47903a;
            if (i10 == 0) {
                r.b(obj);
                MediaEntity mediaEntity = this.f47905c;
                ArtistViewModel artistViewModel = ArtistViewModel.this;
                InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(artistViewModel.queryCmdForArtistDetailPage(mediaEntity).build());
                a aVar2 = new a(artistViewModel);
                this.f47903a = 1;
                if (interfaceC1832gQueryEntityWithFlow.collect(aVar2, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$getPageResponse$1", f = "ArtistViewModel.kt", l = {BR.tracklistGradientVisible, 467, 469}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiRepository f47907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f47908b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ GenericProfileViewModel.a f47910d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47911a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ GenericProfileViewModel.a f47912b;

            public a(ArtistViewModel artistViewModel, GenericProfileViewModel.a aVar) {
                this.f47911a = artistViewModel;
                this.f47912b = aVar;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse != null && mediaApiResponse.isCommandCompleted()) {
                    this.f47911a.handleProfileRequestResponse(mediaApiResponse, this.f47912b);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(GenericProfileViewModel.a aVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f47910d = aVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new i(this.f47910d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 207
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles2.ArtistViewModel.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {BR.subImageUrl}, m = "getQueryCmd")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public MediaApiQueryCmd.Builder f47913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47914b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47916d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47914b = obj;
            this.f47916d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryCmd(null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {BR.seekable}, m = "getQueryParams")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArtistViewModel f47917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public GenericProfileViewModel.a f47918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f47919c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f47921e;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47919c = obj;
            this.f47921e |= Integer.MIN_VALUE;
            return ArtistViewModel.this.getQueryParams(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel", f = "ArtistViewModel.kt", l = {656}, m = "queryLibraryEntityMetadata")
    public static final class l extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f47922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f47923b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f47925d;

        public l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f47923b = obj;
            this.f47925d |= Integer.MIN_VALUE;
            return ArtistViewModel.this.queryLibraryEntityMetadata(null, false, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$runDeferredRefresh$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {
        public m(Continuation<? super m> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ArtistViewModel.this.new m(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((m) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            ArtistViewModel artistViewModel = ArtistViewModel.this;
            d dVar = artistViewModel.deferredRefresh;
            if (dVar == null) {
                return Unit.f62964a;
            }
            artistViewModel.deferredRefresh = null;
            String unused = ArtistViewModel.TAG;
            dVar.toString();
            artistViewModel.schedulePageRefresh(dVar);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$schedulePageRefresh$1", f = "ArtistViewModel.kt", l = {546, 547, 548}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47927a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f47928b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArtistViewModel f47929c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f47930d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ ArtistViewModel f47931a;

            public a(ArtistViewModel artistViewModel) {
                this.f47931a = artistViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
                if (mediaApiResponse == null || !mediaApiResponse.isCommandCompleted()) {
                    return Unit.f62964a;
                }
                MediaEntity[] data = mediaApiResponse.getData();
                if (data == null || data.length == 0) {
                    String unused = ArtistViewModel.TAG;
                    return Unit.f62964a;
                }
                this.f47931a.handleProfileRequestResponse(mediaApiResponse, GenericProfileViewModel.a.GENERIC_PROFILE);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j10, ArtistViewModel artistViewModel, String str, Continuation<? super n> continuation) {
            super(2, continuation);
            this.f47928b = j10;
            this.f47929c = artistViewModel;
            this.f47930d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.f47928b, this.f47929c, this.f47930d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            if (r8.collect(r1, r7) == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f47927a
                com.apple.android.music.profiles2.ArtistViewModel r2 = r7.f47929c
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 != r3) goto L15
                p020ai.r.b(r8)
                goto L5e
            L15:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1d:
                p020ai.r.b(r8)
                goto L40
            L21:
                p020ai.r.b(r8)
                goto L33
            L25:
                p020ai.r.b(r8)
                r7.f47927a = r5
                long r5 = r7.f47928b
                java.lang.Object r8 = Nj.S.b(r5, r7)
                if (r8 != r0) goto L33
                goto L5d
            L33:
                com.apple.android.music.profiles2.GenericProfileViewModel$a r8 = com.apple.android.music.profiles2.GenericProfileViewModel.a.GENERIC_PROFILE
                r7.f47927a = r4
                java.lang.String r1 = r7.f47930d
                java.lang.Object r8 = com.apple.android.music.profiles2.ArtistViewModel.access$getQueryCmd(r2, r8, r1, r7)
                if (r8 != r0) goto L40
                goto L5d
            L40:
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r8 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd.Builder) r8
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r8 = r8.build()
                Qj.g r8 = r1.queryEntityWithFlow(r8)
                com.apple.android.music.profiles2.ArtistViewModel$n$a r1 = new com.apple.android.music.profiles2.ArtistViewModel$n$a
                r1.<init>(r2)
                r7.f47927a = r3
                java.lang.Object r7 = r8.collect(r1, r7)
                if (r7 != r0) goto L5e
            L5d:
                return r0
            L5e:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.profiles2.ArtistViewModel.n.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArtistViewModel f47932a;

        /* JADX WARN: Illegal instructions before constructor call */
        public o(ArtistViewModel artistViewModel) {
            D.a aVar = D.a.f13561a;
            this.f47932a = artistViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ArtistViewModel.TAG;
            this.f47932a.getId();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = ArtistViewModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.profiles2.ArtistViewModel$toggleArtistFavorite$1", f = "ArtistViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f47933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f47934b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArtistViewModel f47935c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f47936d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(MediaEntity mediaEntity, int i10, ArtistViewModel artistViewModel, boolean z10, Continuation<? super q> continuation) {
            super(2, continuation);
            this.f47933a = mediaEntity;
            this.f47934b = i10;
            this.f47935c = artistViewModel;
            this.f47936d = z10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.f47933a, this.f47934b, this.f47935c, this.f47936d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((q) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            LibraryAttributes libraryAttributes;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f47933a;
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            Integer num = libraryAttributes2 != null ? new Integer(libraryAttributes2.getLikeState()) : null;
            try {
                LibraryAttributes libraryAttributes3 = mediaEntity.getLibraryAttributes();
                int i10 = this.f47934b;
                if (libraryAttributes3 != null) {
                    libraryAttributes3.setLikeState(i10);
                }
                CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
                BaseContentItem baseContentItem = collectionItemView$default instanceof BaseContentItem ? (BaseContentItem) collectionItemView$default : null;
                if (baseContentItem == null) {
                    return Unit.f62964a;
                }
                F9.o.v(baseContentItem, MediaLibrary.f.a(i10), i10, true);
                return Unit.f62964a;
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = ArtistViewModel.TAG;
                if (num != null && (libraryAttributes = mediaEntity.getLibraryAttributes()) != null) {
                    libraryAttributes.setLikeState(num.intValue());
                }
                ArtistViewModel artistViewModel = this.f47935c;
                artistViewModel._isArtistFavorite.setValue(Boolean.valueOf(!this.f47936d));
                artistViewModel.pendingFavoriteWrite = null;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ArtistViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges) {
        this(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges, false, 16, null);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
    }

    private final void deferRefresh(d urgency) {
        d dVar = d.URGENT;
        if (urgency != dVar && this.deferredRefresh != dVar) {
            dVar = d.ROUTINE;
        }
        this.deferredRefresh = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchDefaultPlayableContent(String forArtistId) {
        InterfaceC1721r0 interfaceC1721r0 = this.defaultPlayableContentJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        if (forArtistId == null) {
            return;
        }
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        this.defaultPlayableContentJob = C1699g.c(aVarA, Xj.b.f26480b.plus(this.artistDefaultPlayableErrorHandler), null, new f(forArtistId, null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getArtistID(Continuation<? super String> continuation) {
        g gVar;
        MediaEntity[] data;
        MediaEntity mediaEntity;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f47902c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f47902c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objQueryLibraryEntityMetadata = gVar.f47900a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f47902c;
        boolean z10 = true;
        if (i11 == 0) {
            r.b(objQueryLibraryEntityMetadata);
            getPersistentId();
            Artist artist = new Artist();
            Long persistentId = getPersistentId();
            if (persistentId != null) {
                artist.setPersistentId(persistentId.longValue());
                artist.setType(Type.ARTISTS.getType());
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                if (mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).r() : false) {
                    ArrayList arrayListU = C9.G.u(artist);
                    M6.d dVar = arrayListU != null ? (M6.d) v.b0(arrayListU) : null;
                    gVar.f47902c = 1;
                    objQueryLibraryEntityMetadata = queryLibraryEntityMetadata(dVar, false, gVar);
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
        r.b(objQueryLibraryEntityMetadata);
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

    private final D getErrorHandler(GenericProfileViewModel.a requestProfileType) {
        int i10 = e.f47894a[requestProfileType.ordinal()];
        if (i10 == 1) {
            return getGenericProfileErrorHandler();
        }
        if (i10 == 2) {
            return this.artistDefaultPlayableErrorHandler;
        }
        if (i10 == 3) {
            return getGenericProfileErrorHandler();
        }
        throw new p020ai.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPageResponse$lambda$8(ArtistViewModel artistViewModel, Throwable th2) {
        artistViewModel.runDeferredRefresh();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryCmd(GenericProfileViewModel.a aVar, String str, Continuation<? super MediaApiQueryCmd.Builder> continuation) {
        j jVar;
        MediaApiQueryCmd.Builder builder;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f47916d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f47916d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object queryParams = jVar.f47914b;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f47916d;
        if (i11 == 0) {
            r.b(queryParams);
            MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(getQueryEntity(str));
            jVar.f47913a = builderForEntity;
            jVar.f47916d = 1;
            queryParams = getQueryParams(aVar, jVar);
            if (queryParams == obj) {
                return obj;
            }
            builder = builderForEntity;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            builder = jVar.f47913a;
            r.b(queryParams);
        }
        MediaApiQueryCmd.Builder builderWithUrlQueryParams = builder.withUrlQueryParams((Map) queryParams);
        builderWithUrlQueryParams.withSources(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2)})).withMergeStrategy(p042bi.n.q0(new Integer[]{new Integer(1), new Integer(2), new Integer(8), new Integer(32)}));
        return builderWithUrlQueryParams;
    }

    private final MediaEntity getQueryEntity() {
        return getQueryEntity(getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getQueryParams(GenericProfileViewModel.a aVar, Continuation<? super Map<String, String>> continuation) {
        k kVar;
        String strF;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i10 = kVar.f47921e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f47921e = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objA = kVar.f47919c;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f47921e;
        if (i11 == 0) {
            r.b(objA);
            kVar.f47917a = this;
            kVar.f47918b = aVar;
            kVar.f47921e = 1;
            objA = p202ja.r.a(kVar);
            if (objA == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = kVar.f47918b;
            this = kVar.f47917a;
            r.b(objA);
        }
        B b10 = (B) objA;
        int i12 = e.f47894a[aVar.ordinal()];
        if (i12 != 1) {
            if (i12 == 2) {
                return H.B(this.defaultPlayableContentParams);
            }
            if (i12 == 3) {
                return H.B(this.addedSongsArtistParams);
            }
            throw new p020ai.n();
        }
        LinkedHashMap linkedHashMapB = H.B(this.artistParams);
        if (b10 != null && (strF = J.f(b10)) != null) {
            linkedHashMapB.put("geoHashLocation", strF);
        }
        linkedHashMapB.put("limit[canvas-shelves-collection:contents{displayStyle}]", this.isTabletDevice ? limitsForTabletLayout : limitsForPhoneLayout);
        return linkedHashMapB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isOnPage(String id2) {
        Relationship relationship;
        MediaEntity[] entities;
        Collection<Relationship> collectionValues;
        Collection<Relationship> collectionValues2;
        MediaEntity mediaEntity = this.pageEntity;
        if (mediaEntity != null) {
            if (kotlin.jvm.internal.l.c(mediaEntity.getId(), id2)) {
                return true;
            }
            MediaEntity[] mediaEntityArrS = C5335f0.s(mediaEntity, C5329d0.f63910a);
            if (mediaEntityArrS != null) {
                for (MediaEntity mediaEntity2 : mediaEntityArrS) {
                    if (kotlin.jvm.internal.l.c(mediaEntity2.getId(), id2)) {
                        return true;
                    }
                }
            }
            MediaEntity[] mediaEntityArrS2 = C5335f0.s(mediaEntity, C5332e0.f63924a);
            if (mediaEntityArrS2 != null) {
                for (MediaEntity mediaEntity3 : mediaEntityArrS2) {
                    if (kotlin.jvm.internal.l.c(mediaEntity3.getId(), id2)) {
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
                                        if (kotlin.jvm.internal.l.c(mediaEntity5.getId(), id2)) {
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
                                        if (kotlin.jvm.internal.l.c(mediaEntity6.getId(), id2)) {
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
        j0<Boolean> j0Var = this._isArtistFavorite;
        MediaEntity data2 = getData();
        boolean z10 = false;
        if (data2 != null && data2.isFavorite()) {
            z10 = true;
        }
        j0Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MediaApiQueryCmd.Builder queryCmdForArtistDetailPage(MediaEntity mediaEntity) {
        Artist artist = new Artist();
        artist.setId(mediaEntity.getId());
        artist.setType(Type.ARTISTS.getType());
        MediaApiQueryCmd.Builder builderForEntity = new MediaApiQueryCmd.Builder().forEntity(artist);
        builderForEntity.withMediaLibraryQueryParams(new N6.b(new N6.b.a())).withSources(L.q(2)).withQueryOnlyEntityMetadata(true).withQueryResults(true);
        return builderForEntity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object queryLibraryEntityMetadata(M6.d dVar, boolean z10, Continuation<? super MediaApiResponse> continuation) {
        l lVar;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i10 = lVar.f47925d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f47925d = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object objB = lVar.f47923b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f47925d;
        if (i11 == 0) {
            r.b(objB);
            Objects.toString(dVar);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            p522zh.m<com.apple.android.medialibrary.results.l> mVarC = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(dVar, null) : null;
            lVar.f47922a = z10;
            lVar.f47925d = 1;
            objB = p515z9.j.b(mVarC, lVar);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = lVar.f47922a;
            r.b(objB);
        }
        kotlin.jvm.internal.l.f(objB, "toSuspendable(...)");
        return C9.G.p((com.apple.android.medialibrary.results.l) objB, z10, null, 4);
    }

    private final long refreshDelayMs(d urgency) {
        return urgency == d.URGENT ? REFRESH_DEBOUNCE_MS : Math.max(REFRESH_DEBOUNCE_MS, 5000 - (SystemClock.elapsedRealtime() - this.pageQueryAt));
    }

    private final void runDeferredRefresh() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Uj.q.f22955a, null, new m(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void schedulePageRefresh(d urgency) {
        InterfaceC1721r0 interfaceC1721r0 = this.artistPageRequestJob;
        if (interfaceC1721r0 != null && interfaceC1721r0.isActive()) {
            deferRefresh(urgency);
            return;
        }
        String id2 = getId();
        if (id2 == null) {
            deferRefresh(urgency);
            return;
        }
        InterfaceC1721r0 interfaceC1721r1 = this.pageRefreshJob;
        if (interfaceC1721r1 != null && interfaceC1721r1.isActive()) {
            if (SystemClock.elapsedRealtime() >= this.pageQueryAt) {
                deferRefresh(urgency);
                return;
            } else {
                if (urgency == d.ROUTINE || this.scheduledRefreshUrgency == d.URGENT) {
                    return;
                }
                this.deferredRefresh = null;
                InterfaceC1721r0 interfaceC1721r2 = this.pageRefreshJob;
                if (interfaceC1721r2 != null) {
                    interfaceC1721r2.a(null);
                }
            }
        }
        long jRefreshDelayMs = refreshDelayMs(urgency);
        Objects.toString(urgency);
        this.deferredRefresh = null;
        this.scheduledRefreshUrgency = urgency;
        this.pageQueryAt = SystemClock.elapsedRealtime() + jRefreshDelayMs;
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        J0 j0C = C1699g.c(aVarA, Xj.b.f26480b.plus(this.pageRefreshErrorHandler), null, new n(jRefreshDelayMs, this, id2, null), 2);
        this.pageRefreshJob = j0C;
        j0C.G(new R4.i(this, 12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit schedulePageRefresh$lambda$10(ArtistViewModel artistViewModel, Throwable th2) {
        artistViewModel.runDeferredRefresh();
        return Unit.f62964a;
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
        kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
        mediaEntity.getTitle();
        mediaEntity.getId();
        InterfaceC1721r0 interfaceC1721r0 = this.isArtistFavoriteJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.isArtistFavoriteJob = C1699g.c(c0.a(this), null, null, new h(mediaEntity, null), 3);
    }

    public final x0<MediaEntity> getDefaultPlayableContentFlow() {
        return this.defaultPlayableContentFlow;
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public void getPageResponse(GenericProfileViewModel.a requestProfileType) {
        kotlin.jvm.internal.l.g(requestProfileType, "requestProfileType");
        InterfaceC1721r0 interfaceC1721r0 = this.artistPageRequestJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        InterfaceC1721r0 interfaceC1721r1 = this.pageRefreshJob;
        if (interfaceC1721r1 != null) {
            interfaceC1721r1.a(null);
        }
        D errorHandler = getErrorHandler(requestProfileType);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        this.artistPageRequestJob = C1699g.c(aVarA, Xj.b.f26480b.plus(errorHandler), null, new i(requestProfileType, null), 2);
        this.pageQueryAt = SystemClock.elapsedRealtime();
        InterfaceC1721r0 interfaceC1721r2 = this.artistPageRequestJob;
        if (interfaceC1721r2 != null) {
            interfaceC1721r2.G(new L0.g(this, 8));
        }
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public String getPlayActivityFeatureName() {
        return "artist_detail";
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel
    public J9.a getPlaylistSession() {
        com.apple.android.music.viewmodel.a aVar = this.activityLevelAttributesReaderInterface;
        if (aVar != null) {
            return (J9.a) aVar.getAttributeValue(32, J9.a.class);
        }
        return null;
    }

    public final x0<Boolean> isArtistFavoriteFlow() {
        return this.isArtistFavoriteFlow;
    }

    public final x0<Boolean> isHostHiddenFlow() {
        return this.isHostHiddenFlow;
    }

    public final x0<Boolean> isPlayerExpandedFlow() {
        return this.isPlayerExpandedFlow;
    }

    @Override // com.apple.android.music.profiles2.GenericProfileViewModel, com.apple.android.music.common.BaseViewModel, androidx.lifecycle.b0
    public void onCleared() {
        super.onCleared();
        InterfaceC1721r0 interfaceC1721r0 = this.artistPageRequestJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        InterfaceC1721r0 interfaceC1721r1 = this.isArtistFavoriteJob;
        if (interfaceC1721r1 != null) {
            interfaceC1721r1.a(null);
        }
        InterfaceC1721r0 interfaceC1721r2 = this.setFavoriteJob;
        if (interfaceC1721r2 != null) {
            interfaceC1721r2.a(null);
        }
        InterfaceC1721r0 interfaceC1721r3 = this.defaultPlayableContentJob;
        if (interfaceC1721r3 != null) {
            interfaceC1721r3.a(null);
        }
        InterfaceC1721r0 interfaceC1721r4 = this.pageRefreshJob;
        if (interfaceC1721r4 != null) {
            interfaceC1721r4.a(null);
        }
    }

    @Override // com.apple.android.music.common.BaseViewModel
    public void reloadFromCloudServiceEvent() {
        schedulePageRefresh(d.ROUTINE);
    }

    public final void setHostHidden(boolean hidden) {
        this._isHostHidden.setValue(Boolean.valueOf(hidden));
    }

    public final void setPlayerExpanded(boolean expanded) {
        this._isPlayerExpanded.setValue(Boolean.valueOf(expanded));
    }

    public final c toggleArtistFavorite() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) {
            return c.b.f47948a;
        }
        MediaEntity data = getData();
        if (data == null) {
            return c.a.f47947a;
        }
        boolean zBooleanValue = this._isArtistFavorite.getValue().booleanValue();
        boolean z10 = !zBooleanValue;
        int i10 = !zBooleanValue ? 2 : 1;
        this._isArtistFavorite.setValue(Boolean.valueOf(z10));
        this.pendingFavoriteWrite = Boolean.valueOf(z10);
        InterfaceC1721r0 interfaceC1721r0 = this.setFavoriteJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.setFavoriteJob = C1699g.c(c0.a(this), null, null, new q(data, i10, this, z10, null), 3);
        return !zBooleanValue ? c.C0558c.f47949a : c.d.f47950a;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ArtistViewModel(com.apple.android.music.viewmodel.a aVar, com.apple.android.music.viewmodel.a aVar2, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c cVar, boolean z10, int i10, C5263g c5263g) {
        if ((i10 & 16) != 0) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            z10 = AppleMusicApplication.a.a().getResources().getBoolean(R.bool.is_tablet);
        }
        this(aVar, aVar2, libraryViewModel, cVar, z10);
    }

    private final MediaEntity getQueryEntity(String artistId) {
        Artist artist = new Artist();
        artist.setId(artistId);
        artist.setType(Type.ARTISTS.getType());
        return artist;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArtistViewModel(com.apple.android.music.viewmodel.a activityLevelAttributesReaderInterface, com.apple.android.music.viewmodel.a playerLevelAttributesReaderInterface, LibraryViewModel libraryViewModel, com.apple.android.music.viewmodel.c notifyActivityOfChanges, boolean z10) {
        super(activityLevelAttributesReaderInterface, playerLevelAttributesReaderInterface, libraryViewModel, notifyActivityOfChanges);
        kotlin.jvm.internal.l.g(activityLevelAttributesReaderInterface, "activityLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(playerLevelAttributesReaderInterface, "playerLevelAttributesReaderInterface");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        this.isTabletDevice = z10;
        List<String> listT = p042bi.o.t(BaseProfileEpoxyController.TOP_SONGS, BaseProfileEpoxyController.FULL_ALBUMS, BaseProfileEpoxyController.FEATURED_ALBUMS, BaseProfileEpoxyController.FEATURED_PLAYLISTS, BaseProfileEpoxyController.LATEST_RELEASE, BaseProfileEpoxyController.SINGLES, BaseProfileEpoxyController.LIVE_ALBUMS, BaseProfileEpoxyController.COMPILATION_ALBUMS, BaseProfileEpoxyController.APPEARS_ON_ALBUMS, BaseProfileEpoxyController.FEATURED_RELEASE);
        this.addedSongsLimitedViews = listT;
        this.artistParams = H.t(new Pair("views", "canvas,artist-biography-canvas"), new Pair("include[canvas-shelves-collection]", "contents"), new Pair("include[canvas-shelves-group]", "children"), new Pair("include[uploaded-videos]", "curator"), new Pair("extend[canvas-shelves-header]", "badge"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, v.j0(p042bi.o.t("keyColor", "hero", "bornOrFormed", "artistBio", "isGroup", "editorialArtwork", TtmlNode.ATTR_TTS_ORIGIN, "editorialNotes"), ",", null, null, null, 62)), new Pair("extend[artists]", "editorialVideo"), new Pair("extend[albums]", "editorialVideo"), new Pair("art[artists:url]", "c,f"), new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"), new Pair("include[concerts]", v.j0(p042bi.o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.VENUES_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("extend[concerts]", "tickets"), new Pair("relate[canvas-shelves-collection]", Relationship.SEE_ALL_RELATIONSHIP_KEY), new Pair("platform", "android"));
        this.addedSongsArtistParams = H.t(new Pair("extend[artists]", "editorialVideo"), new Pair("art[artists:url]", "c"), new Pair("views", v.j0(listT, ",", null, null, null, 62)), new Pair("limit[artists:view.top-songs]", "24"), new Pair("limit[artists:view.nearby-upcoming-concerts]", "4"), new Pair("relate[songs]", v.j0(p042bi.o.t(Relationship.ARTISTS_RELATIONSHIP_KEY, Relationship.ALBUMS_RELATIONSHIP_KEY), ",", null, null, null, 62)), new Pair("relate[music-videos]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        this.defaultPlayableContentParams = H.t(new Pair("art[artists:url]", "c"), new Pair("include", Relationship.DEFAULT_PLAYABLE_CONTENT_RELATIONSHIP_KEY), new Pair("omit[resource]", "autos"));
        Boolean bool = Boolean.FALSE;
        y0 y0VarA = z0.a(bool);
        this._isArtistFavorite = y0VarA;
        this.isArtistFavoriteFlow = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(null);
        this._defaultPlayableContent = y0VarA2;
        this.defaultPlayableContentFlow = Q0.f(y0VarA2);
        y0 y0VarA3 = z0.a(bool);
        this._isHostHidden = y0VarA3;
        this.isHostHiddenFlow = Q0.f(y0VarA3);
        y0 y0VarA4 = z0.a(bool);
        this._isPlayerExpanded = y0VarA4;
        this.isPlayerExpandedFlow = Q0.f(y0VarA4);
        C1699g.c(c0.a(this), null, null, new a(null), 3);
        C1699g.c(c0.a(this), null, null, new b(null), 3);
        D.a aVar = D.a.f13561a;
        this.artistDefaultPlayableErrorHandler = new o(this);
        this.pageRefreshErrorHandler = new p(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getQueryCmd(GenericProfileViewModel.a aVar, Continuation<? super MediaApiQueryCmd.Builder> continuation) {
        return getQueryCmd(aVar, getId(), continuation);
    }
}
