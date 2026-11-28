.class public Lcom/auraudio/music/tools/BatchModeTool;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;,
        Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;,
        Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;
    }
.end annotation


# static fields
.field private static final DETE_UPDATA:I = 0x2

.field private static final KEEP_CURRENT_STATE:I = 0x1

.field private static final REFRESH:I = 0x0

.field private static final TAG:Ljava/lang/String; = "BatchModeTool"

.field private static volatile mInstance:Lcom/auraudio/music/tools/BatchModeTool;


# instance fields
.field private bottomPlayBarVisibility:I

.field isOpenBatchModeTool:Z

.field private mActivityWeakReference:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroid/app/Activity;",
            ">;"
        }
    .end annotation
.end field

.field private mAddToList:Landroid/view/View;

.field mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

.field private mCancle:Landroid/view/View;

.field mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

.field private mFootView:Landroid/view/View;

.field mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

.field private mHeadView:Landroid/view/View;

.field mList_SelectedPosition:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field private mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

.field private mSelectAll:Landroid/view/View;

.field private mSelectedAllCheckBox:Landroid/widget/CheckBox;

.field mTagetName:Ljava/lang/String;

.field mView_SelectedAll_Text:Landroid/widget/TextView;

.field mView_SelectedCount:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    iput v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->bottomPlayBarVisibility:I

    .line 17
    .line 18
    return-void
.end method

