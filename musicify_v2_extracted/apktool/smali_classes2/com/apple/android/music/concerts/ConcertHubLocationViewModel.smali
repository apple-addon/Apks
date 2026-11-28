.class public final Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 ?2\u00020\u0001:\u0001@B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\t2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0019H\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u0012J\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\"R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%R\u001f\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010%R\u001f\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010(\u001a\u0004\u0008-\u0010*R \u0010/\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060.0#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010%R#\u00100\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00060.0&8\u0006\u00a2\u0006\u000c\n\u0004\u00080\u0010(\u001a\u0004\u00081\u0010*R\u001c\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u0010%R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150&8\u0006\u00a2\u0006\u000c\n\u0004\u00083\u0010(\u001a\u0004\u00084\u0010*R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0018\u00109\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00089\u0010:R#\u0010<\u001a\u0008\u0012\u0004\u0012\u00020;0&8\u0006\u00a2\u0006\u0012\n\u0004\u0008<\u0010(\u0012\u0004\u0008>\u0010\u0012\u001a\u0004\u0008=\u0010*\u00a8\u0006A"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;",
        "Landroidx/lifecycle/b0;",
        "Lj8/u;",
        "dataSource",
        "<init>",
        "(Lj8/u;)V",
        "Lj8/C;",
        "locationOption",
        "Lkotlin/Function0;",
        "",
        "onSuccess",
        "updateSelection",
        "(Lj8/C;Loi/a;)V",
        "Landroid/location/Location;",
        "location",
        "updateNearbyLocation",
        "(Landroid/location/Location;)V",
        "fetchNearbyLocation",
        "()V",
        "onCleared",
        "clearRecentLocations",
        "",
        "query",
        "onQueryChanged",
        "(Ljava/lang/String;)V",
        "LPe/a;",
        "locationClient",
        "getCurrentLocation",
        "(LPe/a;)V",
        "initUIStatesFromSharedPreferences",
        "Lj8/B;",
        "selectedCoordinate",
        "updateRecentLocations",
        "(Lj8/B;)V",
        "Lj8/u;",
        "LQj/j0;",
        "_selectedLocationStateFlow",
        "LQj/j0;",
        "LQj/x0;",
        "selectedLocationStateFlow",
        "LQj/x0;",
        "getSelectedLocationStateFlow",
        "()LQj/x0;",
        "_nearbyLocationStateFlow",
        "nearbyLocationStateFlow",
        "getNearbyLocationStateFlow",
        "LSb/B3;",
        "_recentLocationsStateFlow",
        "recentLocationsStateFlow",
        "getRecentLocationsStateFlow",
        "_searchQueryStateFlow",
        "searchQueryStateFlow",
        "getSearchQueryStateFlow",
        "LZj/a;",
        "recentLocationsMutex",
        "LZj/a;",
        "LVe/a;",
        "cancellationTokenSource",
        "LVe/a;",
        "Lcom/apple/android/music/concerts/z;",
        "searchResultUiStateFlow",
        "getSearchResultUiStateFlow",
        "getSearchResultUiStateFlow$annotations",
        "Companion",
        "a",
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

.field public static final Companion:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$a;

.field public static final RECENT_MAX_SIZE:I = 0x14

.field private static final TAG:Ljava/lang/String; = "ConcertHubLocationViewModel"

.field private static searchDebounceDuration:J = 0x12cL


# instance fields
.field private final _nearbyLocationStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field private final _recentLocationsStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "LSb/B3<",
            "Lj8/C;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _searchQueryStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final _selectedLocationStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field private cancellationTokenSource:LVe/a;

.field private final dataSource:Lj8/u;

.field private final nearbyLocationStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field private final recentLocationsMutex:LZj/a;

.field private final recentLocationsStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "LSb/B3<",
            "Lj8/C;",
            ">;>;"
        }
    .end annotation
.end field

