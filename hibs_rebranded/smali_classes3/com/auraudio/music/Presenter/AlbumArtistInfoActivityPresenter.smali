.class public Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;
.super Lcom/auraudio/music/Presenter/BasePresenter;
.source "SourceFile"

# interfaces
.implements Lt5/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;,
        Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnIntro;
    }
.end annotation


# static fields
.field private static final STATE_ALBUMLIST:I = 0x2

.field private static final STATE_AUDIOLIST:I = 0x1


# instance fields
.field private isShowOptionDialog:Z

.field private mActivity:Landroid/app/Activity;

.field private mAlbumArtistInfoModel:LH4/a;

.field private mContext:Landroid/content/Context;

.field private mCurrentShowState:I

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

.field mOptions:LS7/c;

.field private mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

.field private mView:Lt5/j$a;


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
    iput v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->isShowOptionDialog:Z

    .line 9
    .line 10
    return-void
.end method

.method public static synthetic A(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$5(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic B(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$9(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic C(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$11(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic D(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$6(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic E(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$1(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic F(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$13(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic G(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$8(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic H(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$7(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic I(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$10(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic access$002(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateCover()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)Lt5/j$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateCoverWithAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method private addProviderEventListener()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$5;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private synthetic lambda$showOptionMenu$0(Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->isShowOptionDialog:Z

    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$1(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->insertNextPlayToWaitPlaySongList(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$10(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    check-cast p0, Landroid/app/Activity;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->shareToWifi(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private synthetic lambda$showOptionMenu$11(Ljava/lang/String;)V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, La5/a;->c()La5/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v0}, La5/a;->b(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Z

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    const v1, 0x7f130162

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateUI()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_0
    move-exception p1

    .line 36
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 49
    .line 50
    const v3, 0x7f130160

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    return-void
.end method

.method private synthetic lambda$showOptionMenu$12(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, La5/a;->c()La5/a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1, v0}, La5/a;->b(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    :try_start_1
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 25
    .line 26
    new-instance p3, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 27
    .line 28
    invoke-direct {p3, p2}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 29
    .line 30
    .line 31
    new-instance p2, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 32
    .line 33
    invoke-direct {p2}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object p1, p2, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p1, p3, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 39
    .line 40
    iput-object p1, p2, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {}, La5/a;->c()La5/a;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1, p2}, La5/a;->e(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 54
    .line 55
    const p3, 0x7f1305fd

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateUI()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catchall_1
    move-exception p1

    .line 70
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 74
    .line 75
    .line 76
    move-result-object p2

    .line 77
    new-instance p3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 83
    .line 84
    const v1, 0x7f1305fc

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    :goto_1
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$13(Ljava/util/List;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-interface {p0, p4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, LJ6/b;

    .line 6
    .line 7
    invoke-virtual {p0}, LJ6/b;->a()Ljava/lang/Runnable;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$2(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/e;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/Presenter/e;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$3(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils;->addToWaitPlaySongList(Landroid/content/Context;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$4(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/d;

    .line 2
    .line 3
    invoke-direct {v0, p2}, Lcom/auraudio/music/Presenter/d;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$5(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->addToPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$6(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    const/16 v0, 0x21

    .line 2
    .line 3
    invoke-static {v0, p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showSongInfo(ILandroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$7(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showDeletedAudio(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$8(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->checkAlbumInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$showOptionMenu$9(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->checkArtistInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private openAlbumInfoActivity(I)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    const-class v1, Lcom/auraudio/music/Activity/AlbumInfoActivity;

    .line 18
    .line 19
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const v0, 0x7f130737

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->artist()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->coverUri()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    new-instance p1, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    move-object v0, p1

    .line 58
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 62
    .line 63
    iget-object v0, v0, LH4/a;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/model/AlbumInfoModel2;->setAlbumArtist(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    new-instance v1, LH4/h;

    .line 73
    .line 74
    const/16 v2, 0x30

    .line 75
    .line 76
    const/16 v3, 0x17

    .line 77
    .line 78
    invoke-direct {v1, v2, v3, p1}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method private static provideDefaultCache()Lokhttp3/Cache;
    .locals 4

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const-string v2, "/okhttp-lastfm/"

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v0, 0x0

    .line 34
    return-object v0

    .line 35
    :cond_1
    :goto_0
    new-instance v1, Lokhttp3/Cache;

    .line 36
    .line 37
    const-wide/32 v2, 0xa00000

    .line 38
    .line 39
    .line 40
    invoke-direct {v1, v0, v2, v3}, Lokhttp3/Cache;-><init>(Ljava/io/File;J)V

    .line 41
    .line 42
    .line 43
    return-object v1
.end method

.method private removeMediaListOnChangeListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private updateAlbumListInArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->removeMediaListOnChangeListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->albumList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$3;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lt5/j$a;->h(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    invoke-interface {p1, v0}, Lt5/j$a;->G1(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioCount()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-interface {p1, p2}, Lt5/j$a;->x(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private updateAudioListInArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->removeMediaListOnChangeListener()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaListOnChangeListener:Lcom/auraudio/music/helpers/MediaListOnChangeListener;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 23
    .line 24
    invoke-interface {v0, p1}, Lt5/j$a;->h(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    invoke-interface {p1, v0}, Lt5/j$a;->N1(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 35
    .line 36
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioCount()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-interface {p1, p2}, Lt5/j$a;->x(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method private updateCover()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 6
    .line 7
    invoke-interface {v0}, Lt5/j$a;->m1()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 18
    .line 19
    invoke-interface {v0}, Lt5/j$a;->m1()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 41
    .line 42
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateCoverWithAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 47
    .line 48
    iget-object v0, v0, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    new-instance v1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$2;

    .line 55
    .line 56
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.method private updateCoverWithAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 6

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    :try_start_0
    new-instance v1, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 5
    .line 6
    invoke-direct {v1}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 10
    .line 11
    iget-object v2, v2, LH4/a;->a:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v2, v1, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {}, La5/a;->c()La5/a;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2, v1}, La5/a;->f(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    new-instance v2, Lcom/activeandroid/query/Select;

    .line 26
    .line 27
    invoke-direct {v2}, Lcom/activeandroid/query/Select;-><init>()V

    .line 28
    .line 29
    .line 30
    const-class v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Lcom/activeandroid/query/Select;->from(Ljava/lang/Class;)Lcom/activeandroid/query/From;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v3, "Path=?"

    .line 37
    .line 38
    new-array v4, v0, [Ljava/lang/Object;

    .line 39
    .line 40
    iget-object v1, v1, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    aput-object v1, v4, v5

    .line 44
    .line 45
    invoke-virtual {v2, v3, v4}, Lcom/activeandroid/query/From;->where(Ljava/lang/String;[Ljava/lang/Object;)Lcom/activeandroid/query/From;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1, v0}, Lcom/activeandroid/query/From;->limit(I)Lcom/activeandroid/query/From;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v1}, Lcom/activeandroid/query/From;->execute()Ljava/util/List;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_0

    .line 58
    .line 59
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_0

    .line 64
    .line 65
    new-instance v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 66
    .line 67
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 72
    .line 73
    invoke-direct {v2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 74
    .line 75
    .line 76
    move-object p1, v2

    .line 77
    goto :goto_0

    .line 78
    :catchall_0
    move-exception v1

    .line 79
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :cond_0
    :goto_0
    new-instance v1, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 83
    .line 84
    invoke-direct {v1, p1, v0}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Z)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 88
    .line 89
    invoke-interface {p1, v1}, Lt5/j$a;->y(Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 94
    .line 95
    invoke-interface {p1}, Lt5/j$a;->m1()V

    .line 96
    .line 97
    .line 98
    const-string p1, "ArtistInffoActivityP"

    .line 99
    .line 100
    const-string v0, "audioinfo is null, cannot load cover."

    .line 101
    .line 102
    invoke-static {p1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 103
    .line 104
    .line 105
    :goto_1
    return-void
.end method

.method public static synthetic v(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$4(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    return-void
.end method

.method public static synthetic w(Landroid/content/Context;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$3(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic x(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$12(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

.method public static synthetic y(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Landroid/content/DialogInterface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$0(Landroid/content/DialogInterface;)V

    return-void
.end method

.method public static synthetic z(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->lambda$showOptionMenu$2(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    return-void
.end method


# virtual methods
.method public addArtistCoverConfig(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->deleteArtistCoverConfig(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {}, La5/a;->c()La5/a;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1, v0}, La5/a;->e(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    const v0, 0x7f1305fd

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateUI()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    new-instance v0, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 54
    .line 55
    const v2, 0x7f1305fc

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :goto_0
    return-void
.end method

.method public deleteArtistCoverConfig(Ljava/lang/String;)V
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, La5/a;->c()La5/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v0}, La5/a;->b(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method public getAlbumImageLoaderOptions()LS7/c;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mOptions:LS7/c;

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
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mOptions:LS7/c;

    .line 61
    .line 62
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mOptions:LS7/c;

    .line 63
    .line 64
    return-object v0
.end method

.method public getCoverConfig(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, La5/a;->c()La5/a;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1, v0}, La5/a;->f(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p1, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->coverAudioPath:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    return-object p1

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    const-string p1, ""

    .line 26
    .line 27
    return-object p1
.end method

.method public getState()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    return v0
.end method

.method public getView(Lt5/j$a;Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {p2}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getArtistAudioSortState(Landroid/content/Context;)I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iput p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->addProviderEventListener()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public isServerCover(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->getCoverConfig(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    const-string v0, "http://"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    const-string v0, "https://"

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    :cond_0
    const/4 p1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    :goto_0
    return p1
.end method

.method public loadAvatar(Ljava/lang/String;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/datasource/thirdparty/deezer/DeezerService$Factory;->createDefaultOkHttpClient(Landroid/content/Context;)Lokhttp3/OkHttpClient$Builder;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    const-wide/16 v2, 0x1388

    .line 12
    .line 13
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 26
    .line 27
    invoke-direct {v1}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lcom/auraudio/music/datasource/thirdparty/deezer/DeezerService$Factory;->create(Lokhttp3/Call$Factory;)Lcom/auraudio/music/datasource/thirdparty/deezer/DeezerService;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0, p1}, Lcom/auraudio/music/datasource/thirdparty/deezer/DeezerService;->getArtistImage(Ljava/lang/String;)Lretrofit2/Call;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$6;

    .line 47
    .line 48
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$6;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$OnAvatar;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1, v0}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public loadIntro(Ljava/lang/String;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V
    .locals 4

    .line 1
    new-instance v0, Lokhttp3/OkHttpClient$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 7
    .line 8
    invoke-direct {v1}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->addNetworkInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$7;

    .line 16
    .line 17
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$7;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 25
    .line 26
    const-wide/16 v2, 0x1

    .line 27
    .line 28
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->provideDefaultCache()Lokhttp3/Cache;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->cache(Lokhttp3/Cache;)Lokhttp3/OkHttpClient$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, Lcom/google/gson/GsonBuilder;

    .line 49
    .line 50
    invoke-direct {v1}, Lcom/google/gson/GsonBuilder;-><init>()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Lcom/google/gson/GsonBuilder;->setLenient()Lcom/google/gson/GsonBuilder;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    new-instance v2, Lretrofit2/Retrofit$Builder;

    .line 62
    .line 63
    invoke-direct {v2}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v3, "https://ws.audioscrobbler.com/2.0/"

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-static {v1}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v2, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    new-instance v2, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$8;

    .line 81
    .line 82
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$8;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lokhttp3/OkHttpClient;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v2}, Lretrofit2/Retrofit$Builder;->callFactory(Lokhttp3/Call$Factory;)Lretrofit2/Retrofit$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    const-class v1, Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFMService;

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFMService;

    .line 100
    .line 101
    const-string v1, "zh"

    .line 102
    .line 103
    const/4 v2, 0x0

    .line 104
    invoke-interface {v0, p1, v1, v2}, Lcom/auraudio/music/datasource/thirdparty/lastfm/LastFMService;->artistInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    new-instance v0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$9;

    .line 109
    .line 110
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$9;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter$OnIntro;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p1, v0}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method

.method public moveToPlaySelection(IILcom/auraudio/music/smartplayer/utils/RecorderL$Move_To_Position_Type;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 24
    .line 25
    const-string p2, "tag-s onActivityResult update ArtistInfo"

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 31
    .line 32
    iget-object p1, p1, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->clearCache()V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 38
    .line 39
    invoke-static {p1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getArtistAudioSortState(Landroid/content/Context;)I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateDatas()V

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

.method public onClickBackButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickBatchModeButton()V
    .locals 11

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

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
    sget-object v0, Lcom/auraudio/music/smartplayer/event/ComeFrom;->InnerAlbum_fromAlbumArtist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 21
    .line 22
    iget-object v5, v0, LH4/a;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    iget-object v4, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 33
    .line 34
    invoke-interface {v0}, Lt5/j$a;->e()Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v7

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 39
    .line 40
    invoke-interface {v0}, Lt5/j$a;->g()Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    new-instance v9, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$4;

    .line 45
    .line 46
    invoke-direct {v9, p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual/range {v3 .. v10}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 53
    .line 54
    invoke-interface {v0}, Lt5/j$a;->updateUI()V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
.end method

.method public onClickChangeSortButton()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    iput v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    iput v2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 13
    .line 14
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 17
    .line 18
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->setArtistAudioSortState(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateDatas()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iget-object p1, p1, LH4/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, p2, p1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onClickPlayAllMusicButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 2
    .line 3
    iget-object v0, v0, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 10
    .line 11
    .line 12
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
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->removeProviderEventListener()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->removeMediaListOnChangeListener()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->unregisterEventbus()V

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/j$a;->b(I)V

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

    const/16 v1, 0x31

    if-eq v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p1}, LH4/h;->c()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LH4/a;

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {p1}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getArtistAudioSortState(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateDatas()V

    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        sticky = true
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LocalAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_1

    .line 9
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_0

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mContext:Landroid/content/Context;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mContext:Landroid/content/Context;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateDatas()V

    .line 17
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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    iget p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 20
    .line 21
    const/4 p2, 0x1

    .line 22
    if-ne p1, p2, :cond_2

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 25
    .line 26
    iget-object p1, p1, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 27
    .line 28
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    const-string p2, "2#1@[03]"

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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 55
    .line 56
    const-class p3, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 57
    .line 58
    invoke-direct {p1, p2, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 59
    .line 60
    .line 61
    iget-object p2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mContext:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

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
    invoke-direct {p0, p3}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->openAlbumInfoActivity(I)V

    .line 77
    .line 78
    .line 79
    :cond_3
    :goto_0
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_1

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    iget-object p1, p1, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 20
    .line 21
    iget-object v1, v1, LH4/a;->a:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1, p2, v1}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateCover()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->restoreModel()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/BasePresenter;->registerEventbus()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onStop()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->saveModel()V

    .line 2
    .line 3
    .line 4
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
    const-string v1, "ArsstinfoActivity_mAlbumArtistInfoModel"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->getModel(Ljava/lang/String;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    instance-of v1, v0, LH4/a;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    check-cast v0, LH4/a;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/tools/USBTransmission/HiByPropertiesHelper;->getArtistAudioSortState(Landroid/content/Context;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateDatas()V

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
    const-string v1, "ArsstinfoActivity_mAlbumArtistInfoModel"

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/tools/SaveInstanceStateObj;->saveModel(Ljava/lang/String;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V
    .locals 10

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->isShowOptionDialog:Z

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    return-void

    .line 17
    :cond_1
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->isShowOptionDialog:Z

    .line 19
    .line 20
    new-instance v1, LP6/A;

    .line 21
    .line 22
    const v2, 0x7f14016a

    .line 23
    .line 24
    .line 25
    const/16 v3, 0x62

    .line 26
    .line 27
    invoke-direct {v1, p1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 31
    .line 32
    .line 33
    const v2, 0x7f0d00e5

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, LP6/A;->m(I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 40
    .line 41
    .line 42
    new-instance v2, Lcom/auraudio/music/Presenter/a;

    .line 43
    .line 44
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/a;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v2}, LP6/A;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 48
    .line 49
    .line 50
    new-instance v2, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v3}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    const/4 v5, 0x0

    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    invoke-interface {v4}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    sget-object v6, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 79
    .line 80
    invoke-virtual {v4, v6}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_2

    .line 85
    .line 86
    const/4 v4, 0x1

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    const/4 v4, 0x0

    .line 89
    :goto_0
    if-nez v4, :cond_3

    .line 90
    .line 91
    new-instance v6, LJ6/b;

    .line 92
    .line 93
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    const v8, 0x7f130054

    .line 98
    .line 99
    .line 100
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    new-instance v8, Lcom/auraudio/music/Presenter/h;

    .line 105
    .line 106
    invoke-direct {v8, p2, p3, p1}, Lcom/auraudio/music/Presenter/h;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    .line 107
    .line 108
    .line 109
    const v9, 0x7f0803f0

    .line 110
    .line 111
    .line 112
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    new-instance v6, LJ6/b;

    .line 119
    .line 120
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    const v8, 0x7f13005a

    .line 125
    .line 126
    .line 127
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v7

    .line 131
    new-instance v8, Lcom/auraudio/music/Presenter/i;

    .line 132
    .line 133
    invoke-direct {v8, p2, p3, p1}, Lcom/auraudio/music/Presenter/i;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    .line 134
    .line 135
    .line 136
    const v9, 0x7f0803d5

    .line 137
    .line 138
    .line 139
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    :cond_3
    new-instance v6, LJ6/b;

    .line 146
    .line 147
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 148
    .line 149
    .line 150
    move-result-object v7

    .line 151
    const v8, 0x7f130057

    .line 152
    .line 153
    .line 154
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    new-instance v8, Lcom/auraudio/music/Presenter/j;

    .line 159
    .line 160
    invoke-direct {v8, p1, p2, p3}, Lcom/auraudio/music/Presenter/j;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 161
    .line 162
    .line 163
    const v9, 0x7f0803d4

    .line 164
    .line 165
    .line 166
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 167
    .line 168
    .line 169
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    new-instance v6, LJ6/b;

    .line 173
    .line 174
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object v7

    .line 178
    const v8, 0x7f130631

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    new-instance v8, Lcom/auraudio/music/Presenter/k;

    .line 186
    .line 187
    invoke-direct {v8, p1, p2, p3}, Lcom/auraudio/music/Presenter/k;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 188
    .line 189
    .line 190
    const v9, 0x7f0803fe

    .line 191
    .line 192
    .line 193
    invoke-direct {v6, v7, v9, v8}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v2, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    if-nez v3, :cond_4

    .line 200
    .line 201
    if-nez v4, :cond_4

    .line 202
    .line 203
    new-instance v3, LJ6/b;

    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    const v7, 0x7f1301e5

    .line 210
    .line 211
    .line 212
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v6

    .line 216
    new-instance v7, Lcom/auraudio/music/Presenter/l;

    .line 217
    .line 218
    invoke-direct {v7, p1, p2, p3}, Lcom/auraudio/music/Presenter/l;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 219
    .line 220
    .line 221
    const v8, 0x7f0803e5

    .line 222
    .line 223
    .line 224
    invoke-direct {v3, v6, v8, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 225
    .line 226
    .line 227
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    :cond_4
    if-nez v4, :cond_7

    .line 231
    .line 232
    new-instance v3, LJ6/b;

    .line 233
    .line 234
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 235
    .line 236
    .line 237
    move-result-object v4

    .line 238
    const v6, 0x7f13060b

    .line 239
    .line 240
    .line 241
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    new-instance v6, Lcom/auraudio/music/Presenter/m;

    .line 246
    .line 247
    invoke-direct {v6, p1, p2, p3}, Lcom/auraudio/music/Presenter/m;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 248
    .line 249
    .line 250
    const v7, 0x7f0803fd

    .line 251
    .line 252
    .line 253
    invoke-direct {v3, v4, v7, v6}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 254
    .line 255
    .line 256
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    new-instance v3, LJ6/b;

    .line 260
    .line 261
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    const v6, 0x7f13060c

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v4

    .line 272
    new-instance v6, Lcom/auraudio/music/Presenter/n;

    .line 273
    .line 274
    invoke-direct {v6, p1, p2, p3}, Lcom/auraudio/music/Presenter/n;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 275
    .line 276
    .line 277
    const v7, 0x7f0803dd

    .line 278
    .line 279
    .line 280
    invoke-direct {v3, v4, v7, v6}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 281
    .line 282
    .line 283
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 287
    .line 288
    .line 289
    move-result v3

    .line 290
    const v4, 0x7f0803fc

    .line 291
    .line 292
    .line 293
    if-nez v3, :cond_5

    .line 294
    .line 295
    new-instance v3, LJ6/b;

    .line 296
    .line 297
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    const v7, 0x7f1305f3

    .line 302
    .line 303
    .line 304
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v6

    .line 308
    new-instance v7, Lcom/auraudio/music/Presenter/b;

    .line 309
    .line 310
    invoke-direct {v7, p1, p2, p3}, Lcom/auraudio/music/Presenter/b;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 311
    .line 312
    .line 313
    invoke-direct {v3, v6, v4, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 314
    .line 315
    .line 316
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    :cond_5
    :try_start_0
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 324
    .line 325
    new-instance v6, Lcom/auraudio/music/smartplayer/model/ItemModel;

    .line 326
    .line 327
    invoke-direct {v6, v3}, Lcom/auraudio/music/smartplayer/model/ItemModel;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 328
    .line 329
    .line 330
    new-instance v3, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 331
    .line 332
    invoke-direct {v3}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;-><init>()V

    .line 333
    .line 334
    .line 335
    iput-object p4, v3, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->name:Ljava/lang/String;

    .line 336
    .line 337
    iget-object v6, v6, Lcom/auraudio/music/smartplayer/model/ItemModel;->mPath:Ljava/lang/String;

    .line 338
    .line 339
    iput-object v6, v3, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;->coverAudioPath:Ljava/lang/String;

    .line 340
    .line 341
    invoke-static {}, La5/a;->c()La5/a;

    .line 342
    .line 343
    .line 344
    move-result-object v6

    .line 345
    invoke-virtual {v6, v3}, La5/a;->f(Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;)Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;

    .line 346
    .line 347
    .line 348
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 349
    if-eqz v3, :cond_6

    .line 350
    .line 351
    new-instance v3, LJ6/b;

    .line 352
    .line 353
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 354
    .line 355
    const v7, 0x7f13073c

    .line 356
    .line 357
    .line 358
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v6

    .line 362
    new-instance v7, Lcom/auraudio/music/Presenter/c;

    .line 363
    .line 364
    invoke-direct {v7, p0, p4}, Lcom/auraudio/music/Presenter/c;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-direct {v3, v6, v4, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 368
    .line 369
    .line 370
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    goto :goto_1

    .line 374
    :catchall_0
    move-exception v3

    .line 375
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 376
    .line 377
    .line 378
    :cond_6
    new-instance v3, LJ6/b;

    .line 379
    .line 380
    iget-object v6, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 381
    .line 382
    const v7, 0x7f1305fa

    .line 383
    .line 384
    .line 385
    invoke-virtual {v6, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v6

    .line 389
    new-instance v7, Lcom/auraudio/music/Presenter/f;

    .line 390
    .line 391
    invoke-direct {v7, p0, p4, p2, p3}, Lcom/auraudio/music/Presenter/f;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 392
    .line 393
    .line 394
    invoke-direct {v3, v6, v4, v7}, LJ6/b;-><init>(Ljava/lang/String;ILjava/lang/Runnable;)V

    .line 395
    .line 396
    .line 397
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    :cond_7
    :goto_1
    invoke-virtual {v1}, LP6/A;->s()Landroid/view/View;

    .line 401
    .line 402
    .line 403
    move-result-object p4

    .line 404
    const v3, 0x7f0a0258

    .line 405
    .line 406
    .line 407
    invoke-virtual {p4, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 408
    .line 409
    .line 410
    move-result-object p4

    .line 411
    check-cast p4, Landroid/widget/ListView;

    .line 412
    .line 413
    iget-object v3, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 414
    .line 415
    invoke-virtual {p2, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 416
    .line 417
    .line 418
    move-result-object p2

    .line 419
    check-cast p2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 420
    .line 421
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->displayName()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    new-instance p3, Ljava/lang/StringBuilder;

    .line 426
    .line 427
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 428
    .line 429
    .line 430
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    const v6, 0x7f130635

    .line 435
    .line 436
    .line 437
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v4

    .line 441
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    const-string v4, " : "

    .line 445
    .line 446
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object p2

    .line 456
    invoke-virtual {v3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 457
    .line 458
    .line 459
    new-instance p2, LJ6/a;

    .line 460
    .line 461
    invoke-direct {p2, p1, v2, v5, v0}, LJ6/a;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 462
    .line 463
    .line 464
    invoke-virtual {p4, p2}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 465
    .line 466
    .line 467
    new-instance p1, Lcom/auraudio/music/Presenter/g;

    .line 468
    .line 469
    invoke-direct {p1, v2, v1}, Lcom/auraudio/music/Presenter/g;-><init>(Ljava/util/List;LP6/A;)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {p4, p1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {v1}, LP6/A;->show()V

    .line 476
    .line 477
    .line 478
    return-void
.end method

.method public updateDatas()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 9
    .line 10
    iget-object v4, v0, LH4/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, v0, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 13
    .line 14
    invoke-direct {p0, v4, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateAudioListInArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v4, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 22
    .line 23
    iget-object v4, v4, LH4/a;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {v0, v4, v2}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setArtistSecondLevelPosition(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    if-ne v0, v1, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 32
    .line 33
    iget-object v4, v0, LH4/a;->a:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v0, v0, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 36
    .line 37
    invoke-direct {p0, v4, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateAlbumListInArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 38
    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->getInstance()Lcom/auraudio/music/helpers/InterfacePositionHelper;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v4, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 45
    .line 46
    iget-object v4, v4, LH4/a;->a:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0, v4, v3}, Lcom/auraudio/music/helpers/InterfacePositionHelper;->setArtistSecondLevelPosition(Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mView:Lt5/j$a;

    .line 52
    .line 53
    iget v4, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 54
    .line 55
    if-ne v4, v1, :cond_2

    .line 56
    .line 57
    const/4 v2, 0x1

    .line 58
    :cond_2
    invoke-interface {v0, v2}, Lt5/j$a;->V(Z)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public updateUI()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mCurrentShowState:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 7
    .line 8
    iget-object v1, v0, LH4/a;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, v0, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 11
    .line 12
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateAudioListInArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x2

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->mAlbumArtistInfoModel:LH4/a;

    .line 20
    .line 21
    iget-object v1, v0, LH4/a;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v0, v0, LH4/a;->d:Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 24
    .line 25
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->updateAlbumListInArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    :goto_0
    return-void
.end method
