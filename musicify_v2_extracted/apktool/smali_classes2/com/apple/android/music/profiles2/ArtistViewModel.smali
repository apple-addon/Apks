.class public final Lcom/apple/android/music/profiles2/ArtistViewModel;
.super Lcom/apple/android/music/profiles2/GenericProfileViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/profiles2/ArtistViewModel$c;,
        Lcom/apple/android/music/profiles2/ArtistViewModel$d;,
        Lcom/apple/android/music/profiles2/ArtistViewModel$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010%\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0018\u0008\u0007\u0018\u0000 ~2\u00020\u0001:\u0003\u007f\u0080\u0001B5\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0011\u0010$\u001a\u0004\u0018\u00010#H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0014\u00a2\u0006\u0004\u0008&\u0010\u0018J\u0017\u0010(\u001a\u00020\t2\u0006\u0010\'\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008(\u0010)J$\u0010,\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+2\u0006\u0010*\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008.\u0010/J\u0019\u0010.\u001a\u00020\u00192\u0008\u00100\u001a\u0004\u0018\u00010 H\u0002\u00a2\u0006\u0004\u0008.\u00101J\u0018\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0004\u00083\u0010-J\"\u00103\u001a\u0002022\u0006\u0010\u0014\u001a\u00020\u00132\u0008\u00100\u001a\u0004\u0018\u00010 H\u0082@\u00a2\u0006\u0004\u00083\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u00086\u00107J\u0017\u0010:\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008:\u0010;J\u0017\u0010=\u001a\u00020<2\u0006\u00109\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008=\u0010>J\u0017\u0010?\u001a\u00020\u000e2\u0006\u00109\u001a\u000208H\u0002\u00a2\u0006\u0004\u0008?\u0010;J\u000f\u0010@\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008@\u0010\u0018J\u0019\u0010B\u001a\u00020\u000e2\u0008\u0010A\u001a\u0004\u0018\u00010 H\u0002\u00a2\u0006\u0004\u0008B\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010 H\u0082@\u00a2\u0006\u0004\u0008D\u0010EJ$\u0010J\u001a\u0004\u0018\u00010I2\u0008\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010H\u001a\u00020\tH\u0082@\u00a2\u0006\u0004\u0008J\u0010KJ\u0017\u0010L\u001a\u0002022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008L\u0010MJ\u0019\u0010O\u001a\u00020\u000e2\u0008\u0010N\u001a\u0004\u0018\u00010\u0019H\u0002\u00a2\u0006\u0004\u0008O\u0010\u001cJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010P\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008Q\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010RR\u001a\u0010T\u001a\u0008\u0012\u0004\u0012\u00020 0S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008T\u0010UR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010WR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008X\u0010WR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008Y\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008[\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008]\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008^\u0010\\R\u0018\u0010_\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008_\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008`\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u0010bR\u0018\u0010c\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008c\u0010bR\u0016\u0010d\u001a\u00020<8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u001a\u0010g\u001a\u0008\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR\u001d\u0010j\u001a\u0008\u0012\u0004\u0012\u00020\t0i8\u0006\u00a2\u0006\u000c\n\u0004\u0008j\u0010k\u001a\u0004\u0008j\u0010lR\u0018\u0010m\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008m\u0010nR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008o\u0010hR\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190i8\u0006\u00a2\u0006\u000c\n\u0004\u0008p\u0010k\u001a\u0004\u0008q\u0010lR\u001a\u0010r\u001a\u0008\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008r\u0010hR\u001d\u0010s\u001a\u0008\u0012\u0004\u0012\u00020\t0i8\u0006\u00a2\u0006\u000c\n\u0004\u0008s\u0010k\u001a\u0004\u0008s\u0010lR\u001a\u0010t\u001a\u0008\u0012\u0004\u0012\u00020\t0f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008t\u0010hR\u001d\u0010u\u001a\u0008\u0012\u0004\u0012\u00020\t0i8\u0006\u00a2\u0006\u000c\n\u0004\u0008u\u0010k\u001a\u0004\u0008u\u0010lR\u0018\u0010v\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008v\u0010wR\u0016\u0010x\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008x\u0010RR\u0018\u0010y\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008y\u0010zR\u0014\u0010{\u001a\u0002058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008{\u0010|R\u0014\u0010}\u001a\u0002058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008}\u0010|\u00a8\u0006\u0081\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/profiles2/ArtistViewModel;",
        "Lcom/apple/android/music/profiles2/GenericProfileViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "",
        "isTabletDevice",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Z)V",
        "hidden",
        "",
        "setHostHidden",
        "(Z)V",
        "expanded",
        "setPlayerExpanded",
        "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;",
        "requestProfileType",
        "getPageResponse",
        "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V",
        "reloadFromCloudServiceEvent",
        "()V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "getArtistInFavorites",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Lcom/apple/android/music/profiles2/c;",
        "toggleArtistFavorite",
        "()Lcom/apple/android/music/profiles2/c;",
        "",
        "getPlayActivityFeatureName",
        "()Ljava/lang/String;",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "onCleared",
        "id",
        "isOnPage",
        "(Ljava/lang/String;)Z",
        "profileRequestType",
        "",
        "getQueryParams",
        "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getQueryEntity",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "artistId",
        "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "getQueryCmd",
        "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LNj/D;",
        "getErrorHandler",
        "(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)LNj/D;",
        "Lcom/apple/android/music/profiles2/ArtistViewModel$d;",
        "urgency",
        "schedulePageRefresh",
        "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V",
        "",
        "refreshDelayMs",
        "(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)J",
        "deferRefresh",
        "runDeferredRefresh",
        "forArtistId",
        "fetchDefaultPlayableContent",
        "(Ljava/lang/String;)V",
        "getArtistID",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "LM6/d;",
        "itemInfo",
        "withQueryResults",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "queryLibraryEntityMetadata",
        "(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "queryCmdForArtistDetailPage",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
        "libraryArtistEntity",
        "mergeFavoriteAttributes",
        "entity",
        "seedFavoriteStateFrom",
        "Z",
        "",
        "addedSongsLimitedViews",
        "Ljava/util/List;",
        "artistParams",
        "Ljava/util/Map;",
        "addedSongsArtistParams",
        "defaultPlayableContentParams",
        "LNj/r0;",
        "artistPageRequestJob",
        "LNj/r0;",
        "isArtistFavoriteJob",
        "setFavoriteJob",
        "defaultPlayableContentJob",
        "pageRefreshJob",
        "deferredRefresh",
        "Lcom/apple/android/music/profiles2/ArtistViewModel$d;",
        "scheduledRefreshUrgency",
        "pageQueryAt",
        "J",
        "LQj/j0;",
        "_isArtistFavorite",
        "LQj/j0;",
        "LQj/x0;",
        "isArtistFavoriteFlow",
        "LQj/x0;",
        "()LQj/x0;",
        "pendingFavoriteWrite",
        "Ljava/lang/Boolean;",
        "_defaultPlayableContent",
        "defaultPlayableContentFlow",
        "getDefaultPlayableContentFlow",
        "_isHostHidden",
        "isHostHiddenFlow",
        "_isPlayerExpanded",
        "isPlayerExpandedFlow",
        "lastSeenArtistId",
        "Ljava/lang/String;",
        "defaultPlayableContentFetched",
        "pageEntity",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "artistDefaultPlayableErrorHandler",
        "LNj/D;",
        "pageRefreshErrorHandler",
        "Companion",
        "c",
        "d",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field private static final ARTISTS_TOP_SONGS_VIEW_LIMIT:I = 0x18

