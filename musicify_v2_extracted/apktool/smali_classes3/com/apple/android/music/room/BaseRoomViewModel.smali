.class public abstract Lcom/apple/android/music/room/BaseRoomViewModel;
.super Lcom/apple/android/music/common/StoreResponseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/room/BaseRoomViewModel$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Lcom/apple/android/music/model/BaseResponse;",
        ">",
        "Lcom/apple/android/music/common/StoreResponseViewModel<",
        "Lcom/apple/android/music/common/w0;",
        ">;"
    }
.end annotation


# static fields
.field private static final BUNDLE_RECYCLER_LAYOUT:Ljava/lang/String;


# instance fields
.field private additionalRequests:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "TT;>;"
        }
    .end annotation
.end field

.field private cache:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public dataSource:Lcom/apple/android/music/common/w0;

.field protected isFromCache:Z

.field private isNextPageUrlInitialized:Z

.field private itemIds:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final mInstanceState:Landroid/os/Bundle;

.field private mIsHomogeneous:Z

.field private metrics:Lcom/apple/android/music/model/MetricsBase;

.field private nextPageUrl:Ljava/lang/String;

.field response:Lcom/apple/android/music/model/BaseResponse;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private results:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field private roomUrl:Ljava/lang/String;

.field private title:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/music/room/BaseRoomViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, ".BUNDLE_RECYCLER_LAYOUT"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/apple/android/music/room/BaseRoomViewModel;->BUNDLE_RECYCLER_LAYOUT:Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Landroid/os/Bundle;

    .line 5
    .line 6
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mInstanceState:Landroid/os/Bundle;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->isFromCache:Z

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mIsHomogeneous:Z

    .line 16
    .line 17
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->additionalRequests:Ljava/util/Map;

    .line 23
    .line 24
    iput-boolean p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->isNextPageUrlInitialized:Z

    .line 25
    .line 26
    return-void
.end method

