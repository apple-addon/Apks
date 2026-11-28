.class public Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/Z;


# static fields
.field public static final SELECTEDM3UFILEPATH:Ljava/lang/String; = "Selectedm3uFilepath"

.field public static final SELECTRESULT:Ljava/lang/String; = "SelectResult"


# instance fields
.field public IsCreatePlaylistBym3u:Z

.field private change_in_generate_playlist:Landroid/widget/TextView;

.field mActivity:Landroid/app/Activity;

.field private mAllPlaylistPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field private mHandler:Landroid/os/Handler;

.field mIsFragmentHidden:Z

.field private mIsNeedUpdateUIForRemoveFile:Z

.field private mLocationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

.field mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation
.end field

.field private mPName:Ljava/lang/String;

.field private mPath_in_generate_playlist:Landroid/widget/TextView;

.field mPlaylistFragmentView:Lt5/Z$a;

.field private mResult:Ljava/lang/String;

.field private requestDialog:Landroid/app/Dialog;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->IsCreatePlaylistBym3u:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mIsFragmentHidden:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    .line 10
    .line 11
    new-instance v0, Landroid/os/Handler;

    .line 12
    .line 13
    new-instance v1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$10;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 16
    .line 17
    .line 18
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mHandler:Landroid/os/Handler;

    .line 22
    .line 23
    return-void
.end method

