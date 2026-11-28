.class public Lcom/auraudio/music/Presenter/LocalFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/C;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;,
        Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;,
        Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "LocalFragmentPresenter"


# instance fields
.field lastSelectedPosition:I

.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field private mList_Fragments:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation
.end field

.field private mList_LocalAudioMenu:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mList_MenuIsNoSong:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field mLocalFragmentView:Lt5/C$a;

.field private mMainActivityInterface:Lt5/E;

.field private menuLocationList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private updateDatasRunnable:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->menuLocationList:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_LocalAudioMenu:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_MenuIsNoSong:Ljava/util/List;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->lastSelectedPosition:I

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasRunnable:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;

    .line 42
    .line 43
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->lambda$doUpdateDatas$0()V

    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_LocalAudioMenu:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->menuLocationList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->menuLocationList:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_MenuIsNoSong:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_MenuIsNoSong:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateFragmentListDatas()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->notifyFragmentHidden(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updataViewPageSelected(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Lt5/C$b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->doUpdateDatas(Lt5/C$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->ensurePosition(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;LH4/D;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->lambda$onEvent$1(LH4/D;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->lambda$onEvent$2()V

    return-void
.end method

.method private doUpdateDatas(Lt5/C$b;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/S1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/S1;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;

    .line 21
    .line 22
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Lt5/C$b;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/MenuListTool;->getLocalAudioMenuStringList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private ensurePosition(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_LocalAudioMenu:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_LocalAudioMenu:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    return v0

    .line 25
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 p1, -0x1

    .line 29
    return p1
.end method

.method private synthetic lambda$doUpdateDatas$0()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/C$a;->J()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$onEvent$1(LH4/D;)V
    .locals 1

    .line 1
    iget-object p1, p1, LH4/D;->a:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, LH4/D;->i:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 12
    .line 13
    invoke-interface {p1}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updataViewPageSelected(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private synthetic lambda$onEvent$2()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 10
    .line 11
    invoke-interface {v0}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updataViewPageSelected(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method private notifyFragmentHidden(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->lastSelectedPosition:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 12
    .line 13
    iget v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->lastSelectedPosition:I

    .line 14
    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-ge p1, v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method

.method private notifyIsShowAlbumFragment(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mMainActivityInterface:Lt5/E;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lt5/E;->LocalFragmentChange(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method private registerEventbus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private unregisterEventbus()V
    .locals 1

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method private updataViewPageSelected(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setLocalFragmentPosition(I)V

    .line 6
    .line 7
    .line 8
    iput p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->lastSelectedPosition:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Landroidx/fragment/app/Fragment;

    .line 17
    .line 18
    instance-of v0, p1, Lcom/auraudio/music/ui/fragment/S;

    .line 19
    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    instance-of v0, p1, Lcom/auraudio/music/ui/fragment/e0;

    .line 23
    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    instance-of p1, p1, Lcom/auraudio/music/ui/fragment/E0;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 p1, 0x0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 34
    :goto_1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->notifyIsShowAlbumFragment(Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private updateDatasAsync(Lt5/C$b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasRunnable:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;->updateDatasCallback:Lt5/C$b;

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasRunnable:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasRunnable:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;

    .line 27
    .line 28
    const-wide/16 v1, 0x12c

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private updateFragmentListDatas()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/tools/MenuListTool;->getInstance()Lcom/auraudio/music/tools/MenuListTool;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_LocalAudioMenu:Ljava/util/List;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->initNoSongFragmentClickListener()Landroid/view/View$OnClickListener;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/MenuListTool;->getFragmentList(Ljava/util/List;Landroid/view/View$OnClickListener;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 23
    .line 24
    invoke-interface {v1, v0}, Lt5/C$a;->updateFragmentDatas(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 32
    .line 33
    invoke-interface {v1}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setLocalFragmentPosition(I)V

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public getView(Lt5/C$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-interface {p1}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance p2, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;

    .line 12
    .line 13
    invoke-direct {p2, p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LocalAudioViewpagerListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 17
    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->registerEventbus()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 27
    .line 28
    invoke-interface {p2}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-virtual {p2}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    invoke-virtual {p1, p2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setLocalFragmentPosition(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public getmList_Fragments()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/fragment/app/Fragment;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public initMenuListener(Ljava/util/HashMap;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f13022d

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 23
    .line 24
    const-string v2, "Dropbox"

    .line 25
    .line 26
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const v1, 0x7f130203

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 54
    .line 55
    const-string v2, "DLNA"

    .line 56
    .line 57
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const/high16 v1, 0x7f130000

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 80
    .line 81
    if-eqz v0, :cond_2

    .line 82
    .line 83
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 84
    .line 85
    const-string v2, "Baidu"

    .line 86
    .line 87
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const v1, 0x7f130349

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 111
    .line 112
    if-eqz v0, :cond_3

    .line 113
    .line 114
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 115
    .line 116
    const-string v2, "Lan"

    .line 117
    .line 118
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 122
    .line 123
    .line 124
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    const v1, 0x7f130628

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 142
    .line 143
    if-eqz v0, :cond_5

    .line 144
    .line 145
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_4

    .line 150
    .line 151
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 152
    .line 153
    const-string v2, "ALl_NoSong"

    .line 154
    .line 155
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 159
    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_4
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 163
    .line 164
    const-string v2, "All"

    .line 165
    .line 166
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 170
    .line 171
    .line 172
    :cond_5
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    const v1, 0x7f130065

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 190
    .line 191
    if-eqz v0, :cond_7

    .line 192
    .line 193
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    if-eqz v1, :cond_6

    .line 198
    .line 199
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 200
    .line 201
    const-string v2, "Alblum_NoSong"

    .line 202
    .line 203
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 207
    .line 208
    .line 209
    goto :goto_1

    .line 210
    :cond_6
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 211
    .line 212
    const-string v2, "Album"

    .line 213
    .line 214
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 218
    .line 219
    .line 220
    :cond_7
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 221
    .line 222
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    const v1, 0x7f130692

    .line 227
    .line 228
    .line 229
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 238
    .line 239
    if-eqz v0, :cond_9

    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    if-eqz v1, :cond_8

    .line 246
    .line 247
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 248
    .line 249
    const-string v2, "Genre_NoSong"

    .line 250
    .line 251
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 255
    .line 256
    .line 257
    goto :goto_2

    .line 258
    :cond_8
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 259
    .line 260
    const-string v2, "Genre"

    .line 261
    .line 262
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 266
    .line 267
    .line 268
    :cond_9
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 269
    .line 270
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    const v1, 0x7f130091

    .line 275
    .line 276
    .line 277
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v0

    .line 285
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 286
    .line 287
    if-eqz v0, :cond_b

    .line 288
    .line 289
    invoke-virtual {v0}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    if-eqz v1, :cond_a

    .line 294
    .line 295
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 296
    .line 297
    const-string v2, "Artist_NoSong"

    .line 298
    .line 299
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 303
    .line 304
    .line 305
    goto :goto_3

    .line 306
    :cond_a
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 307
    .line 308
    const-string v2, "Artist"

    .line 309
    .line 310
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 314
    .line 315
    .line 316
    :cond_b
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 317
    .line 318
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    const v1, 0x7f1302d1

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 334
    .line 335
    if-eqz v0, :cond_c

    .line 336
    .line 337
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 338
    .line 339
    const-string v2, "Folder"

    .line 340
    .line 341
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 345
    .line 346
    .line 347
    :cond_c
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 348
    .line 349
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    const v1, 0x7f130633

    .line 354
    .line 355
    .line 356
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 365
    .line 366
    if-eqz v0, :cond_d

    .line 367
    .line 368
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 369
    .line 370
    const-string v2, "Playlist"

    .line 371
    .line 372
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 376
    .line 377
    .line 378
    :cond_d
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 379
    .line 380
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    const v1, 0x7f130553

    .line 385
    .line 386
    .line 387
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 392
    .line 393
    .line 394
    move-result-object v0

    .line 395
    check-cast v0, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 396
    .line 397
    if-eqz v0, :cond_e

    .line 398
    .line 399
    new-instance v1, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 400
    .line 401
    const-string v2, "PrivateCloud"

    .line 402
    .line 403
    invoke-direct {v1, p0, v2}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 407
    .line 408
    .line 409
    :cond_e
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 410
    .line 411
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    const v1, 0x7f130068

    .line 416
    .line 417
    .line 418
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object p1

    .line 426
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 427
    .line 428
    if-eqz p1, :cond_10

    .line 429
    .line 430
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 431
    .line 432
    .line 433
    move-result v0

    .line 434
    if-eqz v0, :cond_f

    .line 435
    .line 436
    new-instance v0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 437
    .line 438
    const-string v1, "AlbumArtist_NoSong"

    .line 439
    .line 440
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 444
    .line 445
    .line 446
    goto :goto_4

    .line 447
    :cond_f
    new-instance v0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;

    .line 448
    .line 449
    const-string v1, "AlbumArtist"

    .line 450
    .line 451
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$LvOnClickListener;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;Ljava/lang/String;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 455
    .line 456
    .line 457
    :cond_10
    :goto_4
    return-void
.end method

.method public initNoSongFragmentClickListener()Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget v0, p1, LH4/D;->b:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    const/16 v1, 0x16

    if-eq v0, v1, :cond_0

    const/16 v1, 0x20

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->i:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->l:Ljava/lang/String;

    .line 4
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->h:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    .line 6
    :cond_1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "onEvent() UpdateUIMessage update local menu list  !!!"

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 7
    new-instance v0, Lcom/auraudio/music/Presenter/R1;

    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/Presenter/R1;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;LH4/D;)V

    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasAsync(Lt5/C$b;)V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 13
    new-instance p1, Lcom/activeandroid/query/Select;

    invoke-direct {p1}, Lcom/activeandroid/query/Select;-><init>()V

    const-class v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    invoke-virtual {p1, v0}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    move-result-object p1

    invoke-virtual {p1}, Lcom/activeandroid/query/From;->executeSingle()Lcom/activeandroid/Model;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    if-nez p1, :cond_0

    .line 14
    new-instance p1, Lcom/auraudio/music/Presenter/Q1;

    invoke-direct {p1, p0}, Lcom/auraudio/music/Presenter/Q1;-><init>(Lcom/auraudio/music/Presenter/LocalFragmentPresenter;)V

    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasAsync(Lt5/C$b;)V

    :cond_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/ScanEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    iget v0, p1, Lcom/auraudio/music/smartplayer/event/ScanEvent;->mScanType:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    iget p1, p1, Lcom/auraudio/music/smartplayer/event/ScanEvent;->mComeFrom:I

    if-eqz p1, :cond_0

    return-void

    .line 9
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v0, "onEvent() ScanEvent update local menu list  !!!"

    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasAsync(Lt5/C$b;)V

    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 11
    invoke-virtual {p1}, Lw6/a;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    invoke-interface {p1}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    move-result v0

    invoke-interface {p1, v0}, Lt5/C$a;->updateSelectPosition(I)V

    :cond_0
    return-void
.end method

.method public onFragmentDestroyView()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->updateDatasRunnable:Lcom/auraudio/music/Presenter/LocalFragmentPresenter$UpdateDatasRunnable;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->isShowLodingDialog()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->getInstance()Lcom/auraudio/music/tools/ScanMusicDialogTool;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/auraudio/music/tools/ScanMusicDialogTool;->isScanDialogShowing()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 31
    .line 32
    invoke-interface {v0}, Lt5/C$a;->getViewPager()Landroidx/viewpager/widget/ViewPager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-nez p1, :cond_1

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1, v0}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setLocalFragmentPosition(I)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 50
    .line 51
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    return-void

    .line 58
    :cond_2
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 59
    .line 60
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-le v1, v0, :cond_3

    .line 65
    .line 66
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mList_Fragments:Ljava/util/List;

    .line 75
    .line 76
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, Landroidx/fragment/app/Fragment;

    .line 81
    .line 82
    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :catchall_0
    move-exception p1

    .line 87
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 88
    .line 89
    .line 90
    :cond_3
    :goto_0
    return-void
.end method

.method public setCurrentView(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f130628

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    const-string p1, "ALl_NoSong"

    .line 43
    .line 44
    goto/16 :goto_0

    .line 45
    .line 46
    :cond_0
    const-string p1, "All"

    .line 47
    .line 48
    goto/16 :goto_0

    .line 49
    .line 50
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 51
    .line 52
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const v1, 0x7f1302d1

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_2

    .line 68
    .line 69
    const-string p1, "Folder"

    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const v1, 0x7f130065

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 93
    .line 94
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 107
    .line 108
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_3

    .line 113
    .line 114
    const-string p1, "Alblum_NoSong"

    .line 115
    .line 116
    goto/16 :goto_0

    .line 117
    .line 118
    :cond_3
    const-string p1, "Album"

    .line 119
    .line 120
    goto/16 :goto_0

    .line 121
    .line 122
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 123
    .line 124
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const v1, 0x7f130091

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_6

    .line 140
    .line 141
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 142
    .line 143
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p2

    .line 151
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-eqz p1, :cond_5

    .line 162
    .line 163
    const-string p1, "Artist_NoSong"

    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_5
    const-string p1, "Artist"

    .line 167
    .line 168
    goto :goto_0

    .line 169
    :cond_6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 170
    .line 171
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    const v1, 0x7f130692

    .line 176
    .line 177
    .line 178
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_8

    .line 187
    .line 188
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 189
    .line 190
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 191
    .line 192
    .line 193
    move-result-object p2

    .line 194
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 203
    .line 204
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/MenuItemView;->getIsNoSong()Z

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    if-eqz p1, :cond_7

    .line 209
    .line 210
    const-string p1, "Genre_NoSong"

    .line 211
    .line 212
    goto :goto_0

    .line 213
    :cond_7
    const-string p1, "Genre"

    .line 214
    .line 215
    goto :goto_0

    .line 216
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 217
    .line 218
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    const v0, 0x7f130553

    .line 223
    .line 224
    .line 225
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-eqz p1, :cond_9

    .line 234
    .line 235
    const-string p1, "PrivateCloud"

    .line 236
    .line 237
    goto :goto_0

    .line 238
    :cond_9
    const/4 p1, 0x0

    .line 239
    :goto_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->ensurePosition(Ljava/lang/String;)I

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mLocalFragmentView:Lt5/C$a;

    .line 244
    .line 245
    invoke-interface {p2, p1}, Lt5/C$a;->L(I)V

    .line 246
    .line 247
    .line 248
    return-void
.end method

.method public setLeftViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f130628

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v2, 0x7f130692

    .line 19
    .line 20
    .line 21
    const v3, 0x7f130091

    .line 22
    .line 23
    .line 24
    const v4, 0x7f130065

    .line 25
    .line 26
    .line 27
    const v5, 0x7f1302d1

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    const/4 v7, 0x0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 49
    .line 50
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 54
    .line 55
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 68
    .line 69
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 70
    .line 71
    .line 72
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 73
    .line 74
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 87
    .line 88
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 106
    .line 107
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 108
    .line 109
    .line 110
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 125
    .line 126
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 127
    .line 128
    .line 129
    goto/16 :goto_0

    .line 130
    .line 131
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 132
    .line 133
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_1

    .line 146
    .line 147
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 148
    .line 149
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 162
    .line 163
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 164
    .line 165
    .line 166
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 167
    .line 168
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 181
    .line 182
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 183
    .line 184
    .line 185
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 186
    .line 187
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 200
    .line 201
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 202
    .line 203
    .line 204
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 205
    .line 206
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 219
    .line 220
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 221
    .line 222
    .line 223
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 224
    .line 225
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 238
    .line 239
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_0

    .line 243
    .line 244
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 245
    .line 246
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_2

    .line 259
    .line 260
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 261
    .line 262
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 275
    .line 276
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 277
    .line 278
    .line 279
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 280
    .line 281
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 294
    .line 295
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 296
    .line 297
    .line 298
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 299
    .line 300
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 301
    .line 302
    .line 303
    move-result-object p2

    .line 304
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object p2

    .line 312
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 313
    .line 314
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 315
    .line 316
    .line 317
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 318
    .line 319
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 320
    .line 321
    .line 322
    move-result-object p2

    .line 323
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p2

    .line 327
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object p2

    .line 331
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 332
    .line 333
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 334
    .line 335
    .line 336
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 337
    .line 338
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 339
    .line 340
    .line 341
    move-result-object p2

    .line 342
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object p2

    .line 346
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 351
    .line 352
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 353
    .line 354
    .line 355
    goto/16 :goto_0

    .line 356
    .line 357
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 358
    .line 359
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-eqz v0, :cond_3

    .line 372
    .line 373
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 374
    .line 375
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 376
    .line 377
    .line 378
    move-result-object p2

    .line 379
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object p2

    .line 383
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object p2

    .line 387
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 388
    .line 389
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 390
    .line 391
    .line 392
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 393
    .line 394
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 395
    .line 396
    .line 397
    move-result-object p2

    .line 398
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object p2

    .line 402
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object p2

    .line 406
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 407
    .line 408
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 409
    .line 410
    .line 411
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 412
    .line 413
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 414
    .line 415
    .line 416
    move-result-object p2

    .line 417
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object p2

    .line 421
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 426
    .line 427
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 428
    .line 429
    .line 430
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 431
    .line 432
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 433
    .line 434
    .line 435
    move-result-object p2

    .line 436
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object p2

    .line 440
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object p2

    .line 444
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 445
    .line 446
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 447
    .line 448
    .line 449
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 450
    .line 451
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 452
    .line 453
    .line 454
    move-result-object p2

    .line 455
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object p2

    .line 459
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object p1

    .line 463
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 464
    .line 465
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 466
    .line 467
    .line 468
    goto :goto_0

    .line 469
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 470
    .line 471
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result p2

    .line 483
    if-eqz p2, :cond_4

    .line 484
    .line 485
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 486
    .line 487
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 488
    .line 489
    .line 490
    move-result-object p2

    .line 491
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object p2

    .line 495
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object p2

    .line 499
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 500
    .line 501
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 502
    .line 503
    .line 504
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 505
    .line 506
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 507
    .line 508
    .line 509
    move-result-object p2

    .line 510
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object p2

    .line 514
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object p2

    .line 518
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 519
    .line 520
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 521
    .line 522
    .line 523
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 524
    .line 525
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 526
    .line 527
    .line 528
    move-result-object p2

    .line 529
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object p2

    .line 533
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object p2

    .line 537
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 538
    .line 539
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 540
    .line 541
    .line 542
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 543
    .line 544
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 545
    .line 546
    .line 547
    move-result-object p2

    .line 548
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object p2

    .line 552
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object p2

    .line 556
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 557
    .line 558
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 559
    .line 560
    .line 561
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 562
    .line 563
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 564
    .line 565
    .line 566
    move-result-object p2

    .line 567
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object p2

    .line 571
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 576
    .line 577
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 578
    .line 579
    .line 580
    :cond_4
    :goto_0
    return-void
.end method

.method public setMainActivityInterfance(Lt5/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mMainActivityInterface:Lt5/E;

    .line 2
    .line 3
    return-void
.end method

.method public setRightViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f130628

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const v2, 0x7f130692

    .line 19
    .line 20
    .line 21
    const v3, 0x7f130091

    .line 22
    .line 23
    .line 24
    const v4, 0x7f130065

    .line 25
    .line 26
    .line 27
    const v5, 0x7f1302d1

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    const/4 v7, 0x0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 49
    .line 50
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 54
    .line 55
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 68
    .line 69
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 70
    .line 71
    .line 72
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 73
    .line 74
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p2

    .line 86
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 87
    .line 88
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 89
    .line 90
    .line 91
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 106
    .line 107
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 108
    .line 109
    .line 110
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 111
    .line 112
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 113
    .line 114
    .line 115
    move-result-object p2

    .line 116
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 125
    .line 126
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 127
    .line 128
    .line 129
    goto/16 :goto_0

    .line 130
    .line 131
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 132
    .line 133
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_1

    .line 146
    .line 147
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 148
    .line 149
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object p2

    .line 153
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p2

    .line 161
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 162
    .line 163
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 164
    .line 165
    .line 166
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 167
    .line 168
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p2

    .line 176
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 181
    .line 182
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 183
    .line 184
    .line 185
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 186
    .line 187
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object p2

    .line 199
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 200
    .line 201
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 202
    .line 203
    .line 204
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 205
    .line 206
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p2

    .line 214
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object p2

    .line 218
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 219
    .line 220
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 221
    .line 222
    .line 223
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 224
    .line 225
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 226
    .line 227
    .line 228
    move-result-object p2

    .line 229
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 230
    .line 231
    .line 232
    move-result-object p2

    .line 233
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object p1

    .line 237
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 238
    .line 239
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_0

    .line 243
    .line 244
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 245
    .line 246
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_2

    .line 259
    .line 260
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 261
    .line 262
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 263
    .line 264
    .line 265
    move-result-object p2

    .line 266
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object p2

    .line 270
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object p2

    .line 274
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 275
    .line 276
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 277
    .line 278
    .line 279
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 280
    .line 281
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 282
    .line 283
    .line 284
    move-result-object p2

    .line 285
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object p2

    .line 293
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 294
    .line 295
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 296
    .line 297
    .line 298
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 299
    .line 300
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 301
    .line 302
    .line 303
    move-result-object p2

    .line 304
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object p2

    .line 312
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 313
    .line 314
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 315
    .line 316
    .line 317
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 318
    .line 319
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 320
    .line 321
    .line 322
    move-result-object p2

    .line 323
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p2

    .line 327
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object p2

    .line 331
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 332
    .line 333
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 334
    .line 335
    .line 336
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 337
    .line 338
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 339
    .line 340
    .line 341
    move-result-object p2

    .line 342
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object p2

    .line 346
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object p1

    .line 350
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 351
    .line 352
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 353
    .line 354
    .line 355
    goto/16 :goto_0

    .line 356
    .line 357
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 358
    .line 359
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-eqz v0, :cond_3

    .line 372
    .line 373
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 374
    .line 375
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 376
    .line 377
    .line 378
    move-result-object p2

    .line 379
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 380
    .line 381
    .line 382
    move-result-object p2

    .line 383
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 384
    .line 385
    .line 386
    move-result-object p2

    .line 387
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 388
    .line 389
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 390
    .line 391
    .line 392
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 393
    .line 394
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 395
    .line 396
    .line 397
    move-result-object p2

    .line 398
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object p2

    .line 402
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object p2

    .line 406
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 407
    .line 408
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 409
    .line 410
    .line 411
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 412
    .line 413
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 414
    .line 415
    .line 416
    move-result-object p2

    .line 417
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object p2

    .line 421
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 426
    .line 427
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 428
    .line 429
    .line 430
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 431
    .line 432
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 433
    .line 434
    .line 435
    move-result-object p2

    .line 436
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object p2

    .line 440
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object p2

    .line 444
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 445
    .line 446
    invoke-virtual {p2, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 447
    .line 448
    .line 449
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 450
    .line 451
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 452
    .line 453
    .line 454
    move-result-object p2

    .line 455
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object p2

    .line 459
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object p1

    .line 463
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 464
    .line 465
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 466
    .line 467
    .line 468
    goto :goto_0

    .line 469
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 470
    .line 471
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result p2

    .line 483
    if-eqz p2, :cond_4

    .line 484
    .line 485
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 486
    .line 487
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 488
    .line 489
    .line 490
    move-result-object p2

    .line 491
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object p2

    .line 495
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 496
    .line 497
    .line 498
    move-result-object p2

    .line 499
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 500
    .line 501
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 502
    .line 503
    .line 504
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 505
    .line 506
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 507
    .line 508
    .line 509
    move-result-object p2

    .line 510
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object p2

    .line 514
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object p2

    .line 518
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 519
    .line 520
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 521
    .line 522
    .line 523
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 524
    .line 525
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 526
    .line 527
    .line 528
    move-result-object p2

    .line 529
    invoke-virtual {p2, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 530
    .line 531
    .line 532
    move-result-object p2

    .line 533
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object p2

    .line 537
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 538
    .line 539
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 540
    .line 541
    .line 542
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 543
    .line 544
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 545
    .line 546
    .line 547
    move-result-object p2

    .line 548
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 549
    .line 550
    .line 551
    move-result-object p2

    .line 552
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object p2

    .line 556
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 557
    .line 558
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 559
    .line 560
    .line 561
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 562
    .line 563
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 564
    .line 565
    .line 566
    move-result-object p2

    .line 567
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object p2

    .line 571
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 576
    .line 577
    invoke-virtual {p1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 578
    .line 579
    .line 580
    :cond_4
    :goto_0
    return-void
.end method

.method public setViewGetFocus(Ljava/util/HashMap;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/ui/widgets/MenuItemView;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "AllSongPlaylistFragment"

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0x7f130692

    .line 8
    .line 9
    .line 10
    const v2, 0x7f130091

    .line 11
    .line 12
    .line 13
    const v3, 0x7f130065

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x1

    .line 17
    const v5, 0x7f1302d1

    .line 18
    .line 19
    .line 20
    const v6, 0x7f130628

    .line 21
    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    if-nez v0, :cond_7

    .line 25
    .line 26
    const-string v0, "ALl_NoSong"

    .line 27
    .line 28
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto/16 :goto_3

    .line 35
    .line 36
    :cond_0
    const-string v0, "ArtistPlaylistFragment"

    .line 37
    .line 38
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_6

    .line 43
    .line 44
    const-string v0, "Artist_NoSong"

    .line 45
    .line 46
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    goto/16 :goto_2

    .line 53
    .line 54
    :cond_1
    const-string v0, "StylePlaylistFragment"

    .line 55
    .line 56
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_5

    .line 61
    .line 62
    const-string v0, "Genre_NoSong"

    .line 63
    .line 64
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    goto/16 :goto_1

    .line 71
    .line 72
    :cond_2
    const-string v0, "AlbumPlaylistFragment"

    .line 73
    .line 74
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-nez v0, :cond_4

    .line 79
    .line 80
    const-string v0, "Alblum_NoSong"

    .line 81
    .line 82
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_3
    const-string v0, "FileFragment"

    .line 90
    .line 91
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p2

    .line 95
    if-eqz p2, :cond_8

    .line 96
    .line 97
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 98
    .line 99
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    invoke-virtual {p2, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 112
    .line 113
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 114
    .line 115
    .line 116
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 117
    .line 118
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 131
    .line 132
    invoke-virtual {p2, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 133
    .line 134
    .line 135
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 136
    .line 137
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p2

    .line 145
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 150
    .line 151
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 152
    .line 153
    .line 154
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 155
    .line 156
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 157
    .line 158
    .line 159
    move-result-object p2

    .line 160
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 169
    .line 170
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 171
    .line 172
    .line 173
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 174
    .line 175
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 176
    .line 177
    .line 178
    move-result-object p2

    .line 179
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 188
    .line 189
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 190
    .line 191
    .line 192
    goto/16 :goto_4

    .line 193
    .line 194
    :cond_4
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 195
    .line 196
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-virtual {p2, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p2

    .line 204
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 209
    .line 210
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 211
    .line 212
    .line 213
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 214
    .line 215
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 216
    .line 217
    .line 218
    move-result-object p2

    .line 219
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 228
    .line 229
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 230
    .line 231
    .line 232
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 233
    .line 234
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 235
    .line 236
    .line 237
    move-result-object p2

    .line 238
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object p2

    .line 242
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 247
    .line 248
    invoke-virtual {p2, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 249
    .line 250
    .line 251
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 252
    .line 253
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object p2

    .line 257
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object p2

    .line 265
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 266
    .line 267
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 268
    .line 269
    .line 270
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 271
    .line 272
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 273
    .line 274
    .line 275
    move-result-object p2

    .line 276
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    move-result-object p1

    .line 284
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 285
    .line 286
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 287
    .line 288
    .line 289
    goto/16 :goto_4

    .line 290
    .line 291
    :cond_5
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 292
    .line 293
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 294
    .line 295
    .line 296
    move-result-object p2

    .line 297
    invoke-virtual {p2, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object p2

    .line 301
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object p2

    .line 305
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 306
    .line 307
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 308
    .line 309
    .line 310
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 311
    .line 312
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 313
    .line 314
    .line 315
    move-result-object p2

    .line 316
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p2

    .line 320
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object p2

    .line 324
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 325
    .line 326
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 327
    .line 328
    .line 329
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 330
    .line 331
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 332
    .line 333
    .line 334
    move-result-object p2

    .line 335
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object p2

    .line 339
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object p2

    .line 343
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 344
    .line 345
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 346
    .line 347
    .line 348
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 349
    .line 350
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 351
    .line 352
    .line 353
    move-result-object p2

    .line 354
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object p2

    .line 358
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object p2

    .line 362
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 363
    .line 364
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 365
    .line 366
    .line 367
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 368
    .line 369
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 370
    .line 371
    .line 372
    move-result-object p2

    .line 373
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 374
    .line 375
    .line 376
    move-result-object p2

    .line 377
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object p1

    .line 381
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 382
    .line 383
    invoke-virtual {p1, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 384
    .line 385
    .line 386
    goto/16 :goto_4

    .line 387
    .line 388
    :cond_6
    :goto_2
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 389
    .line 390
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 391
    .line 392
    .line 393
    move-result-object p2

    .line 394
    invoke-virtual {p2, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p2

    .line 398
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 399
    .line 400
    .line 401
    move-result-object p2

    .line 402
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 403
    .line 404
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 405
    .line 406
    .line 407
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 408
    .line 409
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 410
    .line 411
    .line 412
    move-result-object p2

    .line 413
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 414
    .line 415
    .line 416
    move-result-object p2

    .line 417
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object p2

    .line 421
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 422
    .line 423
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 424
    .line 425
    .line 426
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 427
    .line 428
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 429
    .line 430
    .line 431
    move-result-object p2

    .line 432
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object p2

    .line 436
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object p2

    .line 440
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 441
    .line 442
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 443
    .line 444
    .line 445
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 446
    .line 447
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 448
    .line 449
    .line 450
    move-result-object p2

    .line 451
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 452
    .line 453
    .line 454
    move-result-object p2

    .line 455
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object p2

    .line 459
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 460
    .line 461
    invoke-virtual {p2, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 462
    .line 463
    .line 464
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 465
    .line 466
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 467
    .line 468
    .line 469
    move-result-object p2

    .line 470
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 471
    .line 472
    .line 473
    move-result-object p2

    .line 474
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    move-result-object p1

    .line 478
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 479
    .line 480
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 481
    .line 482
    .line 483
    goto :goto_4

    .line 484
    :cond_7
    :goto_3
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 485
    .line 486
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 487
    .line 488
    .line 489
    move-result-object p2

    .line 490
    invoke-virtual {p2, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    move-result-object p2

    .line 494
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object p2

    .line 498
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 499
    .line 500
    invoke-virtual {p2, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 501
    .line 502
    .line 503
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 504
    .line 505
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 506
    .line 507
    .line 508
    move-result-object p2

    .line 509
    invoke-virtual {p2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object p2

    .line 513
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object p2

    .line 517
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 518
    .line 519
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 520
    .line 521
    .line 522
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 523
    .line 524
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 525
    .line 526
    .line 527
    move-result-object p2

    .line 528
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object p2

    .line 532
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object p2

    .line 536
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 537
    .line 538
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 539
    .line 540
    .line 541
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 542
    .line 543
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 544
    .line 545
    .line 546
    move-result-object p2

    .line 547
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object p2

    .line 551
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object p2

    .line 555
    check-cast p2, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 556
    .line 557
    invoke-virtual {p2, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 558
    .line 559
    .line 560
    iget-object p2, p0, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->mContext:Landroid/content/Context;

    .line 561
    .line 562
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 563
    .line 564
    .line 565
    move-result-object p2

    .line 566
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object p2

    .line 570
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object p1

    .line 574
    check-cast p1, Lcom/auraudio/music/ui/widgets/MenuItemView;

    .line 575
    .line 576
    invoke-virtual {p1, v7}, Landroid/view/View;->setFocusable(Z)V

    .line 577
    .line 578
    .line 579
    :cond_8
    :goto_4
    return-void
.end method

.method public updateDatas()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/LocalFragmentPresenter;->doUpdateDatas(Lt5/C$b;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
