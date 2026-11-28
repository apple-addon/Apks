.class public abstract Lcom/apple/android/music/common/StoreResponseViewModel;
.super Lcom/apple/android/music/common/BaseViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/apple/android/music/common/BaseViewModel;"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "StoreResponseViewModel"


# instance fields
.field protected compositeDisposable:LAh/a;

.field protected mShowLoaderData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field protected mainDataMetricsPageUrl:Ljava/lang/String;

.field protected metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

.field private pageResponse:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field private socialJob:LNj/r0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/BaseViewModel;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->socialJob:LNj/r0;

    .line 3
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->init(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 0

    .line 4
    invoke-direct {p0, p2, p3, p4, p5}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    const/4 p2, 0x0

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->socialJob:LNj/r0;

    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->init(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/common/BaseViewModel;-><init>(Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/viewmodel/a;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/viewmodel/c;)V

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->socialJob:LNj/r0;

    .line 9
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/StoreResponseViewModel;->init(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V

    return-void
.end method

.method public static getContext()Landroid/content/Context;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private init(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->metricsPageRenderEvent:Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 2
    .line 3
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 4
    .line 5
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->pageResponse:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->mShowLoaderData:Landroidx/lifecycle/MutableLiveData;

    .line 16
    .line 17
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 18
    .line 19
    sget-object p1, LUj/q;->a:LOj/e;

    .line 20
    .line 21
    const-string v0, "dispatcher"

    .line 22
    .line 23
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Lcom/apple/android/music/common/StoreResponseViewModel$a;

    .line 31
    .line 32
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/StoreResponseViewModel$a;-><init>(Lcom/apple/android/music/common/StoreResponseViewModel;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0}, LP9/f;->b(LNj/G;Loi/l;)LNj/J0;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iput-object p1, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->socialJob:LNj/r0;

    .line 40
    .line 41
    return-void
.end method


# virtual methods
.method public forceReloadForSocialBadging()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->reload()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public getCompositeDisposable()LAh/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->compositeDisposable:LAh/a;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->compositeDisposable:LAh/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-boolean v0, v0, LAh/a;->b:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    :cond_0
    new-instance v0, LAh/a;

    .line 15
    .line 16
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->compositeDisposable:LAh/a;

    .line 20
    .line 21
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->compositeDisposable:LAh/a;

    .line 22
    .line 23
    return-object p0
.end method

.method public getMainDataMetricsPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->mainDataMetricsPageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPageResponse()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->pageResponse:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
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

.method public invalidate()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public observeOnShowLoaderData(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/C;",
            "Landroidx/lifecycle/K<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->mShowLoaderData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onCleared()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseViewModel;->onCleared()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->compositeDisposable:LAh/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LAh/a;->g()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->compositeDisposable:LAh/a;

    .line 12
    .line 13
    invoke-virtual {v0}, LAh/a;->d()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->socialJob:LNj/r0;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    const-string v1, "Stop listening to Social Onboarded events."

    .line 21
    .line 22
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Lcom/apple/android/music/common/StoreResponseViewModel;->socialJob:LNj/r0;

    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public prepareStoreData()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseViewModel;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 12
    .line 13
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public reload()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->prepareStoreData()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
