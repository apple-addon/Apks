.class public final Lcom/apple/android/music/concerts/ConcertHubViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/concerts/ConcertHubViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB\u0013\u0008\u0007\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\r\u0010\t\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u0008J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00062\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00062\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001e\u0010\u0008J\r\u0010\u001f\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u001f\u0010\u0008J\u000f\u0010!\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010#\u001a\u0004\u0018\u00010 \u00a2\u0006\u0004\u0008#\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008$\u0010\rJ\u000f\u0010%\u001a\u00020\u0006H\u0003\u00a2\u0006\u0004\u0008%\u0010\u0008J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010\'\u001a\u00020&H\u0003\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u001f\u00100\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.H\u0002\u00a2\u0006\u0004\u00080\u00101J3\u00108\u001a\u0002072\u000c\u00103\u001a\u0008\u0012\u0004\u0012\u00020 022\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u000205\u0018\u000104H\u0002\u00a2\u0006\u0004\u00088\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010:R\u001c\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u0010=R\u001f\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0>8\u0006\u00a2\u0006\u000c\n\u0004\u0008?\u0010@\u001a\u0004\u0008A\u0010BR$\u0010D\u001a\u0002072\u0006\u0010C\u001a\u0002078\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008D\u0010E\u001a\u0004\u0008D\u0010FR\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008G\u0010=R\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150>8\u0006\u00a2\u0006\u000c\n\u0004\u0008H\u0010@\u001a\u0004\u0008I\u0010BR \u0010J\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001a0\u00190;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010=R#\u0010K\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001a0\u00190>8\u0006\u00a2\u0006\u000c\n\u0004\u0008K\u0010@\u001a\u0004\u0008L\u0010BR\"\u0010N\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020M\u0018\u0001020;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010=R%\u0010O\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020M\u0018\u0001020>8\u0006\u00a2\u0006\u000c\n\u0004\u0008O\u0010@\u001a\u0004\u0008P\u0010BR\u001d\u0010R\u001a\u0008\u0012\u0004\u0012\u0002070Q8\u0006\u00a2\u0006\u000c\n\u0004\u0008R\u0010S\u001a\u0004\u0008T\u0010UR\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0;8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008V\u0010=R\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0>8\u0006\u00a2\u0006\u000c\n\u0004\u0008W\u0010@\u001a\u0004\u0008X\u0010BR\u0018\u0010Z\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008Z\u0010[R\u001a\u0010]\u001a\u0008\u0012\u0004\u0012\u00020\u00060\\8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R#\u0010`\u001a\u0008\u0012\u0004\u0012\u00020_0>8\u0006\u00a2\u0006\u0012\n\u0004\u0008`\u0010@\u0012\u0004\u0008b\u0010\u0008\u001a\u0004\u0008a\u0010B\u00a8\u0006e"
    }
    d2 = {
        "Lcom/apple/android/music/concerts/ConcertHubViewModel;",
        "Landroidx/lifecycle/b0;",
        "Lj8/u;",
        "dataSource",
        "<init>",
        "(Lj8/u;)V",
        "",
        "showGenresBottomSheet",
        "()V",
        "dismissGenresBottomSheet",
        "Landroid/content/Context;",
        "context",
        "initUIStates",
        "(Landroid/content/Context;)V",
        "onCleared",
        "Lj8/C;",
        "newNearbyLocation",
        "dismissLocationTooltip",
        "(Lj8/C;)V",
        "locationOption",
        "updateSelectedLocation",
        "Lj8/x;",
        "dateRange",
        "updateDates",
        "(Lj8/x;)V",
        "",
        "Lj8/A;",
        "genres",
        "updateGenres",
        "(Ljava/util/Set;)V",
        "removeFilters",
        "reloadShelves",
        "",
        "getDateRangeParam",
        "()Ljava/lang/String;",
        "getGenresParam",
        "checkLocationPermissionState",
        "initShowTooltip",
        "LPe/a;",
        "locationClient",
        "getCurrentLocation",
        "(LPe/a;)V",
        "Landroid/location/Location;",
        "nearbyLocation",
        "updateShowTooltip",
        "(Landroid/location/Location;)V",
        "Lj8/B;",
        "prevNearbyCoordinate",
        "determineShowTooltip",
        "(Lj8/C;Lj8/B;)V",
        "",
        "order",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
        "containers",
        "",
        "hasConcerts",
        "([Ljava/lang/String;Ljava/util/Map;)Z",
        "Lj8/u;",
        "LQj/j0;",
        "_selectedLocationStateFlow",
        "LQj/j0;",
        "LQj/x0;",
        "selectedLocationStateFlow",
        "LQj/x0;",
        "getSelectedLocationStateFlow",
        "()LQj/x0;",
        "value",
        "isLocationHydrated",
        "Z",
        "()Z",
        "_selectedDateRangeStateFlow",
        "selectedDateRangeStateFlow",
        "getSelectedDateRangeStateFlow",
        "_selectedGenresStateFlow",
        "selectedGenresStateFlow",
        "getSelectedGenresStateFlow",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "_allGenres",
        "allGenres",
        "getAllGenres",
        "Lz0/t0;",
        "showDateBottomSheetState",
        "Lz0/t0;",
        "getShowDateBottomSheetState",
        "()Lz0/t0;",
        "_showToolTipStateFlow",
        "showTooltipStateFlow",
        "getShowTooltipStateFlow",
        "LVe/a;",
        "cancellationTokenSource",
        "LVe/a;",
        "LPj/h;",
        "loadShelves",
        "LPj/h;",
        "Lcom/apple/android/music/concerts/y;",
        "shelvesUiStateFlow",
        "getShelvesUiStateFlow",
        "getShelvesUiStateFlow$annotations",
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

.field public static final Companion:Lcom/apple/android/music/concerts/ConcertHubViewModel$a;

.field private static final TAG:Ljava/lang/String; = "ConcertHubViewModel"


# instance fields
.field private final _allGenres:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final _selectedDateRangeStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lj8/x;",
            ">;"
        }
    .end annotation