.method public static synthetic a(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/tools/BatchModeTool;->lambda$initHeadSelectorListener$0(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/tools/BatchModeTool;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/tools/BatchModeTool;)Landroid/app/Activity;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/tools/BatchModeTool;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->updateSelectedCount()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/BatchModeTool;->insertNextPlayToWaitPlaySongList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/BatchModeTool;->checkDeleteAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/BatchModeTool;->checkHideAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/BatchModeTool;->checkShareAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/tools/BatchModeTool;)Z
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkSelectSize()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/auraudio/music/tools/BatchModeTool;->checkDownloadAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkAudioInfoListValid(Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz p1, :cond_1

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x1

    .line 15
    return p1

    .line 16
    :cond_1
    :goto_0
    const p1, 0x7f130479

    .line 17
    .line 18
    .line 19
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    return p1
.end method

.method private checkDeleteAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkSelectSize()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_8

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    if-eqz v1, :cond_7

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Ljava/lang/Integer;

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {p2, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v3, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 40
    .line 41
    .line 42
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 43
    .line 44
    if-eqz p3, :cond_1

    .line 45
    .line 46
    invoke-static {p1, p2, v3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showDeletedAudios(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/PlaylistItem;

    .line 51
    .line 52
    if-eqz p3, :cond_2

    .line 53
    .line 54
    invoke-static {p1, p2, v3, v1, v1}, Lcom/auraudio/music/tools/OptionMenuUtils;->removeFromList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;ZZ)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 59
    .line 60
    if-eqz p3, :cond_3

    .line 61
    .line 62
    invoke-static {p1, p2, v3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showDeleteFileDialog(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 67
    .line 68
    if-nez p3, :cond_5

    .line 69
    .line 70
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 71
    .line 72
    if-nez p3, :cond_5

    .line 73
    .line 74
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 75
    .line 76
    if-nez p3, :cond_5

    .line 77
    .line 78
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 79
    .line 80
    if-eqz p3, :cond_4

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_4
    instance-of p3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 84
    .line 85
    if-eqz p3, :cond_6

    .line 86
    .line 87
    const p3, 0x7f130260

    .line 88
    .line 89
    .line 90
    invoke-virtual {p1, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    invoke-static {p1, p2, v3, p3, v1}, Lcom/auraudio/music/tools/OptionMenuUtils;->showDeletedAudios(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Z)V

    .line 95
    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_5
    :goto_0
    invoke-static {p1, p2, v3}, Lcom/auraudio/music/tools/OptionMenuUtils;->showDeletedAudios(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 99
    .line 100
    .line 101
    :cond_6
    :goto_1
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->getInstance(Landroid/app/Activity;)Lcom/auraudio/music/tools/HiByLinkDeviceTool;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Lcom/auraudio/music/tools/HiByLinkDeviceTool;->checkIsConnected()Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_8

    .line 110
    .line 111
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 112
    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_7
    :goto_2
    const-string p1, "BatchModeTool"

    .line 116
    .line 117
    const-string p2, "Check Delete Action failed, MediaList is null or Medialist size is 0"

    .line 118
    .line 119
    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 120
    .line 121
    .line 122
    :cond_8
    :goto_3
    return-void
.end method

.method private checkDownloadAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineDownLoadSong;->getDownloadPath(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    const p2, 0x7f130224

    .line 17
    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkSelectSize()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_1

    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    invoke-virtual {p0, p2, p3}, Lcom/auraudio/music/tools/BatchModeTool;->filterFolderSelect(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)Ljava/util/List;

    .line 35
    .line 36
    .line 37
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkDownloadSelectSize()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v1, 0x0

    .line 42
    if-nez v0, :cond_2

    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 45
    .line 46
    invoke-interface {p1, v1}, Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;->callbackUpdateUI(I)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->updateSelectedCount()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    new-instance v0, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v0, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 59
    .line 60
    .line 61
    move-result-object p3

    .line 62
    instance-of v1, p3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 63
    .line 64
    if-eqz v1, :cond_3

    .line 65
    .line 66
    iget-object p3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    invoke-static {p1, p2, v0, p3, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadSong(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/dingfang/libdownload/Downloader$OnDownloadListener;)V

    .line 70
    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    instance-of p3, p3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 74
    .line 75
    if-eqz p3, :cond_4

    .line 76
    .line 77
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/AudioOptionTool;->downloadSongForPathBaseAudioInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method private checkDownloadSelectSize()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const v1, 0x7f130479

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    return v0
.end method

.method private checkHideAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkSelectSize()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1, p2, v0}, Lcom/auraudio/music/tools/OptionMenuUtils;->showHideFoldersDialog(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private checkSelectSize()Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x1

    .line 19
    return v0

    .line 20
    :cond_1
    :goto_0
    const v1, 0x7f130522

    .line 21
    .line 22
    .line 23
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    return v0
.end method

.method private checkShareAction(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkSelectSize()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/tools/OptionMenuUtils;->shareToWifiList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private closeBatchMode()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    const/4 v1, 0x0

    .line 3
    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    invoke-virtual {p0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    if-eqz v1, :cond_1

    const/4 v2, 0x1

    invoke-interface {v1, v2}, Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;->callbackUpdateUI(I)V

    .line 6
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

    if-eqz v1, :cond_2

    invoke-interface {v1, v0}, Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;->onBatchModeChanged(Z)V

    :cond_2
    return-void
.end method

.method private closeBatchMode(I)V
    .locals 2

    .line 7
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    const/4 v1, 0x0

    .line 9
    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 10
    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 11
    invoke-virtual {p0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showBottomPlayBar()V

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    if-eqz v1, :cond_1

    invoke-interface {v1, p1}, Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;->callbackUpdateUI(I)V

    .line 14
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

    if-eqz p1, :cond_2

    invoke-interface {p1, v0}, Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;->onBatchModeChanged(Z)V

    :cond_2
    return-void
.end method

.method private getContext()Landroid/app/Activity;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/tools/BatchModeTool;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/BatchModeTool;->mInstance:Lcom/auraudio/music/tools/BatchModeTool;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/tools/BatchModeTool;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/tools/BatchModeTool;->mInstance:Lcom/auraudio/music/tools/BatchModeTool;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/tools/BatchModeTool;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/tools/BatchModeTool;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/tools/BatchModeTool;->mInstance:Lcom/auraudio/music/tools/BatchModeTool;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/tools/BatchModeTool;->mInstance:Lcom/auraudio/music/tools/BatchModeTool;

    .line 27
    .line 28
    return-object v0
.end method

.method private goneView(Landroid/view/View;)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private hideBottomPlayBar()V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "mView_BottomPlayBar"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method private initAddToPlaylist(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f130057

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0803d4

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initBottomPlayBar(Landroid/app/Activity;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    const-string v0, "mView_BottomPlayBar"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iput p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->bottomPlayBarVisibility:I

    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method private initCancel(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCancle:Landroid/view/View;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCancle:Landroid/view/View;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const v1, 0x7f1300ec

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method private initCopy(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f1301b1

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f080290

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initCut(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f1301cd

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f080292

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initDelete(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f1301de

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0803e5

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initDownload(Landroid/view/View;I)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const v2, 0x7f13020c

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v3, 0x7f0801ba

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p2, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private initFootItem(Landroid/view/View;IILjava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    if-eq p2, v0, :cond_3

    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    if-eq p2, v0, :cond_2

    .line 15
    .line 16
    const/4 v0, 0x3

    .line 17
    if-eq p2, v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x4

    .line 20
    if-eq p2, v0, :cond_0

    .line 21
    .line 22
    goto/16 :goto_0

    .line 23
    .line 24
    :cond_0
    const p2, 0x7f0a03fd

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Landroid/widget/ImageView;

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 38
    .line 39
    .line 40
    const p2, 0x7f0a0914

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Landroid/widget/TextView;

    .line 48
    .line 49
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, p4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    const p2, 0x7f0a03ff

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Landroid/widget/ImageView;

    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 70
    .line 71
    .line 72
    const p2, 0x7f0a0916

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    check-cast p2, Landroid/widget/TextView;

    .line 80
    .line 81
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, p4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_2
    const p2, 0x7f0a0400

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    check-cast p2, Landroid/widget/ImageView;

    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 102
    .line 103
    .line 104
    const p2, 0x7f0a0917

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    check-cast p2, Landroid/widget/TextView;

    .line 112
    .line 113
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1, p4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_3
    const p2, 0x7f0a03fe

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    check-cast p2, Landroid/widget/ImageView;

    .line 128
    .line 129
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 134
    .line 135
    .line 136
    const p2, 0x7f0a0915

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object p2

    .line 143
    check-cast p2, Landroid/widget/TextView;

    .line 144
    .line 145
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1, p4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :goto_0
    return-void
.end method

.method private initHibyLinkFootButton(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/BatchModeTool$2;->$SwitchMap$com$hiby$music$smartplayer$event$ComeFrom:[I

    .line 2
    .line 3
    invoke-virtual {p5}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p5

    .line 7
    aget p5, v0, p5

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p5, v0, :cond_1

    .line 12
    .line 13
    if-eq p5, v1, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p5, v0, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    if-eq p5, v2, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x7

    .line 22
    if-eq p5, v2, :cond_0

    .line 23
    .line 24
    const/16 v2, 0x8

    .line 25
    .line 26
    if-eq p5, v2, :cond_0

    .line 27
    .line 28
    const/16 v0, 0xd

    .line 29
    .line 30
    if-eq p5, v0, :cond_1

    .line 31
    .line 32
    const/16 v0, 0xf

    .line 33
    .line 34
    if-eq p5, v0, :cond_1

    .line 35
    .line 36
    const/16 v0, 0x11

    .line 37
    .line 38
    if-eq p5, v0, :cond_1

    .line 39
    .line 40
    const/16 v0, 0x19

    .line 41
    .line 42
    if-eq p5, v0, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-direct {p0, p2, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p0, p3, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initDelete(Landroid/view/View;I)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 52
    .line 53
    .line 54
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-direct {p0, p2, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 59
    .line 60
    .line 61
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void
.end method

.method private initHide(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f130312

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0803ea

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initLocalFootButton(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;Z)V
    .locals 4

    .line 1
    sget-object v0, Lcom/auraudio/music/tools/BatchModeTool$2;->$SwitchMap$com$hiby$music$smartplayer$event$ComeFrom:[I

    .line 2
    .line 3
    invoke-virtual {p5}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p5

    .line 7
    aget p5, v0, p5

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    const/4 v1, 0x3

    .line 11
    const/4 v2, 0x2

    .line 12
    const/4 v3, 0x1

    .line 13
    packed-switch p5, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    goto/16 :goto_3

    .line 17
    .line 18
    :pswitch_0
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 19
    .line 20
    .line 21
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initDownload(Landroid/view/View;I)V

    .line 22
    .line 23
    .line 24
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :pswitch_1
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 33
    .line 34
    .line 35
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initDownload(Landroid/view/View;I)V

    .line 36
    .line 37
    .line 38
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_3

    .line 45
    .line 46
    :pswitch_2
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 50
    .line 51
    .line 52
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_3

    .line 59
    .line 60
    :pswitch_3
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 61
    .line 62
    .line 63
    invoke-direct {p0, p2}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 64
    .line 65
    .line 66
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 70
    .line 71
    .line 72
    goto/16 :goto_3

    .line 73
    .line 74
    :pswitch_4
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 75
    .line 76
    .line 77
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 78
    .line 79
    .line 80
    invoke-direct {p0, p3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initDelete(Landroid/view/View;I)V

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-nez p1, :cond_0

    .line 88
    .line 89
    invoke-direct {p0, p4, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initSendToAudios(Landroid/view/View;I)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_3

    .line 93
    .line 94
    :cond_0
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 95
    .line 96
    .line 97
    goto/16 :goto_3

    .line 98
    .line 99
    :pswitch_5
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 100
    .line 101
    .line 102
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 103
    .line 104
    .line 105
    invoke-direct {p0, p3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initHide(Landroid/view/View;I)V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_1

    .line 113
    .line 114
    invoke-direct {p0, p4, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initSendToAudios(Landroid/view/View;I)V

    .line 115
    .line 116
    .line 117
    goto/16 :goto_3

    .line 118
    .line 119
    :cond_1
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 120
    .line 121
    .line 122
    goto/16 :goto_3

    .line 123
    .line 124
    :pswitch_6
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 125
    .line 126
    .line 127
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 128
    .line 129
    .line 130
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-nez p1, :cond_2

    .line 138
    .line 139
    invoke-direct {p0, p4, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initSendToAudios(Landroid/view/View;I)V

    .line 140
    .line 141
    .line 142
    goto/16 :goto_3

    .line 143
    .line 144
    :cond_2
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 145
    .line 146
    .line 147
    goto/16 :goto_3

    .line 148
    .line 149
    :pswitch_7
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 150
    .line 151
    .line 152
    invoke-direct {p0, p2}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 153
    .line 154
    .line 155
    invoke-direct {p0, p3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initDelete(Landroid/view/View;I)V

    .line 156
    .line 157
    .line 158
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :pswitch_8
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 163
    .line 164
    .line 165
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 166
    .line 167
    .line 168
    invoke-direct {p0, p3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initDelete(Landroid/view/View;I)V

    .line 169
    .line 170
    .line 171
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 172
    .line 173
    .line 174
    goto :goto_3

    .line 175
    :pswitch_9
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 176
    .line 177
    .line 178
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 179
    .line 180
    .line 181
    if-eqz p6, :cond_3

    .line 182
    .line 183
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 184
    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_3
    invoke-direct {p0, p3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initDelete(Landroid/view/View;I)V

    .line 188
    .line 189
    .line 190
    :goto_0
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 191
    .line 192
    .line 193
    goto :goto_3

    .line 194
    :pswitch_a
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 195
    .line 196
    .line 197
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 198
    .line 199
    .line 200
    if-eqz p6, :cond_4

    .line 201
    .line 202
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 203
    .line 204
    .line 205
    goto :goto_1

    .line 206
    :cond_4
    invoke-direct {p0, p3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initDelete(Landroid/view/View;I)V

    .line 207
    .line 208
    .line 209
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    if-nez p1, :cond_5

    .line 214
    .line 215
    invoke-direct {p0, p4, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initSendToAudios(Landroid/view/View;I)V

    .line 216
    .line 217
    .line 218
    goto :goto_3

    .line 219
    :cond_5
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 220
    .line 221
    .line 222
    goto :goto_3

    .line 223
    :pswitch_b
    invoke-direct {p0, p1, v3}, Lcom/auraudio/music/tools/BatchModeTool;->initPlayNext(Landroid/view/View;I)V

    .line 224
    .line 225
    .line 226
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/tools/BatchModeTool;->initAddToPlaylist(Landroid/view/View;I)V

    .line 227
    .line 228
    .line 229
    if-eqz p6, :cond_6

    .line 230
    .line 231
    invoke-direct {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 232
    .line 233
    .line 234
    goto :goto_2

    .line 235
    :cond_6
    invoke-direct {p0, p3, v1}, Lcom/auraudio/music/tools/BatchModeTool;->initDelete(Landroid/view/View;I)V

    .line 236
    .line 237
    .line 238
    :goto_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableWifiTransfer()Z

    .line 239
    .line 240
    .line 241
    move-result p1

    .line 242
    if-nez p1, :cond_7

    .line 243
    .line 244
    invoke-direct {p0, p4, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initSendToAudios(Landroid/view/View;I)V

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_7
    invoke-direct {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->goneView(Landroid/view/View;)V

    .line 249
    .line 250
    .line 251
    :goto_3
    return-void

    .line 252
    nop

    .line 253
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private initPaster(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f1304c4

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f08029a

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initPlayNext(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f130054

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0803f0

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private initSelectAll(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 10
    .line 11
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const v1, 0x7f1305ea

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private initSendToAudios(Landroid/view/View;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f1305f3

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0803fc

    .line 17
    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initFootItem(Landroid/view/View;IILjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private insertNextPlayToWaitPlaySongList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkSelectSize()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {v0, p3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 11
    .line 12
    .line 13
    new-instance p3, Lcom/auraudio/music/tools/BatchModeTool$1;

    .line 14
    .line 15
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/tools/BatchModeTool$1;-><init>(Lcom/auraudio/music/tools/BatchModeTool;Landroid/content/Context;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p2, v0, p3}, Lcom/auraudio/music/smartplayer/medialist/MediaListTool;->getAudioListInMediaList(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static synthetic lambda$initHeadSelectorListener$0(Landroid/view/View;)V
    .locals 0

    return-void
.end method

.method private showBottomPlayBar()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->bottomPlayBarVisibility:I

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v1, "mView_BottomPlayBar"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
.end method

.method private updateSelectedCount()V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StringFormatInvalid"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 8
    .line 9
    if-eqz v3, :cond_8

    .line 10
    .line 11
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    if-eqz v3, :cond_8

    .line 14
    .line 15
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-lez v3, :cond_8

    .line 20
    .line 21
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 28
    .line 29
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-ne v3, v4, :cond_0

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showFootViewCancelSelectView()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showFootViewSelectAllView()V

    .line 40
    .line 41
    .line 42
    :goto_0
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_6

    .line 47
    .line 48
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 49
    .line 50
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    instance-of v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 55
    .line 56
    if-eqz v3, :cond_1

    .line 57
    .line 58
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 59
    .line 60
    const v4, 0x7f1305eb

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    new-array v0, v0, [Ljava/lang/Object;

    .line 78
    .line 79
    aput-object v4, v0, v1

    .line 80
    .line 81
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 86
    .line 87
    .line 88
    goto/16 :goto_1

    .line 89
    .line 90
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 91
    .line 92
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    instance-of v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/ArtistInfo;

    .line 97
    .line 98
    if-eqz v3, :cond_2

    .line 99
    .line 100
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 101
    .line 102
    const v4, 0x7f1305ed

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    new-array v0, v0, [Ljava/lang/Object;

    .line 120
    .line 121
    aput-object v4, v0, v1

    .line 122
    .line 123
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    goto/16 :goto_1

    .line 131
    .line 132
    :cond_2
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 133
    .line 134
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    instance-of v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/StyleInfo;

    .line 139
    .line 140
    if-eqz v3, :cond_3

    .line 141
    .line 142
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 143
    .line 144
    const v4, 0x7f1305f0

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 152
    .line 153
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    new-array v0, v0, [Ljava/lang/Object;

    .line 162
    .line 163
    aput-object v4, v0, v1

    .line 164
    .line 165
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    .line 171
    .line 172
    goto/16 :goto_1

    .line 173
    .line 174
    :cond_3
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 175
    .line 176
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    instance-of v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 181
    .line 182
    if-eqz v3, :cond_4

    .line 183
    .line 184
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 185
    .line 186
    const v4, 0x7f1305ef

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 194
    .line 195
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    new-array v0, v0, [Ljava/lang/Object;

    .line 204
    .line 205
    aput-object v4, v0, v1

    .line 206
    .line 207
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_1

    .line 215
    .line 216
    :cond_4
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 217
    .line 218
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    instance-of v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumArtistInfo;

    .line 223
    .line 224
    if-eqz v3, :cond_5

    .line 225
    .line 226
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 227
    .line 228
    const v4, 0x7f1305ec

    .line 229
    .line 230
    .line 231
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 236
    .line 237
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    new-array v0, v0, [Ljava/lang/Object;

    .line 246
    .line 247
    aput-object v4, v0, v1

    .line 248
    .line 249
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v0

    .line 253
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 254
    .line 255
    .line 256
    goto :goto_1

    .line 257
    :cond_5
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 258
    .line 259
    const v4, 0x7f1305ee

    .line 260
    .line 261
    .line 262
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 267
    .line 268
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    new-array v0, v0, [Ljava/lang/Object;

    .line 277
    .line 278
    aput-object v4, v0, v1

    .line 279
    .line 280
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v0

    .line 284
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 285
    .line 286
    .line 287
    goto :goto_1

    .line 288
    :cond_6
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 289
    .line 290
    invoke-virtual {v3, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 291
    .line 292
    .line 293
    move-result-object v3

    .line 294
    instance-of v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 295
    .line 296
    if-eqz v3, :cond_7

    .line 297
    .line 298
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 299
    .line 300
    const v4, 0x7f1306e9

    .line 301
    .line 302
    .line 303
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 308
    .line 309
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 310
    .line 311
    .line 312
    move-result v4

    .line 313
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v4

    .line 317
    new-array v0, v0, [Ljava/lang/Object;

    .line 318
    .line 319
    aput-object v4, v0, v1

    .line 320
    .line 321
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 326
    .line 327
    .line 328
    goto :goto_1

    .line 329
    :cond_7
    iget-object v3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 330
    .line 331
    const v4, 0x7f1306e6

    .line 332
    .line 333
    .line 334
    invoke-virtual {v2, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 339
    .line 340
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 341
    .line 342
    .line 343
    move-result v4

    .line 344
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v4

    .line 348
    new-array v0, v0, [Ljava/lang/Object;

    .line 349
    .line 350
    aput-object v4, v0, v1

    .line 351
    .line 352
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 357
    .line 358
    .line 359
    :cond_8
    :goto_1
    return-void
.end method


# virtual methods
.method public addAudioItemListIntoPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->checkSelectSize()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v3, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/AudioOptionTool;->getInstance()Lcom/auraudio/music/tools/AudioOptionTool;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mTagetName:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v5, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 24
    .line 25
    move-object v2, p1

    .line 26
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->cancelSelect()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public addBatchSelect(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->updateSelectedCount()V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public cancelSelect()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x2

    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/BatchModeTool;->closeBatchMode(I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->hideFootView()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showFootViewSelectAllView()V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    new-instance v1, LH4/D;

    .line 21
    .line 22
    sget-object v2, LH4/D;->l:Ljava/lang/String;

    .line 23
    .line 24
    const/16 v3, 0x1d

    .line 25
    .line 26
    invoke-direct {v1, v2, v3}, LH4/D;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public checkIsSelected(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public closeBatchModeWithNoRefreshUI()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 11
    .line 12
    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lcom/auraudio/music/tools/BatchModeTool;->resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showBottomPlayBar()V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-interface {v1, v0}, Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;->onBatchModeChanged(Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public filterFolderSelect(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    return-object p2

    .line 11
    :cond_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    add-int/lit8 v0, v0, -0x1

    .line 16
    .line 17
    :goto_0
    if-ltz v0, :cond_2

    .line 18
    .line 19
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Ljava/lang/Integer;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 34
    .line 35
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    new-instance v1, Ljava/lang/Integer;

    .line 42
    .line 43
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p2, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    return-object p2
.end method

.method public getBatchModeState()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 2
    .line 3
    return v0
.end method

.method public getBatchSelected()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSelectedItemSize()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public hideFootView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootView:Landroid/view/View;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mHeadView:Landroid/view/View;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showBottomPlayBar()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public initFootButtonSelectorListener(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 7

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 7
    .line 8
    iput-object p2, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootView:Landroid/view/View;

    .line 9
    .line 10
    const p1, 0x7f0a00f7

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const p1, 0x7f0a00f9

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const p1, 0x7f0a00f8

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const p1, 0x7f0a00f6

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 39
    .line 40
    if-nez p1, :cond_0

    .line 41
    .line 42
    new-instance p1, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 43
    .line 44
    invoke-direct {p1, p0}, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;-><init>(Lcom/auraudio/music/tools/BatchModeTool;)V

    .line 45
    .line 46
    .line 47
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 48
    .line 49
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    if-eqz p1, :cond_1

    .line 58
    .line 59
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/xmodule/IXModule;->myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    sget-object p2, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/xmodule/Xid;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_1

    .line 70
    .line 71
    move-object v0, p0

    .line 72
    move-object v5, p3

    .line 73
    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/tools/BatchModeTool;->initHibyLinkFootButton(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 82
    .line 83
    .line 84
    move-result v6

    .line 85
    move-object v0, p0

    .line 86
    move-object v5, p3

    .line 87
    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/tools/BatchModeTool;->initLocalFootButton(Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;Z)V

    .line 88
    .line 89
    .line 90
    :goto_0
    return-void
.end method

.method public initHeadSelectorListener(Landroid/view/View;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mHeadView:Landroid/view/View;

    .line 6
    .line 7
    new-instance v1, Lcom/auraudio/music/tools/k0;

    .line 8
    .line 9
    invoke-direct {v1}, Lcom/auraudio/music/tools/k0;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0202

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectAll:Landroid/view/View;

    .line 23
    .line 24
    const v1, 0x7f0a0a21

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Landroid/widget/TextView;

    .line 32
    .line 33
    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedCount:Landroid/widget/TextView;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    const v2, 0x7f1306e6

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/4 v2, 0x0

    .line 47
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const/4 v4, 0x1

    .line 52
    new-array v4, v4, [Ljava/lang/Object;

    .line 53
    .line 54
    aput-object v3, v4, v2

    .line 55
    .line 56
    invoke-static {v0, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 61
    .line 62
    .line 63
    const v0, 0x7f0a0a28

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Landroid/widget/TextView;

    .line 71
    .line 72
    iput-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedAll_Text:Landroid/widget/TextView;

    .line 73
    .line 74
    const v0, 0x7f0a0a26

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    iput-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCancle:Landroid/view/View;

    .line 82
    .line 83
    const v0, 0x7f0a0a27

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Landroid/widget/CheckBox;

    .line 91
    .line 92
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectedAllCheckBox:Landroid/widget/CheckBox;

    .line 93
    .line 94
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectedAllCheckBox:Landroid/widget/CheckBox;

    .line 99
    .line 100
    const v1, 0x7f0804c4

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 107
    .line 108
    if-nez p1, :cond_0

    .line 109
    .line 110
    new-instance p1, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 111
    .line 112
    invoke-direct {p1, p0}, Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;-><init>(Lcom/auraudio/music/tools/BatchModeTool;)V

    .line 113
    .line 114
    .line 115
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootViewButtonListener:Lcom/auraudio/music/tools/BatchModeTool$FootViewButtonListener;

    .line 116
    .line 117
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectAll:Landroid/view/View;

    .line 118
    .line 119
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->initSelectAll(Landroid/view/View;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCancle:Landroid/view/View;

    .line 123
    .line 124
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->initCancel(Landroid/view/View;)V

    .line 125
    .line 126
    .line 127
    return-void
.end method

.method public openBatchMode(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 1

    .line 13
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    if-eqz v0, :cond_0

    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 15
    iput-object p6, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 16
    iput-object p2, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    if-eqz p3, :cond_1

    .line 17
    invoke-virtual {p0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->initHeadSelectorListener(Landroid/view/View;)V

    :cond_1
    if-eqz p4, :cond_2

    .line 18
    invoke-virtual {p0, p1, p4, p6}, Lcom/auraudio/music/tools/BatchModeTool;->initFootButtonSelectorListener(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    :cond_2
    const/4 p2, 0x1

    .line 19
    iput-boolean p2, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 20
    iget-object p3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

    if-eqz p3, :cond_3

    invoke-interface {p3, p2}, Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;->onBatchModeChanged(Z)V

    .line 21
    :cond_3
    iput-object p5, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 22
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->initBottomPlayBar(Landroid/app/Activity;)V

    .line 23
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showFootView()V

    return-void
.end method

.method public openBatchMode(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 1

    .line 24
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    if-eqz v0, :cond_0

    return-void

    .line 25
    :cond_0
    iput-object p7, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 26
    iput-object p2, p0, Lcom/auraudio/music/tools/BatchModeTool;->mTagetName:Ljava/lang/String;

    .line 27
    iput-object p3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 28
    new-instance p2, Ljava/lang/ref/WeakReference;

    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    if-eqz p4, :cond_1

    .line 29
    invoke-virtual {p0, p4}, Lcom/auraudio/music/tools/BatchModeTool;->initHeadSelectorListener(Landroid/view/View;)V

    :cond_1
    if-eqz p5, :cond_2

    .line 30
    invoke-virtual {p0, p1, p5, p7}, Lcom/auraudio/music/tools/BatchModeTool;->initFootButtonSelectorListener(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    :cond_2
    const/4 p2, 0x1

    .line 31
    iput-boolean p2, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 32
    iget-object p3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

    if-eqz p3, :cond_3

    invoke-interface {p3, p2}, Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;->onBatchModeChanged(Z)V

    .line 33
    :cond_3
    iput-object p6, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 34
    invoke-direct {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->initBottomPlayBar(Landroid/app/Activity;)V

    .line 35
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showFootView()V

    return-void
.end method

.method public openBatchMode(Lcom/auraudio/music/smartplayer/medialist/MediaList;Landroid/view/View;Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mActivityWeakReference:Ljava/lang/ref/WeakReference;

    .line 4
    iput-object p4, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    if-eqz p2, :cond_1

    .line 6
    invoke-virtual {p0, p2}, Lcom/auraudio/music/tools/BatchModeTool;->initHeadSelectorListener(Landroid/view/View;)V

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootView:Landroid/view/View;

    if-eqz p1, :cond_2

    invoke-virtual {p0, v0, p1, p4}, Lcom/auraudio/music/tools/BatchModeTool;->initFootButtonSelectorListener(Landroid/app/Activity;Landroid/view/View;Lcom/auraudio/music/smartplayer/event/ComeFrom;)V

    :cond_2
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->isOpenBatchModeTool:Z

    .line 9
    iget-object p2, p0, Lcom/auraudio/music/tools/BatchModeTool;->mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

    if-eqz p2, :cond_3

    invoke-interface {p2, p1}, Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;->onBatchModeChanged(Z)V

    .line 10
    :cond_3
    iput-object p3, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 11
    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/BatchModeTool;->initBottomPlayBar(Landroid/app/Activity;)V

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->showFootView()V

    return-void
.end method

.method public removeBatchSelect(I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {v1, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->updateSelectedCount()V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    return p1

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    return p1
.end method

.method public removeUpdateUICallback()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public resetBatchSelected(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mMediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mList_SelectedPosition:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->updateSelectedCount()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setOnBatchModeChangedListener(Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mOnBatchModeChangedListener:Lcom/auraudio/music/tools/BatchModeTool$OnBatchModeChangedListener;

    .line 2
    .line 3
    return-void
.end method

.method public showFootView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mFootView:Landroid/view/View;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->hideBottomPlayBar()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mHeadView:Landroid/view/View;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->updateSelectedCount()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public showFootViewCancelSelectView()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectedAllCheckBox:Landroid/widget/CheckBox;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectAll:Landroid/view/View;

    .line 14
    .line 15
    const v2, 0x7f1300ed

    .line 16
    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedAll_Text:Landroid/widget/TextView;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public showFootViewSelectAllView()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getContext()Landroid/app/Activity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectedAllCheckBox:Landroid/widget/CheckBox;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v1, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mSelectAll:Landroid/view/View;

    .line 14
    .line 15
    const v2, 0x7f1305ea

    .line 16
    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mView_SelectedAll_Text:Landroid/widget/TextView;

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public toggleBatchSelec(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchSelected()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->removeBatchSelect(I)Z

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/BatchModeTool;->addBatchSelect(I)Z

    .line 20
    .line 21
    .line 22
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mComeFrom:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget-object v1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->File:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 31
    .line 32
    const/4 v0, 0x1

    .line 33
    invoke-interface {p1, v0}, Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;->callbackUpdateUI(I)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/BatchModeTool;->mCallbackUpdateUI:Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;

    .line 38
    .line 39
    invoke-interface {v0, p1}, Lcom/auraudio/music/tools/BatchModeTool$CallbackUpdateUI;->callbackUpdateSelect(I)V

    .line 40
    .line 41
    .line 42
    :goto_1
    return-void
.end method