.method private JugeThePlaylistExit()V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mResult:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "."

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-virtual {v0, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPName:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllPlaylistPersist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mAllPlaylistPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    new-instance v1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;

    .line 36
    .line 37
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$6;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mResult:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mResult:Ljava/lang/String;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->JugeThePlaylistExit()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Landroid/app/Dialog;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->requestDialog:Landroid/app/Dialog;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mAllPlaylistPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->playlistIsExitInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mLocationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$502(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mLocationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->showIsCoverOldPlaylistToCreateNewPlaylistDialog(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->creatM3uPlaylist()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->refreshPlaylist()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private creatM3uPlaylist()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f1302de

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-static {v0, v1}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->requestDialog:Landroid/app/Dialog;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    return-object v0
.end method

.method private playlistIsExitInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v0, v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 30
    .line 31
    iput-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mLocationPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return v1
.end method

.method private refreshPlaylist()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetDataByClass(Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/tools/AudioOptionTool;->notifyUpdateView()V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v1, LH4/D;

    .line 22
    .line 23
    sget-object v2, LH4/D;->e:Ljava/lang/String;

    .line 24
    .line 25
    const/4 v3, 0x3

    .line 26
    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    const-string v0, "1#0@[02]"

    .line 43
    .line 44
    invoke-static {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->native_notify_media_reset_data(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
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

.method private showIsCoverOldPlaylistToCreateNewPlaylistDialog(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object p3, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 23
    .line 24
    const v1, 0x7f0d02e6

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-static {p3, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    const v1, 0x7f0a065a

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Landroid/widget/TextView;

    .line 40
    .line 41
    const v2, 0x7f0a0155

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    const/16 v3, 0x8

    .line 49
    .line 50
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p3}, LP6/A;->p(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    iget-object p3, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 59
    .line 60
    const v3, 0x7f13046c

    .line 61
    .line 62
    .line 63
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {p3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 68
    .line 69
    .line 70
    iget-object p3, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 71
    .line 72
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 73
    .line 74
    const v3, 0x7f1307d7

    .line 75
    .line 76
    .line 77
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {p3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    const v2, 0x7f0603e2

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3, v1, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 92
    .line 93
    .line 94
    const p3, 0x7f130520

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1, p3}, Landroid/widget/TextView;->setText(I)V

    .line 98
    .line 99
    .line 100
    iget-object p3, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 101
    .line 102
    new-instance v1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;

    .line 103
    .line 104
    invoke-direct {v1, p0, p1, p2, v0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$7;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/medialist/MediaList;LP6/A;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p3, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 111
    .line 112
    new-instance p2, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$8;

    .line 113
    .line 114
    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$8;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;LP6/A;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, LP6/A;->show()V

    .line 121
    .line 122
    .line 123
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
.method public ShowM3uPlaylistDialog(Lcom/auraudio/music/ui/fragment/Z0;Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x60

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 18
    .line 19
    const v2, 0x7f1305e8

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 26
    .line 27
    const v2, 0x7f0d02e6

    .line 28
    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-static {v1, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const v2, 0x7f0a065a

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Landroid/widget/TextView;

    .line 43
    .line 44
    iput-object v2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPath_in_generate_playlist:Landroid/widget/TextView;

    .line 45
    .line 46
    const v2, 0x7f0a0155

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/widget/TextView;

    .line 54
    .line 55
    iput-object v2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->change_in_generate_playlist:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {v0, v1}, LP6/A;->p(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 61
    .line 62
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 63
    .line 64
    const v3, 0x7f1300ec

    .line 65
    .line 66
    .line 67
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 72
    .line 73
    .line 74
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 75
    .line 76
    iget-object v2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 77
    .line 78
    const v3, 0x7f13025e

    .line 79
    .line 80
    .line 81
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->change_in_generate_playlist:Landroid/widget/TextView;

    .line 89
    .line 90
    new-instance v2, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$2;

    .line 91
    .line 92
    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$2;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/ui/fragment/Z0;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPath_in_generate_playlist:Landroid/widget/TextView;

    .line 99
    .line 100
    new-instance v2, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$3;

    .line 101
    .line 102
    invoke-direct {v2, p0, p1, p2}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$3;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Lcom/auraudio/music/ui/fragment/Z0;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 109
    .line 110
    new-instance p2, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;

    .line 111
    .line 112
    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$4;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;LP6/A;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 119
    .line 120
    new-instance p2, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$5;

    .line 121
    .line 122
    invoke-direct {p2, p0, v0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$5;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;LP6/A;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0}, LP6/A;->show()V

    .line 129
    .line 130
    .line 131
    return-void
.end method

.method public getBatchModeControl()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getView(Lt5/Z$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPlaylistFragmentView:Lt5/Z$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->updateDatas()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->registerEventbus()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPath_in_generate_playlist:Landroid/widget/TextView;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const-string p1, "SelectResult"

    .line 8
    .line 9
    invoke-virtual {p3, p1}, Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "Selectedm3uFilepath"

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mResult:Ljava/lang/String;

    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPath_in_generate_playlist:Landroid/widget/TextView;

    .line 22
    .line 23
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->change_in_generate_playlist:Landroid/widget/TextView;

    .line 27
    .line 28
    const/4 p2, 0x0

    .line 29
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public onClickOptionButton(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p1, v0, p2}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onDestroy()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->unregisterEventbus()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onEvent(LH4/D;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 1
    iget p1, p1, LH4/D;->b:I

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mIsFragmentHidden:Z

    if-nez p1, :cond_1

    const/4 p1, 0x0

    .line 3
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->updateDatas()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    :goto_0
    return-void
.end method

.method public onEvent(Lcom/auraudio/music/smartplayer/event/DeleteEvent;)V
    .locals 3
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
        threadMode = .enum Lorg/greenrobot/eventbus/ThreadMode;->MAIN:Lorg/greenrobot/eventbus/ThreadMode;
    .end annotation

    .line 6
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Playlist:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    if-ne v0, v1, :cond_3

    .line 7
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->mIsSuccess:Z

    if-eqz p1, :cond_2

    .line 8
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v0, "tag-d SonglistFragmentPresenter 1-18 delete the old playlist success! start to create new playlist!"

    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 9
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->IsCreatePlaylistBym3u:Z

    if-eqz v0, :cond_1

    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mAllPlaylistPersist:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPName:Ljava/lang/String;

    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->playlistIsExitInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)Z

    move-result v0

    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "tag-d SonglistFragmentPresenter 1-18 the playlist is exit ? "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 12
    new-instance p1, Landroid/os/Message;

    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    const/4 v1, 0x2

    .line 13
    iput v1, p1, Landroid/os/Message;->what:I

    if-eqz v0, :cond_0

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mHandler:Landroid/os/Handler;

    const-wide/16 v1, 0x320

    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mHandler:Landroid/os/Handler;

    const-wide/16 v1, 0x1f4

    invoke-virtual {v0, p1, v1, v2}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    :goto_0
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->IsCreatePlaylistBym3u:Z

    goto :goto_1

    .line 17
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130589

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 19
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_1

    .line 20
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 21
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f130587

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 22
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 23
    :goto_1
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->updateDatas()V

    :cond_3
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mIsFragmentHidden:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mIsNeedUpdateUIForRemoveFile:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->updateDatas()V

    .line 10
    .line 11
    .line 12
    :cond_0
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
    invoke-virtual {p0, p3}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->showSongActivity(I)V

    .line 2
    .line 3
    .line 4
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->getMediaList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showOptionMenu(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public showSongActivity(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    const-class v2, Lcom/auraudio/music/Activity/PlaylistInfoActivity;

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    new-instance v0, LH4/r;

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1, p1}, LH4/r;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v1, LH4/h;

    .line 48
    .line 49
    const/4 v2, 0x3

    .line 50
    const/16 v3, 0x1b

    .line 51
    .line 52
    invoke-direct {v1, v2, v3, v0}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public updateDatas()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->resetData()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getInstance()Lcom/auraudio/music/smartplayer/medialist/MediaListManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaListManager;->getAllPlaylistPersist()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    new-instance v1, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$1;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$1;-><init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPlaylistFragmentView:Lt5/Z$a;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 29
    .line 30
    invoke-interface {v0, v1}, Lt5/Z$a;->u(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public updateUI()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->mPlaylistFragmentView:Lt5/Z$a;

    .line 2
    .line 3
    invoke-interface {v0}, Lt5/Z$a;->updateUI()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
