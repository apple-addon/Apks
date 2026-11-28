.class public final Lcom/apple/android/music/search2/RecentlySearchedViewModel;
.super Lcom/apple/android/music/search/Search2ViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/search/Search2ViewModel<",
        "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001$B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00110\u00100\u000f\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0014\u0010\u000eJ\u0017\u0010\u0017\u001a\u00020\u000c2\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0019\u0010\u000eJ\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\u001d\u0010\u000eR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00110\u00100\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Lcom/apple/android/music/search2/RecentlySearchedViewModel;",
        "Lcom/apple/android/music/search/Search2ViewModel;",
        "Lcom/apple/android/music/search/Search2PageResultsViewModel$d;",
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
        "registerRecentlySearchedSearchResultsListener",
        "()V",
        "Landroidx/lifecycle/H;",
        "Lcom/apple/android/music/common/T0;",
        "Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;",
        "getRecentlySearchedPageResponse",
        "()Landroidx/lifecycle/H;",
        "getRecentlySearchedItems",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "mediaEntity",
        "addToRecentlySearched",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "clearAllRecentlySearched",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "sessionType",
        "()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;",
        "onCleared",
        "Landroidx/lifecycle/MutableLiveData;",
        "recentlySearchedLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "LNj/r0;",
        "recentlySearchedJob",
        "LNj/r0;",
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


# instance fields
.field private recentlySearchedJob:LNj/r0;

.field private recentlySearchedLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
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
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/search/Search2ViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    .line 17
    .line 18
    .line 19
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 25
    .line 26
    invoke-direct {p0}, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->registerRecentlySearchedSearchResultsListener()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static final synthetic access$getRecentlySearchedLiveData$p(Lcom/apple/android/music/search2/RecentlySearchedViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getSearchSession(Lcom/apple/android/music/search2/RecentlySearchedViewModel;)Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final registerRecentlySearchedSearchResultsListener()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedJob:LNj/r0;

    .line 2
    .line 3
    const/4 v1, 0x0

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
    const/4 v2, 0x1

    .line 11
    if-ne v0, v2, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedJob:LNj/r0;

    .line 14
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
    new-instance v2, Lcom/apple/android/music/search2/RecentlySearchedViewModel$b;

    .line 25
    .line 26
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/search2/RecentlySearchedViewModel$b;-><init>(Lcom/apple/android/music/search2/RecentlySearchedViewModel;Lkotlin/coroutines/Continuation;)V

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x3

    .line 30
    invoke-static {v0, v1, v1, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedJob:LNj/r0;

    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public final addToRecentlySearched(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-interface {p0, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;->addRecentlySearched(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final clearAllRecentlySearched()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;->clearRecentlySearched()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final getRecentlySearchedItems()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2ViewModel;->getSearchSession()Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchSession;->getRecentlySearched()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final getRecentlySearchedPageResponse()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/search2/RecentlySearchedViewModel$a;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedJob:LNj/r0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, LNj/r0;->isActive()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/search2/RecentlySearchedViewModel;->recentlySearchedJob:LNj/r0;

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-interface {p0, v0}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public sessionType()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;->RECENTLY:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository$SearchSessionType;

    .line 2
    .line 3
    return-object p0
.end method
