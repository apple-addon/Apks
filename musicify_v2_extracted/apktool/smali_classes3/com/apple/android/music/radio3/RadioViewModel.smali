.class public final Lcom/apple/android/music/radio3/RadioViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/radio3/RadioViewModel$a;,
        Lcom/apple/android/music/radio3/RadioViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 ?2\u00020\u0001:\u0002@AB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0019\u0010\n\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0017\u0010\u0003R\u001a\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u001c\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0*8\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R(\u00100\u001a\u0004\u0018\u00010\u00042\u0008\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103R(\u00104\u001a\u0004\u0018\u00010\u00042\u0008\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u00084\u00101\u001a\u0004\u00085\u00103R(\u00106\u001a\u0004\u0018\u00010\u00042\u0008\u0010/\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u00086\u00101\u001a\u0004\u00087\u00103R#\u0010:\u001a\u0008\u0012\u0004\u0012\u000209088\u0006\u00a2\u0006\u0012\n\u0004\u0008:\u0010;\u0012\u0004\u0008>\u0010\u0003\u001a\u0004\u0008<\u0010=\u00a8\u0006B"
    }
    d2 = {
        "Lcom/apple/android/music/radio3/RadioViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "",
        "url",
        "",
        "getPersonalStationItem",
        "(Ljava/lang/String;)V",
        "genreStationUrl",
        "loadGenreStation",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "element",
        "",
        "isEditorialIncluded",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z",
        "",
        "fcKind",
        "isValidFcKind",
        "(I)Z",
        "stationUrl",
        "shouldUseDirectPlay",
        "(Ljava/lang/String;)Z",
        "reload",
        "LPj/h;",
        "loadPage",
        "LPj/h;",
        "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;",
        "fcStructureTypeAdapter",
        "Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;",
        "Lcom/apple/android/music/radio3/RadioViewModel$b;",
        "dataSource",
        "Lcom/apple/android/music/radio3/RadioViewModel$b;",
        "Lw9/a;",
        "mediaApi$delegate",
        "Lai/k;",
        "getMediaApi",
        "()Lw9/a;",
        "mediaApi",
        "LQj/i0;",
        "_personalGenreStationResult",
        "LQj/i0;",
        "LQj/n0;",
        "personalGenreStationResult",
        "LQj/n0;",
        "getPersonalGenreStationResult",
        "()LQj/n0;",
        "value",
        "pageId",
        "Ljava/lang/String;",
        "getPageId",
        "()Ljava/lang/String;",
        "pageRecoId",
        "getPageRecoId",
        "rootUrl",
        "getRootUrl",
        "LQj/x0;",
        "Lcom/apple/android/music/radio3/g;",
        "radioUiStateFlow",
        "LQj/x0;",
        "getRadioUiStateFlow",
        "()LQj/x0;",
        "getRadioUiStateFlow$annotations",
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

.field public static final Companion:Lcom/apple/android/music/radio3/RadioViewModel$a;

.field private static final TAG:Ljava/lang/String; = "RadioViewModel"


# instance fields
.field private final _personalGenreStationResult:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final dataSource:Lcom/apple/android/music/radio3/RadioViewModel$b;

.field private final fcStructureTypeAdapter:Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;

.field private final loadPage:LPj/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LPj/h<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final mediaApi$delegate:Lai/k;

.field private pageId:Ljava/lang/String;

.field private pageRecoId:Ljava/lang/String;

.field private final personalGenreStationResult:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private final radioUiStateFlow:LQj/x0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/x0<",
            "Lcom/apple/android/music/radio3/g;",
            ">;"
        }
    .end annotation
.end field

.field private rootUrl:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/radio3/RadioViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/radio3/RadioViewModel;->Companion:Lcom/apple/android/music/radio3/RadioViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x6

    .line 7
    invoke-static {v0, v2, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->loadPage:LPj/h;

    .line 12
    .line 13
    new-instance v2, Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;

    .line 14
    .line 15
    invoke-direct {v2}, Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lcom/apple/android/music/radio3/RadioViewModel;->fcStructureTypeAdapter:Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;

    .line 19
    .line 20
    new-instance v2, Lcom/apple/android/music/radio3/RadioViewModel$b;

    .line 21
    .line 22
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lcom/apple/android/music/radio3/RadioViewModel;->dataSource:Lcom/apple/android/music/radio3/RadioViewModel$b;

    .line 26
    .line 27
    new-instance v2, LUa/N;

    .line 28
    .line 29
    const/4 v3, 0x4

    .line 30
    invoke-direct {v2, v3}, LUa/N;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-static {v2}, Lai/l;->b(Loi/a;)Lai/t;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iput-object v2, p0, Lcom/apple/android/music/radio3/RadioViewModel;->mediaApi$delegate:Lai/k;

    .line 38
    .line 39
    const/4 v2, 0x5

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x1

    .line 42
    invoke-static {v3, v4, v1, v2}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iput-object v2, p0, Lcom/apple/android/music/radio3/RadioViewModel;->_personalGenreStationResult:LQj/i0;

    .line 47
    .line 48
    invoke-static {v2}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iput-object v2, p0, Lcom/apple/android/music/radio3/RadioViewModel;->personalGenreStationResult:LQj/n0;

    .line 53
    .line 54
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->D(LPj/v;)LQj/c;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v2, Lcom/apple/android/music/radio3/RadioViewModel$e;

    .line 59
    .line 60
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/radio3/RadioViewModel$e;-><init>(Lcom/apple/android/music/radio3/RadioViewModel;Lkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    new-instance v3, LQj/y;

    .line 64
    .line 65
    invoke-direct {v3, v0, v2}, LQj/y;-><init>(LQj/g;Loi/p;)V

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/apple/android/music/radio3/RadioViewModel$f;

    .line 69
    .line 70
    const/4 v2, 0x2

    .line 71
    invoke-direct {v0, v2, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 72
    .line 73
    .line 74
    invoke-static {v3, v0}, Lcom/apple/android/music/library3/Q0;->C(LQj/g;Loi/p;)LRj/k;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    sget-object v2, Lja/a1;->a:Lja/a1;

    .line 79
    .line 80
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lja/a1;->a()LQj/g;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    new-instance v3, Lcom/apple/android/music/radio3/RadioViewModel$g;

    .line 88
    .line 89
    const/4 v4, 0x3

    .line 90
    invoke-direct {v3, v4, v1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 91
    .line 92
    .line 93
    new-instance v4, LQj/f0;

    .line 94
    .line 95
    invoke-direct {v4, v0, v2, v3}, LQj/f0;-><init>(LQj/g;LQj/g;Loi/q;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Lcom/apple/android/music/radio3/RadioViewModel$j;

    .line 99
    .line 100
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/radio3/RadioViewModel$j;-><init>(Lcom/apple/android/music/radio3/RadioViewModel;Lkotlin/coroutines/Continuation;)V

    .line 101
    .line 102
    .line 103
    invoke-static {v4, v0}, Lcom/apple/android/music/library3/Q0;->H(LQj/g;Loi/q;)LRj/k;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    sget-object v2, LQj/u0$a;->b:LQj/v0;

    .line 112
    .line 113
    sget-object v3, Lcom/apple/android/music/radio3/g$b;->a:Lcom/apple/android/music/radio3/g$b;

    .line 114
    .line 115
    invoke-static {v0, v1, v2, v3}, Lcom/apple/android/music/library3/Q0;->E(LQj/g;LNj/G;LQj/u0;Ljava/lang/Object;)LQj/l0;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iput-object v0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->radioUiStateFlow:LQj/x0;

    .line 120
    .line 121
    return-void
.end method

.method public static synthetic a()Lw9/a;
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/radio3/RadioViewModel;->mediaApi_delegate$lambda$0()Lw9/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final synthetic access$getDataSource$p(Lcom/apple/android/music/radio3/RadioViewModel;)Lcom/apple/android/music/radio3/RadioViewModel$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->dataSource:Lcom/apple/android/music/radio3/RadioViewModel$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getLoadPage$p(Lcom/apple/android/music/radio3/RadioViewModel;)LPj/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->loadPage:LPj/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaApi(Lcom/apple/android/music/radio3/RadioViewModel;)Lw9/a;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/radio3/RadioViewModel;->getMediaApi()Lw9/a;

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
    sget-object v0, Lcom/apple/android/music/radio3/RadioViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$get_personalGenreStationResult$p(Lcom/apple/android/music/radio3/RadioViewModel;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->_personalGenreStationResult:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$isEditorialIncluded(Lcom/apple/android/music/radio3/RadioViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio3/RadioViewModel;->isEditorialIncluded(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$setPageId$p(Lcom/apple/android/music/radio3/RadioViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioViewModel;->pageId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setPageRecoId$p(Lcom/apple/android/music/radio3/RadioViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioViewModel;->pageRecoId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setRootUrl$p(Lcom/apple/android/music/radio3/RadioViewModel;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioViewModel;->rootUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method private final getMediaApi()Lw9/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->mediaApi$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lw9/a;

    .line 8
    .line 9
    return-object p0
.end method

.method private final getPersonalStationItem(Ljava/lang/String;)V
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
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    new-instance v2, Lcom/apple/android/music/radio3/RadioViewModel$c;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p1, p0, v3}, Lcom/apple/android/music/radio3/RadioViewModel$c;-><init>(Ljava/lang/String;Lcom/apple/android/music/radio3/RadioViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public static synthetic getRadioUiStateFlow$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private final isEditorialIncluded(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getKind()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-direct {p0, v0}, Lcom/apple/android/music/radio3/RadioViewModel;->isValidFcKind(I)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/music/mediaapi/models/EditorialElement;

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/EditorialElement;->shouldExclude()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_1

    .line 40
    .line 41
    const/4 p0, 0x1

    .line 42
    return p0

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method private final isValidFcKind(I)Z
    .locals 1

    .line 1
    const/16 v0, 0x13c

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x1e8

    .line 6
    .line 7
    if-eq p1, v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->fcStructureTypeAdapter:Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;->isValidFcKind(I)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method private final loadGenreStation(Ljava/lang/String;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 15
    .line 16
    sget-object v1, LXj/b;->b:LXj/b;

    .line 17
    .line 18
    new-instance v2, Lcom/apple/android/music/radio3/RadioViewModel$d;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v2, p1, p0, v3}, Lcom/apple/android/music/radio3/RadioViewModel$d;-><init>(Ljava/lang/String;Lcom/apple/android/music/radio3/RadioViewModel;Lkotlin/coroutines/Continuation;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x2

    .line 25
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method

.method private static final mediaApi_delegate$lambda$0()Lw9/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getMediaApiWithHTTPCache()Lw9/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final getPageId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->pageId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPageRecoId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->pageRecoId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPersonalGenreStationResult()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->personalGenreStationResult:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRadioUiStateFlow()LQj/x0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/x0<",
            "Lcom/apple/android/music/radio3/g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->radioUiStateFlow:LQj/x0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRootUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/radio3/RadioViewModel;->rootUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final reload()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/radio3/RadioViewModel$i;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/radio3/RadioViewModel$i;-><init>(Lcom/apple/android/music/radio3/RadioViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final shouldUseDirectPlay(Ljava/lang/String;)Z
    .locals 5

    .line 1
    const-string v0, "stationUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/UtilsKt;->c(Ljava/lang/String;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    invoke-static {v1, v0}, Lbi/v;->H0(ILjava/util/List;)Ljava/util/List;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const-string v3, "station"

    .line 30
    .line 31
    const-string v4, "me"

    .line 32
    .line 33
    filled-new-array {v3, v4}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const-string v1, "genre-stations"

    .line 49
    .line 50
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio3/RadioViewModel;->loadGenreStation(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    return v2

    .line 60
    :cond_1
    const/4 p0, 0x1

    .line 61
    return p0

    .line 62
    :cond_2
    :goto_0
    invoke-direct {p0, p1}, Lcom/apple/android/music/radio3/RadioViewModel;->getPersonalStationItem(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return v2
.end method
