.class public Lcom/auraudio/music/Presenter/StyleFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/n0;


# instance fields
.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field private mIsFragmentHidden:Z

.field private mIsNeedUpdateUIWhenShow:Z

.field mList_PlaylistName:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field private mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

.field mView:Lt5/n0$a;


# direct methods
.method public constructor <init>()V
    .locals 1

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
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mIsFragmentHidden:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;

    .line 18
    .line 19
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/StyleFragmentPresenter;)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 23
    .line 24
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/StyleFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->getStyleNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StyleFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 13
    .line 14
    return-object v0
.end method

.method private getStyleNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const-string v2, ""

    .line 31
    .line 32
    :goto_1
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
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

.method private removeMediaListOnChangedListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method private showStyleInfoActivity(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const-class v2, Lcom/auraudio/music/Activity/StyleInfoActivity;

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, LH4/z;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->name()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-direct {v0, v1, p1}, LH4/z;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v1, LH4/h;

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    const/16 v3, 0x19

    .line 43
    .line 44
    invoke-direct {v1, v2, v3, v0}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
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


# virtual methods
.method public addScanFileListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->addScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getView(Lt5/n0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mView:Lt5/n0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->registerEventbus()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->addScanFileListener()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->updateDatas()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1, p1, p2, p3}, Lcom/auraudio/music/ui/widgets/PlayPositioningView;->k(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    const/16 v1, 0x15

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {p1, v0, p2, v1, v2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IIZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->removeScanFileListener()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mIsFragmentHidden:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->updateDatas()V

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_2

    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/LocalFragmentTool;->getInstance()Lcom/auraudio/music/tools/LocalFragmentTool;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mView:Lt5/n0$a;

    .line 9
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/LocalFragmentTool;->isFragmentNowShow(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mContext:Landroid/content/Context;

    .line 11
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 12
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/LocalFragmentTool;->getInstance()Lcom/auraudio/music/tools/LocalFragmentTool;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mView:Lt5/n0$a;

    .line 14
    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/LocalFragmentTool;->isFragmentNowShow(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mContext:Landroid/content/Context;

    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 18
    :cond_1
    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LH4/D;

    sget-object v1, LH4/D;->c:Ljava/lang/String;

    const/4 v2, -0x1

    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_2
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mIsFragmentHidden:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p3}, Lcom/auraudio/music/tools/BatchModeTool;->toggleBatchSelec(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-direct {p0, p3}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->showStyleInfoActivity(I)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    iget-object p3, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mView:Lt5/n0$a;

    .line 8
    .line 9
    invoke-interface {p3}, Lt5/n0$a;->d()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    new-instance p4, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$1;

    .line 14
    .line 15
    invoke-direct {p4, p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StyleFragmentPresenter;)V

    .line 16
    .line 17
    .line 18
    sget-object p5, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Style:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 19
    .line 20
    invoke-virtual {p1, p2, p3, p4, p5}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mView:Lt5/n0$a;

    .line 24
    .line 25
    invoke-interface {p1}, Lt5/n0$a;->updateUI()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public removeScanFileListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->removeScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->removeMediaListOnChangedListener()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllStyle()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->getStyleNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public updateUI()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mView:Lt5/n0$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lt5/n0$a;->u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