.field public static final Companion:Lcom/apple/android/music/profiles2/ArtistViewModel$c;

.field private static final PHONE_ADAPTIVE_HORIZONTAL_SQUARE_LOCKUP_MEDIUM_LIMIT:I = 0x5

.field private static final PHONE_CALENDAR_EVENT_LOCKUP_LIMIT:I = 0x5

.field private static final PHONE_FEATURED_TRACK_LOCKUP_LIMIT:I = 0x18

.field private static final PHONE_HORIZONTAL_LOCKUP_LIMIT:I = 0x5

.field private static final PHONE_SQUARE_LOCKUP_LIMIT:I = 0xd

.field private static final REFRESH_DEBOUNCE_MS:J = 0x12cL

.field private static final ROUTINE_REFRESH_MIN_INTERVAL_MS:J = 0x1388L

.field private static final TABLET_ADAPTIVE_HORIZONTAL_SQUARE_LOCKUP_MEDIUM_LIMIT:I = 0x8

.field private static final TABLET_CALENDAR_EVENT_LOCKUP_LIMIT:I = 0x8

.field private static final TABLET_FEATURED_TRACK_LOCKUP_LIMIT:I = 0x18

.field private static final TABLET_HORIZONTAL_LOCKUP_LIMIT:I = 0x9

.field private static final TABLET_SQUARE_LOCKUP_LIMIT:I = 0xd

.field private static final TAG:Ljava/lang/String; = "ArtistViewModel"

.field private static final limitsForPhoneLayout:Ljava/lang/String;

.field private static final limitsForTabletLayout:Ljava/lang/String;


# instance fields
.field private final _defaultPlayableContent:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final _isArtistFavorite:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isHostHidden:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final _isPlayerExpanded:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final addedSongsArtistParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final addedSongsLimitedViews:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final artistDefaultPlayableErrorHandler:LNj/D;

.field private artistPageRequestJob:LNj/r0;

.field private final artistParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private defaultPlayableContentFetched:Z

.field private final defaultPlayableContentFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private defaultPlayableContentJob:LNj/r0;

.field private final defaultPlayableContentParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private deferredRefresh:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

.field private final isArtistFavoriteFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isArtistFavoriteJob:LNj/r0;

.field private final isHostHiddenFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isPlayerExpandedFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isTabletDevice:Z

.field private lastSeenArtistId:Ljava/lang/String;

.field private pageEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private pageQueryAt:J

.field private final pageRefreshErrorHandler:LNj/D;

.field private pageRefreshJob:LNj/r0;

.field private pendingFavoriteWrite:Ljava/lang/Boolean;

.field private scheduledRefreshUrgency:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

