.class public Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/W;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;,
        Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;,
        Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$S_ontouchListener;
    }
.end annotation


# static fields
.field public static final DATAS_ALLSONG:I = 0x1

.field public static final DATAS_FAV:I = 0x2

.field public static final DATAS_RECENTLY:I = 0x3

.field public static final DATAS_RECENTLYADDFILE:I = 0x5

.field public static final DATAS_STATISTICS:I = 0x4


# instance fields
.field private executor:Ljava/util/concurrent/ExecutorService;

.field private mActivity:Landroid/app/Activity;

.field private mAudioOptionListener:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;

.field private mContext:Landroid/app/Activity;

.field private mDatas_Source:I

.field mHandler:Landroid/os/Handler;

.field private mIsFragmentHidden:Z

.field private mIsNeedUpdateUIWhenShow:Z

.field private mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation
.end field

.field private mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

.field mObserver:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;

.field private mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

.field private mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

.field private mView:Lt5/W$a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mObserver:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsFragmentHidden:Z

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$4;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 25
    .line 26
    new-instance v0, Landroid/os/Handler;

    .line 27
    .line 28
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mHandler:Landroid/os/Handler;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)Lt5/W$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)Landroid/app/Activity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    return-object p0
.end method

.method private addAudioOptionListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mAudioOptionListener:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$1;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mAudioOptionListener:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;

    .line 12
    .line 13
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->getInstance()Lcom/auraudio/music/tools/AudioOption;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mAudioOptionListener:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/AudioOption;->addListener(Lcom/auraudio/music/tools/AudioOption$AudioOptionCallback;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private getDatas(I)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->isScan()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->removeMediaListOnChangedListener()V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getFavPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v0, 0x3

    .line 34
    if-ne p1, v0, :cond_2

    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getRecentPlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 v0, 0x4

    .line 48
    if-ne p1, v0, :cond_3

    .line 49
    .line 50
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getStatisticsList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    const/4 v0, 0x5

    .line 62
    if-ne p1, v0, :cond_4

    .line 63
    .line 64
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getRecentlyAddFilePlaylist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 73
    .line 74
    :cond_4
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 75
    .line 76
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method private getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$1;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaListOnChangedListener:Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 13
    .line 14
    return-object v0
.end method

.method private getPrepareAudioPlayCallback()Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$2;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mPrepareAudioPlayCallback:Lcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;

    .line 13
    .line 14
    return-object v0
.end method

.method private playAllSong()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->playRandomAllSongs(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method private playSongWhenItemClick(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;I)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 20
    .line 21
    invoke-virtual {p2, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 22
    .line 23
    .line 24
    const-string p2, ""

    .line 25
    .line 26
    invoke-static {p2, p1}, Lcom/hiby/music/smartlink/server/JNIManager;->setPlaylistName(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->play()V

    .line 30
    .line 31
    .line 32
    iget p2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    .line 33
    .line 34
    const/4 v0, 0x3

    .line 35
    if-eq p2, v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->isCloudAudio()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-eqz p2, :cond_0

    .line 42
    .line 43
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;->audioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p2, p1}, Lt5/W$a;->o(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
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

.method private removeMediaListOnChangedListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getOnChangedListener()Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;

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

.method private updateDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    invoke-interface {v0, p1}, Lt5/W$a;->u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method


# virtual methods
.method public addScanFileListener()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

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

.method public getView(Lt5/W$a;Landroid/app/Activity;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 6
    .line 7
    iput p3, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->initSidebarTouchLetterChangedListener()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->addScanFileListener()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->registerContentObserver()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->registerEventbus()V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->addAudioOptionListener()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public initSidebarTouchLetterChangedListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/V;->o0()Lcom/auraudio/music/sortlistview/SideBar;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$S_ontouchListener;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$S_ontouchListener;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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

.method public onClickBatchModelButton()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 8
    .line 9
    invoke-interface {v2}, Lt5/W$a;->e()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$3;

    .line 14
    .line 15
    invoke-direct {v3, p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;)V

    .line 16
    .line 17
    .line 18
    iget v4, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    .line 19
    .line 20
    const/4 v5, 0x5

    .line 21
    if-ne v4, v5, :cond_0

    .line 22
    .line 23
    sget-object v4, Lcom/auraudio/music/smartplayer/event/ComeFrom;->LatestAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    sget-object v4, Lcom/auraudio/music/smartplayer/event/ComeFrom;->PlayListAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 27
    .line 28
    :goto_0
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/auraudio/music/tools/BatchModeTool;->openBatchMode(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 32
    .line 33
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 37
    .line 38
    const/16 v1, 0x8

    .line 39
    .line 40
    invoke-interface {v0, v1}, Lt5/W$a;->i(I)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 2

    .line 1
    iget p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    .line 2
    .line 3
    const/4 v0, 0x4

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-static {p1, v0, p2, v1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showMostPlayOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IZ)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, v0, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public onClickPlayAllButton()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->playAllSong()V

    .line 2
    .line 3
    .line 4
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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->unregisterContentObserver()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->unregisterEventbus()V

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
    iget-object v0, p1, LH4/D;->a:Ljava/lang/String;

    sget-object v1, LH4/D;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    iget p1, p1, LH4/D;->b:I

    invoke-interface {v0, p1}, Lt5/W$a;->b(I)V

    return-void

    .line 3
    :cond_0
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_1

    return-void

    .line 4
    :cond_1
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsFragmentHidden:Z

    if-nez p1, :cond_2

    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas()V

    goto :goto_0

    :cond_2
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 10
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->PlayListAudio:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_2

    .line 11
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsFragmentHidden:Z

    if-eqz v0, :cond_0

    return-void

    .line 12
    :cond_0
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_1

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130589

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 15
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 16
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130587

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 18
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 19
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetFavData()V

    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas()V

    :cond_2
    return-void
.end method

.method public onEvent(Lw6/a;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 8
    invoke-virtual {p1}, Lw6/a;->a()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lw6/a;->b()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    invoke-interface {p1}, Lt5/W$a;->v()V

    :cond_1
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsFragmentHidden:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mIsNeedUpdateUIWhenShow:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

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
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->toggleCheckBox(Landroid/view/View;I)V

    .line 12
    .line 13
    .line 14
    const p1, 0x7f0a04b3

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Landroid/widget/CheckBox;

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 24
    .line 25
    invoke-interface {p2, p1}, Lt5/W$a;->r(Landroid/widget/CheckBox;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->playSongWhenItemClick(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    new-instance p1, Landroid/content/Intent;

    .line 43
    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 45
    .line 46
    const-class p3, Lcom/auraudio/music/Activity/AudioPlayTVActivity;

    .line 47
    .line 48
    invoke-direct {p1, p2, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 52
    .line 53
    invoke-virtual {p2, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 58
    .line 59
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->startAudioPlayActivityIfAllowed(Landroid/content/Context;)V

    .line 60
    .line 61
    .line 62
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
    iget p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    .line 2
    .line 3
    const/4 p2, 0x4

    .line 4
    if-ne p1, p2, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const/4 p4, 0x1

    .line 13
    invoke-static {p1, p2, p3, p4}, Lcom/auraudio/music/tools/OptionMenuUtils;->showMostPlayOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;IZ)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mContext:Landroid/app/Activity;

    .line 18
    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method

.method public registerContentObserver()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mObserver:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;

    .line 7
    .line 8
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;->registerContentObserve(ILcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeScanFileListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mScanFileMe:Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->removeScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mAudioOptionListener:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/AudioOption;->getInstance()Lcom/auraudio/music/tools/AudioOption;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mAudioOptionListener:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AudioOptionListener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/AudioOption;->removeLisenter(Lcom/auraudio/music/tools/AudioOption$AudioOptionCallback;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public toggleCheckBox(Landroid/view/View;I)V
    .locals 1

    .line 1
    const v0, 0x7f0a04b3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Landroid/widget/CheckBox;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->removeBatchSelect(I)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/BatchModeTool;->addBatchSelect(I)Z

    .line 29
    .line 30
    .line 31
    :goto_0
    return-void
.end method

.method public unregisterContentObserver()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mObserver:Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter$AllSongPlaylistObserver;

    .line 6
    .line 7
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;->unregisterContentObserve(Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public updateDataSource(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->updateDatas()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public updateDatas()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mDatas_Source:I

    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->getDatas(I)V

    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SinglePlaylistFragmentPresenter;->mView:Lt5/W$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/o;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
