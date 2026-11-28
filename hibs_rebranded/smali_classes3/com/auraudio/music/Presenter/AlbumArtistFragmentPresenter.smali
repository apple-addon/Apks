.class public Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$S_ontouchListener;
    }
.end annotation


# static fields
.field public static DATASTATE_ARTIST_ALL:I = 0x15

.field public static DATASTATE_ARTIST_SINGLE:I = 0x18

.field private static mDataShowState:I = 0x0

.field static mSelectedAlbumInArtistPosition:I = -0x1

.field static mSelectedArtistPosition:I = -0x1


# instance fields
.field public DATASTATE_ARTIST_ALBUM:I

.field public DATASTATE_ARTIST_ALBUM_SINGLE:I

.field mActivity:Landroid/app/Activity;

.field mContext:Landroid/content/Context;

.field private mIsFragmentHidden:Z

.field private mIsNeedUpdateUIForRemoveFile:Z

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
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field private mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

.field mView:Lt5/i$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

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
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 10
    .line 11
    const/16 v0, 0x16

    .line 12
    .line 13
    iput v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->DATASTATE_ARTIST_ALBUM:I

    .line 14
    .line 15
    const/16 v0, 0x17

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->DATASTATE_ARTIST_ALBUM_SINGLE:I

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mIsFragmentHidden:Z

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getArtistNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private checkIsShowArtistSingle()Z
    .locals 2

    .line 1
    sget v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mDataShowState:I

    .line 2
    .line 3
    sget v1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->DATASTATE_ARTIST_SINGLE:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method private getArtistNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;",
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
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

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

.method private getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 13
    .line 14
    return-object v0
.end method

.method private openAlbumArtistInfoActivity(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const-class v2, Lcom/auraudio/music/Activity/AlbumArtistInfoActivity;

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mContext:Landroid/content/Context;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, LH4/a;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->name()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "noCoverUrl"

    .line 33
    .line 34
    invoke-direct {v0, v1, v2, p1}, LH4/a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance v1, LH4/h;

    .line 42
    .line 43
    const/16 v2, 0x30

    .line 44
    .line 45
    const/16 v3, 0x31

    .line 46
    .line 47
    invoke-direct {v1, v2, v3, v0}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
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

.method private removeMediaListOnChangedListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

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

.method public static setShowArtistALL()V
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->DATASTATE_ARTIST_ALL:I

    .line 2
    .line 3
    sput v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mDataShowState:I

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    sput v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mSelectedArtistPosition:I

    .line 7
    .line 8
    sput v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mSelectedAlbumInArtistPosition:I

    .line 9
    .line 10
    return-void
.end method

.method private setShowArtistSingle(I)V
    .locals 1

    .line 1
    sget v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->DATASTATE_ARTIST_SINGLE:I

    .line 2
    .line 3
    sput v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mDataShowState:I

    .line 4
    .line 5
    sput p1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mSelectedArtistPosition:I

    .line 6
    .line 7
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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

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

.method public getView(Lt5/i$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->updateDatas()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->initSidebarTouchLetterChangedListener()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->addScanFileListener()V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->registerEventbus()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public initSidebarTouchLetterChangedListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/V;->o0()Lcom/auraudio/music/sortlistview/SideBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$S_ontouchListener;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$S_ontouchListener;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/sortlistview/SideBar;->setOnTouchingLetterChangedListener(Lcom/auraudio/music/sortlistview/SideBar$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    const/16 v1, 0x18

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->removeScanFileListener()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->unregisterEventbus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    const/4 v1, 0x1

    if-eq p1, v0, :cond_0

    if-eq p1, v1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mIsFragmentHidden:Z

    if-eqz p1, :cond_1

    .line 3
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    .line 4
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->updateDatas()V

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

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->AlbumArtist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_2

    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/LocalFragmentTool;->getInstance()Lcom/auraudio/music/tools/LocalFragmentTool;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/LocalFragmentTool;->isFragmentNowShow(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mContext:Landroid/content/Context;

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 11
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 12
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/LocalFragmentTool;->getInstance()Lcom/auraudio/music/tools/LocalFragmentTool;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/LocalFragmentTool;->isFragmentNowShow(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mContext:Landroid/content/Context;

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 16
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
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mIsFragmentHidden:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->checkIsShowArtistSingle()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    if-nez p1, :cond_1

    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->updateDatas()V

    .line 19
    .line 20
    .line 21
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 36
    .line 37
    .line 38
    :cond_2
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
    invoke-direct {p0, p3}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->openAlbumArtistInfoActivity(I)V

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    iget-object p3, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 8
    .line 9
    invoke-interface {p3}, Lt5/i$a;->d()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p3

    .line 13
    new-instance p4, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;

    .line 14
    .line 15
    invoke-direct {p4, p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;)V

    .line 16
    .line 17
    .line 18
    sget-object p5, Lcom/auraudio/music/smartplayer/event/ComeFrom;->AlbumArtist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 19
    .line 20
    invoke-virtual {p1, p2, p3, p4, p5}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 24
    .line 25
    invoke-interface {p1}, Lt5/o;->updateUI()V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 29
    .line 30
    const/16 p2, 0x8

    .line 31
    .line 32
    invoke-interface {p1, p2}, Lt5/i$a;->i(I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public removeScanFileListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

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
    invoke-static {}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->setShowArtistALL()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->removeMediaListOnChangedListener()V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllAlbumArtist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getArtistNameList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mList_PlaylistName:Ljava/util/List;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
