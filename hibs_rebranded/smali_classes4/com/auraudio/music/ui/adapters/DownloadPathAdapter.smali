.class public Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;,
        Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;
    }
.end annotation


# instance fields
.field public STATE_DELETE:I

.field public STATE_NORMAL:I

.field public final TAG:Ljava/lang/String;

.field audioFiles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

.field public currentpaths:[Ljava/lang/String;

.field private dialogAdapter:Lcom/auraudio/music/ui/adapters/DialogAdapter;

.field dirFiles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private fileStructure:Lcom/auraudio/music/tools/FileStructure;

.field public filepathss:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public filterFiles:[Ljava/io/File;

.field public isEsMode:Z

.field public itemsList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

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

.field public mDialog:LP6/A;

.field private mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

.field private mHandler:Landroid/os/Handler;

.field private mInflater:Landroid/view/LayoutInflater;

.field private mResources:Landroid/content/res/Resources;

.field public mSelectedItemPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public mSelectedPositionMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public maps:Landroid/util/SparseBooleanArray;

.field final supportTypeArray:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/ListView;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;-><init>(Landroid/content/Context;)V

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 24
    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 31
    .line 32
    new-instance v0, Landroid/util/SparseBooleanArray;

    .line 33
    .line 34
    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 38
    .line 39
    const-string v0, "DownloadPathAdapter"

    .line 40
    .line 41
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->TAG:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    new-array v1, v0, [Ljava/lang/String;

    .line 48
    .line 49
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->supportTypeArray:[Ljava/lang/String;

    .line 50
    .line 51
    new-instance v1, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->dirFiles:Ljava/util/List;

    .line 57
    .line 58
    new-instance v1, Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 61
    .line 62
    .line 63
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->audioFiles:Ljava/util/List;

    .line 64
    .line 65
    iput v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->STATE_NORMAL:I

    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    iput v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->STATE_DELETE:I

    .line 69
    .line 70
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->isEsMode:Z

    .line 71
    .line 72
    new-instance v0, Landroid/os/Handler;

    .line 73
    .line 74
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mHandler:Landroid/os/Handler;

    .line 78
    .line 79
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 80
    .line 81
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->initFileTool()V

    .line 82
    .line 83
    .line 84
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 85
    .line 86
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 87
    .line 88
    .line 89
    move-result-object p2

    .line 90
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 91
    .line 92
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 93
    .line 94
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mResources:Landroid/content/res/Resources;

    .line 99
    .line 100
    new-instance p2, Lcom/auraudio/music/tools/FileStructure;

    .line 101
    .line 102
    invoke-direct {p2, p1}, Lcom/auraudio/music/tools/FileStructure;-><init>(Landroid/content/Context;)V

    .line 103
    .line 104
    .line 105
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    .line 106
    .line 107
    new-instance p1, Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 110
    .line 111
    .line 112
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filepathss:Ljava/util/List;

    .line 113
    .line 114
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->checkIsInRootPath(Ljava/io/File;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Landroid/content/res/Resources;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mResources:Landroid/content/res/Resources;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)Lcom/auraudio/music/tools/FileManagementTool;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->rename(Ljava/io/File;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$600(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->createFolder(Ljava/io/File;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->createFolder(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private checkIsInRootPath(Ljava/io/File;)Z
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "/sdcard"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    return v2

    .line 19
    :cond_0
    const-string v1, "/storage"

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v3, 0x1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    return v3

    .line 29
    :cond_1
    new-instance v1, Ljava/io/File;

    .line 30
    .line 31
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Ljava/io/File;

    .line 35
    .line 36
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    return v3

    .line 46
    :cond_2
    new-instance v1, Ljava/io/File;

    .line 47
    .line 48
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    const-string v1, "/"

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    return v3

    .line 64
    :cond_3
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    const-string v0, "/storage/emulated"

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    return v3

    .line 81
    :cond_4
    return v2
.end method

.method private createFolder(Ljava/io/File;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->createDialog(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method private createFolder(Ljava/lang/String;)Z
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->createDialog(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method private initFileTool()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;

    .line 6
    .line 7
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$6;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/tools/FileManagementTool;-><init>(Landroid/content/Context;Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 14
    .line 15
    return-void
.end method

.method private rename(Ljava/io/File;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/tools/FileManagementTool;->renameDialog(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private updata(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->dirFiles:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->audioFiles:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 13
    .line 14
    .line 15
    if-eqz p1, :cond_3

    .line 16
    .line 17
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-lez v1, :cond_2

    .line 26
    .line 27
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 42
    .line 43
    new-instance v2, Ljava/io/File;

    .line 44
    .line 45
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 46
    .line 47
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->dirFiles:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filterFile(Ljava/lang/String;)[Ljava/io/File;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filterFiles:[Ljava/io/File;

    .line 69
    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filepathss:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {p1, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filterFiles:[Ljava/io/File;

    .line 78
    .line 79
    array-length v0, p1

    .line 80
    const/4 v1, 0x0

    .line 81
    :goto_1
    if-ge v1, v0, :cond_3

    .line 82
    .line 83
    aget-object v2, p1, v1

    .line 84
    .line 85
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->audioFiles:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->filepathss:Ljava/util/List;

    .line 91
    .line 92
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    add-int/lit8 v1, v1, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    return-void
.end method


# virtual methods
.method public checkSamplePartition(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/tools/FileManagementTool;->checkIsInSamplePartition(Ljava/lang/String;Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_8

    .line 9
    .line 10
    const-string v0, "/"

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    array-length v2, v2

    .line 17
    new-array v2, v2, [Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    array-length v2, v2

    .line 24
    new-array v2, v2, [Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    return v1

    .line 37
    :cond_0
    if-nez v0, :cond_1

    .line 38
    .line 39
    return v1

    .line 40
    :cond_1
    array-length v3, v2

    .line 41
    const/4 v4, 0x0

    .line 42
    :goto_0
    const-string v5, "FileAdaopter   "

    .line 43
    .line 44
    if-ge v4, v3, :cond_2

    .line 45
    .line 46
    aget-object v6, v2, v4

    .line 47
    .line 48
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 49
    .line 50
    new-instance v8, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-virtual {v7, v5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    add-int/lit8 v4, v4, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    array-length v3, v0

    .line 72
    const/4 v4, 0x0

    .line 73
    :goto_1
    if-ge v4, v3, :cond_3

    .line 74
    .line 75
    aget-object v6, v0, v4

    .line 76
    .line 77
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 78
    .line 79
    new-instance v8, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v7, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    add-int/lit8 v4, v4, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    const-string v3, "/storage/emulated"

    .line 101
    .line 102
    invoke-virtual {p1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_5

    .line 107
    .line 108
    invoke-virtual {p2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_5

    .line 113
    .line 114
    array-length p1, v2

    .line 115
    const/4 p2, 0x4

    .line 116
    if-le p1, p2, :cond_7

    .line 117
    .line 118
    array-length p1, v0

    .line 119
    if-le p1, p2, :cond_7

    .line 120
    .line 121
    const/4 p1, 0x0

    .line 122
    :goto_2
    if-ge p1, p2, :cond_7

    .line 123
    .line 124
    aget-object v3, v2, p1

    .line 125
    .line 126
    aget-object v4, v0, p1

    .line 127
    .line 128
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    if-nez v3, :cond_4

    .line 133
    .line 134
    return v1

    .line 135
    :cond_4
    add-int/lit8 p1, p1, 0x1

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_5
    array-length p1, v2

    .line 139
    const/4 p2, 0x3

    .line 140
    if-lt p1, p2, :cond_7

    .line 141
    .line 142
    array-length p1, v0

    .line 143
    if-lt p1, p2, :cond_7

    .line 144
    .line 145
    const/4 p1, 0x0

    .line 146
    :goto_3
    if-ge p1, p2, :cond_7

    .line 147
    .line 148
    aget-object v3, v2, p1

    .line 149
    .line 150
    aget-object v4, v0, p1

    .line 151
    .line 152
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    if-nez v3, :cond_6

    .line 157
    .line 158
    return v1

    .line 159
    :cond_6
    add-int/lit8 p1, p1, 0x1

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_7
    const/4 p1, 0x1

    .line 163
    return p1

    .line 164
    :cond_8
    return v1
.end method

.method public filterFile(Ljava/lang/String;)[Ljava/io/File;
    .locals 1

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$3;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$3;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_1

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
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0

    .line 19
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public getDirPathList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->dirFiles:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFileList(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/io/File;",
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
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-lez v1, :cond_0

    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 29
    .line 30
    new-instance v2, Ljava/io/File;

    .line 31
    .line 32
    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getSelectedPathList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSelectedPositionmap()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 7

    .line 1
    const p3, 0x7f0a06cc

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 8
    .line 9
    const v1, 0x7f0d01a2

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-virtual {v1, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    invoke-static {p2, p3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object p3

    .line 28
    check-cast p3, Landroid/widget/ImageView;

    .line 29
    .line 30
    const v1, 0x7f0a04b4

    .line 31
    .line 32
    .line 33
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/widget/ImageView;

    .line 38
    .line 39
    const v2, 0x7f0a04b5

    .line 40
    .line 41
    .line 42
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Landroid/widget/TextView;

    .line 47
    .line 48
    const v3, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-static {p2, v3}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Landroid/widget/TextView;

    .line 56
    .line 57
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-ge p1, v4, :cond_2

    .line 64
    .line 65
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 66
    .line 67
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    if-eqz v4, :cond_2

    .line 72
    .line 73
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 74
    .line 75
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    check-cast v4, Ljava/io/File;

    .line 80
    .line 81
    const v5, 0x7f0a04b3

    .line 82
    .line 83
    .line 84
    invoke-static {p2, v5}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    check-cast v5, Landroid/widget/CheckBox;

    .line 89
    .line 90
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 91
    .line 92
    invoke-virtual {v6, p1}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    invoke-virtual {v5, p1}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2, v0, v0, v0, v0}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 100
    .line 101
    .line 102
    const/16 p1, 0x8

    .line 103
    .line 104
    invoke-virtual {v5, p1}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    const/4 p1, 0x0

    .line 108
    invoke-virtual {p3, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v4}, Ljava/io/File;->isDirectory()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_1

    .line 116
    .line 117
    const p1, 0x7f0802f9

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    const p1, 0x7f080492

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 128
    .line 129
    .line 130
    :goto_0
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    :cond_2
    return-object p2
.end method

.method public myFile_onkeyback()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->currentpaths:[Ljava/lang/String;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    array-length v3, v1

    .line 11
    const/4 v4, 0x0

    .line 12
    :goto_0
    if-ge v4, v3, :cond_1

    .line 13
    .line 14
    aget-object v5, v1, v4

    .line 15
    .line 16
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-eqz v5, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->currentpaths:[Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata([Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    return v2

    .line 28
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-string v1, "/"

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    const/4 v4, 0x1

    .line 38
    if-nez v3, :cond_3

    .line 39
    .line 40
    const-string v3, ""

    .line 41
    .line 42
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    array-length v3, v1

    .line 54
    sub-int/2addr v3, v4

    .line 55
    aget-object v1, v1, v3

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    add-int/2addr v1, v4

    .line 62
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    sub-int/2addr v3, v1

    .line 67
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/4 v1, 0x0

    .line 72
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;)V

    .line 73
    .line 74
    .line 75
    return v2

    .line 76
    :cond_3
    :goto_1
    return v4
.end method

.method public setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileStructure;->getFolderForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object p1

    if-nez p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    const-string v0, "/"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/FileStructure;->getFolderForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object p1

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->updata(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 4
    invoke-static {}, Lcom/auraudio/music/sortlistview/a;->O()Lcom/auraudio/music/sortlistview/a;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->dirFiles:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->audioFiles:Ljava/util/List;

    new-instance v2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;

    invoke-direct {v2, p0, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SortStatusCallback;)V

    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/sortlistview/a;->J(Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V

    return-void
.end method

.method public setdata(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 14
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 16
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->maps:Landroid/util/SparseBooleanArray;

    invoke-virtual {v1, v0, p1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    .line 20
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    :cond_1
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    return-void
.end method

.method public setdata([Ljava/lang/String;)V
    .locals 5

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->currentpaths:[Ljava/lang/String;

    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>()V

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 8
    const-string v1, ""

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 9
    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, p1, v2

    .line 10
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    invoke-virtual {v4, v3}, Lcom/auraudio/music/tools/FileStructure;->getFolderForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v3

    if-eqz v3, :cond_0

    .line 11
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 12
    :cond_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->updata(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 13
    invoke-static {}, Lcom/auraudio/music/sortlistview/a;->O()Lcom/auraudio/music/sortlistview/a;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->dirFiles:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->audioFiles:Ljava/util/List;

    new-instance v2, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$2;

    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)V

    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/sortlistview/a;->J(Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V

    return-void
.end method

.method public showOptionMenu(ILjava/io/File;)V
    .locals 6

    .line 1
    invoke-virtual {p2}, Ljava/io/File;->isDirectory()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/io/File;->isFile()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v0, -0x1

    .line 15
    if-eq p1, v0, :cond_2

    .line 16
    .line 17
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v3, ""

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v1, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/io/File;->isFile()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const-string v2, "b"

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 48
    .line 49
    new-instance v3, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 71
    .line 72
    new-instance v3, Ljava/lang/StringBuilder;

    .line 73
    .line 74
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 88
    .line 89
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    :cond_2
    :goto_0
    new-instance v1, LP6/A;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 95
    .line 96
    const v3, 0x7f140154

    .line 97
    .line 98
    .line 99
    const/4 v4, 0x1

    .line 100
    invoke-direct {v1, v2, v3, v4}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 101
    .line 102
    .line 103
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 104
    .line 105
    invoke-virtual {v1, v4}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 109
    .line 110
    const v2, 0x7f0d00e4

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, v2}, LP6/A;->o(I)V

    .line 114
    .line 115
    .line 116
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 117
    .line 118
    invoke-virtual {v1}, LP6/A;->s()Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    const v2, 0x7f0a0258

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Landroid/widget/ListView;

    .line 130
    .line 131
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 132
    .line 133
    iget-object v3, v2, LP6/A;->c:Landroid/widget/TextView;

    .line 134
    .line 135
    iget-object v2, v2, LP6/A;->f:Landroid/widget/TextView;

    .line 136
    .line 137
    new-instance v5, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$4;

    .line 138
    .line 139
    invoke-direct {v5, p0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$4;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 153
    .line 154
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2}, Ljava/io/File;->isDirectory()Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-nez v2, :cond_3

    .line 162
    .line 163
    if-ne p1, v0, :cond_4

    .line 164
    .line 165
    :cond_3
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 166
    .line 167
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 168
    .line 169
    const v5, 0x7f1301c5

    .line 170
    .line 171
    .line 172
    invoke-static {v3, v5}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v3

    .line 176
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    if-eq p1, v0, :cond_4

    .line 180
    .line 181
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 182
    .line 183
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 184
    .line 185
    const v3, 0x7f1301de

    .line 186
    .line 187
    .line 188
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 196
    .line 197
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 198
    .line 199
    const v3, 0x7f13058c

    .line 200
    .line 201
    .line 202
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    :cond_4
    new-instance v0, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 210
    .line 211
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mContext:Landroid/content/Context;

    .line 212
    .line 213
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->itemsList:Ljava/util/List;

    .line 214
    .line 215
    invoke-direct {v0, v2, v3}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 216
    .line 217
    .line 218
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->dialogAdapter:Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 219
    .line 220
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 221
    .line 222
    .line 223
    new-instance v0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;

    .line 224
    .line 225
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$5;-><init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;ILjava/io/File;)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {v1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 229
    .line 230
    .line 231
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 232
    .line 233
    invoke-virtual {p1, v4}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 234
    .line 235
    .line 236
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 237
    .line 238
    invoke-virtual {p1}, LP6/A;->show()V

    .line 239
    .line 240
    .line 241
    return-void
.end method
