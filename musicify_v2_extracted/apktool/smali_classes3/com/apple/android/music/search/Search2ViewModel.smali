.class public abstract Lcom/apple/android/music/search/Search2ViewModel;
.super Lcom/apple/android/music/common/StoreResponseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/Search2ViewModel$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/apple/android/music/common/StoreResponseViewModel<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0015\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\'\u0018\u0000 ]*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002:\u0001^B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\r\u0010\u0013\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0016\u0010\u0010J\r\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u000f\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010(\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\'\u0018\u00010&\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010+\u001a\u00020\u000e2\u0008\u0010*\u001a\u0004\u0018\u00010\'\u00a2\u0006\u0004\u0008+\u0010,J\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0002\u00a2\u0006\u0004\u0008.\u0010/R\"\u00100\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00080\u00101\u001a\u0004\u00080\u0010\u0019\"\u0004\u00082\u0010\u001bR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u00101R$\u00104\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00084\u00105\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010:R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010:R\"\u0010;\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008;\u00101\u001a\u0004\u0008<\u0010\u0019\"\u0004\u0008=\u0010\u001bR\u001a\u0010>\u001a\u0008\u0012\u0004\u0012\u00020\u000c0&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R$\u0010@\u001a\u0004\u0018\u00010\u000c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010:\u001a\u0004\u0008A\u0010B\"\u0004\u0008C\u0010\u0010R$\u0010D\u001a\u0004\u0018\u00010-8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010/\"\u0004\u0008G\u0010HR\"\u0010J\u001a\u00020I8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR \u0010P\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\'\u0018\u00010&8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010?R.\u0010R\u001a\u0004\u0018\u00010\u000c2\u0008\u0010Q\u001a\u0004\u0018\u00010\u000c8\u0006@DX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008R\u0010:\u001a\u0004\u0008S\u0010B\"\u0004\u0008T\u0010\u0010R.\u0010U\u001a\u0004\u0018\u00010\u000c2\u0008\u0010Q\u001a\u0004\u0018\u00010\u000c8\u0006@DX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008U\u0010:\u001a\u0004\u0008V\u0010B\"\u0004\u0008W\u0010\u0010R\"\u0010X\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008X\u00101\u001a\u0004\u0008X\u0010\u0019\"\u0004\u0008Y\u0010\u001bR\u0017\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u000c0Z8F\u00a2\u0006\u0006\u001a\u0004\u0008[\u0010\\\u00a8\u0006_"
    }
    d2 = {
        "Lcom/apple/android/music/search/Search2ViewModel;",
        "T",
        "Lcom/apple/android/music/common/StoreResponseViewModel;",
        "Lcom/apple/android/music/viewmodel/a;",
        "activityLevelAttributesReaderInterface",
        "playerLevelAttributesReaderInterface",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "Lcom/apple/android/music/viewmodel/c;",
        "notifyActivityOfChanges",
        "<init>",
        "(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V",
        "",
        "hintTerm",
        "",
        "changeIntoHintState",
        "(Ljava/lang/String;)V",
        "queryTerm",
        "changeIntoQueryState",
        "changeIntoInitialState",
        "()V",
        "currentQueryTerm",
        "setCurrentQueryTerm",
        "",
        "showDataEmpty",
        "()Z",
        "setShowDataEmpty",
        "(Z)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "sessionType",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "Landroidx/lifecycle/C;",
        "lifecycleOwner",
        "observeWithLifeCycleOwner",
        "(Landroidx/lifecycle/C;)V",
        "LJ9/a;",
        "getPlaylistSession",
        "()LJ9/a;",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getPidLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "item",
        "getPid",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "createSearchSession",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "isLoading",
        "Z",
        "setLoading",
        "LDa/a$a;",
        "searchType",
        "LDa/a$a;",
        "getSearchType",
        "()LDa/a$a;",
        "setSearchType",
        "(LDa/a$a;)V",
        "Ljava/lang/String;",
        "forceRequery",
        "getForceRequery",
        "setForceRequery",
        "currentQueryTermLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "lastSearchedTerm",
        "getLastSearchedTerm",
        "()Ljava/lang/String;",
        "setLastSearchedTerm",
        "searchSession",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;",
        "getSearchSession",
        "setSearchSession",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;)V",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;",
        "apiRepo",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;",
        "getApiRepo",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;",
        "setApiRepo",
        "(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V",
        "mediaPidLiveData",
        "value",
        "lastHintSearchTerm",
        "getLastHintSearchTerm",
        "setLastHintSearchTerm",
        "lastSocialProfiletSearchTerm",
        "getLastSocialProfiletSearchTerm",
        "setLastSocialProfiletSearchTerm",
        "isAddMusicMode",
        "setAddMusicMode",
        "Landroidx/lifecycle/H;",
        "getCurrentQueryTerm",
        "()Landroidx/lifecycle/H;",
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