.end field

.field private final _selectedGenresStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;>;"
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

.field private final _showToolTipStateFlow:LQj/j0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/j0<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field private final allGenres:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private cancellationTokenSource:LVe/a;

.field private final dataSource:Lj8/u;

.field private isLocationHydrated:Z

.field private final loadShelves:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedDateRangeStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lj8/x;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedGenresStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;>;"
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

.field private final shelvesUiStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/y;",
            ">;"
        }
    .end annotation
.end field

.field private final showDateBottomSheetState:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final showTooltipStateFlow:LQj/x0;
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
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->Companion:Lcom/apple/android/music/concerts/ConcertHubViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1, v0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;-><init>(Lj8/u;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lj8/u;)V
    .locals 7

    const-string v0, "dataSource"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->dataSource:Lj8/u;

    const/4 p1, 0x0

    .line 6
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_selectedLocationStateFlow:LQj/j0;

    .line 7
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v0

    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedLocationStateFlow:LQj/x0;

    .line 8
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_selectedDateRangeStateFlow:LQj/j0;

    .line 9
    invoke-static {v1}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v1

    iput-object v1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedDateRangeStateFlow:LQj/x0;

    .line 10
    sget-object v2, Lbi/z;->a:Lbi/z;

    invoke-static {v2}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_selectedGenresStateFlow:LQj/j0;

    .line 11
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v2

    iput-object v2, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedGenresStateFlow:LQj/x0;

    .line 12
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_allGenres:LQj/j0;

    .line 13
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->allGenres:LQj/x0;

    .line 14
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v3}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->showDateBottomSheetState:Lz0/t0;

    .line 15
    invoke-static {p1}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_showToolTipStateFlow:LQj/j0;

    .line 16
    iput-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->showTooltipStateFlow:LQj/x0;

    const/4 v3, -0x1

    const/4 v4, 0x6

    .line 17
    invoke-static {v3, v4, p1}, LPj/k;->a(IILPj/a;)LPj/c;

    move-result-object v3

    iput-object v3, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->loadShelves:LPj/h;

    .line 18
    invoke-static {v3}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    move-result-object v3

    .line 19
    new-instance v4, Lcom/apple/android/music/concerts/ConcertHubViewModel$h;

    const/4 v5, 0x5

    .line 20
    invoke-direct {v4, v5, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    const/4 v5, 0x4

    .line 21
    new-array v5, v5, [LQj/g;

    const/4 v6, 0x0

    aput-object v3, v5, v6

    const/4 v3, 0x1

    aput-object v0, v5, v3

    const/4 v0, 0x2

    aput-object v1, v5, v0

    const/4 v0, 0x3

    aput-object v2, v5, v0

    .line 22
    new-instance v0, LQj/e0;

    invoke-direct {v0, v5, v4}, LQj/e0;-><init>([LQj/g;Loi/s;)V

    .line 23
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$i;

    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$i;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    new-instance v2, LQj/y;

    invoke-direct {v2, v0, v1}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 25
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$l;

    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$l;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

    invoke-static {v2, v0}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    move-result-object p1

    .line 26
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    move-result-object v0

    .line 27
    sget-object v1, LQj/u0$a;->b:LQj/v0;

    .line 28
    sget-object v2, Lcom/apple/android/music/concerts/y$d;->a:Lcom/apple/android/music/concerts/y$d;

    .line 29
    invoke-static {p1, v0, v1, v2}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->shelvesUiStateFlow:LQj/x0;

    return-void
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
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;-><init>(Lj8/u;)V

    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->initShowTooltip$lambda$1(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$determineShowTooltip(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lj8/C;Lj8/B;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->determineShowTooltip(Lj8/C;Lj8/B;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getDataSource$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)Lj8/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->dataSource:Lj8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadShelves$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->loadShelves:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_allGenres$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_allGenres:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_selectedDateRangeStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_selectedDateRangeStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_selectedGenresStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_selectedGenresStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_selectedLocationStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_selectedLocationStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_showToolTipStateFlow$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;)LQj/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->_showToolTipStateFlow:LQj/j0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$hasConcerts(Lcom/apple/android/music/concerts/ConcertHubViewModel;[Ljava/lang/String;Ljava/util/Map;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->hasConcerts([Ljava/lang/String;Ljava/util/Map;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$initShowTooltip(Lcom/apple/android/music/concerts/ConcertHubViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->initShowTooltip()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$setLocationHydrated$p(Lcom/apple/android/music/concerts/ConcertHubViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->isLocationHydrated:Z

    .line 2
    .line 3
    return-void
.end method

.method public static synthetic b(LBa/a0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getCurrentLocation$lambda$5(Loi/l;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LBa/d0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->initShowTooltip$lambda$2(Loi/l;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final checkLocationPermissionState(Landroid/content/Context;)V
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string p0, "context"

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "android.permission.ACCESS_COARSE_LOCATION"

    .line 12
    .line 13
    invoke-static {p1, p0}, Ll2/a;->a(Landroid/content/Context;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    invoke-static {p0, p0}, Lja/r;->h(Lj8/B;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static synthetic d(Lcom/apple/android/music/concerts/ConcertHubViewModel;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getCurrentLocation$lambda$4(Lcom/apple/android/music/concerts/ConcertHubViewModel;Landroid/location/Location;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final determineShowTooltip(Lj8/C;Lj8/B;)V
    .locals 11

    .line 1
    sget-object v0, Lj8/J;->a:Lj8/J;

    .line 2
    .line 3
    iget-object v1, p1, Lj8/C;->a:Lj8/B;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const-string v0, "target"

    .line 9
    .line 10
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "nearby"

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    new-array v10, v0, [F

    .line 20
    .line 21
    iget-wide v2, p2, Lj8/B;->a:D

    .line 22
    .line 23
    iget-wide v4, p2, Lj8/B;->b:D

    .line 24
    .line 25
    iget-wide v6, v1, Lj8/B;->a:D

    .line 26
    .line 27
    iget-wide v8, v1, Lj8/B;->b:D

    .line 28
    .line 29
    invoke-static/range {v2 .. v10}, Landroid/location/Location;->distanceBetween(DDDD[F)V

    .line 30
    .line 31
    .line 32
    const/4 p2, 0x0

    .line 33
    aget v1, v10, p2

    .line 34
    .line 35
    float-to-double v1, v1

    .line 36
    const-wide v3, 0x3f445c700fd4d6a9L    # 6.21371E-4

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    mul-double/2addr v1, v3

    .line 42
    const-wide/high16 v3, 0x4059000000000000L    # 100.0

    .line 43
    .line 44
    cmpl-double v1, v1, v3

    .line 45
    .line 46
    if-ltz v1, :cond_0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move v0, p2

    .line 50
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    const-string v1, "isFarAway = "

    .line 53
    .line 54
    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    sget-object v1, Lj8/J;->b:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v1, p2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;

    .line 74
    .line 75
    const/4 v2, 0x0

    .line 76
    invoke-direct {v1, v0, p0, p1, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$b;-><init>(ZLcom/apple/android/music/concerts/ConcertHubViewModel;Lj8/C;Lkotlin/coroutines/Continuation;)V

    .line 77
    .line 78
    .line 79
    const/4 p0, 0x3

    .line 80
    invoke-static {p2, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public static synthetic e(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->initShowTooltip$lambda$3(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getCurrentLocation$lambda$6(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getCurrentLocation(LPe/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->cancellationTokenSource:LVe/a;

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
    iput-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->cancellationTokenSource:LVe/a;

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
    new-instance v0, LBa/a0;

    .line 22
    .line 23
    const/16 v1, 0x9

    .line 24
    .line 25
    invoke-direct {v0, p0, v1}, LBa/a0;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    new-instance p0, LFd/b;

    .line 29
    .line 30
    const/16 v1, 0x8

    .line 31
    .line 32
    invoke-direct {p0, v0, v1}, LFd/b;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    sget-object v0, LVe/m;->a:LVe/E;

    .line 39
    .line 40
    invoke-virtual {p1, v0, p0}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 41
    .line 42
    .line 43
    new-instance p0, LJ3/f;

    .line 44
    .line 45
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p0}, LVe/F;->d(LVe/f;)LVe/F;

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method private static final getCurrentLocation$lambda$4(Lcom/apple/android/music/concerts/ConcertHubViewModel;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->updateShowTooltip(Landroid/location/Location;)V

    .line 4
    .line 5
    .line 6
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method

.method private static final getCurrentLocation$lambda$5(Loi/l;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final getCurrentLocation$lambda$6(Ljava/lang/Exception;)V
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

.method public static synthetic getShelvesUiStateFlow$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final hasConcerts([Ljava/lang/String;Ljava/util/Map;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            ">;)Z"
        }
    .end annotation

    .line 1
    array-length p0, p1

    .line 2
    const/4 v0, 0x0

    .line 3
    move v1, v0

    .line 4
    :goto_0
    if-ge v1, p0, :cond_3

    .line 5
    .line 6
    aget-object v2, p1, v1

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_1
    if-eqz v2, :cond_2

    .line 25
    .line 26
    array-length v2, v2

    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    const/4 p0, 0x1

    .line 31
    return p0

    .line 32
    :cond_2
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_3
    return v0
.end method

.method private final initShowTooltip()V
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
    new-instance v3, LBa/d0;

    .line 68
    .line 69
    const/4 v4, 0x4

    .line 70
    invoke-direct {v3, p0, v4, v2}, LBa/d0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    new-instance v4, LJ4/K;

    .line 74
    .line 75
    invoke-direct {v4, v3, v0}, LJ4/K;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-object v0, LVe/m;->a:LVe/E;

    .line 82
    .line 83
    invoke-virtual {v1, v0, v4}, LVe/F;->g(Ljava/util/concurrent/Executor;LVe/g;)LVe/F;

    .line 84
    .line 85
    .line 86
    new-instance v0, LJ4/J0;

    .line 87
    .line 88
    invoke-direct {v0, p0, v2}, LJ4/J0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v1, v0}, LVe/F;->d(LVe/f;)LVe/F;

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method private static final initShowTooltip$lambda$1(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Landroid/location/Location;)Lkotlin/Unit;
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->updateShowTooltip(Landroid/location/Location;)V

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getCurrentLocation(LPe/a;)V

    .line 8
    .line 9
    .line 10
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method

.method private static final initShowTooltip$lambda$2(Loi/l;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final initShowTooltip$lambda$3(Lcom/apple/android/music/concerts/ConcertHubViewModel;LPe/a;Ljava/lang/Exception;)V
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
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getCurrentLocation(LPe/a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private final updateShowTooltip(Landroid/location/Location;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    :try_start_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$p;-><init>(Landroid/location/Location;Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catch_0
    move-exception p0

    .line 20
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final dismissGenresBottomSheet()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$c;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final dismissLocationTooltip(Lj8/C;)V
    .locals 2

    .line 1
    const-string v0, "newNearbyLocation"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lj8/C;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lj8/C;->a:Lj8/B;

    .line 10
    .line 11
    iget-object p1, p1, Lj8/C;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lja/r;->h(Lj8/B;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$d;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$d;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x3

    .line 27
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final getAllGenres()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "[",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->allGenres:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDateRangeParam()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedDateRangeStateFlow:LQj/x0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lj8/x;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Lj8/x;->d:Lkotlin/Pair;

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p0}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v0, ".."

    .line 33
    .line 34
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 46
    return-object p0
.end method

.method public final getGenresParam()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedGenresStateFlow:LQj/x0;

    .line 2
    .line 3
    invoke-interface {p0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Iterable;

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    const/16 v1, 0xa

    .line 12
    .line 13
    invoke-static {p0, v1}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lj8/A;

    .line 35
    .line 36
    iget-object v1, v1, Lj8/A;->a:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_1

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v4, 0x0

    .line 50
    const-string v1, ","

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    const/16 v5, 0x3e

    .line 54
    .line 55
    invoke-static/range {v0 .. v5}, Lbi/v;->j0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/l;I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_1
    const/4 p0, 0x0

    .line 61
    return-object p0
.end method

.method public final getSelectedDateRangeStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lj8/x;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedDateRangeStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedGenresStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedGenresStateFlow:LQj/x0;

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
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->selectedLocationStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShelvesUiStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/concerts/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->shelvesUiStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShowDateBottomSheetState()Lz0/t0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->showDateBottomSheetState:Lz0/t0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShowTooltipStateFlow()LQj/x0;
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
    iget-object p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->showTooltipStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final initUIStates(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->checkLocationPermissionState(Landroid/content/Context;)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    new-instance v0, Lcom/apple/android/music/concerts/ConcertHubViewModel$e;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/concerts/ConcertHubViewModel$e;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x3

    .line 20
    invoke-static {p1, v1, v1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final isLocationHydrated()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->isLocationHydrated:Z

    .line 2
    .line 3
    return p0
.end method

.method public onCleared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/concerts/ConcertHubViewModel;->cancellationTokenSource:LVe/a;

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

.method public final reloadShelves()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$f;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$f;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final removeFilters()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$g;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$g;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final showGenresBottomSheet()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$k;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$k;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final updateDates(Lj8/x;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$m;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$m;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lj8/x;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final updateGenres(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lj8/A;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$n;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$n;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Ljava/util/Set;Lkotlin/coroutines/Continuation;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x3

    .line 15
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final updateSelectedLocation(Lj8/C;)V
    .locals 3

    .line 1
    const-string v0, "locationOption"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lj8/C;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lj8/C;->a:Lj8/B;

    .line 10
    .line 11
    iget-object v1, p1, Lj8/C;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lja/r;->j(Lj8/B;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/apple/android/music/concerts/ConcertHubViewModel$o;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/concerts/ConcertHubViewModel$o;-><init>(Lcom/apple/android/music/concerts/ConcertHubViewModel;Lj8/C;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x3

    .line 27
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 28
    .line 29
    .line 30
    return-void
.end method
