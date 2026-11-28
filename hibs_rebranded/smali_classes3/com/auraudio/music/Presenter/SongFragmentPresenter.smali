.class public Lcom/auraudio/music/Presenter/SongFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/Y;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/SongFragmentPresenter$S_ontouchListener;
    }
.end annotation


# static fields
.field public static mComeFrom:I


# instance fields
.field itemsList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field mActivity:Landroid/app/Activity;

.field private mBatchModeTool:Lcom/auraudio/music/tools/BatchModeTool;

.field mContext:Landroid/content/Context;

.field mISongFragmentView:Lt5/Y$a;

.field private mIsFragmentHidden:Z

.field private mIsNeedUpdateUIWhenShow:Z

.field private mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field private mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/tools/BatchModeTool;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/music/tools/BatchModeTool;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mBatchModeTool:Lcom/auraudio/music/tools/BatchModeTool;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->itemsList:Ljava/util/List;

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mIsFragmentHidden:Z

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 23
    .line 24
    new-instance v0, Lcom/auraudio/music/Presenter/SongFragmentPresenter$1;

    .line 25
    .line 26
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/SongFragmentPresenter;)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 30
    .line 31
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/SongFragmentPresenter;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object v0
.end method

.method private playSongWhenOnItemClick(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/lang/String;

    .line 18
    .line 19
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_NAME:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 20
    .line 21
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 28
    .line 29
    invoke-static {v2, v1, v0}, Lcom/auraudio/music/tools/Util;->isPlaySameSongAction(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->playIndex(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)Z

    .line 44
    .line 45
    .line 46
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 47
    .line 48
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->moveToPlayView(Landroid/content/Context;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public addScanFileListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mBatchModeTool:Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    return-object v0
.end method

.method public getView(Lt5/Y$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mISongFragmentView:Lt5/Y$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->addScanFileListener()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->initSidebarTouchLetterChangedListener()V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public init(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->updateDatas()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public initFootViewControl(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public initSidebarTouchLetterChangedListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mISongFragmentView:Lt5/Y$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/V;->o0()Lcom/auraudio/music/sortlistview/SideBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/SongFragmentPresenter$S_ontouchListener;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter$S_ontouchListener;-><init>(Lcom/auraudio/music/Presenter/SongFragmentPresenter;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/sortlistview/SideBar;->setOnTouchingLetterChangedListener(Lcom/auraudio/music/sortlistview/SideBar$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public move(II)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->move(II)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method public onClickBackButton(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 0

    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->removeScanFileListener()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 5
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/16 v0, 0x15

    if-eq p1, v0, :cond_0

    return-void

    .line 6
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mIsFragmentHidden:Z

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 8
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->updateDatas()V

    :goto_0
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

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 3
    invoke-virtual {p1}, LH4/f;->a()I

    .line 4
    invoke-virtual {p0, v0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->init(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mIsFragmentHidden:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 19
    .line 20
    .line 21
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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->toggleCheckBox(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/tools/ViewHolderList;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/tools/ViewHolderList;->mCheckBox:Landroid/widget/CheckBox;

    .line 21
    .line 22
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mISongFragmentView:Lt5/Y$a;

    .line 23
    .line 24
    invoke-interface {p2, p1}, Lt5/Y$a;->r(Landroid/widget/CheckBox;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->playSongWhenOnItemClick(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)V

    .line 33
    .line 34
    .line 35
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

    return-void
.end method

.method public removeScanFileListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->removeScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public toggleCheckBox(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/tools/ViewHolderList;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/music/tools/ViewHolderList;->mCheckBox:Landroid/widget/CheckBox;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->removeBatchSelect(I)Z

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->addBatchSelect(I)Z

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mISongFragmentView:Lt5/Y$a;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lt5/Y$a;->H(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SongFragmentPresenter;->mISongFragmentView:Lt5/Y$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