.field public static final Companion:Lcom/apple/android/music/search/Search2ViewModel$a;

.field private static final TAG:Ljava/lang/String; = "Search2ViewModel"


# instance fields
.field private apiRepo:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

.field private final currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private forceRequery:Z

.field private hintTerm:Ljava/lang/String;

.field private isAddMusicMode:Z

.field private isLoading:Z

.field private lastHintSearchTerm:Ljava/lang/String;

.field private lastSearchedTerm:Ljava/lang/String;

.field private lastSocialProfiletSearchTerm:Ljava/lang/String;

.field private mediaPidLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field private queryTerm:Ljava/lang/String;

.field private searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

.field private searchType:LDa/a$a;

.field private showDataEmpty:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/search/Search2ViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/search/Search2ViewModel;->Companion:Lcom/apple/android/music/search/Search2ViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 1

    .line 1
    const-string v0, "activityLevelAttributesReaderInterface"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "playerLevelAttributesReaderInterface"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "notifyActivityOfChanges"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/StoreResponseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->apiRepo:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 26
    .line 27
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    const-string p2, ""

    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {p0}, Lcom/apple/android/music/search/Search2ViewModel;->createSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/search/Search2ViewModel;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/Search2ViewModel;Ljava/lang/Long;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/search/Search2ViewModel;->getPid$lambda$0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/Search2ViewModel;Ljava/lang/Long;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final createSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/Search2ViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->sessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x4

    .line 22
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$DefaultImpls;->createMediaApiSearchSession$default(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;LNj/G;LN6/g;ILjava/lang/Object;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/search/Search2ViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 27
    .line 28
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 29
    .line 30
    return-object p0
.end method

.method private static final getPid$lambda$0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/Search2ViewModel;Ljava/lang/Long;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setPersistentId(J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/search/Search2ViewModel;->getPidLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method


# virtual methods
.method public final changeIntoHintState(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->hintTerm:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->queryTerm:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public final changeIntoInitialState()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/search/Search2ViewModel;->queryTerm:Ljava/lang/String;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/search/Search2ViewModel;->hintTerm:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public final changeIntoQueryState(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->queryTerm:Ljava/lang/String;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->hintTerm:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public final getApiRepo()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->apiRepo:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentQueryTerm()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getForceRequery()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->forceRequery:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLastHintSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->lastHintSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLastSearchedTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->lastSearchedTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLastSocialProfiletSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->lastSocialProfiletSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPid(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    invoke-virtual {p1, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v1, v0

    .line 10
    :goto_0
    instance-of v2, v1, Lcom/apple/android/music/model/BaseContentItem;

    .line 11
    .line 12
    if-eqz v2, :cond_1

    .line 13
    .line 14
    move-object v0, v1

    .line 15
    check-cast v0, Lcom/apple/android/music/model/BaseContentItem;

    .line 16
    .line 17
    :cond_1
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    :cond_2
    if-eqz v0, :cond_3

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    :cond_3
    invoke-static {v0}, LF9/o;->n(Lcom/apple/android/music/model/BaseContentItem;)Lzh/m;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Lcom/apple/android/music/search/c;

    .line 32
    .line 33
    invoke-direct {v1, p1, p0}, Lcom/apple/android/music/search/c;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/search/Search2ViewModel;)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, LF9/o;->e()LDh/e;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {v0, v1, p1}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getCompositeDisposable()LAh/a;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final getPidLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search/Search2ViewModel;->mediaPidLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/search/Search2ViewModel;->mediaPidLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->mediaPidLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    return-object p0
.end method

.method public final getPlaylistSession()LJ9/a;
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

.method public final getSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSearchType()LDa/a$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->searchType:LDa/a$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public isAddMusicMode()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->isLoading:Z

    .line 2
    .line 3
    return p0
.end method

.method public observeWithLifeCycleOwner(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    const-string p0, "lifecycleOwner"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public abstract sessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
.end method

.method public setAddMusicMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->isAddMusicMode:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setApiRepo(Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->apiRepo:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 7
    .line 8
    return-void
.end method

.method public final setCurrentQueryTerm(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "currentQueryTerm"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->currentQueryTermLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setForceRequery(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->forceRequery:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setLastHintSearchTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->lastHintSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setLastSearchedTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->lastSearchedTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setLastSocialProfiletSearchTerm(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->lastSocialProfiletSearchTerm:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setLoading(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->isLoading:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchSession(Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->searchSession:Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    return-void
.end method

.method public final setSearchType(LDa/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->searchType:LDa/a$a;

    .line 2
    .line 3
    return-void
.end method

.method public final setShowDataEmpty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/search/Search2ViewModel;->showDataEmpty:Z

    .line 2
    .line 3
    return-void
.end method

.method public final showDataEmpty()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/search/Search2ViewModel;->showDataEmpty:Z

    .line 2
    .line 3
    return p0
.end method
