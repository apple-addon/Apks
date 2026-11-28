.class public final Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;
.super Lcom/apple/android/music/widget/WidgetConfigViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;,
        Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0007\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\u0008H\u0082@\u00a2\u0006\u0004\u0008\t\u0010\nJ \u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0082@\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0008H\u0094@\u00a2\u0006\u0004\u0008\u0011\u0010\nJ\r\u0010\u0012\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00082\u0006\u0010\u0015\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\u001a\u0010\nR/\u0010!\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u000b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\"\u0004\u0008 \u0010\u0017R+\u0010%\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\"\u0010\u001d\u001a\u0004\u0008#\u0010\u001f\"\u0004\u0008$\u0010\u0017R7\u0010,\u001a\u0008\u0012\u0004\u0012\u00020&0\r2\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020&0\r8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\'\u0010\u001d\u001a\u0004\u0008(\u0010)\"\u0004\u0008*\u0010+R/\u00103\u001a\u0004\u0018\u00010-2\u0008\u0010\u001b\u001a\u0004\u0018\u00010-8G@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008.\u0010\u001d\u001a\u0004\u0008/\u00100\"\u0004\u00081\u00102R7\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00084\u0010\u001d\u001a\u0004\u00085\u0010)\"\u0004\u00086\u0010+R+\u0010;\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000b8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00088\u0010\u001d\u001a\u0004\u00089\u0010\u001f\"\u0004\u0008:\u0010\u0017R/\u0010B\u001a\u0004\u0018\u00010<2\u0008\u0010\u001b\u001a\u0004\u0018\u00010<8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008=\u0010\u001d\u001a\u0004\u0008>\u0010?\"\u0004\u0008@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010ER\u0014\u0010H\u001a\u00020G8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010IR\u0013\u0010K\u001a\u0004\u0018\u00010\u000b8F\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010\u001f\u00a8\u0006O"
    }
    d2 = {
        "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;",
        "Lcom/apple/android/music/widget/WidgetConfigViewModel;",
        "Landroid/app/Application;",
        "application",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedStateHandle",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "",
        "loadSelectedPlaylist",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "keyword",
        "",
        "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;",
        "queryChartSections",
        "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "loadPreview",
        "loadChartSections",
        "()V",
        "resetSearch",
        "query",
        "onSearchQueryChange",
        "(Ljava/lang/String;)V",
        "playlistId",
        "selectDataSource",
        "saveSelections",
        "<set-?>",
        "dataSourcePlaylistId$delegate",
        "Lz0/t0;",
        "getDataSourcePlaylistId",
        "()Ljava/lang/String;",
        "setDataSourcePlaylistId",
        "dataSourcePlaylistId",
        "previewTitle$delegate",
        "getPreviewTitle",
        "setPreviewTitle",
        "previewTitle",
        "Lsc/k;",
        "previewItems$delegate",
        "getPreviewItems",
        "()Ljava/util/List;",
        "setPreviewItems",
        "(Ljava/util/List;)V",
        "previewItems",
        "",
        "previewErrorReason$delegate",
        "getPreviewErrorReason",
        "()Ljava/lang/Integer;",
        "setPreviewErrorReason",
        "(Ljava/lang/Integer;)V",
        "previewErrorReason",
        "chartSections$delegate",
        "getChartSections",
        "setChartSections",
        "chartSections",
        "searchQuery$delegate",
        "getSearchQuery",
        "setSearchQuery",
        "searchQuery",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "dataSourcePlaylist$delegate",
        "getDataSourcePlaylist",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setDataSourcePlaylist",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "dataSourcePlaylist",
        "LNj/r0;",
        "loadJob",
        "LNj/r0;",
        "searchJob",
        "LNj/D;",
        "searchErrorHandler",
        "LNj/D;",
        "getDataSourceTitle",
        "dataSourceTitle",
        "Companion",
        "a",
        "b",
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

.field private static final COUNTRY_CHART_KEY:Ljava/lang/String; = "daily-global-top"

.field public static final Companion:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$b;

.field private static final PLAYLISTS_TYPE:Ljava/lang/String; = "playlists"

.field private static final PREVIEW_ITEM_COUNT:I = 0x5

.field private static final SEARCH_DEBOUNCE_MS:J = 0xfaL

.field private static final TAG:Ljava/lang/String; = "ChartsWidgetConfigViewModel"


# instance fields
.field private final chartSections$delegate:Lz0/t0;

.field private final dataSourcePlaylist$delegate:Lz0/t0;

.field private final dataSourcePlaylistId$delegate:Lz0/t0;

.field private loadJob:LNj/r0;

.field private final previewErrorReason$delegate:Lz0/t0;

.field private final previewItems$delegate:Lz0/t0;

.field private final previewTitle$delegate:Lz0/t0;

.field private final searchErrorHandler:LNj/D;

.field private searchJob:LNj/r0;

.field private final searchQuery$delegate:Lz0/t0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->Companion:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "savedStateHandle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/widget/WidgetConfigViewModel;-><init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iput-object p2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->dataSourcePlaylistId$delegate:Lz0/t0;

    .line 20
    .line 21
    const-string p2, ""

    .line 22
    .line 23
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewTitle$delegate:Lz0/t0;

    .line 28
    .line 29
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 30
    .line 31
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iput-object v1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewItems$delegate:Lz0/t0;

    .line 36
    .line 37
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewErrorReason$delegate:Lz0/t0;

    .line 42
    .line 43
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->chartSections$delegate:Lz0/t0;

    .line 48
    .line 49
    invoke-static {p2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    iput-object p2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchQuery$delegate:Lz0/t0;

    .line 54
    .line 55
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->dataSourcePlaylist$delegate:Lz0/t0;

    .line 60
    .line 61
    sget-object p1, LNj/D$a;->a:LNj/D$a;

    .line 62
    .line 63
    new-instance p2, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$n;

    .line 64
    .line 65
    invoke-direct {p2, p1}, Lei/a;-><init>(Lei/e$b;)V

    .line 66
    .line 67
    .line 68
    iput-object p2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchErrorHandler:LNj/D;

    .line 69
    .line 70
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$loadSelectedPlaylist(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->loadSelectedPlaylist(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$queryChartSections(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->queryChartSections(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$setChartSections(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setChartSections(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getDataSourcePlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->dataSourcePlaylist$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    return-object p0
.end method

.method private final loadSelectedPlaylist(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;->d:I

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
    iput v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    if-ne v2, v3, :cond_1

    .line 36
    .line 37
    iget-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_1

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylistId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-nez p1, :cond_3

    .line 59
    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    return-object p0

    .line 63
    :cond_3
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 64
    .line 65
    sget-object v2, LXj/b;->b:LXj/b;

    .line 66
    .line 67
    new-instance v5, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$f;

    .line 68
    .line 69
    invoke-direct {v5, p1, v4}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$f;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 70
    .line 71
    .line 72
    iput-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 73
    .line 74
    iput v3, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$e;->d:I

    .line 75
    .line 76
    invoke-static {v2, v5, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-ne p1, v1, :cond_4

    .line 81
    .line 82
    return-object v1

    .line 83
    :cond_4
    :goto_1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 84
    .line 85
    if-nez p1, :cond_6

    .line 86
    .line 87
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-nez p1, :cond_5

    .line 103
    .line 104
    new-instance v4, Ljava/lang/Integer;

    .line 105
    .line 106
    const p1, 0x7f140208

    .line 107
    .line 108
    .line 109
    invoke-direct {v4, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 110
    .line 111
    .line 112
    :cond_5
    invoke-direct {p0, v4}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setPreviewErrorReason(Ljava/lang/Integer;)V

    .line 113
    .line 114
    .line 115
    new-instance p1, Ljava/lang/Integer;

    .line 116
    .line 117
    const v0, 0x7f1401f1

    .line 118
    .line 119
    .line 120
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0, p1}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setPreviewTitleRes(Ljava/lang/Integer;)V

    .line 124
    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_6
    invoke-direct {p0, v4}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setPreviewErrorReason(Ljava/lang/Integer;)V

    .line 130
    .line 131
    .line 132
    invoke-direct {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setDataSourcePlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-nez v0, :cond_7

    .line 140
    .line 141
    const-string v0, ""

    .line 142
    .line 143
    :cond_7
    invoke-direct {p0, v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setPreviewTitle(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    sget-object v0, Lnc/m;->c:Lnc/m;

    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    invoke-static {p1}, Lnc/m;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-eqz p1, :cond_8

    .line 156
    .line 157
    const/4 v0, 0x5

    .line 158
    invoke-static {v0, p1}, LEi/k0;->k(ILjava/util/List;)Ljava/util/ArrayList;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    :cond_8
    if-nez v4, :cond_9

    .line 163
    .line 164
    sget-object v4, Lbi/x;->a:Lbi/x;

    .line 165
    .line 166
    :cond_9
    invoke-direct {p0, v4}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setPreviewItems(Ljava/util/List;)V

    .line 167
    .line 168
    .line 169
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    .line 171
    return-object p0
.end method

.method private final queryChartSections(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/util/List<",
            "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;->c:I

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
    iput v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lnc/m;->c:Lnc/m;

    .line 52
    .line 53
    iput v2, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$h;->c:I

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lnc/m;->k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-ne p0, p2, :cond_3

    .line 60
    .line 61
    return-object p2

    .line 62
    :cond_3
    :goto_1
    check-cast p0, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 63
    .line 64
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 65
    .line 66
    if-nez p0, :cond_4

    .line 67
    .line 68
    return-object p1

    .line 69
    :cond_4
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getCityCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getDailyGlobalTopCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    filled-new-array {p2, p0}, [[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-static {p0}, Lbi/n;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    new-instance p2, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_14

    .line 99
    .line 100
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, [Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 105
    .line 106
    invoke-static {v0}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 111
    .line 112
    const/4 v1, 0x0

    .line 113
    if-nez v0, :cond_6

    .line 114
    .line 115
    goto/16 :goto_7

    .line 116
    .line 117
    :cond_6
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->getChart()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    const-string v3, "daily-global-top"

    .line 122
    .line 123
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    if-nez v2, :cond_7

    .line 128
    .line 129
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->getName()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    if-eqz v3, :cond_13

    .line 134
    .line 135
    invoke-static {v3}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-eqz v3, :cond_7

    .line 140
    .line 141
    goto/16 :goto_7

    .line 142
    .line 143
    :cond_7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    if-eqz v3, :cond_b

    .line 148
    .line 149
    new-instance v4, Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 152
    .line 153
    .line 154
    array-length v5, v3

    .line 155
    const/4 v6, 0x0

    .line 156
    :goto_3
    if-ge v6, v5, :cond_c

    .line 157
    .line 158
    aget-object v7, v3, v6

    .line 159
    .line 160
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v8

    .line 164
    if-nez v8, :cond_8

    .line 165
    .line 166
    move-object v9, v1

    .line 167
    goto :goto_4

    .line 168
    :cond_8
    new-instance v9, LSa/Q;

    .line 169
    .line 170
    invoke-virtual {v7}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v7

    .line 174
    if-nez v7, :cond_9

    .line 175
    .line 176
    move-object v7, v8

    .line 177
    :cond_9
    invoke-direct {v9, v8, v7, v1}, LSa/Q;-><init>(Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    :goto_4
    if-eqz v9, :cond_a

    .line 181
    .line 182
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    :cond_a
    add-int/lit8 v6, v6, 0x1

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :cond_b
    move-object v4, v1

    .line 189
    :cond_c
    if-nez v4, :cond_d

    .line 190
    .line 191
    move-object v4, p1

    .line 192
    :cond_d
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-eqz v3, :cond_e

    .line 197
    .line 198
    goto :goto_7

    .line 199
    :cond_e
    if-nez v2, :cond_f

    .line 200
    .line 201
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->getName()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    goto :goto_5

    .line 206
    :cond_f
    move-object v0, v1

    .line 207
    :goto_5
    if-eqz v2, :cond_10

    .line 208
    .line 209
    new-instance v1, Ljava/lang/Integer;

    .line 210
    .line 211
    const v2, 0x7f1401e8

    .line 212
    .line 213
    .line 214
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 215
    .line 216
    .line 217
    :cond_10
    check-cast v4, Ljava/lang/Iterable;

    .line 218
    .line 219
    new-instance v2, Ljava/util/HashSet;

    .line 220
    .line 221
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 222
    .line 223
    .line 224
    new-instance v3, Ljava/util/ArrayList;

    .line 225
    .line 226
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 227
    .line 228
    .line 229
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 230
    .line 231
    .line 232
    move-result-object v4

    .line 233
    :cond_11
    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 234
    .line 235
    .line 236
    move-result v5

    .line 237
    if-eqz v5, :cond_12

    .line 238
    .line 239
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    move-object v6, v5

    .line 244
    check-cast v6, LSa/Q;

    .line 245
    .line 246
    iget-object v6, v6, LSa/Q;->a:Ljava/io/Serializable;

    .line 247
    .line 248
    invoke-virtual {v2, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    if-eqz v6, :cond_11

    .line 253
    .line 254
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    goto :goto_6

    .line 258
    :cond_12
    new-instance v2, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;

    .line 259
    .line 260
    invoke-direct {v2, v0, v1, v3}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/ArrayList;)V

    .line 261
    .line 262
    .line 263
    move-object v1, v2

    .line 264
    :cond_13
    :goto_7
    if-eqz v1, :cond_5

    .line 265
    .line 266
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    goto/16 :goto_2

    .line 270
    .line 271
    :cond_14
    return-object p2
.end method

.method private final setChartSections(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->chartSections$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setDataSourcePlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->dataSourcePlaylist$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setDataSourcePlaylistId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->dataSourcePlaylistId$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setPreviewErrorReason(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewErrorReason$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setPreviewItems(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lsc/k;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewItems$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setPreviewTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewTitle$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private final setSearchQuery(Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchQuery$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getChartSections()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->chartSections$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getDataSourcePlaylistId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->dataSourcePlaylistId$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getDataSourceTitle()Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final getPreviewErrorReason()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewErrorReason$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Integer;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getPreviewItems()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lsc/k;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewItems$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/util/List;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getPreviewTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->previewTitle$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getSearchQuery()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchQuery$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final loadChartSections()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getChartSections()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/Collection;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchJob:LNj/r0;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchErrorHandler:LNj/D;

    .line 27
    .line 28
    new-instance v3, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;

    .line 29
    .line 30
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$c;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 31
    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    invoke-static {v0, v2, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchJob:LNj/r0;

    .line 39
    .line 40
    return-void
.end method

.method public loadPreview(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->e:I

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
    iput v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x4

    .line 33
    const/4 v5, 0x3

    .line 34
    const/4 v6, 0x2

    .line 35
    const/4 v7, 0x1

    .line 36
    if-eqz v2, :cond_5

    .line 37
    .line 38
    if-eq v2, v7, :cond_4

    .line 39
    .line 40
    if-eq v2, v6, :cond_3

    .line 41
    .line 42
    if-eq v2, v5, :cond_2

    .line 43
    .line 44
    if-ne v2, v4, :cond_1

    .line 45
    .line 46
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    goto/16 :goto_6

    .line 50
    .line 51
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    .line 53
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    .line 55
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p0

    .line 59
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 60
    .line 61
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->b:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 67
    .line 68
    iget-object v2, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 69
    .line 70
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_4
    iget-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->b:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 75
    .line 76
    iget-object v2, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 77
    .line 78
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylistId()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-nez p1, :cond_a

    .line 90
    .line 91
    sget-object p1, Lnc/m;->c:Lnc/m;

    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getAppWidgetId()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    iput-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 98
    .line 99
    iput-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->b:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 100
    .line 101
    iput v7, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->e:I

    .line 102
    .line 103
    invoke-virtual {p1, v2, v0}, Lmc/h;->b(ILgi/c;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-ne p1, v1, :cond_6

    .line 108
    .line 109
    goto/16 :goto_5

    .line 110
    .line 111
    :cond_6
    move-object v2, p0

    .line 112
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 113
    .line 114
    if-nez p1, :cond_9

    .line 115
    .line 116
    sget-object p1, Lnc/m;->c:Lnc/m;

    .line 117
    .line 118
    iput-object v2, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 119
    .line 120
    iput-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->b:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 121
    .line 122
    iput v6, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->e:I

    .line 123
    .line 124
    invoke-virtual {p1, v3, v0}, Lnc/m;->k(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-ne p1, v1, :cond_7

    .line 129
    .line 130
    goto/16 :goto_5

    .line 131
    .line 132
    :cond_7
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;

    .line 133
    .line 134
    if-eqz p1, :cond_8

    .line 135
    .line 136
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsResult;->getDailyGlobalTopCharts()[Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    if-eqz p1, :cond_8

    .line 141
    .line 142
    const/4 v6, 0x0

    .line 143
    invoke-static {v6, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;

    .line 148
    .line 149
    if-eqz p1, :cond_8

    .line 150
    .line 151
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/TopChartsEntity;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-eqz p1, :cond_8

    .line 156
    .line 157
    invoke-static {v6, p1}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 162
    .line 163
    if-eqz p1, :cond_8

    .line 164
    .line 165
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    goto :goto_3

    .line 170
    :cond_8
    move-object p1, v3

    .line 171
    :cond_9
    :goto_3
    invoke-direct {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setDataSourcePlaylistId(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    move-object p0, v2

    .line 175
    :cond_a
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylistId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    if-nez p1, :cond_c

    .line 180
    .line 181
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 190
    .line 191
    .line 192
    invoke-static {v0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 193
    .line 194
    .line 195
    move-result p1

    .line 196
    if-nez p1, :cond_b

    .line 197
    .line 198
    new-instance v3, Ljava/lang/Integer;

    .line 199
    .line 200
    const p1, 0x7f140208

    .line 201
    .line 202
    .line 203
    invoke-direct {v3, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 204
    .line 205
    .line 206
    :cond_b
    invoke-direct {p0, v3}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setPreviewErrorReason(Ljava/lang/Integer;)V

    .line 207
    .line 208
    .line 209
    new-instance p1, Ljava/lang/Integer;

    .line 210
    .line 211
    const v0, 0x7f1401f1

    .line 212
    .line 213
    .line 214
    invoke-direct {p1, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, p1}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->setPreviewTitleRes(Ljava/lang/Integer;)V

    .line 218
    .line 219
    .line 220
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    .line 222
    return-object p0

    .line 223
    :cond_c
    sget-object p1, Lnc/m;->c:Lnc/m;

    .line 224
    .line 225
    invoke-virtual {p0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getAppWidgetId()I

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    iput-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 230
    .line 231
    iput-object v3, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->b:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 232
    .line 233
    iput v5, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->e:I

    .line 234
    .line 235
    invoke-virtual {p1, v2, v0}, Lmc/h;->a(ILgi/c;)Ljava/io/Serializable;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    if-ne p1, v1, :cond_d

    .line 240
    .line 241
    goto :goto_5

    .line 242
    :cond_d
    :goto_4
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 243
    .line 244
    if-eqz p1, :cond_11

    .line 245
    .line 246
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylistId()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v2

    .line 258
    if-eqz v2, :cond_11

    .line 259
    .line 260
    invoke-direct {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setDataSourcePlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    if-nez v0, :cond_e

    .line 268
    .line 269
    const-string v0, ""

    .line 270
    .line 271
    :cond_e
    invoke-direct {p0, v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setPreviewTitle(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    sget-object v0, Lnc/m;->c:Lnc/m;

    .line 275
    .line 276
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    invoke-static {p1}, Lnc/m;->l(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/ArrayList;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    if-eqz p1, :cond_f

    .line 284
    .line 285
    const/4 v0, 0x5

    .line 286
    invoke-static {v0, p1}, LEi/k0;->k(ILjava/util/List;)Ljava/util/ArrayList;

    .line 287
    .line 288
    .line 289
    move-result-object v3

    .line 290
    :cond_f
    if-nez v3, :cond_10

    .line 291
    .line 292
    sget-object v3, Lbi/x;->a:Lbi/x;

    .line 293
    .line 294
    :cond_10
    invoke-direct {p0, v3}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setPreviewItems(Ljava/util/List;)V

    .line 295
    .line 296
    .line 297
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 298
    .line 299
    return-object p0

    .line 300
    :cond_11
    iput-object v3, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 301
    .line 302
    iput v4, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$d;->e:I

    .line 303
    .line 304
    invoke-direct {p0, v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->loadSelectedPlaylist(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p0

    .line 308
    if-ne p0, v1, :cond_12

    .line 309
    .line 310
    :goto_5
    return-object v1

    .line 311
    :cond_12
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 312
    .line 313
    return-object p0
.end method

.method public final onSearchQueryChange(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "query"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setSearchQuery(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchJob:LNj/r0;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-interface {v0, v1}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchErrorHandler:LNj/D;

    .line 22
    .line 23
    new-instance v3, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;

    .line 24
    .line 25
    invoke-direct {v3, p0, p1, v1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$g;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x2

    .line 29
    invoke-static {v0, v2, v1, v3, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchJob:LNj/r0;

    .line 34
    .line 35
    return-void
.end method

.method public final resetSearch()V
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setSearchQuery(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchJob:LNj/r0;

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
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v2, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchErrorHandler:LNj/D;

    .line 19
    .line 20
    new-instance v3, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$i;

    .line 21
    .line 22
    invoke-direct {v3, p0, v1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$i;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-static {v0, v2, v1, v3, v4}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->searchJob:LNj/r0;

    .line 31
    .line 32
    return-void
.end method

.method public saveSelections(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->d:I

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
    iput v1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->d:I

    .line 30
    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 36
    .line 37
    if-eq v2, v5, :cond_3

    .line 38
    .line 39
    if-eq v2, v4, :cond_2

    .line 40
    .line 41
    if-ne v2, v3, :cond_1

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_5

    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    iget-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 56
    .line 57
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    iget-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 62
    .line 63
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_4
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iput-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 71
    .line 72
    iput v5, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->d:I

    .line 73
    .line 74
    invoke-super {p0, v0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->saveSelections(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v1, :cond_5

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_5
    :goto_1
    invoke-direct {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylist()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    if-nez p1, :cond_8

    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylistId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-eqz p1, :cond_7

    .line 92
    .line 93
    sget-object v2, LNj/Y;->a:LXj/c;

    .line 94
    .line 95
    sget-object v2, LXj/b;->b:LXj/b;

    .line 96
    .line 97
    new-instance v5, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$k;

    .line 98
    .line 99
    invoke-direct {v5, p1, v6}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$k;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 100
    .line 101
    .line 102
    iput-object p0, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 103
    .line 104
    iput v4, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->d:I

    .line 105
    .line 106
    invoke-static {v2, v5, v0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    if-ne p1, v1, :cond_6

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_6
    :goto_2
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_7
    move-object p1, v6

    .line 117
    :cond_8
    :goto_3
    sget-object v2, Lnc/m;->c:Lnc/m;

    .line 118
    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/widget/WidgetConfigViewModel;->getAppWidgetId()I

    .line 120
    .line 121
    .line 122
    move-result v4

    .line 123
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylistId()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    iput-object v6, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->a:Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;

    .line 128
    .line 129
    iput v3, v0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$j;->d:I

    .line 130
    .line 131
    invoke-virtual {v2, v4, p0, p1, v0}, Lmc/h;->i(ILjava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    if-ne p0, v1, :cond_9

    .line 136
    .line 137
    :goto_4
    return-object v1

    .line 138
    :cond_9
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0
.end method

.method public final selectDataSource(Ljava/lang/String;)V
    .locals 4

    .line 1
    const-string v0, "playlistId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->getDataSourcePlaylistId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->setDataSourcePlaylistId(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->loadJob:LNj/r0;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-interface {p1, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v1, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$l;

    .line 33
    .line 34
    sget-object v2, LNj/D$a;->a:LNj/D$a;

    .line 35
    .line 36
    invoke-direct {v1, v2}, Lei/a;-><init>(Lei/e$b;)V

    .line 37
    .line 38
    .line 39
    new-instance v2, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$m;

    .line 40
    .line 41
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel$m;-><init>(Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;Lkotlin/coroutines/Continuation;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x2

    .line 45
    invoke-static {p1, v1, v0, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Lcom/apple/android/music/widget/charts/ChartsWidgetConfigViewModel;->loadJob:LNj/r0;

    .line 50
    .line 51
    return-void
.end method
