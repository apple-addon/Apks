.class public Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/u;


# instance fields
.field private mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

.field mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

.field private mContext:Landroid/content/Context;

.field public mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private mExplorer:Lcom/auraudio/music/tools/FileExplorer;

.field final mFileType:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field final mFile_size_limit:J

.field private mFilter:Ljava/io/FilenameFilter;

.field private mPath:Ljava/lang/String;

.field private sDcardfileList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private tag:Ljava/lang/String;

.field private tempFileExplorer:Lcom/auraudio/music/tools/FileExplorer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;Ljava/lang/String;Ljava/util/ArrayList;J)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;",
            "Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;J)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/tools/FileExplorer;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/auraudio/music/tools/FileExplorer;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 10
    .line 11
    const-string v0, "GeneratePlaylistThM3uActivityPresenter"

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->tag:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mFileType:Ljava/util/ArrayList;

    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter$1;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;)V

    .line 25
    .line 26
    .line 27
    iput-object v1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mFilter:Ljava/io/FilenameFilter;

    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    invoke-virtual {v0, p4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 40
    .line 41
    .line 42
    iput-object p3, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 43
    .line 44
    iput-wide p5, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mFile_size_limit:J

    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 47
    .line 48
    const/4 p2, 0x1

    .line 49
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileExplorer;->setShowAndroidData(Z)V

    .line 50
    .line 51
    .line 52
    return-void
.end method

.method private initRootPath()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->sDcardfileList:Ljava/util/List;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;->setdata(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 17
    .line 18
    .line 19
    const-string v0, "/"

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method private isTargetfile(Ljava/io/File;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "."

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    add-int/lit8 v0, v0, 0x1

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mFileType:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1
.end method

.method private isTheFileExit(Ljava/lang/String;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/io/File;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    :goto_0
    return p1
.end method

.method private onSelectFinsh(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "targetPath"

    .line 12
    .line 13
    invoke-virtual {v1, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p2, "dspdata_path"

    .line 17
    .line 18
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    sget-object p2, LO6/j;->j:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, p2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method private readCurrentPath()Z
    .locals 6

    .line 1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const-string v0, "/"

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-direct {p0, v1}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->isTheFileExit(Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mFilter:Ljava/io/FilenameFilter;

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    iget-wide v4, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mFile_size_limit:J

    .line 30
    .line 31
    invoke-virtual/range {v0 .. v5}, Lcom/auraudio/music/tools/FileExplorer;->setFileExplorer(Ljava/lang/String;Ljava/io/FilenameFilter;ZJ)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 37
    .line 38
    const-string v1, "storage"

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->x3(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->initRootPath()V

    .line 44
    .line 45
    .line 46
    return v2

    .line 47
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->initRootPath()V

    .line 48
    .line 49
    .line 50
    return v2
.end method


# virtual methods
.method public OnclickBackButton()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "/"

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_4

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct {v0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    const-string v2, "/storage/emulated"

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_2

    .line 44
    .line 45
    const-string v2, "/storage"

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    :goto_0
    iput-object v1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 66
    .line 67
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v1, v0}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->x3(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->prepare()V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 82
    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 88
    .line 89
    .line 90
    :goto_2
    return-void

    .line 91
    :cond_4
    :goto_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public OnclickSelcetPath()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->onSelectFinsh(Landroid/app/Activity;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public OnclickShutDownButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public listViewOnItemClick(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;->mData:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ljava/io/File;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v1, "listViewOnItemClick: file: "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const-string v1, "***"

    .line 33
    .line 34
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;->x3(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mPath:Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->prepare()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->isTargetfile(Ljava/io/File;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->passBackData(Landroid/app/Activity;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->tag:Ljava/lang/String;

    .line 83
    .line 84
    new-instance v1, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    const-string v2, "select file path: "

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    :goto_0
    return-void
.end method

.method public passBackData(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroid/os/Bundle;

    .line 7
    .line 8
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "targetPath"

    .line 12
    .line 13
    invoke-virtual {v1, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p2, "dspdata_path"

    .line 17
    .line 18
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    sget-object p2, LO6/j;->i:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, p2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    invoke-static {p1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/DspFileSelectActivity;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public prepare()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->readCurrentPath()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter$3;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/DspFileSelectActivityPresenter;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/FileExplorer;->getAllData(Lcom/auraudio/music/tools/SortCallback;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method
