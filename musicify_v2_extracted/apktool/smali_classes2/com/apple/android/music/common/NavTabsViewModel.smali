.class public final Lcom/apple/android/music/common/NavTabsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/NavTabsViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 ;2\u00020\u0001:\u0001<B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000e2\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\t0\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u0010R#\u0010\u0018\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\t0\u000c0\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR+\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\"\u0004\u0008$\u0010%R/\u0010-\u001a\u0004\u0018\u00010\'2\u0008\u0010\u001f\u001a\u0004\u0018\u00010\'8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008(\u0010!\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010,R\u001a\u00100\u001a\u0008\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u001d\u00102\u001a\u0008\u0012\u0004\u0012\u00020/0\u00178\u0006\u00a2\u0006\u000c\n\u0004\u00082\u0010\u0019\u001a\u0004\u00083\u0010\u001bR.\u00105\u001a\u0004\u0018\u00010\u00072\u0008\u00104\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00106\u001a\u0004\u00087\u00108\"\u0004\u00089\u0010:\u00a8\u0006="
    }
    d2 = {
        "Lcom/apple/android/music/common/NavTabsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "",
        "map",
        "Lcom/apple/android/music/common/y;",
        "parseBottomTab",
        "(Ljava/util/Map;)Lcom/apple/android/music/common/y;",
        "",
        "tabsList",
        "",
        "persistLastSeenBottomTabs",
        "(Ljava/util/List;)V",
        "getTabs",
        "()V",
        "getPreviousTopLevelNavDestinations",
        "()Ljava/util/List;",
        "destinations",
        "setPreviousTopLevelNavDestinations",
        "Landroidx/lifecycle/H;",
        "getBottomTabsLiveData",
        "Landroidx/lifecycle/H;",
        "getGetBottomTabsLiveData",
        "()Landroidx/lifecycle/H;",
        "previousTopLevelNavDestinations",
        "Ljava/util/List;",
        "Lcom/apple/android/music/common/z;",
        "<set-?>",
        "selectedTab$delegate",
        "Lz0/t0;",
        "getSelectedTab",
        "()Lcom/apple/android/music/common/z;",
        "setSelectedTab",
        "(Lcom/apple/android/music/common/z;)V",
        "selectedTab",
        "Lm1/A;",
        "topNavTabsCoordinates$delegate",
        "getTopNavTabsCoordinates",
        "()Lm1/A;",
        "setTopNavTabsCoordinates",
        "(Lm1/A;)V",
        "topNavTabsCoordinates",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "isLastSeenBottomTabRetrieved",
        "Landroidx/lifecycle/MutableLiveData;",
        "liveIsLastSeenBottomTabRetrieved",
        "getLiveIsLastSeenBottomTabRetrieved",
        "value",
        "lastSeenBottomTabIdentifier",
        "Ljava/lang/String;",
        "getLastSeenBottomTabIdentifier",
        "()Ljava/lang/String;",
        "setLastSeenBottomTabIdentifier",
        "(Ljava/lang/String;)V",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/common/NavTabsViewModel$b;

.field private static final DEFAULT_START_TAB:Lcom/apple/android/music/common/z;

.field private static final GET_BAG_TIMEOUT_MILLIS:J = 0xbb8L

.field private static final RETRIEVE_PREF_TIMEOUT_MILLIS:J = 0x64L

.field private static final TAG:Ljava/lang/String; = "NavTabsViewModel"


# instance fields
.field private final getBottomTabsLiveData:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/y;",
            ">;>;"
        }
    .end annotation
.end field

.field private final isLastSeenBottomTabRetrieved:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private lastSeenBottomTabIdentifier:Ljava/lang/String;

.field private final liveIsLastSeenBottomTabRetrieved:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private previousTopLevelNavDestinations:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/y;",
            ">;"
        }
    .end annotation
.end field

.field private final selectedTab$delegate:Lz0/t0;

