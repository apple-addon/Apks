.class public Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/S;


# static fields
.field public static final ScanAudioAction:Ljava/lang/String; = "ScanAudioAction"

.field public static final ScanAudioRequestCode:I = 0x22b8


# instance fields
.field private currentChecked:I

.field private isClickBack:Z

.field private isFullChecked:Z

.field private isShowBackIcon:Z

.field private listViewPosition:I

.field private mActivity:Landroid/app/Activity;

.field private mDirList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

.field private mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

.field private mOldPosition:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

.field private mScanIntent:Landroid/content/Intent;

.field private mSelectList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mView:Lt5/S$a;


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
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mOldPosition:Ljava/util/List;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 27
    .line 28
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 29
    .line 30
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isClickBack:Z

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 34
    .line 35
    iput v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->listViewPosition:I

    .line 36
    .line 37
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$208(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$210(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)I
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$302(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$400(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Lt5/S$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->doScanStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mediaList2ArrayList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;Ljava/util/List;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->updateFileList(Ljava/util/List;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkListBack()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    iput-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 16
    .line 17
    const-string v3, "/"

    .line 18
    .line 19
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    if-nez v4, :cond_4

    .line 24
    .line 25
    const-string v4, "/storage"

    .line 26
    .line 27
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-nez v5, :cond_4

    .line 32
    .line 33
    const-string v5, "\\"

    .line 34
    .line 35
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const/4 v1, 0x1

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_2

    .line 63
    .line 64
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 74
    .line 75
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mOldPosition:Ljava/util/List;

    .line 76
    .line 77
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_3

    .line 82
    .line 83
    iput v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->listViewPosition:I

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mOldPosition:Ljava/util/List;

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    sub-int/2addr v2, v1

    .line 93
    invoke-interface {v0, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Ljava/lang/Integer;

    .line 98
    .line 99
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iput v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->listViewPosition:I

    .line 104
    .line 105
    :cond_4
    :goto_1
    return-void
.end method

.method private doScanStart()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->saveCurrentPath()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->saveSelectPath()V

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->setScanIntent(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method private initCheckBox()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;

    .line 4
    .line 5
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lt5/S$a;->setCheckBoxClickListener(Lt5/S$b;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private initDirList(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-lez v1, :cond_3

    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_3

    .line 51
    .line 52
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Ljava/lang/String;

    .line 57
    .line 58
    const/4 v4, 0x1

    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_2

    .line 66
    .line 67
    iput-boolean v4, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 68
    .line 69
    :cond_2
    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_1

    .line 74
    .line 75
    iget v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 76
    .line 77
    add-int/2addr v3, v4

    .line 78
    iput v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 82
    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    iput v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 90
    .line 91
    :cond_4
    return-object p1
.end method

.method private initExplorer()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->currentProvider()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "media_explorer"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->hasFeature(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;->feature(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/Feature;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/Feature;->func()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->registerExplorerListener()V

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method private initMemoryPath()V
    .locals 3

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mOldPosition:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->getLastSelectPath()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->getCurrentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const/4 v2, 0x0

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    iput-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 28
    .line 29
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->getPathsFromRoot()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->getRootName()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->updateFileList(Ljava/util/List;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->checkIsRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iput-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 48
    .line 49
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 50
    .line 51
    invoke-virtual {v0, v1, v2, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

.method private mediaList2ArrayList(Lcom/auraudio/music/smartplayer/medialist/MediaList;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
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
    if-eqz p1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "."

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_0

    .line 40
    .line 41
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-object v0
.end method

.method private onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->mediaPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method private registerExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$4;-><init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->registerMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private registerProviderListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$5;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$5;-><init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->registerMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method private saveCurrentPath()V
    .locals 3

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 16
    .line 17
    xor-int/lit8 v2, v2, 0x1

    .line 18
    .line 19
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->saveCurrentPath(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private saveSelectPath()V
    .locals 2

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->saveSelectPath(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private setScanIntent(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mScanIntent:Landroid/content/Intent;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mScanIntent:Landroid/content/Intent;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mScanIntent:Landroid/content/Intent;

    .line 13
    .line 14
    const-string v1, "ScanAudioAction"

    .line 15
    .line 16
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 20
    .line 21
    const/4 v0, -0x1

    .line 22
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mScanIntent:Landroid/content/Intent;

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private unregisterExplorerListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorerListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->removeMediaExplorerEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$MediaExplorerEventListener;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private unregisterProviderListener()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mProviderListener:Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->removeMediaProviderEventListener(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method private updateDatas(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZZ)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private updateFileList(Ljava/util/List;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->initDirList(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 10
    .line 11
    iget-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 12
    .line 13
    invoke-interface {v0, p1, v1, v2}, Lt5/S$a;->W1(Ljava/util/List;Ljava/util/List;Z)V

    .line 14
    .line 15
    .line 16
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isClickBack:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    iput-boolean p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isClickBack:Z

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 24
    .line 25
    iget v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->listViewPosition:I

    .line 26
    .line 27
    invoke-interface {p1, v0}, Lt5/S$a;->y1(I)V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-boolean p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 35
    .line 36
    invoke-interface {v0, p1, p2}, Lt5/S$a;->j1(ZLjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 41
    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->getRootName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {p2, p1, v0}, Lt5/S$a;->j1(ZLjava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method


# virtual methods
.method public getIsChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 2
    .line 3
    return v0
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->saveSelectPath()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->saveCurrentPath()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onClickBackButton()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "ScanAppointActivityP"

    .line 10
    .line 11
    const-string v1, "On Click back button failed, Explorer current path is null."

    .line 12
    .line 13
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    const/4 v0, 0x1

    .line 18
    iput-boolean v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isClickBack:Z

    .line 19
    .line 20
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->checkListBack()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->currentPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->checkIsBelongToRoot(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/4 v2, 0x0

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    iput-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 45
    .line 46
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->getPathsFromRoot()Ljava/util/List;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->getRootName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-direct {p0, v1, v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->updateFileList(Ljava/util/List;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mExplorer:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 59
    .line 60
    invoke-virtual {v0, v2, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->back(ZZ)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    iput-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 67
    .line 68
    :cond_2
    :goto_0
    return-void
.end method

.method public onClickCancel()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_5

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    const-string v2, "/"

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const/4 v2, 0x0

    .line 44
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 45
    .line 46
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-ge v2, v3, :cond_4

    .line 51
    .line 52
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_1

    .line 65
    .line 66
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v3, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    add-int/lit8 v2, v2, -0x1

    .line 72
    .line 73
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    new-instance v0, Ljava/lang/Exception;

    .line 83
    .line 84
    const-string v2, "mDirList.get(0).parent() is null!"

    .line 85
    .line 86
    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 90
    .line 91
    .line 92
    :cond_4
    :goto_2
    iput-boolean v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 93
    .line 94
    iput v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 95
    .line 96
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 97
    .line 98
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 99
    .line 100
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 101
    .line 102
    invoke-interface {v0, v2, v3, v1}, Lt5/S$a;->W1(Ljava/util/List;Ljava/util/List;Z)V

    .line 103
    .line 104
    .line 105
    :cond_5
    return-void
.end method

.method public onClickCloseButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onClickSelectAll()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    const-string v0, "onClickSelectAll parentMediaPath is null"

    .line 29
    .line 30
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_1
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    const-string v0, "onClickSelectAll parentPath is null"

    .line 44
    .line 45
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    const/4 v2, 0x0

    .line 50
    :goto_0
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    const/4 v4, 0x1

    .line 57
    if-ge v2, v3, :cond_4

    .line 58
    .line 59
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    check-cast v3, Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_3

    .line 72
    .line 73
    iget-object v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v3, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    add-int/lit8 v2, v2, -0x1

    .line 79
    .line 80
    :cond_3
    add-int/2addr v2, v4

    .line 81
    goto :goto_0

    .line 82
    :cond_4
    iget-boolean v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isShowBackIcon:Z

    .line 83
    .line 84
    if-eqz v2, :cond_6

    .line 85
    .line 86
    const-string v2, "/"

    .line 87
    .line 88
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-eqz v2, :cond_5

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_5
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 96
    .line 97
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_6
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-ge v1, v0, :cond_7

    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 116
    .line 117
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 118
    .line 119
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    add-int/lit8 v1, v1, 0x1

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_7
    :goto_2
    iput-boolean v4, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 130
    .line 131
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 132
    .line 133
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    iput v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->currentChecked:I

    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 140
    .line 141
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 142
    .line 143
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 144
    .line 145
    iget-boolean v3, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->isFullChecked:Z

    .line 146
    .line 147
    invoke-interface {v0, v1, v2, v3}, Lt5/S$a;->W1(Ljava/util/List;Ljava/util/List;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 148
    .line 149
    .line 150
    goto :goto_4

    .line 151
    :goto_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    :cond_8
    :goto_4
    return-void
.end method

.method public onDestory()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->unregisterExplorerListener()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->unregisterProviderListener()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onItemClick(Landroid/view/View;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mDirList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->isDirectory()Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_1

    .line 17
    .line 18
    iget-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mOldPosition:Ljava/util/List;

    .line 19
    .line 20
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    invoke-interface {p2, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->onClickFolder(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    return-void
.end method

.method public onItemLongClick(Landroid/view/View;I)V
    .locals 0

    return-void
.end method

.method public onScanStart()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mSelectList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->doScanStart()V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, LP6/A;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 16
    .line 17
    const v2, 0x7f140154

    .line 18
    .line 19
    .line 20
    const/16 v3, 0x60

    .line 21
    .line 22
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 30
    .line 31
    iget-object v2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 32
    .line 33
    const v3, 0x7f130731

    .line 34
    .line 35
    .line 36
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 44
    .line 45
    new-instance v2, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$2;

    .line 46
    .line 47
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;LP6/A;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    iget-object v1, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 54
    .line 55
    new-instance v2, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$3;

    .line 56
    .line 57
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;LP6/A;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, LP6/A;->show()V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void
.end method

.method public setView(Lt5/S$a;Landroid/app/Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mView:Lt5/S$a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->initExplorer()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->initMemoryPath()V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->initCheckBox()V

    .line 12
    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->registerProviderListener()V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->setScanIntent(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public updateData()V
    .locals 2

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
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/LocalScanFile;->clearPathsFromRoot()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/ScanAppointActivityPresenter;->initMemoryPath()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
