.class public Lcom/apple/android/music/browse/TopChartViewModel;
.super Lcom/apple/android/music/common/StoreResponseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/common/StoreResponseViewModel<",
        "Lcom/apple/android/music/browse/q;",
        ">;"
    }
.end annotation


# instance fields
.field private chartGenreList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field private selectedChartGenre:Lcom/apple/android/music/model/Link;

.field private title:Ljava/lang/String;

.field private topChartsPageResponse:Lcom/apple/android/music/model/TopChartsPageResponse;

.field private url:Ljava/lang/String;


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

.method private static augmentPageResponse(Lcom/apple/android/music/model/PageModule;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p0, :cond_2

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lcom/apple/android/music/model/PageModule;

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getLinks()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_0

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_0

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-interface {p0, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 72
    .line 73
    .line 74
    :cond_2
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/browse/TopChartViewModel;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/browse/TopChartViewModel;->lambda$prepareStoreData$0(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic c(Lcom/apple/android/music/browse/TopChartViewModel;)Lcom/apple/android/music/model/TopChartsPageResponse;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartViewModel;->topChartsPageResponse:Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 2
    .line 3
    return-object p0
.end method

.method public static bridge synthetic d(Lcom/apple/android/music/browse/TopChartViewModel;Lcom/apple/android/music/model/TopChartsPageResponse;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartViewModel;->topChartsPageResponse:Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 2
    .line 3
    return-void
.end method

.method public static bridge synthetic e(Lcom/apple/android/music/browse/TopChartViewModel;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/browse/TopChartViewModel;->setChartGenreList(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static bridge synthetic f(Lcom/apple/android/music/model/PageModule;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->augmentPageResponse(Lcom/apple/android/music/model/PageModule;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$prepareStoreData$0(Ljava/lang/Throwable;)V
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
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private setChartGenreList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartViewModel;->chartGenreList:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public getChartGenreList()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartViewModel;->chartGenreList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getSelectedChartGenre()Lcom/apple/android/music/model/Link;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartViewModel;->selectedChartGenre:Lcom/apple/android/music/model/Link;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartViewModel;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public init(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/browse/TopChartViewModel;->title:Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public invalidate()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/browse/TopChartViewModel;->topChartsPageResponse:Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 3
    .line 4
    return-void
.end method

.method public prepareStoreData()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/browse/TopChartViewModel;->topChartsPageResponse:Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/browse/q;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->getTitle()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object v3, p0, Lcom/apple/android/music/browse/TopChartViewModel;->topChartsPageResponse:Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 13
    .line 14
    invoke-direct {v0, v2, v3}, Lcom/apple/android/music/browse/q;-><init>(Ljava/lang/String;Lcom/apple/android/music/model/TopChartsPageResponse;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    new-instance v2, Lcom/apple/android/music/common/T0;

    .line 22
    .line 23
    sget-object v3, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 24
    .line 25
    invoke-direct {v2, v3, v0, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v2, Lcom/apple/android/music/common/T0;

    .line 37
    .line 38
    sget-object v3, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 39
    .line 40
    invoke-direct {v2, v3, v1, v1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    new-instance v0, Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v2, "with"

    .line 52
    .line 53
    const-string v3, "cityCharts"

    .line 54
    .line 55
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, Lcom/apple/android/music/browse/TopChartViewModel;->url:Ljava/lang/String;

    .line 59
    .line 60
    const-class v3, Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 61
    .line 62
    invoke-static {v2, v0, v1, v3}, Lkb/f;->a(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)LMh/m;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, Lcom/apple/android/music/browse/TopChartViewModel$a;

    .line 67
    .line 68
    invoke-direct {v1, p0}, Lcom/apple/android/music/browse/TopChartViewModel$a;-><init>(Lcom/apple/android/music/browse/TopChartViewModel;)V

    .line 69
    .line 70
    .line 71
    new-instance v2, LC2/d;

    .line 72
    .line 73
    invoke-direct {v2, p0}, LC2/d;-><init>(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getCompositeDisposable()LAh/a;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public setSelectedChartGenre(Lcom/apple/android/music/model/Link;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartViewModel;->selectedChartGenre:Lcom/apple/android/music/model/Link;

    .line 2
    .line 3
    return-void
.end method

.method public setUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartViewModel;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