.field private final topNavTabsCoordinates$delegate:Lz0/t0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/NavTabsViewModel$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/NavTabsViewModel;->Companion:Lcom/apple/android/music/common/NavTabsViewModel$b;

    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/common/NavTabsViewModel;->DEFAULT_START_TAB:Lcom/apple/android/music/common/z;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->getBottomTabsLiveData:Landroidx/lifecycle/H;

    .line 15
    .line 16
    sget-object v0, Lcom/apple/android/music/common/NavTabsViewModel;->DEFAULT_START_TAB:Lcom/apple/android/music/common/z;

    .line 17
    .line 18
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->selectedTab$delegate:Lz0/t0;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iput-object v1, p0, Lcom/apple/android/music/common/NavTabsViewModel;->topNavTabsCoordinates$delegate:Lz0/t0;

    .line 30
    .line 31
    new-instance v1, Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    invoke-direct {v1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, Lcom/apple/android/music/common/NavTabsViewModel;->isLastSeenBottomTabRetrieved:Landroidx/lifecycle/MutableLiveData;

    .line 37
    .line 38
    iput-object v1, p0, Lcom/apple/android/music/common/NavTabsViewModel;->liveIsLastSeenBottomTabRetrieved:Landroidx/lifecycle/H;

    .line 39
    .line 40
    new-instance v1, Lcom/apple/android/music/common/NavTabsViewModel$a;

    .line 41
    .line 42
    invoke-direct {v1, p0, p1, v0}, Lcom/apple/android/music/common/NavTabsViewModel$a;-><init>(Lcom/apple/android/music/common/NavTabsViewModel;Landroid/app/Application;Lkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v1}, LNj/g;->e(Loi/p;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic access$getDEFAULT_START_TAB$cp()Lcom/apple/android/music/common/z;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/NavTabsViewModel;->DEFAULT_START_TAB:Lcom/apple/android/music/common/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/NavTabsViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$parseBottomTab(Lcom/apple/android/music/common/NavTabsViewModel;Ljava/util/Map;)Lcom/apple/android/music/common/y;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/NavTabsViewModel;->parseBottomTab(Ljava/util/Map;)Lcom/apple/android/music/common/y;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$persistLastSeenBottomTabs(Lcom/apple/android/music/common/NavTabsViewModel;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/NavTabsViewModel;->persistLastSeenBottomTabs(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final parseBottomTab(Ljava/util/Map;)Lcom/apple/android/music/common/y;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/apple/android/music/common/y;"
        }
    .end annotation

    .line 1
    const-string p0, "id"

    .line 2
    .line 3
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/String;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_2

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/common/y;

    .line 13
    .line 14
    sget-object v2, Lcom/apple/android/music/common/z;->Companion:Lcom/apple/android/music/common/z$a;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/music/common/z;->a()Lhi/a;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    move-object v4, v3

    .line 38
    check-cast v4, Lcom/apple/android/music/common/z;

    .line 39
    .line 40
    invoke-virtual {v4}, Lcom/apple/android/music/common/z;->o()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-static {v4, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_0

    .line 49
    .line 50
    move-object v0, v3

    .line 51
    :cond_1
    check-cast v0, Lcom/apple/android/music/common/z;

    .line 52
    .line 53
    const-string p0, "url"

    .line 54
    .line 55
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/String;

    .line 60
    .line 61
    invoke-direct {v1, v0, p0}, Lcom/apple/android/music/common/y;-><init>(Lcom/apple/android/music/common/z;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    return-object v1

    .line 65
    :cond_2
    return-object v0
.end method

.method private final persistLastSeenBottomTabs(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/y;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/NavTabsViewModel$d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v2}, Lcom/apple/android/music/common/NavTabsViewModel$d;-><init>(Lcom/apple/android/music/common/NavTabsViewModel;Ljava/util/List;Lkotlin/coroutines/Continuation;)V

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
.method public final getGetBottomTabsLiveData()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/y;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->getBottomTabsLiveData:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLastSeenBottomTabIdentifier()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->lastSeenBottomTabIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->lastSeenBottomTabIdentifier:Ljava/lang/String;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method public final getLiveIsLastSeenBottomTabRetrieved()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->liveIsLastSeenBottomTabRetrieved:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviousTopLevelNavDestinations()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->previousTopLevelNavDestinations:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSelectedTab()Lcom/apple/android/music/common/z;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->selectedTab$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/z;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getTabs()V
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
    new-instance v2, Lcom/apple/android/music/common/NavTabsViewModel$c;

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/common/NavTabsViewModel$c;-><init>(Lcom/apple/android/music/common/NavTabsViewModel;Lkotlin/coroutines/Continuation;)V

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

.method public final getTopNavTabsCoordinates()Lm1/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->topNavTabsCoordinates$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm1/A;

    .line 8
    .line 9
    return-object p0
.end method

.method public final setLastSeenBottomTabIdentifier(Ljava/lang/String;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/NavTabsViewModel;->lastSeenBottomTabIdentifier:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->isLastSeenBottomTabRetrieved:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->isLastSeenBottomTabRetrieved:Landroidx/lifecycle/MutableLiveData;

    .line 27
    .line 28
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public final setPreviousTopLevelNavDestinations(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/y;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "destinations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/NavTabsViewModel;->previousTopLevelNavDestinations:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setSelectedTab(Lcom/apple/android/music/common/z;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->selectedTab$delegate:Lz0/t0;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTopNavTabsCoordinates(Lm1/A;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/NavTabsViewModel;->topNavTabsCoordinates$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
