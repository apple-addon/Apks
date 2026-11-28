.class public Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/o0;


# static fields
.field private static final STATE_ALBUMLIST:I = 0x2

.field private static final STATE_AUDIOLIST:I = 0x1


# instance fields
.field private mActivity:Landroid/app/Activity;

.field private mContext:Landroid/content/Context;

.field private mCurrentShowState:I

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

.field mOptions:LS7/c;

.field private mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

.field private mStyleInfoModel:LH4/z;

.field private mView:Lt5/o0$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/BasePresenter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)Lt5/o0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method private addProviderEventListener()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$5;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private openAlbumInfoActivity(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    move-object v6, p1

    .line 8
    check-cast v6, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 9
    .line 10
    if-nez v6, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    const-class v1, Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 18
    .line 19
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const/16 v1, 0x270f

    .line 25
    .line 26
    invoke-virtual {v0, p1, v1}, Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 34
    .line 35
    iget-object v3, p1, LH4/z;->a:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->artist()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->artist()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    :goto_0
    move-object v2, p1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    const v0, 0x7f130737

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    goto :goto_0

    .line 63
    :goto_1
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->coverUri()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    new-instance p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 68
    .line 69
    const/4 v4, 0x0

    .line 70
    move-object v0, p1

    .line 71
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    new-instance v1, LH4/h;

    .line 79
    .line 80
    const/4 v2, 0x2

    .line 81
    const/16 v3, 0x17

    .line 82
    .line 83
    invoke-direct {v1, v2, v3, p1}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    return-void
.end method

.method private removeMediaListOnChangeListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method private removeProviderEventListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private updateAlbumListInStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->removeMediaListOnChangeListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->albumList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    invoke-interface {v0, v1}, Lt5/o0$a;->Y0(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 30
    .line 31
    invoke-interface {v0, p1}, Lt5/o0$a;->h(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioCount()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-interface {p1, p2}, Lt5/o0$a;->x(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private updateAudioListInStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->removeMediaListOnChangeListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$1;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 25
    .line 26
    invoke-interface {v0, v1}, Lt5/o0$a;->M0(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 30
    .line 31
    invoke-interface {v0, p1}, Lt5/o0$a;->h(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioCount()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-interface {p1, p2}, Lt5/o0$a;->x(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public getAlbumImageLoaderOptions()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mOptions:LS7/c;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LS7/c$b;

    .line 6
    .line 7
    invoke-direct {v0}, LS7/c$b;-><init>()V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f08048f

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v1}, LS7/c$b;->U(I)LS7/c$b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v1}, LS7/c$b;->S(I)LS7/c$b;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1}, LS7/c$b;->y(Z)LS7/c$b;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget-object v1, LT7/d;->e:LT7/d;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LS7/c$b;->J(LT7/d;)LS7/c$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, LS7/c$b;->v(Landroid/graphics/Bitmap$Config;)LS7/c$b;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, LW7/e;

    .line 39
    .line 40
    invoke-direct {v1}, LW7/e;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, LS7/c$b;->G(LW7/a;)LS7/c$b;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Landroid/os/Handler;

    .line 48
    .line 49
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, LS7/c$b;->I(Landroid/os/Handler;)LS7/c$b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, LS7/c$b;->w()LS7/c;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mOptions:LS7/c;

    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mOptions:LS7/c;

    .line 63
    .line 64
    return-object v0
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

.method public getState()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    return v0
.end method

.method public getStyleInfo()Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 2
    .line 3
    iget-object v0, v0, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 4
    .line 5
    return-object v0
.end method

.method public getView(Lt5/o0$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getStyleAudioSortState(Landroid/content/Context;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->addProviderEventListener()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    .line 1
    const/16 v0, 0x270f

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    if-ne p2, p1, :cond_1

    .line 7
    .line 8
    if-eqz p3, :cond_1

    .line 9
    .line 10
    const-string p1, "DeleteAudioAction"

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-virtual {p3, p1, p2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 24
    .line 25
    const-string p2, "tag-s onActivityResult update StyleInfo"

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 31
    .line 32
    iget-object p1, p1, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->clearCache()V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getStyleAudioSortState(Landroid/content/Context;)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateDatas()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->onActivityResult(IILandroid/content/Intent;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 11

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    :goto_0
    move-object v10, v0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 v3, 0x2

    .line 11
    if-ne v1, v3, :cond_1

    .line 12
    .line 13
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->InnerAlbum_fromStyle:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v2, 0x0

    .line 17
    goto :goto_0

    .line 18
    :goto_1
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 21
    .line 22
    iget-object v5, v0, LH4/z;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    iget-object v4, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    iget-object v6, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 33
    .line 34
    invoke-interface {v0}, Lt5/o0$a;->e()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 39
    .line 40
    invoke-interface {v0}, Lt5/o0$a;->g()Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    new-instance v9, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$4;

    .line 45
    .line 46
    invoke-direct {v9, p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual/range {v3 .. v10}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 53
    .line 54
    invoke-interface {v0}, Lt5/o0$a;->updateUI()V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 58
    .line 59
    const/16 v1, 0x8

    .line 60
    .line 61
    invoke-interface {v0, v1}, Lt5/o0$a;->i(I)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void
.end method

.method public onClickChangeShowButton()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    iput v2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 13
    .line 14
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->setStyleAudioSortState(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateDatas()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    invoke-static {p1, v0, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getStyleInfo()Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getStyleInfo()Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getStyleInfo()Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    new-instance v1, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$3;

    .line 35
    .line 36
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->setChangedListener(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult$ChangedListener;)V

    .line 40
    .line 41
    .line 42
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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->removeProviderEventListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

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

    .line 16
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/o0$a;->b(I)V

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

    const/16 v1, 0x19

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LH4/z;

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {p1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getStyleAudioSortState(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateDatas()V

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

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 9
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 12
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f1301e8

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 13
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 14
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateDatas()V

    .line 15
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    new-instance v0, LH4/D;

    sget-object v1, LH4/D;->c:Ljava/lang/String;

    const/4 v2, -0x1

    invoke-direct {v0, v1, v2}, LH4/D;-><init>(Ljava/lang/String;I)V

    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    iget p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 20
    .line 21
    const/4 p2, 0x1

    .line 22
    if-ne p1, p2, :cond_2

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->getStyleInfo()Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 37
    .line 38
    const-string p2, "2#1@[04]"

    .line 39
    .line 40
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->setPlaylistName(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    new-instance p1, Landroid/content/Intent;

    .line 53
    .line 54
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 55
    .line 56
    const-class p3, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 57
    .line 58
    invoke-direct {p1, p2, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 68
    .line 69
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    const/4 p2, 0x2

    .line 74
    if-ne p1, p2, :cond_3

    .line 75
    .line 76
    invoke-direct {p0, p3}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->openAlbumInfoActivity(I)V

    .line 77
    .line 78
    .line 79
    :cond_3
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
    iget p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    const/4 p2, 0x1

    .line 4
    if-ne p1, p2, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 7
    .line 8
    iget-object p1, p1, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-lt p1, p3, :cond_0

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    iget-object p2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 25
    .line 26
    iget-object p2, p2, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 27
    .line 28
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateUI()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->restoreModel()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->removeMediaListOnChangeListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->saveModel()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public restoreModel()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getInstance()Lcom/auraudio/music/tools/SaveInstanceStateObj;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "StyleInfoActivity_mStyleInfoModel"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getModel(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, LH4/z;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    check-cast v0, LH4/z;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getStyleAudioSortState(Landroid/content/Context;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateDatas()V

    .line 32
    .line 33
    .line 34
    :cond_0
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
    const-string v1, "StyleInfoActivity_mStyleInfoModel"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->saveModel(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public updateDatas()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-ne v0, v3, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 9
    .line 10
    iget-object v4, v0, LH4/z;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, v0, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 13
    .line 14
    invoke-direct {p0, v4, v0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateAudioListInStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v4, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 22
    .line 23
    iget-object v4, v4, LH4/z;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v4, v2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setStyleSecondLevelPosition(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 32
    .line 33
    iget-object v4, v0, LH4/z;->a:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v0, v0, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 36
    .line 37
    invoke-direct {p0, v4, v0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateAlbumListInStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v4, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 45
    .line 46
    iget-object v4, v4, LH4/z;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, v4, v3}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setStyleSecondLevelPosition(Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mView:Lt5/o0$a;

    .line 52
    .line 53
    iget v4, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 54
    .line 55
    if-ne v4, v1, :cond_2

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    :cond_2
    invoke-interface {v0, v2}, Lt5/o0$a;->V(Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public updateUI()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mStyleInfoModel:LH4/z;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v1, p0, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->mCurrentShowState:I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v1, v0, LH4/z;->a:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v0, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 14
    .line 15
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateAudioListInStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v2, 0x2

    .line 20
    if-ne v1, v2, :cond_2

    .line 21
    .line 22
    iget-object v1, v0, LH4/z;->a:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v0, v0, LH4/z;->b:Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 25
    .line 26
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/Presenter/StyleInfoActivityPresenter;->updateAlbumListInStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-void
.end method
