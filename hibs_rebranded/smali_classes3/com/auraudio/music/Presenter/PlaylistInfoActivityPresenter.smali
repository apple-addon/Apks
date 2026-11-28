.class public Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/M;


# instance fields
.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field private mListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation
.end field

.field mPlaylistModel:LH4/r;

.field private mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

.field mView:Lt5/M$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addProviderEventListener()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$3;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private getChangeListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 13
    .line 14
    return-object v0
.end method

.method private initMediaListInPlaylistInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-interface {v1, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getPlaylistItem(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->getChangeListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private removeChangeListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private removeProviderEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method


# virtual methods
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

.method public getView(Lt5/M$a;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->addProviderEventListener()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public onClickBatchModeButton()V
    .locals 7

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 10
    .line 11
    invoke-interface {v3}, Lt5/M$a;->e()Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    iget-object v4, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 16
    .line 17
    invoke-interface {v4}, Lt5/M$a;->g()Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    new-instance v5, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$1;

    .line 22
    .line 23
    invoke-direct {v5, p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;)V

    .line 24
    .line 25
    .line 26
    sget-object v6, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Playlist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 27
    .line 28
    invoke-virtual/range {v0 .. v6}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 32
    .line 33
    invoke-interface {v0}, Lt5/M$a;->updateUI()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 37
    .line 38
    const/16 v1, 0x8

    .line 39
    .line 40
    invoke-interface {v0, v1}, Lt5/M$a;->i(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onClickChangeShowButton()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    const-string v1, "On Click Change Show Button."

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-static {p1, v0, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onClickPlayAllButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickPlayRandomButton()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->nextPlayMode()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->removeChangeListener()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->removeProviderEventListener()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/M$a;->b(I)V

    :cond_0
    return-void
.end method

.method public onEvent(LH4/h;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    invoke-virtual {p1}, LH4/h;->d()I

    move-result v0

    const/16 v1, 0x1b

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LH4/r;

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 4
    iget-object p1, p1, LH4/r;->b:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->initMediaListInPlaylistInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->updateDatas()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->PlayListAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 9
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object p1

    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    iget-object p1, p1, LH4/r;->b:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->initMediaListInPlaylistInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->updateDatas()V

    :cond_1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p3}, Lcom/auraudio/music/tools/BatchModeTool;->toggleBatchSelec(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    const-string p2, "2#1@[02]"

    .line 30
    .line 31
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->setPlaylistName(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_1

    .line 42
    .line 43
    new-instance p2, Landroid/content/Intent;

    .line 44
    .line 45
    iget-object p3, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 46
    .line 47
    const-class p4, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 48
    .line 49
    invoke-direct {p2, p3, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    iget-object p3, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 53
    .line 54
    invoke-virtual {p3, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 59
    .line 60
    invoke-static {p2}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->isCloudAudio()Z

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    if-eqz p2, :cond_2

    .line 68
    .line 69
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-interface {p2, p1}, Lt5/M$a;->o(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    :goto_1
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->restoreModel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->saveModel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public restoreModel()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "PlaylistinfoActivity_mPlaylistModel"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getModel(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "PlaylistinfoActivity_mMediaList"

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getModel(Ljava/lang/String;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    instance-of v2, v0, LH4/r;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 26
    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    check-cast v0, LH4/r;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 32
    .line 33
    :cond_0
    instance-of v0, v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    check-cast v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 42
    .line 43
    iput-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->updateDatas()V

    .line 46
    .line 47
    .line 48
    :cond_1
    return-void
.end method

.method public saveModel()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "PlaylistinfoActivity_mPlaylistModel"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->saveModel(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "PlaylistinfoActivity_mMediaList"

    .line 17
    .line 18
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->saveModel(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public updateDatas()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 4
    .line 5
    iget-object v1, v1, LH4/r;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Lt5/M$a;->g2(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 17
    .line 18
    iget-object v1, v1, LH4/r;->a:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setSonglistSecondLevelPosition(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public updateUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mView:Lt5/M$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mPlaylistModel:LH4/r;

    .line 4
    .line 5
    iget-object v1, v1, LH4/r;->a:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/PlaylistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    invoke-interface {v0, v1, v2}, Lt5/M$a;->g2(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
