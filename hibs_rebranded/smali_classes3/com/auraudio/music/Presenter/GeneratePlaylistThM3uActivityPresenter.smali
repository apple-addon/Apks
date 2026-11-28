.class public Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/y;


# instance fields
.field private mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

.field mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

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
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;Ljava/lang/String;)V
    .locals 1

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
    iput-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 10
    .line 11
    const-string v0, "GeneratePlaylistThM3uActivityPresenter"

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->tag:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$1;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$1;-><init>(Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mFilter:Ljava/io/FilenameFilter;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 23
    .line 24
    iput-object p2, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 25
    .line 26
    iput-object p3, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mPath:Ljava/lang/String;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-virtual {p1, p2}, Lcom/auraudio/music/tools/FileExplorer;->setShowAndroidData(Z)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method private initRootPath()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/FileTools;->initSDcardList(Landroid/content/Context;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->sDcardfileList:Ljava/util/List;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;->setdata(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method private isM3ufile(Ljava/io/File;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, ".m3u"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/io/File;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, ".m3u8"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 29
    :goto_1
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

.method private readCurrentPath()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mPath:Ljava/lang/String;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const-string v3, "tag-n 1-18 GeneratePlaylistThM3uActivityPresenter menoryPathString :"

    .line 11
    .line 12
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    const/4 v2, 0x0

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    const-string v1, "/"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    invoke-direct {p0, v0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->isTheFileExit(Ljava/lang/String;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mFilter:Ljava/io/FilenameFilter;

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    invoke-virtual {v1, v0, v2, v3}, Lcom/auraudio/music/tools/FileExplorer;->setFileExplorer(Ljava/lang/String;Ljava/io/FilenameFilter;Z)V

    .line 52
    .line 53
    .line 54
    return v3

    .line 55
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 56
    .line 57
    const-string v1, "storage"

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->x3(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->initRootPath()V

    .line 63
    .line 64
    .line 65
    return v2

    .line 66
    :cond_1
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->initRootPath()V

    .line 67
    .line 68
    .line 69
    return v2
.end method


# virtual methods
.method public OnclickBackButton()V
    .locals 3

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mPath:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    const-string v1, "/storage/emulated"

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    const-string v1, "/storage"

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mPath:Ljava/lang/String;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    :goto_0
    const-string v1, "/"

    .line 47
    .line 48
    iput-object v1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mPath:Ljava/lang/String;

    .line 49
    .line 50
    :goto_1
    iget-object v1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v1, v0}, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->x3(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->prepare()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 63
    .line 64
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 69
    .line 70
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 71
    .line 72
    .line 73
    :goto_2
    return-void
.end method

.method public OnclickShutDownButton()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;->x3(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mPath:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->prepare()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->isM3ufile(Ljava/io/File;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->passBackData(Landroid/app/Activity;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->tag:Ljava/lang/String;

    .line 57
    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v2, "select m3u file path: "

    .line 64
    .line 65
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-static {v0, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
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
    const-string v2, "Selectedm3uFilepath"

    .line 12
    .line 13
    invoke-virtual {v1, v2, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p2, "SelectResult"

    .line 17
    .line 18
    invoke-virtual {v0, p2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const/16 p2, 0xc

    .line 22
    .line 23
    invoke-virtual {p1, p2, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mActivity:Lcom/auraudio/music/Activity/Activity3/GeneratePlaylistThM3uActivity;

    .line 27
    .line 28
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public prepare()V
    .locals 2

    .line 1
    new-instance v0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$2;-><init>(Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->readCurrentPath()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$3;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$3;-><init>(Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;)V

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