.method private areContentsHomogeneous(Lcom/apple/android/music/common/w0;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    move v1, v0

    .line 7
    move v2, v1

    .line 8
    :goto_0
    if-ge v1, p0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eq v2, v3, :cond_1

    .line 26
    .line 27
    return v0

    .line 28
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 p0, 0x1

    .line 32
    return p0
.end method

.method public static synthetic b(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->lambda$loadRoomData$0(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/util/ArrayList;)Lcom/apple/android/music/common/w0;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->getPageSectionDataSource(Ljava/util/List;)Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final canLaunchFragment(Landroid/os/Bundle;)Z
    .locals 2

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->extractUrlFromBundle(Landroid/os/Bundle;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->extractItemIds(Landroid/os/Bundle;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    invoke-static {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->extractCache(Landroid/os/Bundle;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    if-eqz p0, :cond_2

    .line 27
    .line 28
    return v1

    .line 29
    :cond_2
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/room/BaseRoomViewModel;Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->onResponse(Lcom/apple/android/music/model/BaseResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/room/BaseRoomViewModel;Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->setResponse(Lcom/apple/android/music/model/BaseResponse;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static extractCache(Landroid/os/Bundle;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Bundle;",
            ")",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "cachedLockupResults"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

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

.method private static extractItemIds(Landroid/os/Bundle;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Bundle;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "arrayListOfIds"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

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

.method private static extractUrlFromBundle(Landroid/os/Bundle;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "url"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->processRoomUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->setResults(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic g(Lcom/apple/android/music/room/BaseRoomViewModel;Lcom/apple/android/music/common/w0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->showPage(Lcom/apple/android/music/common/w0;Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method private getAllAdditionalRequests()Ljava/util/Collection;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->additionalRequests:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private getPageSectionDataSource(Ljava/util/List;)Lcom/apple/android/music/common/w0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)",
            "Lcom/apple/android/music/common/w0;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/room/BaseRoomViewModel$c;

    .line 2
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel$c;->c:Ljava/util/List;

    return-object p0
.end method

.method private getResponse()Lcom/apple/android/music/model/BaseResponse;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->response:Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method private getResults()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->results:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method private synthetic lambda$loadRoomData$0(Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomData(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v0, v1, v2, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method private loadRoomData(Ljava/lang/String;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getResponse()Lcom/apple/android/music/model/BaseResponse;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->showLoader(Z)V

    .line 3
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 5
    invoke-virtual {p1}, Landroid/net/Uri;->getQueryParameterNames()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 6
    invoke-virtual {p1, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 7
    :cond_0
    new-instance v1, Landroid/net/Uri$Builder;

    invoke-direct {v1}, Landroid/net/Uri$Builder;-><init>()V

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v1

    invoke-virtual {p1}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v1

    invoke-virtual {p1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/net/Uri$Builder;->path(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object p1

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getCompositeDisposable()LAh/a;

    move-result-object v1

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v2, 0x0

    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getResponseType()Ljava/lang/Class;

    move-result-object v3

    invoke-static {p1, v0, v2, v3}, Lkb/f;->a(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)LMh/m;

    move-result-object p1

    new-instance v0, Lcom/apple/android/music/room/BaseRoomViewModel$a;

    invoke-direct {v0, p0}, Lcom/apple/android/music/room/BaseRoomViewModel$a;-><init>(Lcom/apple/android/music/room/BaseRoomViewModel;)V

    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 9
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 10
    new-instance v3, LJ4/o3;

    const/4 v4, 0x3

    invoke-direct {v3, p0, v4}, LJ4/o3;-><init>(Ljava/lang/Object;I)V

    .line 11
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 12
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    move-result-object p0

    .line 13
    invoke-virtual {p1, v0, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    move-result-object p0

    invoke-virtual {v1, p0}, LAh/a;->c(LAh/b;)Z

    return-void

    .line 14
    :cond_1
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->onResponse(Lcom/apple/android/music/model/BaseResponse;)V

    return-void
.end method

.method private loadRoomData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x1

    .line 15
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->showLoader(Z)V

    .line 16
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->getPageSectionDataSource(Ljava/util/List;)Lcom/apple/android/music/common/w0;

    move-result-object p1

    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->showPage(Lcom/apple/android/music/common/w0;Z)V

    return-void
.end method

.method private loadRoomDataByIds(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getResults()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-direct {p0, v1}, Lcom/apple/android/music/room/BaseRoomViewModel;->showLoader(Z)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, Lkb/l;->b(Ljava/util/Collection;)LMh/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getCompositeDisposable()LAh/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    new-instance v2, Lcom/apple/android/music/room/BaseRoomViewModel$b;

    .line 20
    .line 21
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel$b;-><init>(Lcom/apple/android/music/room/BaseRoomViewModel;Ljava/util/List;)V

    .line 22
    .line 23
    .line 24
    new-instance p0, Lcom/apple/android/music/common/D0;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {v0, v2, p0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v1, p0}, LAh/a;->c(LAh/b;)Z

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getPageSectionDataSource(Ljava/util/List;)Lcom/apple/android/music/common/w0;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/room/BaseRoomViewModel;->showPage(Lcom/apple/android/music/common/w0;Z)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method private onResponse(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->onResponseLoaded(Lcom/apple/android/music/model/BaseResponse;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->getPageSectionDataSource(Lcom/apple/android/music/model/BaseResponse;)Lcom/apple/android/music/common/w0;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->getContentIds()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->itemIds:Ljava/util/List;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 36
    .line 37
    if-eqz p1, :cond_0

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->itemIds:Ljava/util/List;

    .line 44
    .line 45
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-ne p1, v0, :cond_0

    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 52
    .line 53
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomData(Ljava/util/List;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->itemIds:Ljava/util/List;

    .line 58
    .line 59
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomDataByIds(Ljava/util/List;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 64
    .line 65
    if-eqz v0, :cond_2

    .line 66
    .line 67
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomData(Ljava/util/List;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_2
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/room/BaseRoomViewModel;->showPage(Lcom/apple/android/music/common/w0;Z)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    invoke-direct {p0, p1, v1}, Lcom/apple/android/music/room/BaseRoomViewModel;->showPage(Lcom/apple/android/music/common/w0;Z)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private static processRoomUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    return-object p0
.end method

.method private setResponse(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->response:Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    return-void
.end method

.method private setResults(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->results:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method private showLoader(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {p1, v0, v1, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private showPage(Lcom/apple/android/music/common/w0;Z)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->isFromCache:Z

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->areContentsHomogeneous(Lcom/apple/android/music/common/w0;)Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iput-boolean p2, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mIsHomogeneous:Z

    .line 10
    .line 11
    invoke-direct {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getAllAdditionalRequests()Ljava/util/Collection;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/music/model/BaseResponse;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->updateDataSourceWithNextPageData(Lcom/apple/android/music/model/BaseResponse;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->notifyPageChanged(Lcom/apple/android/music/common/w0;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public extractFromBundle(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const-string v0, "url"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->processRoomUrl(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getRoomUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->setRoomUrl(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const-string v0, "titleOfPage"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->title:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->extractCache(Landroid/os/Bundle;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 35
    .line 36
    invoke-static {p1}, Lcom/apple/android/music/room/BaseRoomViewModel;->extractItemIds(Landroid/os/Bundle;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->itemIds:Ljava/util/List;

    .line 41
    .line 42
    :cond_1
    return-void
.end method

.method public getContentId(Landroid/os/Bundle;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "adamId"

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public getContentType()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->isHomogeneous()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->dataSource:Lcom/apple/android/music/common/w0;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    return p0

    .line 37
    :cond_0
    return v1
.end method

.method public getMetricsBase()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->metrics:Lcom/apple/android/music/model/MetricsBase;

    .line 2
    .line 3
    return-object p0
.end method

.method public getNextPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->nextPageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public abstract getPageSectionDataSource(Lcom/apple/android/music/model/BaseResponse;)Lcom/apple/android/music/common/w0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lcom/apple/android/music/common/w0;"
        }
    .end annotation
.end method

.method public getResources()Landroid/content/res/Resources;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/common/StoreResponseViewModel;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public abstract getResponseType()Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end method

.method public getRoomUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->roomUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getString(I)Ljava/lang/String;
    .locals 0

    .line 2
    invoke-static {}, Lcom/apple/android/music/common/StoreResponseViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public varargs getString(I[Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/android/music/common/StoreResponseViewModel;->getContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public invalidate()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->response:Lcom/apple/android/music/model/BaseResponse;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->results:Ljava/util/List;

    .line 5
    .line 6
    return-void
.end method

.method public isHomogeneous()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mIsHomogeneous:Z

    .line 2
    .line 3
    return p0
.end method

.method public isNextPageUrlInitialized()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->isNextPageUrlInitialized:Z

    .line 2
    .line 3
    return p0
.end method

.method public isShouldShowAsTracklist()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->response:Lcom/apple/android/music/model/BaseResponse;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/model/rooms/RoomResponse;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/rooms/RoomResponse;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/model/rooms/RoomResponse;->shouldShowAsTracklist()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public notifyPageChanged(Lcom/apple/android/music/common/w0;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onResponseLoaded(Lcom/apple/android/music/model/BaseResponse;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/MetricsBaseResponse;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/model/MetricsBaseResponse;

    .line 6
    .line 7
    invoke-interface {p1}, Lcom/apple/android/music/model/MetricsBaseResponse;->getResponseMetricBase()Lcom/apple/android/music/model/MetricsBase;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->metrics:Lcom/apple/android/music/model/MetricsBase;

    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onRestoreInstaceState(Landroidx/recyclerview/widget/LinearLayoutManager;)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mInstanceState:Landroid/os/Bundle;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/room/BaseRoomViewModel;->BUNDLE_RECYCLER_LAYOUT:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mInstanceState:Landroid/os/Bundle;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->v0(Landroid/os/Parcelable;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mInstanceState:Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public onSaveInstanceState(Landroidx/recyclerview/widget/LinearLayoutManager;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->mInstanceState:Landroid/os/Bundle;

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/music/room/BaseRoomViewModel;->BUNDLE_RECYCLER_LAYOUT:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/recyclerview/widget/LinearLayoutManager;->w0()Landroid/os/Parcelable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p0, v0, p1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public onViewCreated()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->reload()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public reload()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getRoomUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/room/BaseRoomViewModel;->getRoomUrl()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomData(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->itemIds:Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->itemIds:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-ne v0, v1, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 42
    .line 43
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomData(Ljava/util/List;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->itemIds:Ljava/util/List;

    .line 48
    .line 49
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomDataByIds(Ljava/util/List;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->cache:Ljava/util/List;

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-direct {p0, v0}, Lcom/apple/android/music/room/BaseRoomViewModel;->loadRoomData(Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    return-void
.end method

.method public setNextPageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->nextPageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setNextPageUrlInitialized(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->isNextPageUrlInitialized:Z

    .line 2
    .line 3
    return-void
.end method

.method public setRoomUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->roomUrl:Ljava/lang/String;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->response:Lcom/apple/android/music/model/BaseResponse;

    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/room/BaseRoomViewModel;->roomUrl:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method

.method public abstract updateDataSourceWithNextPageData(Lcom/apple/android/music/model/BaseResponse;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation
.end method