.field private final searchQueryStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final searchResultUiStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/z;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedLocationStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->Companion:Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;-><init>(Lj8/u;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lj8/u;)V
    .locals 6

    const-string v0, "dataSource"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->dataSource:Lj8/u;

    const/4 p1, 0x0

    .line 6
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_selectedLocationStateFlow:LQj/j0;

    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->selectedLocationStateFlow:LQj/x0;

    .line 8
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_nearbyLocationStateFlow:LQj/j0;

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->nearbyLocationStateFlow:LQj/x0;

    .line 10
    sget-object v0, Lbi/x;->a:Lbi/x;

    invoke-static {v0}, LC4/f;->m(Ljava/util/List;)LSb/B3;

    move-result-object v0

    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_recentLocationsStateFlow:LQj/j0;

    .line 11
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->recentLocationsStateFlow:LQj/x0;

    .line 12
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_searchQueryStateFlow:LQj/j0;

    .line 13
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->searchQueryStateFlow:LQj/x0;

    .line 14
    invoke-static {}, LZj/d;->a()LZj/c;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->recentLocationsMutex:LZj/a;

    .line 15
    invoke-direct {p0}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->initUIStatesFromSharedPreferences()V

    .line 16
    new-instance v1, LQj/a0;

    invoke-direct {v1, v0}, LQj/a0;-><init>(LQj/g;)V

    .line 17
    sget-wide v2, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->searchDebounceDuration:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-ltz v0, :cond_1

    if-nez v0, :cond_0

    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, LQj/o;

    const/4 v4, 0x0

    invoke-direct {v0, v2, v3, v4}, LQj/o;-><init>(JI)V

    .line 19
    new-instance v2, LQj/p;

    invoke-direct {v2, v0, v1, p1}, LQj/p;-><init>(LQj/o;LQj/a0;Lkotlin/coroutines/Continuation;)V

    .line 20
    new-instance v1, LE7/l;

    invoke-direct {v1, v2}, LE7/l;-><init>(Loi/q;)V

    .line 21
    :goto_0
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$f;

    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$f;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V

    invoke-static {v1, v0}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p1

    .line 22
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v0

    .line 23
    sget-object v1, LQj/u0$a;->b:LQj/v0;

    .line 24
    sget-object v2, Lcom/apple/android/music/concerts/z$a;->a:Lcom/apple/android/music/concerts/z$a;

    .line 25
    invoke-static {p1, v0, v1, v2}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->searchResultUiStateFlow:LQj/x0;

    return-void

    .line 26
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Debounce timeout should not be negative"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public synthetic constructor <init>(Lj8/u;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 2
    new-instance p1, Lj8/u;

    invoke-direct {p1}, Lj8/u;-><init>()V

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;-><init>(Lj8/u;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->fetchNearbyLocation$lambda$2(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getDataSource$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)Lj8/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->dataSource:Lj8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getRecentLocationsMutex$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LZj/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->recentLocationsMutex:LZj/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_nearbyLocationStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_nearbyLocationStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_recentLocationsStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_recentLocationsStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_searchQueryStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_searchQueryStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_selectedLocationStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->_selectedLocationStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getCurrentLocation$lambda$3(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Landroid/location/Location;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(LV/z;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->fetchNearbyLocation$lambda$1(Loi/l;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->fetchNearbyLocation$lambda$0(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(LAa/a;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getCurrentLocation$lambda$4(Loi/l;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getCurrentLocation$lambda$5(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final fetchNearbyLocation$lambda$0(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->updateNearbyLocation(Landroid/location/Location;)V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getCurrentLocation(LPe/a;)V

    .line 8
    .line 9
    .line 10
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final fetchNearbyLocation$lambda$1(Loi/l;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final fetchNearbyLocation$lambda$2(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->getCurrentLocation(LPe/a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final getCurrentLocation(LPe/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->cancellationTokenSource:LVe/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LVe/a;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    new-instance v0, LVe/a;

    .line 9
    .line 10
    invoke-direct {v0}, LVe/a;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->cancellationTokenSource:LVe/a;

    .line 14
    .line 15
    iget-object v0, v0, LVe/a;->a:LE5/b;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LPe/a;->e(LE5/b;)LVe/F;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    new-instance v0, LAa/a;

    .line 22
    .line 23
    const/16 v1, 0xe

    .line 24
    .line 25
    invoke-direct {v0, p0, v1}, LAa/a;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    new-instance p0, LJ4/j1;

    .line 29
    .line 30
    invoke-direct {p0, v0}, LJ4/j1;-><init>(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    sget-object v0, LVe/m;->a:LVe/E;

    .line 37
    .line 38
    invoke-virtual {p1, v0, p0}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 39
    .line 40
    .line 41
    new-instance p0, LJ3/G;

    .line 42
    .line 43
    const/16 v0, 0x8

    .line 44
    .line 45
    invoke-direct {p0, v0}, LJ3/G;-><init>(I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p0}, LVe/F;->d(LVe/f;)LVe/F;

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private static final getCurrentLocation$lambda$3(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->updateNearbyLocation(Landroid/location/Location;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final getCurrentLocation$lambda$4(Loi/l;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final getCurrentLocation$lambda$5(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic getSearchResultUiStateFlow$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final initUIStatesFromSharedPreferences()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$c;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method private final updateRecentLocations(Lj8/B;)V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$h;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lj8/B;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final clearRecentLocations()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$b;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final fetchNearbyLocation()V
    .locals 8

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Llb/a;->a()LCk/b0;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-object v1, v1, LCk/b0;->a:Ljava/lang/Object;

    .line 11
    .line 12
    move-object v3, v1

    .line 13
    check-cast v3, Landroid/content/Context;

    .line 14
    .line 15
    sget-object v1, LPe/c;->a:Lke/a;

    .line 16
    .line 17
    new-instance v2, LPe/a;

    .line 18
    .line 19
    sget-object v6, Lke/a$d;->G:Lke/a$d$c;

    .line 20
    .line 21
    new-instance v1, LEi/k0;

    .line 22
    .line 23
    const/16 v4, 0x9

    .line 24
    .line 25
    invoke-direct {v1, v4}, LEi/k0;-><init>(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    new-instance v7, Lke/f$a;

    .line 33
    .line 34
    invoke-direct {v7, v1, v4}, Lke/f$a;-><init>(LEi/k0;Landroid/os/Looper;)V

    .line 35
    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    sget-object v5, LPe/c;->a:Lke/a;

    .line 39
    .line 40
    invoke-direct/range {v2 .. v7}, Lke/f;-><init>(Landroid/content/Context;Landroid/app/Activity;Lke/a;Lke/a$d;Lke/f$a;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lle/p;->a()Lle/p$a;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    new-instance v3, LB5/c;

    .line 48
    .line 49
    invoke-direct {v3, v2, v0}, LB5/c;-><init>(Ljava/lang/Object;I)V

    .line 50
    .line 51
    .line 52
    iput-object v3, v1, Lle/p$a;->a:Lle/n;

    .line 53
    .line 54
    const/16 v3, 0x96e

    .line 55
    .line 56
    iput v3, v1, Lle/p$a;->d:I

    .line 57
    .line 58
    invoke-virtual {v1}, Lle/p$a;->a()Lle/P;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-virtual {v2, v3, v1}, Lke/f;->d(ILle/P;)LVe/F;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    new-instance v3, LV/z;

    .line 68
    .line 69
    invoke-direct {v3, p0, v0, v2}, LV/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance v0, LC2/a;

    .line 73
    .line 74
    const/4 v4, 0x7

    .line 75
    invoke-direct {v0, v3, v4}, LC2/a;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-object v3, LVe/m;->a:LVe/E;

    .line 82
    .line 83
    invoke-virtual {v1, v3, v0}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 84
    .line 85
    .line 86
    new-instance v0, Lj8/d;

    .line 87
    .line 88
    invoke-direct {v0, p0, v2}, Lj8/d;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;LPe/a;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v0}, LVe/F;->d(LVe/f;)LVe/F;

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public final getNearbyLocationStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lj8/C;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->nearbyLocationStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecentLocationsStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "LSb/B3<",
            "Lj8/C;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->recentLocationsStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchQueryStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->searchQueryStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchResultUiStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/z;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->searchResultUiStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedLocationStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lj8/C;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->selectedLocationStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->cancellationTokenSource:LVe/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LVe/a;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroidx/lifecycle/b0;->onCleared()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onQueryChanged(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$d;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$d;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 14
    .line 15
    .line 16
    const/4 p0, 0x3

    .line 17
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final updateNearbyLocation(Landroid/location/Location;)V
    .locals 3

    .line 1
    const-string v0, "location"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    :try_start_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$g;-><init>(Landroid/location/Location;Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x3

    .line 20
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p0

    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final updateSelection(Lj8/C;Loi/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/C;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "onSuccess"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object v1, p1, Lj8/C;->a:Lj8/B;

    .line 13
    .line 14
    move-object v3, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v3, v0

    .line 17
    :goto_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object v1, p1, Lj8/C;->c:Ljava/lang/String;

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_1
    move-object v1, v0

    .line 23
    :goto_1
    invoke-static {v3, v1}, Lja/r;->j(Lj8/B;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;

    .line 31
    .line 32
    const/4 v7, 0x0

    .line 33
    move-object v4, p0

    .line 34
    move-object v5, p1

    .line 35
    move-object v6, p2

    .line 36
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel$i;-><init>(Lj8/B;Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;Lj8/C;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x3

    .line 40
    invoke-static {v1, v0, v0, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 41
    .line 42
    .line 43
    if-eqz v3, :cond_2

    .line 44
    .line 45
    iget-object p0, v5, Lj8/C;->a:Lj8/B;

    .line 46
    .line 47
    iget-boolean p0, p0, Lj8/B;->c:Z

    .line 48
    .line 49
    if-nez p0, :cond_2

    .line 50
    .line 51
    invoke-direct {v4, v3}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->updateRecentLocations(Lj8/B;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method
