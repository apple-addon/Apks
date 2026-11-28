.class public Lcom/apple/android/music/common/fragment/a;
.super Landroidx/fragment/app/o;
.source "MusicApp"

# interfaces
.implements Lt8/c;


# static fields
.field private static final TAG:Ljava/lang/String; = "a"


# instance fields
.field private compositeDisposable:LAh/a;

.field public errorPage:Landroid/view/View;

.field private loader:Lcom/apple/android/music/common/views/Loader;

.field public rootView:Landroid/view/ViewGroup;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d1(Lcom/apple/android/music/common/fragment/a;LP9/a;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/fragment/a;->lambda$onCreate$0(LP9/a;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private lambda$onCreate$0(LP9/a;)Lkotlin/Unit;
    .locals 1

    .line 1
    iget-object p1, p1, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/viewmodel/e;->SUBSCRIPTION_STATUS_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->reload()V

    .line 14
    .line 15
    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

.method private unregisterDownloadListenerIfNeeded()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->shouldListenToDownloadState()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->u(Lt8/c;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method


# virtual methods
.method public bindToUIAndSubscribeSingle(Lzh/m;LDh/e;LDh/e;)LAh/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/m;",
            "LDh/e;",
            "LDh/e<",
            "Ljava/lang/Throwable;",
            ">;)",
            "LAh/b;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0, p2, p3}, Lcom/apple/android/music/common/fragment/a;->bindToUIAndSubscribeSingle(Lzh/m;ZLDh/e;LDh/e;)LAh/b;

    move-result-object p0

    return-object p0
.end method

.method public bindToUIAndSubscribeSingle(Lzh/m;ZLDh/e;LDh/e;)LAh/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/m;",
            "Z",
            "LDh/e;",
            "LDh/e<",
            "Ljava/lang/Throwable;",
            ">;)",
            "LAh/b;"
        }
    .end annotation

    if-nez p2, :cond_0

    .line 2
    invoke-static {}, Lyh/a;->a()Lzh/l;

    move-result-object p2

    invoke-virtual {p1, p2}, Lzh/m;->i(Lzh/l;)LMh/m;

    move-result-object p1

    .line 3
    :cond_0
    invoke-virtual {p1, p3, p4}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    move-result-object p1

    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getCompositeDisposable()LAh/a;

    move-result-object p0

    if-eqz p0, :cond_1

    .line 5
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    :cond_1
    return-object p1
.end method

.method public canLoadContent()Z
    .locals 1

    .line 1
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast v0, Lmb/b;

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public e1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final finish()V
    .locals 0

    .line 1
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public getCompositeDisposable()LAh/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->compositeDisposable:LAh/a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-boolean v0, v0, LAh/a;->b:Z

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    :cond_1
    new-instance v0, LAh/a;

    .line 18
    .line 19
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->compositeDisposable:LAh/a;

    .line 23
    .line 24
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->compositeDisposable:LAh/a;

    .line 25
    .line 26
    return-object p0
.end method

.method public getIdForDownloadProgress()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public getLifeCycleEventToDispose()Landroidx/lifecycle/u$b;
    .locals 0

    .line 1
    sget-object p0, Landroidx/lifecycle/u$b;->CREATED:Landroidx/lifecycle/u$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLoader()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->loader:Lcom/apple/android/music/common/views/Loader;

    .line 2
    .line 3
    return-object p0
.end method

.method public handleError(Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public handleFamilyFlowErrors(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Loi/l;Loi/l;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Loi/l<",
            "Lcom/apple/android/music/common/viewmodel/a;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "Lcom/apple/android/music/common/viewmodel/a;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 2
    .line 3
    const-string v0, "viewModel"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "getViewLifecycleOwner(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, Lcom/apple/android/music/utils/g0;

    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/utils/g0;-><init>(Lcom/apple/android/music/common/fragment/a;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Loi/l;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    const/4 p0, 0x3

    .line 32
    const/4 p1, 0x0

    .line 33
    invoke-static {v0, p1, p1, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public initLoadContent()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 8
    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 12
    .line 13
    .line 14
    return v0
.end method

.method public initUI()V
    .locals 0

    .line 1
    return-void
.end method

.method public isFragmentFinishing()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isRemoving()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isDetached()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/o;->isAdded()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public final isTablet()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public loadData()V
    .locals 0

    .line 1
    return-void
.end method

.method public onBackPressed()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/4 v0, 0x3

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setVolumeControlStream(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    new-instance p1, LSb/p5;

    .line 15
    .line 16
    invoke-direct {p1, p0, v0}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/apple/android/music/utils/ExtensionsKt;->a:Lm1/o;

    .line 20
    .line 21
    invoke-static {p0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    new-instance v1, Lcom/apple/android/music/utils/i0;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-direct {v1, p1, v2}, Lcom/apple/android/music/utils/i0;-><init>(LSb/p5;Lkotlin/coroutines/Continuation;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p0, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->compositeDisposable:LAh/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-boolean v0, v0, LAh/a;->b:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->compositeDisposable:LAh/a;

    .line 11
    .line 12
    invoke-virtual {v0}, LAh/a;->dispose()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/a;->compositeDisposable:LAh/a;

    .line 16
    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;->unregisterDownloadListenerIfNeeded()V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/common/fragment/a;->loader:Lcom/apple/android/music/common/views/Loader;

    .line 25
    .line 26
    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroyView()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public onDownloadProgressChanged(F)V
    .locals 0

    .line 1
    return-void
.end method

.method public onDownloadServiceProgressAvailableEvent(Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/download/events/DownloadServiceProgressAvailableEvent;->a()LDh/b;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    :try_start_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-interface {p1, v0, p0}, LDh/b;->a(Ljava/io/Serializable;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    return-void
.end method

.method public onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of p1, p1, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    sget-object p1, Lt8/d;->SERVICE_DOWNLOAD_START:Lt8/d;

    .line 10
    .line 11
    if-eq p2, p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Lt8/d;->SERVICE_COMPLETE_ALL:Lt8/d;

    .line 14
    .line 15
    if-eq p2, p1, :cond_0

    .line 16
    .line 17
    sget-object p1, Lt8/d;->SERVICE_CANCEL_ALL:Lt8/d;

    .line 18
    .line 19
    if-ne p2, p1, :cond_1

    .line 20
    .line 21
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Landroid/app/Activity;->invalidateOptionsMenu()V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
.end method

.method public onResponseError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/model/ServerException;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p1, Lcom/apple/android/music/model/ServerException;

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/apple/android/music/model/ServerException;->getErrorCode()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/16 v0, 0x193

    .line 12
    .line 13
    if-eq p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    sget-object p0, Lcom/apple/android/music/utils/StoreListener;->a:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 20
    .line 21
    new-instance p0, Lcom/apple/android/music/utils/StoreListener$c;

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/apple/android/music/utils/StoreListener$c;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-static {p0}, Lcom/apple/android/music/utils/StoreListener;->c(Lcom/apple/android/music/utils/StoreListener$c;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/fragment/a;->handleError(Ljava/lang/Throwable;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage()V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->shouldListenToDownloadState()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p0}, Lcom/apple/android/music/download/controller/a;->q(Lt8/c;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onStop()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/common/fragment/a;->unregisterDownloadListenerIfNeeded()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p2, LAh/a;

    .line 5
    .line 6
    invoke-direct {p2}, LAh/a;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/a;->compositeDisposable:LAh/a;

    .line 10
    .line 11
    const p2, 0x7f0a040b

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Lcom/apple/android/music/common/views/Loader;

    .line 19
    .line 20
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/a;->loader:Lcom/apple/android/music/common/views/Loader;

    .line 21
    .line 22
    check-cast p1, Landroid/view/ViewGroup;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 25
    .line 26
    return-void
.end method

.method public refreshAdapter(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public reload()V
    .locals 0

    .line 1
    return-void
.end method

.method public removeErrorPage()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 15
    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public scrollToTop()V
    .locals 0

    .line 1
    return-void
.end method

.method public setActionBarButton(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public setActionBarSecondaryTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public shouldListenToDownloadState()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public shouldReceiveDownloadProgress()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public showCommonDialog(Lcom/apple/android/music/commerce/fragments/b$c;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v0, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public showLoader(Z)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/fragment/a;->showLoader(ZZ)V

    return-void
.end method

.method public showLoader(ZZ)V
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->getLoader()Lcom/apple/android/music/common/views/Loader;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    move-result p0

    if-nez p0, :cond_1

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {v0, p2}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    return-void

    .line 5
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    :cond_1
    return-void
.end method

.method public showNetworkErrorPage()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const-string v1, "NETWORK_ERROR_TAG"

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {v4}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sget-object v4, LW7/b;->c:LW7/b$c;

    .line 48
    .line 49
    invoke-static {v0, v4, v2, v1, v3}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v4, LW7/b;->b:LW7/b$b;

    .line 65
    .line 66
    invoke-static {v0, v4, v2, v1, v3}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sget-object v4, LW7/b;->a:LW7/b$a;

    .line 78
    .line 79
    invoke-static {v0, v4, v2, v1, v3}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 84
    .line 85
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 86
    .line 87
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 88
    .line 89
    const/4 v2, -0x1

    .line 90
    invoke-virtual {v0, v1, v2, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 96
    .line 97
    .line 98
    :cond_2
    return-void
.end method

.method public showResponseErrorPage()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    return-void
.end method

.method public showResponseErrorPage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 14
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    if-eqz v0, :cond_1

    .line 15
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lcom/apple/android/music/common/fragment/a$c;

    invoke-direct {v1, p1, p2, p3}, Lcom/apple/android/music/common/fragment/a$c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    new-instance p2, Lcom/apple/android/music/common/fragment/a$d;

    invoke-direct {p2, p0, p4}, Lcom/apple/android/music/common/fragment/a$d;-><init>(Lcom/apple/android/music/common/fragment/a;Loi/a;)V

    .line 20
    const-string p3, "RESPONSE_ERROR_TAG"

    invoke-static {v0, v1, p1, p3, p2}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 21
    iget-object p2, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    const/4 p3, -0x1

    invoke-virtual {p2, p1, p3, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 22
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_1
    :goto_0
    return-void
.end method

.method public showResponseErrorPage(Z)V
    .locals 4

    .line 2
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    if-nez v0, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->isShown()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    .line 4
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->removeErrorPage()V

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    const-string v1, "RESPONSE_ERROR_TAG"

    if-eqz v0, :cond_2

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v2, Lcom/apple/android/music/common/fragment/a$a;

    move-object v3, p0

    check-cast v3, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    invoke-direct {v2, v3}, Lcom/apple/android/music/common/fragment/a$a;-><init>(Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;)V

    .line 7
    sget-object v3, LW7/b;->e:LW7/b$e;

    invoke-static {v0, v3, p1, v1, v2}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    goto :goto_0

    .line 9
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v0

    new-instance v2, Lcom/apple/android/music/common/fragment/a$b;

    invoke-direct {v2, p0}, Lcom/apple/android/music/common/fragment/a$b;-><init>(Lcom/apple/android/music/common/fragment/a;)V

    .line 10
    sget-object v3, LW7/b;->d:LW7/b$d;

    invoke-static {v0, v3, p1, v1, v2}, LW7/b;->a(Landroid/content/Context;Lcom/apple/android/music/model/BaseCollectionItemView;ZLjava/lang/String;Landroid/view/View$OnClickListener;)Landroid/view/ViewGroup;

    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    .line 12
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    iget-object v0, p0, Lcom/apple/android/music/common/fragment/a;->errorPage:Landroid/view/View;

    const/4 v1, -0x1

    invoke-virtual {p1, v0, v1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 13
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/a;->rootView:Landroid/view/ViewGroup;

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    :cond_3
    :goto_1
    return-void
.end method

.method public uncheckCheckboxItemAtPosition(Ljava/lang/String;I)V
    .locals 0

    .line 1
    return-void
.end method