.field private setFavoriteJob:LNj/r0;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistViewModel$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel;->Companion:Lcom/apple/android/music/profiles2/ArtistViewModel$c;

    .line 7
    .line 8
    const-string v0, "horizontal-lockup:5"

    .line 9
    .line 10
    const-string v1, "artist-featured-track-lockup:24"

    .line 11
    .line 12
    const-string v2, "square-lockup:13"

    .line 13
    .line 14
    const-string v3, "calendar-event-lockup:5"

    .line 15
    .line 16
    const-string v4, "adaptive-horizontal-square-lockup-medium:5"

    .line 17
    .line 18
    filled-new-array {v1, v2, v0, v3, v4}, [Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    move-object v3, v0

    .line 27
    check-cast v3, Ljava/lang/Iterable;

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const-string v4, ","

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    const/16 v8, 0x3e

    .line 35
    .line 36
    invoke-static/range {v3 .. v8}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel;->limitsForPhoneLayout:Ljava/lang/String;

    .line 41
    .line 42
    const-string v0, "adaptive-horizontal-square-lockup-medium:8"

    .line 43
    .line 44
    const-string v3, "horizontal-lockup:9"

    .line 45
    .line 46
    const-string v4, "calendar-event-lockup:8"

    .line 47
    .line 48
    filled-new-array {v1, v2, v3, v4, v0}, [Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    move-object v1, v0

    .line 57
    check-cast v1, Ljava/lang/Iterable;

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    const-string v2, ","

    .line 61
    .line 62
    const/4 v3, 0x0

    .line 63
    const/16 v6, 0x3e

    .line 64
    .line 65
    invoke-static/range {v1 .. v6}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel;->limitsForTabletLayout:Ljava/lang/String;

    .line 70
    .line 71
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 9

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "playerLevelAttributesReaderInterface"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "notifyActivityOfChanges"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v7, 0x10

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/profiles2/ArtistViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;ZILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Z)V
    .locals 28

    move-object/from16 v0, p0

    const-string v1, "activityLevelAttributesReaderInterface"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "playerLevelAttributesReaderInterface"

    move-object/from16 v3, p2

    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "notifyActivityOfChanges"

    move-object/from16 v4, p4

    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct/range {p0 .. p4}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    move/from16 v1, p5

    .line 5
    iput-boolean v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isTabletDevice:Z

    .line 6
    const-string v7, "live-albums"

    const-string v8, "compilation-albums"

    const-string v1, "top-songs"

    const-string v2, "full-albums"

    const-string v3, "featured-albums"

    const-string v4, "featured-playlists"

    const-string v5, "latest-release"

    const-string v6, "singles"

    const-string v9, "appears-on-albums"

    const-string v10, "featured-release"

    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-static {v1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel;->addedSongsLimitedViews:Ljava/util/List;

    .line 8
    new-instance v2, Lkotlin/Pair;

    const-string v3, "canvas,artist-biography-canvas"

    const-string v4, "views"

    invoke-direct {v2, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    new-instance v3, Lkotlin/Pair;

    const-string v5, "include[canvas-shelves-collection]"

    const-string v6, "contents"

    invoke-direct {v3, v5, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v5, v4

    .line 10
    new-instance v4, Lkotlin/Pair;

    const-string v6, "include[canvas-shelves-group]"

    const-string v7, "children"

    invoke-direct {v4, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v6, v5

    .line 11
    new-instance v5, Lkotlin/Pair;

    const-string v7, "include[uploaded-videos]"

    const-string v8, "curator"

    invoke-direct {v5, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v7, v6

    .line 12
    new-instance v6, Lkotlin/Pair;

    const-string v8, "extend[canvas-shelves-header]"

    const-string v9, "badge"

    invoke-direct {v6, v8, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    const-string v14, "isGroup"

    const-string v15, "editorialArtwork"

    const-string v10, "keyColor"

    const-string v11, "hero"

    const-string v12, "bornOrFormed"

    const-string v13, "artistBio"

    const-string v16, "origin"

    const-string v17, "editorialNotes"

    filled-new-array/range {v10 .. v17}, [Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Ljava/lang/Iterable;

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-string v10, ","

    const/4 v11, 0x0

    const/16 v14, 0x3e

    invoke-static/range {v9 .. v14}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    move-result-object v8

    move-object v9, v7

    .line 14
    new-instance v7, Lkotlin/Pair;

    const-string v10, "extend"

    invoke-direct {v7, v10, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 15
    new-instance v8, Lkotlin/Pair;

    const-string v10, "extend[artists]"

    const-string v11, "editorialVideo"

    invoke-direct {v8, v10, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v12, v9

    .line 16
    new-instance v9, Lkotlin/Pair;

    const-string v13, "extend[albums]"

    invoke-direct {v9, v13, v11}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v13, v10

    .line 17
    new-instance v10, Lkotlin/Pair;

    const-string v14, "c,f"

    const-string v15, "art[artists:url]"

    invoke-direct {v10, v15, v14}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v14, v11

    .line 18
    new-instance v11, Lkotlin/Pair;

    move-object/from16 p1, v1

    const-string v1, "relate[songs]"

    const-string v0, "artists"

    invoke-direct {v11, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v16, v12

    .line 19
    new-instance v12, Lkotlin/Pair;

    move-object/from16 p2, v1

    const-string v1, "relate[music-videos]"

    invoke-direct {v12, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v17, v13

    .line 20
    new-instance v13, Lkotlin/Pair;

    move-object/from16 p3, v2

    const-string v2, "include[songs]"

    move-object/from16 p4, v1

    const-string v1, "albums"

    invoke-direct {v13, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v2, v14

    .line 21
    new-instance v14, Lkotlin/Pair;

    move-object/from16 p5, v1

    const-string v1, "omit[resource]"

    move-object/from16 v18, v2

    const-string v2, "autos"

    invoke-direct {v14, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v19, v2

    .line 22
    const-string v2, "venues"

    filled-new-array {v0, v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Ljava/lang/Iterable;

    const/16 v23, 0x0

    const/16 v24, 0x0

    const-string v21, ","

    const/16 v22, 0x0

    const/16 v25, 0x3e

    invoke-static/range {v20 .. v25}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v20, v15

    .line 23
    new-instance v15, Lkotlin/Pair;

    move-object/from16 v21, v3

    const-string v3, "include[concerts]"

    invoke-direct {v15, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    new-instance v2, Lkotlin/Pair;

    const-string v3, "extend[concerts]"

    move-object/from16 v22, v4

    const-string v4, "tickets"

    invoke-direct {v2, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    new-instance v3, Lkotlin/Pair;

    const-string v4, "relate[canvas-shelves-collection]"

    move-object/from16 v23, v2

    const-string v2, "see-all"

    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    new-instance v2, Lkotlin/Pair;

    const-string v4, "platform"

    move-object/from16 v24, v3

    const-string v3, "android"

    invoke-direct {v2, v4, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v25, v1

    move-object/from16 v1, v18

    move-object/from16 v27, v19

    move-object/from16 v26, v20

    move-object/from16 v3, v21

    move-object/from16 v4, v22

    move-object/from16 v18, v2

    move-object/from16 v19, v16

    move-object/from16 v16, v23

    move-object/from16 v2, p3

    move-object/from16 p3, v0

    move-object/from16 v0, v17

    move-object/from16 v17, v24

    .line 27
    filled-new-array/range {v2 .. v18}, [Lkotlin/Pair;

    move-result-object v2

    .line 28
    invoke-static {v2}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v2

    move-object/from16 v3, p0

    iput-object v2, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistParams:Ljava/util/Map;

    .line 29
    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    new-instance v5, Lkotlin/Pair;

    const-string v0, "c"

    move-object/from16 v1, v26

    invoke-direct {v5, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    move-object/from16 v6, p1

    check-cast v6, Ljava/lang/Iterable;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const-string v7, ","

    const/4 v8, 0x0

    const/16 v11, 0x3e

    invoke-static/range {v6 .. v11}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    move-result-object v2

    .line 32
    new-instance v6, Lkotlin/Pair;

    move-object/from16 v12, v19

    invoke-direct {v6, v12, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 33
    new-instance v7, Lkotlin/Pair;

    const-string v2, "limit[artists:view.top-songs]"

    const-string v8, "24"

    invoke-direct {v7, v2, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    new-instance v8, Lkotlin/Pair;

    const-string v2, "limit[artists:view.nearby-upcoming-concerts]"

    const-string v9, "4"

    invoke-direct {v8, v2, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v2, p3

    move-object/from16 v9, p5

    .line 35
    filled-new-array {v2, v9}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Ljava/lang/Iterable;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-string v11, ","

    const/4 v12, 0x0

    const/16 v15, 0x3e

    invoke-static/range {v10 .. v15}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    move-result-object v9

    .line 36
    new-instance v10, Lkotlin/Pair;

    move-object/from16 v11, p2

    invoke-direct {v10, v11, v9}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v9, v10

    .line 37
    new-instance v10, Lkotlin/Pair;

    move-object/from16 v11, p4

    invoke-direct {v10, v11, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    new-instance v11, Lkotlin/Pair;

    move-object/from16 v2, v25

    move-object/from16 v12, v27

    invoke-direct {v11, v2, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 39
    filled-new-array/range {v4 .. v11}, [Lkotlin/Pair;

    move-result-object v4

    .line 40
    invoke-static {v4}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v4

    iput-object v4, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->addedSongsArtistParams:Ljava/util/Map;

    .line 41
    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    new-instance v0, Lkotlin/Pair;

    const-string v1, "include"

    const-string v5, "default-playable-content"

    invoke-direct {v0, v1, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v2, v12}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    filled-new-array {v4, v0, v1}, [Lkotlin/Pair;

    move-result-object v0

    .line 45
    invoke-static {v0}, Lbi/H;->t([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v0

    iput-object v0, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentParams:Ljava/util/Map;

    .line 46
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v1

    iput-object v1, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isArtistFavorite:LQj/j0;

    .line 47
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v1

    iput-object v1, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->isArtistFavoriteFlow:LQj/x0;

    const/4 v1, 0x0

    .line 48
    invoke-static {v1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v2

    iput-object v2, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->_defaultPlayableContent:LQj/j0;

    .line 49
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v2

    iput-object v2, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentFlow:LQj/x0;

    .line 50
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v2

    iput-object v2, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isHostHidden:LQj/j0;

    .line 51
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v2

    iput-object v2, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->isHostHiddenFlow:LQj/x0;

    .line 52
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isPlayerExpanded:LQj/j0;

    .line 53
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v0

    iput-object v0, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->isPlayerExpandedFlow:LQj/x0;

    .line 54
    invoke-static {v3}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v0

    new-instance v2, Lcom/apple/android/music/profiles2/ArtistViewModel$a;

    invoke-direct {v2, v3, v1}, Lcom/apple/android/music/profiles2/ArtistViewModel$a;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    const/4 v4, 0x3

    invoke-static {v0, v1, v1, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 55
    invoke-static {v3}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v0

    new-instance v2, Lcom/apple/android/music/profiles2/ArtistViewModel$b;

    invoke-direct {v2, v3, v1}, Lcom/apple/android/music/profiles2/ArtistViewModel$b;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    invoke-static {v0, v1, v1, v2, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 56
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    new-instance v1, Lcom/apple/android/music/profiles2/ArtistViewModel$o;

    invoke-direct {v1, v3}, Lcom/apple/android/music/profiles2/ArtistViewModel$o;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;)V

    .line 57
    iput-object v1, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistDefaultPlayableErrorHandler:LNj/D;

    .line 58
    new-instance v1, Lcom/apple/android/music/profiles2/ArtistViewModel$p;

    .line 59
    invoke-direct {v1, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 60
    iput-object v1, v3, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageRefreshErrorHandler:LNj/D;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;ZILkotlin/jvm/internal/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    .line 2
    sget-object p5, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    move-result-object p5

    invoke-virtual {p5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p5

    const p6, 0x7f050015

    invoke-virtual {p5, p6}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p5

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    .line 3
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/profiles2/ArtistViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;Z)V

    return-void
.end method

.method public static final synthetic access$fetchDefaultPlayableContent(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->fetchDefaultPlayableContent(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getArtistID(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getArtistID(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getDefaultPlayableContentFetched$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentFetched:Z

    .line 2
    .line 3
    return p0
.end method

.method public static final synthetic access$getDeferredRefresh$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Lcom/apple/android/music/profiles2/ArtistViewModel$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferredRefresh:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLastSeenArtistId$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->lastSeenArtistId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getPendingFavoriteWrite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pendingFavoriteWrite:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getQueryCmd(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getQueryCmd(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getQueryCmd(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getQueryCmd(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getQueryParams(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getQueryParams(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_defaultPlayableContent$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_defaultPlayableContent:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_isArtistFavorite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isArtistFavorite:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isOnPage(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->isOnPage(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$mergeFavoriteAttributes(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->mergeFavoriteAttributes(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$queryCmdForArtistDetailPage(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->queryCmdForArtistDetailPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryLibraryEntityMetadata(Lcom/apple/android/music/profiles2/ArtistViewModel;LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/profiles2/ArtistViewModel;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$schedulePageRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->schedulePageRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$seedFavoriteStateFrom(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->seedFavoriteStateFrom(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setDefaultPlayableContentFetched$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentFetched:Z

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setDeferredRefresh$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferredRefresh:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setLastSeenArtistId$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->lastSeenArtistId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPageEntity$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPendingFavoriteWrite$p(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pendingFavoriteWrite:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method private final deferRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel$d;->URGENT:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferredRefresh:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel$d;->ROUTINE:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 11
    .line 12
    :cond_1
    :goto_0
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferredRefresh:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 13
    .line 14
    return-void
.end method

.method private final fetchDefaultPlayableContent(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 7
    .line 8
    .line 9
    :cond_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    return-void

    .line 12
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 17
    .line 18
    sget-object v2, LXj/b;->b:LXj/b;

    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistDefaultPlayableErrorHandler:LNj/D;

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v3, Lcom/apple/android/music/profiles2/ArtistViewModel$f;

    .line 27
    .line 28
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/profiles2/ArtistViewModel$f;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x2

    .line 32
    invoke-static {v0, v2, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentJob:LNj/r0;

    .line 37
    .line 38
    return-void
.end method

.method public static synthetic g(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->schedulePageRefresh$lambda$10(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getArtistID(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/profiles2/ArtistViewModel$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistViewModel$g;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$g;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$g;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistViewModel$g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel$g;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$g;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$g;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_3

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 54
    .line 55
    .line 56
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 57
    .line 58
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_a

    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 68
    .line 69
    .line 70
    move-result-wide v6

    .line 71
    invoke-virtual {p1, v6, v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 72
    .line 73
    .line 74
    sget-object v2, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 75
    .line 76
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {p1, v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    check-cast v2, Lcom/apple/android/medialibrary/library/a;

    .line 90
    .line 91
    invoke-virtual {v2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    goto :goto_1

    .line 96
    :cond_3
    move v2, v5

    .line 97
    :goto_1
    if-eqz v2, :cond_a

    .line 98
    .line 99
    invoke-static {p1}, LC9/G;->u(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    invoke-static {p1}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    check-cast p1, LM6/d;

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_4
    move-object p1, v4

    .line 113
    :goto_2
    iput v3, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$g;->c:I

    .line 114
    .line 115
    invoke-direct {p0, p1, v5, v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    if-ne p1, v1, :cond_5

    .line 120
    .line 121
    return-object v1

    .line 122
    :cond_5
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 123
    .line 124
    if-eqz p1, :cond_6

    .line 125
    .line 126
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    goto :goto_4

    .line 131
    :cond_6
    move-object p0, v4

    .line 132
    :goto_4
    if-eqz p0, :cond_9

    .line 133
    .line 134
    array-length p0, p0

    .line 135
    if-nez p0, :cond_7

    .line 136
    .line 137
    move p0, v3

    .line 138
    goto :goto_5

    .line 139
    :cond_7
    move p0, v5

    .line 140
    :goto_5
    if-eqz p0, :cond_8

    .line 141
    .line 142
    goto :goto_6

    .line 143
    :cond_8
    move v3, v5

    .line 144
    :cond_9
    :goto_6
    if-nez v3, :cond_a

    .line 145
    .line 146
    if-eqz p1, :cond_a

    .line 147
    .line 148
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-eqz p0, :cond_a

    .line 153
    .line 154
    aget-object p0, p0, v5

    .line 155
    .line 156
    if-eqz p0, :cond_a

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    return-object p0

    .line 163
    :cond_a
    return-object v4
.end method

.method private final getErrorHandler(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)LNj/D;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel$e;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p1, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getGenericProfileErrorHandler()LNj/D;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    new-instance p0, Lai/n;

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistDefaultPlayableErrorHandler:LNj/D;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getGenericProfileErrorHandler()LNj/D;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private static final getPageResponse$lambda$8(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->runDeferredRefresh()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private final getQueryCmd(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Lcom/apple/android/music/profiles2/ArtistViewModel$j;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;

    iget v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;

    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/profiles2/ArtistViewModel$j;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    :goto_0
    iget-object p3, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;->b:Ljava/lang/Object;

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    iget v2, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;->a:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getQueryEntity(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p2

    .line 4
    new-instance p3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    invoke-direct {p3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    invoke-virtual {p3, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    move-result-object p2

    .line 5
    iput-object p2, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;->a:Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    iput v3, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$j;->d:I

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getQueryParams(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    move-object p0, p2

    :goto_1
    check-cast p3, Ljava/util/Map;

    invoke-virtual {p0, p3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    move-result-object p0

    .line 6
    new-instance p1, Ljava/lang/Integer;

    invoke-direct {p1, v3}, Ljava/lang/Integer;-><init>(I)V

    new-instance p2, Ljava/lang/Integer;

    const/4 p3, 0x2

    invoke-direct {p2, p3}, Ljava/lang/Integer;-><init>(I)V

    .line 7
    filled-new-array {p1, p2}, [Ljava/lang/Integer;

    move-result-object p1

    .line 8
    invoke-static {p1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    move-result-object p1

    .line 10
    new-instance p2, Ljava/lang/Integer;

    invoke-direct {p2, v3}, Ljava/lang/Integer;-><init>(I)V

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, p3}, Ljava/lang/Integer;-><init>(I)V

    new-instance p3, Ljava/lang/Integer;

    const/16 v1, 0x8

    invoke-direct {p3, v1}, Ljava/lang/Integer;-><init>(I)V

    new-instance v1, Ljava/lang/Integer;

    const/16 v2, 0x20

    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 11
    filled-new-array {p2, v0, p3, v1}, [Ljava/lang/Integer;

    move-result-object p2

    .line 12
    invoke-static {p2}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p2

    .line 13
    invoke-virtual {p1, p2}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    return-object p0
.end method

.method private final getQueryCmd(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getQueryCmd(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final getQueryEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getQueryEntity(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    move-result-object p0

    return-object p0
.end method

.method private final getQueryEntity(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 2
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Artist;

    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 4
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    return-object p0
.end method

.method private final getQueryParams(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/profiles2/ArtistViewModel$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel$k;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->b:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object p0, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->a:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 56
    .line 57
    iput-object p1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->b:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 58
    .line 59
    iput v3, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$k;->e:I

    .line 60
    .line 61
    invoke-static {v0}, Lja/r;->a(Lgi/c;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    if-ne p2, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p2, Lj8/B;

    .line 69
    .line 70
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel$e;->a:[I

    .line 71
    .line 72
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    aget p1, v0, p1

    .line 77
    .line 78
    if-eq p1, v3, :cond_6

    .line 79
    .line 80
    const/4 p2, 0x2

    .line 81
    if-eq p1, p2, :cond_5

    .line 82
    .line 83
    const/4 p2, 0x3

    .line 84
    if-ne p1, p2, :cond_4

    .line 85
    .line 86
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->addedSongsArtistParams:Ljava/util/Map;

    .line 87
    .line 88
    invoke-static {p0}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    return-object p0

    .line 93
    :cond_4
    new-instance p0, Lai/n;

    .line 94
    .line 95
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 96
    .line 97
    .line 98
    throw p0

    .line 99
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentParams:Ljava/util/Map;

    .line 100
    .line 101
    invoke-static {p0}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    return-object p0

    .line 106
    :cond_6
    iget-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistParams:Ljava/util/Map;

    .line 107
    .line 108
    invoke-static {p1}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p2, :cond_7

    .line 113
    .line 114
    invoke-static {p2}, Lj8/J;->f(Lj8/B;)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    if-eqz p2, :cond_7

    .line 119
    .line 120
    const-string v0, "geoHashLocation"

    .line 121
    .line 122
    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    :cond_7
    iget-boolean p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isTabletDevice:Z

    .line 126
    .line 127
    if-eqz p0, :cond_8

    .line 128
    .line 129
    sget-object p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->limitsForTabletLayout:Ljava/lang/String;

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_8
    sget-object p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->limitsForPhoneLayout:Ljava/lang/String;

    .line 133
    .line 134
    :goto_2
    const-string p2, "limit[canvas-shelves-collection:contents{displayStyle}]"

    .line 135
    .line 136
    invoke-interface {p1, p2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    return-object p1
.end method

.method public static synthetic h(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getPageResponse$lambda$8(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final isOnPage(Ljava/lang/String;)Z
    .locals 9

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageEntity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_8

    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    goto/16 :goto_6

    .line 19
    .line 20
    :cond_1
    sget-object v1, Lla/d0;->a:Lla/d0;

    .line 21
    .line 22
    invoke-static {p0, v1}, Lla/f0;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    if-eqz v1, :cond_3

    .line 27
    .line 28
    array-length v2, v1

    .line 29
    move v3, v0

    .line 30
    :goto_0
    if-ge v3, v2, :cond_3

    .line 31
    .line 32
    aget-object v4, v1, v3

    .line 33
    .line 34
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_2

    .line 43
    .line 44
    goto/16 :goto_6

    .line 45
    .line 46
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    sget-object v1, Lla/e0;->a:Lla/e0;

    .line 50
    .line 51
    invoke-static {p0, v1}, Lla/f0;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    array-length v2, v1

    .line 58
    move v3, v0

    .line 59
    :goto_1
    if-ge v3, v2, :cond_5

    .line 60
    .line 61
    aget-object v4, v1, v3

    .line 62
    .line 63
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-static {v4, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    if-eqz v4, :cond_4

    .line 72
    .line 73
    goto/16 :goto_6

    .line 74
    .line 75
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    if-eqz p0, :cond_e

    .line 83
    .line 84
    const-string v1, "canvas"

    .line 85
    .line 86
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 91
    .line 92
    if-eqz p0, :cond_e

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    if-eqz p0, :cond_e

    .line 99
    .line 100
    array-length v1, p0

    .line 101
    move v2, v0

    .line 102
    :goto_2
    if-ge v2, v1, :cond_e

    .line 103
    .line 104
    aget-object v3, p0, v2

    .line 105
    .line 106
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    if-eqz v4, :cond_9

    .line 111
    .line 112
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    if-eqz v4, :cond_9

    .line 117
    .line 118
    check-cast v4, Ljava/lang/Iterable;

    .line 119
    .line 120
    instance-of v5, v4, Ljava/util/Collection;

    .line 121
    .line 122
    if-eqz v5, :cond_6

    .line 123
    .line 124
    move-object v5, v4

    .line 125
    check-cast v5, Ljava/util/Collection;

    .line 126
    .line 127
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-eqz v5, :cond_6

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_6
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    if-eqz v5, :cond_9

    .line 143
    .line 144
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 149
    .line 150
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    if-eqz v5, :cond_7

    .line 155
    .line 156
    array-length v6, v5

    .line 157
    move v7, v0

    .line 158
    :goto_3
    if-ge v7, v6, :cond_7

    .line 159
    .line 160
    aget-object v8, v5, v7

    .line 161
    .line 162
    invoke-virtual {v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v8

    .line 166
    invoke-static {v8, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v8

    .line 170
    if-eqz v8, :cond_8

    .line 171
    .line 172
    goto :goto_6

    .line 173
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :cond_9
    :goto_4
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getViews()Ljava/util/Map;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    if-eqz v3, :cond_d

    .line 181
    .line 182
    invoke-interface {v3}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    if-eqz v3, :cond_d

    .line 187
    .line 188
    check-cast v3, Ljava/lang/Iterable;

    .line 189
    .line 190
    instance-of v4, v3, Ljava/util/Collection;

    .line 191
    .line 192
    if-eqz v4, :cond_a

    .line 193
    .line 194
    move-object v4, v3

    .line 195
    check-cast v4, Ljava/util/Collection;

    .line 196
    .line 197
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 198
    .line 199
    .line 200
    move-result v4

    .line 201
    if-eqz v4, :cond_a

    .line 202
    .line 203
    goto :goto_7

    .line 204
    :cond_a
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    :cond_b
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 209
    .line 210
    .line 211
    move-result v4

    .line 212
    if-eqz v4, :cond_d

    .line 213
    .line 214
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v4

    .line 218
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 219
    .line 220
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    if-eqz v4, :cond_b

    .line 225
    .line 226
    array-length v5, v4

    .line 227
    move v6, v0

    .line 228
    :goto_5
    if-ge v6, v5, :cond_b

    .line 229
    .line 230
    aget-object v7, v4, v6

    .line 231
    .line 232
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    invoke-static {v7, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 237
    .line 238
    .line 239
    move-result v7

    .line 240
    if-eqz v7, :cond_c

    .line 241
    .line 242
    :goto_6
    const/4 p0, 0x1

    .line 243
    return p0

    .line 244
    :cond_c
    add-int/lit8 v6, v6, 0x1

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_d
    :goto_7
    add-int/lit8 v2, v2, 0x1

    .line 248
    .line 249
    goto/16 :goto_2

    .line 250
    .line 251
    :cond_e
    :goto_8
    return v0
.end method

.method private final mergeFavoriteAttributes(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    invoke-virtual {v0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setLibraryAttributes(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isArtistFavorite:LQj/j0;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/4 v0, 0x0

    .line 28
    if-eqz p0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    const/4 v1, 0x1

    .line 35
    if-ne p0, v1, :cond_2

    .line 36
    .line 37
    move v0, v1

    .line 38
    :cond_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-interface {p1, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method private final queryCmdForArtistDetailPage(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;
    .locals 1

    .line 1
    new-instance p0, Lcom/apple/android/music/mediaapi/models/Artist;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/mediaapi/models/Artist;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/apple/android/music/mediaapi/models/Type;->ARTISTS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 23
    .line 24
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    new-instance p1, LN6/b$a;

    .line 32
    .line 33
    invoke-direct {p1}, LN6/b$a;-><init>()V

    .line 34
    .line 35
    .line 36
    new-instance v0, LN6/b;

    .line 37
    .line 38
    invoke-direct {v0, p1}, LN6/b;-><init>(LN6/b$a;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMediaLibraryQueryParams(LN6/g;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const/4 v0, 0x2

    .line 46
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    filled-new-array {v0}, [Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0}, Lbi/L;->q([Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    const/4 v0, 0x1

    .line 63
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryOnlyEntityMetadata(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withQueryResults(Z)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 68
    .line 69
    .line 70
    return-object p0
.end method

.method private final queryLibraryEntityMetadata(LM6/d;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, Lcom/apple/android/music/profiles2/ArtistViewModel$l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lcom/apple/android/music/profiles2/ArtistViewModel$l;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;->d:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    iget-boolean p2, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;->a:Z

    .line 38
    .line 39
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    if-eqz p0, :cond_3

    .line 62
    .line 63
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 64
    .line 65
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    move-object p0, v2

    .line 71
    :goto_1
    iput-boolean p2, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;->a:Z

    .line 72
    .line 73
    iput v3, v0, Lcom/apple/android/music/profiles2/ArtistViewModel$l;->d:I

    .line 74
    .line 75
    invoke-static {p0, v0}, Lz9/j;->b(Lzh/m;Lgi/c;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-ne p0, p3, :cond_4

    .line 80
    .line 81
    return-object p3

    .line 82
    :cond_4
    :goto_2
    const-string p1, "toSuspendable(...)"

    .line 83
    .line 84
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 88
    .line 89
    const/4 p1, 0x4

    .line 90
    invoke-static {p0, p2, v2, p1}, LC9/G;->p(Lcom/apple/android/medialibrary/results/l;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;I)Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0
.end method

.method private final refreshDelayMs(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)J
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel$d;->URGENT:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 2
    .line 3
    const-wide/16 v1, 0x12c

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    return-wide v1

    .line 8
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    iget-wide p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageQueryAt:J

    .line 13
    .line 14
    sub-long/2addr v3, p0

    .line 15
    const-wide/16 p0, 0x1388

    .line 16
    .line 17
    sub-long/2addr p0, v3

    .line 18
    invoke-static {v1, v2, p0, p1}, Ljava/lang/Math;->max(JJ)J

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    return-wide p0
.end method

.method private final runDeferredRefresh()V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LUj/q;->a:LOj/e;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/android/music/profiles2/ArtistViewModel$m;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/profiles2/ArtistViewModel$m;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private final schedulePageRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    if-nez v6, :cond_1

    .line 21
    .line 22
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageRefreshJob:LNj/r0;

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    if-eqz v0, :cond_5

    .line 30
    .line 31
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-ne v0, v1, :cond_5

    .line 36
    .line 37
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    iget-wide v2, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageQueryAt:J

    .line 42
    .line 43
    cmp-long v0, v0, v2

    .line 44
    .line 45
    if-ltz v0, :cond_2

    .line 46
    .line 47
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel$d;->ROUTINE:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 52
    .line 53
    if-eq p1, v0, :cond_4

    .line 54
    .line 55
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->scheduledRefreshUrgency:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 56
    .line 57
    sget-object v1, Lcom/apple/android/music/profiles2/ArtistViewModel$d;->URGENT:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 58
    .line 59
    if-ne v0, v1, :cond_3

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_3
    iput-object v8, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferredRefresh:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 63
    .line 64
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageRefreshJob:LNj/r0;

    .line 65
    .line 66
    if-eqz v0, :cond_5

    .line 67
    .line 68
    invoke-interface {v0, v8}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    :goto_0
    return-void

    .line 73
    :cond_5
    :goto_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->refreshDelayMs(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)J

    .line 74
    .line 75
    .line 76
    move-result-wide v3

    .line 77
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    iput-object v8, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->deferredRefresh:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 81
    .line 82
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->scheduledRefreshUrgency:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 83
    .line 84
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 85
    .line 86
    .line 87
    move-result-wide v0

    .line 88
    add-long/2addr v0, v3

    .line 89
    iput-wide v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageQueryAt:J

    .line 90
    .line 91
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 96
    .line 97
    sget-object v0, LXj/b;->b:LXj/b;

    .line 98
    .line 99
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageRefreshErrorHandler:LNj/D;

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    new-instance v2, Lcom/apple/android/music/profiles2/ArtistViewModel$n;

    .line 106
    .line 107
    const/4 v7, 0x0

    .line 108
    move-object v5, p0

    .line 109
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/profiles2/ArtistViewModel$n;-><init>(JLcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 110
    .line 111
    .line 112
    const/4 p0, 0x2

    .line 113
    invoke-static {p1, v0, v8, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    iput-object p0, v5, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageRefreshJob:LNj/r0;

    .line 118
    .line 119
    new-instance p1, LR4/i;

    .line 120
    .line 121
    const/16 v0, 0xc

    .line 122
    .line 123
    invoke-direct {p1, v5, v0}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, p1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method private static final schedulePageRefresh$lambda$10(Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->runDeferredRefresh()V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method

.method private final seedFavoriteStateFrom(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->isFavorite()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pendingFavoriteWrite:Ljava/lang/Boolean;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pendingFavoriteWrite:Ljava/lang/Boolean;

    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isArtistFavorite:LQj/j0;

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public getArtistInFavorites(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    const-string v0, "mediaEntity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v2, Lcom/apple/android/music/profiles2/ArtistViewModel$h;

    .line 25
    .line 26
    invoke-direct {v2, p0, p1, v1}, Lcom/apple/android/music/profiles2/ArtistViewModel$h;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x3

    .line 30
    invoke-static {v0, v1, v1, v2, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 35
    .line 36
    return-void
.end method

.method public final getDefaultPlayableContentFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPageResponse(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V
    .locals 4

    .line 1
    const-string v0, "requestProfileType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageRefreshJob:LNj/r0;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    invoke-direct {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel;->getErrorHandler(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)LNj/D;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 30
    .line 31
    sget-object v3, LXj/b;->b:LXj/b;

    .line 32
    .line 33
    invoke-virtual {v3, v0}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v3, Lcom/apple/android/music/profiles2/ArtistViewModel$i;

    .line 38
    .line 39
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/profiles2/ArtistViewModel$i;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 40
    .line 41
    .line 42
    const/4 p1, 0x2

    .line 43
    invoke-static {v2, v0, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 48
    .line 49
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 50
    .line 51
    .line 52
    move-result-wide v0

    .line 53
    iput-wide v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageQueryAt:J

    .line 54
    .line 55
    iget-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 56
    .line 57
    if-eqz p1, :cond_2

    .line 58
    .line 59
    new-instance v0, LL0/g;

    .line 60
    .line 61
    const/16 v1, 0x8

    .line 62
    .line 63
    invoke-direct {v0, p0, v1}, LL0/g;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p1, v0}, LNj/r0;->G(Loi/l;)LNj/a0;

    .line 67
    .line 68
    .line 69
    :cond_2
    return-void
.end method

.method public getPlayActivityFeatureName()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "artist_detail"

    .line 2
    .line 3
    return-object p0
.end method

.method public getPlaylistSession()LJ9/a;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/BaseViewModel;->activityLevelAttributesReaderInterface:Lcom/apple/android/music/viewmodel/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x20

    .line 6
    .line 7
    const-class v1, LJ9/a;

    .line 8
    .line 9
    invoke-interface {p0, v0, v1}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LJ9/a;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final isArtistFavoriteFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isArtistFavoriteFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isHostHiddenFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isHostHiddenFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isPlayerExpandedFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isPlayerExpandedFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->artistPageRequestJob:LNj/r0;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->isArtistFavoriteJob:LNj/r0;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->defaultPlayableContentJob:LNj/r0;

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 31
    .line 32
    .line 33
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pageRefreshJob:LNj/r0;

    .line 34
    .line 35
    if-eqz p0, :cond_4

    .line 36
    .line 37
    invoke-interface {p0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 38
    .line 39
    .line 40
    :cond_4
    return-void
.end method

.method public reloadFromCloudServiceEvent()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/profiles2/ArtistViewModel$d;->ROUTINE:Lcom/apple/android/music/profiles2/ArtistViewModel$d;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->schedulePageRefresh(Lcom/apple/android/music/profiles2/ArtistViewModel$d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setHostHidden(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isHostHidden:LQj/j0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setPlayerExpanded(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isPlayerExpanded:LQj/j0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final toggleArtistFavorite()Lcom/apple/android/music/profiles2/c;
    .locals 9

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_2

    .line 16
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    sget-object p0, Lcom/apple/android/music/profiles2/c$a;->a:Lcom/apple/android/music/profiles2/c$a;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isArtistFavorite:LQj/j0;

    .line 26
    .line 27
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Ljava/lang/Boolean;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    xor-int/lit8 v5, v0, 0x1

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    :goto_0
    move v3, v1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    const/4 v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->_isArtistFavorite:LQj/j0;

    .line 47
    .line 48
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    invoke-interface {v1, v4}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->pendingFavoriteWrite:Ljava/lang/Boolean;

    .line 60
    .line 61
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 62
    .line 63
    const/4 v7, 0x0

    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    invoke-interface {v1, v7}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    new-instance v1, Lcom/apple/android/music/profiles2/ArtistViewModel$q;

    .line 74
    .line 75
    const/4 v6, 0x0

    .line 76
    move-object v4, p0

    .line 77
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/profiles2/ArtistViewModel$q;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/profiles2/ArtistViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 78
    .line 79
    .line 80
    const/4 p0, 0x3

    .line 81
    invoke-static {v8, v7, v7, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    iput-object p0, v4, Lcom/apple/android/music/profiles2/ArtistViewModel;->setFavoriteJob:LNj/r0;

    .line 86
    .line 87
    if-nez v0, :cond_4

    .line 88
    .line 89
    sget-object p0, Lcom/apple/android/music/profiles2/c$c;->a:Lcom/apple/android/music/profiles2/c$c;

    .line 90
    .line 91
    return-object p0

    .line 92
    :cond_4
    sget-object p0, Lcom/apple/android/music/profiles2/c$d;->a:Lcom/apple/android/music/profiles2/c$d;

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_5
    :goto_2
    sget-object p0, Lcom/apple/android/music/profiles2/c$b;->a:Lcom/apple/android/music/profiles2/c$b;

    .line 96
    .line 97
    return-object p0
.end method
