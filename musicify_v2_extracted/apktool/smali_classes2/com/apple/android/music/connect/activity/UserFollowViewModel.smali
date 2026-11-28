.class public Lcom/apple/android/music/connect/activity/UserFollowViewModel;
.super Lcom/apple/android/music/common/StoreResponseViewModel;
.source "MusicApp"


# instance fields
.field private collectionItemViewsList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/connect/activity/UserFollowViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/connect/activity/UserFollowViewModel;->lambda$loadDataFromServer$0(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$loadDataFromServer$0(Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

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
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v1, v2, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public getCollectionItemViewsList()Ljava/util/List;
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
    iget-object p0, p0, Lcom/apple/android/music/connect/activity/UserFollowViewModel;->collectionItemViewsList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public loadDataFromServer()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/connect/activity/UserFollowViewModel;->getCollectionItemViewsList()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v2, Lcom/apple/android/music/common/T0;

    .line 13
    .line 14
    sget-object v3, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 15
    .line 16
    invoke-direct {v2, v3, v1, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getCompositeDisposable()LAh/a;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, Lkb/f;->a:Lcom/google/gson/Gson;

    .line 27
    .line 28
    new-instance v1, Lkb/b;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    new-instance v2, LMh/a;

    .line 34
    .line 35
    invoke-direct {v2, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 36
    .line 37
    .line 38
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v2, v1}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    new-instance v2, Lcom/apple/android/music/connect/activity/UserFollowViewModel$b;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, v2}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    new-instance v2, Lcom/apple/android/music/connect/activity/UserFollowViewModel$a;

    .line 56
    .line 57
    invoke-direct {v2, p0}, Lcom/apple/android/music/connect/activity/UserFollowViewModel$a;-><init>(Lcom/apple/android/music/connect/activity/UserFollowViewModel;)V

    .line 58
    .line 59
    .line 60
    new-instance v3, LI6/t;

    .line 61
    .line 62
    const/4 v4, 0x3

    .line 63
    invoke-direct {v3, p0, v4}, LI6/t;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2, v3}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {v0, p0}, LAh/a;->c(LAh/b;)Z

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v2, Lcom/apple/android/music/common/T0;

    .line 79
    .line 80
    sget-object v3, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/connect/activity/UserFollowViewModel;->getCollectionItemViewsList()Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    invoke-direct {v2, v3, p0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public setCollectionItemViewsList(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/UserFollowViewModel;->collectionItemViewsList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method
