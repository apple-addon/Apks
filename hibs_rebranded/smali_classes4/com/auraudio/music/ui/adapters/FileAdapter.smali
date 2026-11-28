.class public Lcom/auraudio/music/ui/adapters/FileAdapter;
.super Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/FileAdapter$InnerHandler;,
        Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;,
        Lcom/auraudio/music/ui/adapters/FileAdapter$SonginfoOnclickListener;,
        Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;
    }
.end annotation


# instance fields
.field public STATE_COPY:I

.field public STATE_CUT:I

.field public STATE_DELETE:I

.field public STATE_NORMAL:I

.field public STATE_PASTER:I

.field private TAG:Ljava/lang/String;

.field private audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field audioFiles:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public checkbox_isvisible:Z

.field private copyDatas:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private counts:I

.field private curPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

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

.field private fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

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

.field private filter_file:Z

.field public isDownloadFragment:Z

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

.field private mAddToList:Landroid/widget/TextView;

.field private mCancle:Landroid/widget/TextView;

.field private mContext:Landroid/content/Context;

.field private mCurrentState:I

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

.field private mFootView:Landroid/view/View;

.field private mHandler:Landroid/os/Handler;

.field private mInflater:Landroid/view/LayoutInflater;

.field private mLineView:Landroid/view/View;

.field private mLineView_More:Landroid/view/View;

.field private mList_Copy:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mMore:Landroid/widget/TextView;

.field private mResources:Landroid/content/res/Resources;

.field private mSelectAll:Landroid/widget/TextView;

.field private mSelectedItem:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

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

.field private mUpdateListener:Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;

.field public maps:Landroid/util/SparseBooleanArray;

.field private tempPlayList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/widget/ListView;)V
    .locals 3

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 24
    .line 25
    new-instance v0, Ljava/util/HashMap;

    .line 26
    .line 27
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 31
    .line 32
    new-instance v0, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->copyDatas:Ljava/util/List;

    .line 38
    .line 39
    const/4 v0, 0x0

    .line 40
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 41
    .line 42
    new-instance v1, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 48
    .line 49
    new-instance v1, Landroid/util/SparseBooleanArray;

    .line 50
    .line 51
    invoke-direct {v1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 55
    .line 56
    new-instance v1, Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->tempPlayList:Ljava/util/List;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 65
    .line 66
    const-string v2, "FileAdapter"

    .line 67
    .line 68
    iput-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->TAG:Ljava/lang/String;

    .line 69
    .line 70
    iput-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 71
    .line 72
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 73
    .line 74
    new-instance v2, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->dirFiles:Ljava/util/List;

    .line 80
    .line 81
    new-instance v2, Ljava/util/ArrayList;

    .line 82
    .line 83
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 84
    .line 85
    .line 86
    iput-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audioFiles:Ljava/util/List;

    .line 87
    .line 88
    iput v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_NORMAL:I

    .line 89
    .line 90
    const/4 v2, 0x1

    .line 91
    iput v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_COPY:I

    .line 92
    .line 93
    const/4 v2, 0x2

    .line 94
    iput v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_CUT:I

    .line 95
    .line 96
    const/4 v2, 0x3

    .line 97
    iput v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_DELETE:I

    .line 98
    .line 99
    const/4 v2, 0x4

    .line 100
    iput v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_PASTER:I

    .line 101
    .line 102
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 103
    .line 104
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isEsMode:Z

    .line 105
    .line 106
    new-instance v0, Lcom/auraudio/music/ui/adapters/FileAdapter$InnerHandler;

    .line 107
    .line 108
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter$InnerHandler;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Lcom/auraudio/music/ui/adapters/FileAdapter$1;)V

    .line 109
    .line 110
    .line 111
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mHandler:Landroid/os/Handler;

    .line 112
    .line 113
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 114
    .line 115
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->initFileTool()V

    .line 116
    .line 117
    .line 118
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->mListView:Landroid/widget/ListView;

    .line 119
    .line 120
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 121
    .line 122
    .line 123
    move-result-object p2

    .line 124
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 125
    .line 126
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 127
    .line 128
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 133
    .line 134
    new-instance p2, Lcom/auraudio/music/tools/FileStructure;

    .line 135
    .line 136
    invoke-direct {p2, p1}, Lcom/auraudio/music/tools/FileStructure;-><init>(Landroid/content/Context;)V

    .line 137
    .line 138
    .line 139
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    .line 140
    .line 141
    new-instance p1, Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 144
    .line 145
    .line 146
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 147
    .line 148
    new-instance p1, Lcom/auraudio/music/ui/fragment/R1;

    .line 149
    .line 150
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 151
    .line 152
    invoke-direct {p1, p2, p0, v1}, Lcom/auraudio/music/ui/fragment/R1;-><init>(Landroid/content/Context;Landroid/widget/BaseAdapter;Lcom/auraudio/music/ui/fragment/R1$c;)V

    .line 153
    .line 154
    .line 155
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->fileExplorer:Lcom/auraudio/music/tools/FileExplorer;

    .line 160
    .line 161
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mHandler:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1002(Lcom/auraudio/music/ui/adapters/FileAdapter;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCurrentState:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->copy(Ljava/io/File;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->rename(Ljava/io/File;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->createFolder(Ljava/io/File;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->createFolder(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$1500(Lcom/auraudio/music/ui/adapters/FileAdapter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->paster()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1700(Lcom/auraudio/music/ui/adapters/FileAdapter;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->counts:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1800(Lcom/auraudio/music/ui/adapters/FileAdapter;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$1900(Lcom/auraudio/music/ui/adapters/FileAdapter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->updateRenamePlaylist()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;)Z
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkIsInRootPath(Ljava/io/File;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$2000(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$300(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$400(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/ui/adapters/FileAdapter;)Landroid/content/res/Resources;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/ui/adapters/FileAdapter;)Lcom/auraudio/music/tools/FileManagementTool;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$802(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->copyDatas:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$900(Lcom/auraudio/music/ui/adapters/FileAdapter;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getFolderListDatas()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method private copy(Ljava/io/File;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 11
    .line 12
    :cond_0
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 13
    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 25
    .line 26
    if-nez p1, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 30
    .line 31
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_4

    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Ljava/lang/String;

    .line 51
    .line 52
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 64
    .line 65
    const v0, 0x7f1305e7

    .line 66
    .line 67
    .line 68
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 69
    .line 70
    .line 71
    iget p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_NORMAL:I

    .line 72
    .line 73
    iput p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCurrentState:I

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_2
    return-void
.end method

.method private createFolder(Ljava/io/File;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->createDialog(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method private createFolder(Ljava/lang/String;)Z
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileManagementTool;->createDialog(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method private getFolderListDatas()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->copyDatas:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-boolean v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 12
    .line 13
    if-nez v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Ljava/io/File;

    .line 32
    .line 33
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    return-object v0

    .line 38
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 39
    .line 40
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_2

    .line 49
    .line 50
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    check-cast v2, Ljava/io/File;

    .line 55
    .line 56
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    return-object v0
.end method

.method private getIsoInfo(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/hiby/music/sdk/MediaInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getIsoMediaInfoList(Ljava/lang/String;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method private getSelectedPositionMapPosition(Ljava/lang/String;)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 11
    .line 12
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    return v0

    .line 27
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p1, -0x1

    .line 31
    return p1
.end method

.method private initFileTool()V
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/FileManagementTool;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    new-instance v2, Lcom/auraudio/music/ui/adapters/FileAdapter$9;

    .line 6
    .line 7
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/adapters/FileAdapter$9;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/tools/FileManagementTool;-><init>(Landroid/content/Context;Lcom/auraudio/music/tools/FileManagementTool$FileOperationCallback;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 14
    .line 15
    return-void
.end method

.method private loadCurrentSongPosition()V
    .locals 0

    return-void
.end method

.method private paster()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 15
    .line 16
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 17
    .line 18
    :goto_0
    iget v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCurrentState:I

    .line 19
    .line 20
    iget v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_COPY:I

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    if-ne v1, v2, :cond_2

    .line 24
    .line 25
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 28
    .line 29
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/tools/FileManagementTool;->checkFreeSpaceEnough(Ljava/util/List;Ljava/lang/String;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    return-void

    .line 36
    :cond_1
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 37
    .line 38
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 39
    .line 40
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/tools/FileManagementTool;->pasterFiles(Ljava/util/List;Ljava/lang/String;Z)Ljava/lang/Boolean;

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    iget v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_CUT:I

    .line 45
    .line 46
    if-ne v1, v2, :cond_5

    .line 47
    .line 48
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 49
    .line 50
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p0, v1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkSamplePartition(Ljava/lang/String;Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 63
    .line 64
    const-string v2, "\u526a\u5207"

    .line 65
    .line 66
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 70
    .line 71
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 72
    .line 73
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/tools/FileManagementTool;->moveFiles(Ljava/util/List;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 78
    .line 79
    const-string v2, "\u590d\u5236"

    .line 80
    .line 81
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 85
    .line 86
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 87
    .line 88
    invoke-virtual {v1, v2, v0}, Lcom/auraudio/music/tools/FileManagementTool;->checkFreeSpaceEnough(Ljava/util/List;Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_4

    .line 93
    .line 94
    return-void

    .line 95
    :cond_4
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

    .line 96
    .line 97
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mList_Copy:Ljava/util/List;

    .line 98
    .line 99
    const/4 v3, 0x1

    .line 100
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/tools/FileManagementTool;->pasterFiles(Ljava/util/List;Ljava/lang/String;Z)Ljava/lang/Boolean;

    .line 101
    .line 102
    .line 103
    :cond_5
    :goto_1
    return-void
.end method

.method private rename(Ljava/io/File;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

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
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->dirFiles:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audioFiles:Ljava/util/List;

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
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->dirFiles:Ljava/util/List;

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->filterFile(Ljava/lang/String;)[Ljava/io/File;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filterFiles:[Ljava/io/File;

    .line 69
    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {p1, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 78
    .line 79
    invoke-interface {p1, p1}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filterFiles:[Ljava/io/File;

    .line 83
    .line 84
    array-length v0, p1

    .line 85
    const/4 v1, 0x0

    .line 86
    :goto_1
    if-ge v1, v0, :cond_3

    .line 87
    .line 88
    aget-object v2, p1, v1

    .line 89
    .line 90
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audioFiles:Ljava/util/List;

    .line 91
    .line 92
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filepathss:Ljava/util/List;

    .line 96
    .line 97
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    add-int/lit8 v1, v1, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    return-void
.end method

.method private updateRenamePlaylist()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_4

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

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
    check-cast v0, Ljava/io/File;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    :goto_0
    const/4 v3, 0x0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-ge v2, v0, :cond_0

    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 39
    .line 40
    add-int/lit8 v3, v2, 0x1

    .line 41
    .line 42
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Ljava/io/File;

    .line 47
    .line 48
    move v2, v3

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move-object v0, v3

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    if-eqz v0, :cond_4

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v4, :cond_4

    .line 71
    .line 72
    invoke-virtual {v4, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-nez v5, :cond_3

    .line 77
    .line 78
    invoke-virtual {v4, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    if-eqz v1, :cond_2

    .line 83
    .line 84
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->AUDIO_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 85
    .line 86
    invoke-interface {v1, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Ljava/lang/String;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    const-string v1, "null"

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_3
    iget-object v1, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 97
    .line 98
    :goto_1
    new-instance v5, Ljava/io/File;

    .line 99
    .line 100
    invoke-direct {v5, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v5}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    if-eqz v1, :cond_4

    .line 108
    .line 109
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_4

    .line 118
    .line 119
    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-static {v0}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    invoke-static {v0, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->create(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v2, v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->setPosition(I)V

    .line 143
    .line 144
    .line 145
    :cond_4
    return-void
.end method


# virtual methods
.method public AddintoPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAllPersist()Ljava/util/List;

    if-eqz p2, :cond_1

    .line 2
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p1

    const-string v0, ".iso"

    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getIsoInfo(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    const/4 p2, 0x0

    .line 4
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-ge p2, v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hiby/music/sdk/MediaInfo;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_2

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    const p2, 0x7f130523

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    return-void

    .line 9
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOption;->showPlaylist(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method

.method public AddintoPlaylist(Landroid/content/Context;Ljava/io/File;Z)V
    .locals 2

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getAllPersist()Ljava/util/List;

    .line 11
    invoke-virtual {p2}, Ljava/io/File;->exists()Z

    move-result p1

    if-eqz p1, :cond_1

    if-eqz p3, :cond_0

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    move-result-object p1

    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioList(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 13
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-interface {p2, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p1

    const-string v0, ".iso"

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 16
    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getIsoInfo(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    const/4 p2, 0x0

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-ge p2, v0, :cond_1

    .line 18
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hiby/music/sdk/MediaInfo;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    .line 19
    :cond_1
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_3

    if-eqz p3, :cond_2

    .line 20
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    const p2, 0x7f130329

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_2

    .line 21
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    const p2, 0x7f130523

    invoke-static {p1, p2}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->setToast(Landroid/content/Context;Ljava/lang/String;)V

    :goto_2
    return-void

    .line 22
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    invoke-static {p1, p2}, Lcom/auraudio/music/tools/AudioOption;->showPlaylist(Landroid/content/Context;Ljava/util/List;)V

    return-void
.end method

.method public cancelSelect()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_0

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 17
    .line 18
    invoke-virtual {v2, v1, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    .line 27
    .line 28
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 29
    .line 30
    const v2, 0x7f1305ea

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    .line 41
    .line 42
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    .line 52
    .line 53
    const/16 v1, 0x8

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    iget-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 59
    .line 60
    if-eqz v0, :cond_1

    .line 61
    .line 62
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 63
    .line 64
    .line 65
    :cond_1
    return-void
.end method

.method public checkSamplePartition(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFileTool:Lcom/auraudio/music/tools/FileManagementTool;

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

.method public checkUpdatePlaylist(Ljava/util/List;Ljava/util/List;IZLjava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;IZ",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_DELETE:I

    const-string v1, "/"

    const/4 v2, 0x0

    if-ne p3, v0, :cond_8

    .line 2
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p4

    if-nez p4, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p4

    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p4

    if-eqz p4, :cond_7

    .line 4
    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p4

    .line 5
    sget-object p5, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "playlistname   "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p5, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 6
    invoke-virtual {p4, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p4

    const-string v3, "5"

    invoke-virtual {p4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_7

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p4

    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p4

    if-nez p4, :cond_1

    return-void

    .line 8
    :cond_1
    iget-object p4, p4, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 9
    invoke-virtual {p4, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v3

    invoke-virtual {p4, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    .line 10
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, " playlistfolderPath   "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p5, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 11
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v4, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    .line 12
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, " mSelectFolderPath   "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p5, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, " mUpdateListener != null   "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mUpdateListener:Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;

    if-eqz v4, :cond_2

    const/4 v2, 0x1

    :cond_2
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p5, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 15
    iget-object p5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mUpdateListener:Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;

    if-eqz p5, :cond_3

    .line 16
    invoke-interface {p5, v1, p3, p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;->updatePlaylist(Ljava/lang/String;ILjava/util/List;Ljava/util/List;)V

    .line 17
    :cond_3
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    .line 18
    invoke-virtual {p4, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p2, p4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_4

    .line 19
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p3

    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    goto :goto_0

    .line 20
    :cond_5
    invoke-virtual {v3, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_7

    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "\u8981\u5220\u9664\u7684\u6587\u4ef6\u5217\u8868\u7684folder   "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p5, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 22
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_6
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    .line 23
    sget-object p3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    const-string p5, "\u5f53\u524d\u64ad\u653e\u5217\u8868\u7684folder   "

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 24
    invoke-virtual {v3, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_6

    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p2

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    goto :goto_1

    .line 26
    :cond_7
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p2, "\u6e05\u9664mSelectedItemPosition\u7684\u5b58\u50a8"

    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 27
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->clear()V

    goto/16 :goto_6

    .line 28
    :cond_8
    iget v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_PASTER:I

    if-ne p3, v0, :cond_11

    .line 29
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v0

    if-eqz v0, :cond_11

    .line 30
    const-string v0, "mSelectFolderPath : "

    const-string v3, "playlistfolserPath :  "

    if-nez p4, :cond_a

    .line 31
    sget-object p4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v4, "\u68c0\u6d4b\u662fcopy-paster\u64cd\u4f5c"

    invoke-virtual {p4, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v4

    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v4

    iget-object v4, v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 33
    invoke-virtual {v4, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v4, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    .line 34
    invoke-virtual {p5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 35
    const-string v2, "\u5728\u76f8\u540c\u7684\u76ee\u5f55\u4e0b\uff0c\u8fdb\u884c\u66f4\u65b0\u64ad\u653e\u5217\u8868\u64cd\u4f5c"

    invoke-virtual {p4, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 36
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mUpdateListener:Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;

    if-eqz v2, :cond_9

    .line 37
    invoke-interface {v2, p5, p3, p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;->updatePlaylist(Ljava/lang/String;ILjava/util/List;Ljava/util/List;)V

    .line 38
    :cond_9
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 39
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p4, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto/16 :goto_6

    .line 40
    :cond_a
    sget-object p4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v4, "\u68c0\u6d4b\u662fcut-Paster\u64cd\u4f5c"

    invoke-virtual {p4, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 41
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v5

    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    .line 42
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v5

    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object v5

    iget-object v5, v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 43
    invoke-virtual {v5, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v5, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    .line 44
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_d

    .line 45
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p4

    if-ge v2, p4, :cond_c

    .line 46
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Ljava/lang/String;

    invoke-virtual {p4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_b

    invoke-interface {p2, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_b

    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p4

    invoke-virtual {p4}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 48
    sget-object p4, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p5, "\u5f53\u524d\u64ad\u653e\u7684\u6b4c\u66f2\u88ab\u526a\u5207\u8d70\uff0c\u505c\u6b62\u64ad\u653e\u6b4c\u66f2"

    invoke-virtual {p4, p5}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_3

    :cond_b
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    .line 49
    :cond_c
    :goto_3
    iget-object p4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mUpdateListener:Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;

    if-eqz p4, :cond_10

    .line 50
    invoke-interface {p4, v1, p3, p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;->updatePlaylist(Ljava/lang/String;ILjava/util/List;Ljava/util/List;)V

    .line 51
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p2, "\u5728\u5f53\u524d\u64ad\u653e\u5217\u8868\u6240\u5728\u7684\u6587\u4ef6\u5939\uff0c\u66f4\u65b0\u64ad\u653e\u5217\u8868"

    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 52
    :cond_d
    invoke-virtual {v1, p5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_e

    .line 53
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mUpdateListener:Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;

    invoke-interface {v2, p5, p3, p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;->updatePlaylist(Ljava/lang/String;ILjava/util/List;Ljava/util/List;)V

    .line 54
    const-string p1, "\u7c98\u8d34\u6587\u4ef6\u5230\u5f53\u524d\u64ad\u653e\u5217\u8868\u6240\u5728\u7684\u6587\u4ef6\u5939\uff0c\u66f4\u65b0\u64ad\u653e\u5217\u8868"

    invoke-virtual {p4, p1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    goto :goto_5

    .line 55
    :cond_e
    invoke-virtual {v1, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_10

    .line 56
    :goto_4
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p2

    if-ge v2, p2, :cond_10

    .line 57
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-virtual {v1, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_f

    .line 58
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p2

    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 59
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p3, "\u64cd\u4f5c\u7684\u6587\u4ef6\u5217\u8868\u5305\u542b\u64ad\u653e\u5217\u8868\u6240\u5728\u7684\u6587\u4ef6\u5939\uff0c\u505c\u6b62\u64ad\u653e\u6b4c\u66f2"

    invoke-virtual {p2, p3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_f
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    .line 60
    :cond_10
    :goto_5
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 61
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    :cond_11
    :goto_6
    return-void
.end method

.method public checkboxOnclick(IZ)V
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "b"

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, Ljava/io/File;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-interface {v2, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 25
    .line 26
    new-instance v3, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v2, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 45
    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 66
    .line 67
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 68
    .line 69
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Ljava/io/File;

    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 83
    .line 84
    new-instance v3, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 100
    .line 101
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 109
    .line 110
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/io/File;

    .line 115
    .line 116
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_1

    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 123
    .line 124
    new-instance v2, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 146
    .line 147
    new-instance v2, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 168
    .line 169
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Ljava/io/File;

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    const/4 v1, 0x0

    .line 180
    if-nez v0, :cond_a

    .line 181
    .line 182
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 183
    .line 184
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    check-cast v0, Ljava/io/File;

    .line 189
    .line 190
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    const-string v2, ".iso"

    .line 203
    .line 204
    invoke-virtual {v0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    if-eqz v0, :cond_4

    .line 209
    .line 210
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 211
    .line 212
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    check-cast v0, Ljava/io/File;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getIsoInfo(Ljava/lang/String;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    if-eqz v0, :cond_a

    .line 227
    .line 228
    const/4 v2, 0x0

    .line 229
    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-ge v2, v3, :cond_a

    .line 234
    .line 235
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v3

    .line 239
    if-eqz v3, :cond_3

    .line 240
    .line 241
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    check-cast v3, Lcom/hiby/music/sdk/MediaInfo;

    .line 246
    .line 247
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    if-eqz p2, :cond_2

    .line 252
    .line 253
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 254
    .line 255
    invoke-interface {v4, v3}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    goto :goto_2

    .line 259
    :cond_2
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 260
    .line 261
    invoke-interface {v4, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 265
    .line 266
    goto :goto_1

    .line 267
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 268
    .line 269
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v0

    .line 273
    check-cast v0, Ljava/io/File;

    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    const-string v2, ".cue"

    .line 288
    .line 289
    invoke-virtual {v0, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_6

    .line 294
    .line 295
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 296
    .line 297
    .line 298
    move-result-object v0

    .line 299
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 300
    .line 301
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    check-cast v2, Ljava/io/File;

    .line 306
    .line 307
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioList(Ljava/lang/String;)Ljava/util/List;

    .line 312
    .line 313
    .line 314
    move-result-object v0

    .line 315
    if-eqz v0, :cond_a

    .line 316
    .line 317
    const/4 v2, 0x0

    .line 318
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 319
    .line 320
    .line 321
    move-result v3

    .line 322
    if-ge v2, v3, :cond_a

    .line 323
    .line 324
    if-eqz p2, :cond_5

    .line 325
    .line 326
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 327
    .line 328
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v4

    .line 332
    invoke-interface {v3, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    goto :goto_4

    .line 336
    :cond_5
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 337
    .line 338
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v4

    .line 342
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 343
    .line 344
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 348
    .line 349
    goto :goto_3

    .line 350
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 351
    .line 352
    .line 353
    move-result-object v0

    .line 354
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 355
    .line 356
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    check-cast v2, Ljava/io/File;

    .line 361
    .line 362
    invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    if-eqz v0, :cond_8

    .line 371
    .line 372
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 373
    .line 374
    .line 375
    move-result-object v0

    .line 376
    if-eqz p2, :cond_7

    .line 377
    .line 378
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 379
    .line 380
    invoke-interface {v2, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 381
    .line 382
    .line 383
    goto :goto_5

    .line 384
    :cond_7
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 385
    .line 386
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    goto :goto_5

    .line 390
    :cond_8
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 391
    .line 392
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    check-cast v0, Ljava/io/File;

    .line 397
    .line 398
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    if-eqz v0, :cond_a

    .line 403
    .line 404
    if-eqz p2, :cond_9

    .line 405
    .line 406
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 407
    .line 408
    invoke-interface {v2, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    goto :goto_5

    .line 412
    :cond_9
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 413
    .line 414
    invoke-interface {v2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    :cond_a
    :goto_5
    if-eqz p2, :cond_b

    .line 418
    .line 419
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 420
    .line 421
    invoke-virtual {p2, p1, v1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 422
    .line 423
    .line 424
    goto :goto_6

    .line 425
    :cond_b
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 426
    .line 427
    const/4 v0, 0x1

    .line 428
    invoke-virtual {p2, p1, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 429
    .line 430
    .line 431
    :goto_6
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 432
    .line 433
    .line 434
    return-void
.end method

.method public deleteCache(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    check-cast p2, Ljava/lang/String;

    .line 16
    .line 17
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 18
    .line 19
    new-instance v0, Ljava/io/File;

    .line 20
    .line 21
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p3, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p3}, Lcom/auraudio/music/tools/FileExplorer;->getFileList()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p3

    .line 35
    new-instance v0, Ljava/io/File;

    .line 36
    .line 37
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p3, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const/4 p1, 0x0

    .line 45
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->curPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 46
    .line 47
    return-void
.end method

.method public deleteFile(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/io/File;)V
    .locals 12

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, ".cue"

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    new-instance v4, Lcom/auraudio/music/ui/adapters/FileAdapter$6;

    .line 35
    .line 36
    invoke-direct {v4, p0, p3, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$6;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;I)V

    .line 37
    .line 38
    .line 39
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->curPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 40
    .line 41
    move-object v2, p1

    .line 42
    move-object v3, p3

    .line 43
    move v6, p2

    .line 44
    invoke-static/range {v1 .. v6}, Lcom/auraudio/music/tools/AudioOption;->deleteFile(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;Ljava/io/File;Lcom/auraudio/music/tools/AudioOption$OnResultByDeleteDb;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 49
    .line 50
    new-instance v9, Lcom/auraudio/music/ui/adapters/FileAdapter$7;

    .line 51
    .line 52
    invoke-direct {v9, p0, p3, p1, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$7;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;Lcom/auraudio/music/smartplayer/meta/AudioItem;I)V

    .line 53
    .line 54
    .line 55
    iget-object v10, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->curPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 56
    .line 57
    const/4 v8, 0x0

    .line 58
    move-object v7, p1

    .line 59
    move v11, p2

    .line 60
    invoke-static/range {v6 .. v11}, Lcom/auraudio/music/tools/AudioOption;->deleteFile(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;Ljava/io/File;Lcom/auraudio/music/tools/AudioOption$OnResultByDeleteDb;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)V

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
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
    new-instance p1, Lcom/auraudio/music/ui/adapters/FileAdapter$3;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/FileAdapter$3;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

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

.method public getAllMetaInformation()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->tempPlayList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-ge v1, v2, :cond_6

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Ljava/io/File;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 33
    .line 34
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/io/File;

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const-string v3, ".iso"

    .line 53
    .line 54
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 61
    .line 62
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Ljava/io/File;

    .line 67
    .line 68
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-direct {p0, v2}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getIsoInfo(Ljava/lang/String;)Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    if-eqz v2, :cond_5

    .line 77
    .line 78
    const/4 v3, 0x0

    .line 79
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-ge v3, v4, :cond_5

    .line 84
    .line 85
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    if-eqz v4, :cond_1

    .line 90
    .line 91
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    check-cast v4, Lcom/hiby/music/sdk/MediaInfo;

    .line 96
    .line 97
    invoke-static {v4}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->tempPlayList:Ljava/util/List;

    .line 102
    .line 103
    invoke-interface {v5, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Ljava/io/File;

    .line 116
    .line 117
    invoke-virtual {v2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v2

    .line 121
    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    const-string v3, ".cue"

    .line 130
    .line 131
    invoke-virtual {v2, v3}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    if-eqz v2, :cond_3

    .line 136
    .line 137
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 142
    .line 143
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    check-cast v3, Ljava/io/File;

    .line 148
    .line 149
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getCueAudioList(Ljava/lang/String;)Ljava/util/List;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    if-eqz v2, :cond_5

    .line 158
    .line 159
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->tempPlayList:Ljava/util/List;

    .line 160
    .line 161
    invoke-interface {v3, v2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 162
    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 170
    .line 171
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    check-cast v3, Ljava/io/File;

    .line 176
    .line 177
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    invoke-interface {v2, v3}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    if-eqz v2, :cond_4

    .line 186
    .line 187
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->tempPlayList:Ljava/util/List;

    .line 192
    .line 193
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 198
    .line 199
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    check-cast v2, Ljava/io/File;

    .line 204
    .line 205
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 206
    .line 207
    .line 208
    move-result-object v2

    .line 209
    if-eqz v2, :cond_5

    .line 210
    .line 211
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->tempPlayList:Ljava/util/List;

    .line 212
    .line 213
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    :cond_5
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 217
    .line 218
    goto/16 :goto_0

    .line 219
    .line 220
    :cond_6
    return-void
.end method

.method public getCopyDatas()Ljava/util/List;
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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->copyDatas:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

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

.method public getCurPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->curPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object v0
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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->dirFiles:Ljava/util/List;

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

.method public getFootViewVisibility()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 2
    .line 3
    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 9

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 5
    .line 6
    const v0, 0x7f0d01b4

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    const v0, 0x7f0a0896

    .line 23
    .line 24
    .line 25
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/ImageView;

    .line 30
    .line 31
    const v1, 0x7f0a0426

    .line 32
    .line 33
    .line 34
    invoke-static {p2, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/ImageView;

    .line 39
    .line 40
    const v2, 0x7f0a0427

    .line 41
    .line 42
    .line 43
    invoke-static {p2, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    check-cast v2, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 48
    .line 49
    sget-object v3, Landroid/text/TextUtils$TruncateAt;->MIDDLE:Landroid/text/TextUtils$TruncateAt;

    .line 50
    .line 51
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    invoke-virtual {v2, v3}, Landroid/view/View;->setFocusable(Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v3}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 59
    .line 60
    .line 61
    invoke-static {p2}, Lcom/auraudio/music/tools/AnimationTool;->setProgressGone(Landroid/view/View;)V

    .line 62
    .line 63
    .line 64
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 65
    .line 66
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-ge p1, v4, :cond_10

    .line 71
    .line 72
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 73
    .line 74
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    if-eqz v4, :cond_10

    .line 79
    .line 80
    iget-object v4, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 81
    .line 82
    invoke-interface {v4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v4

    .line 86
    check-cast v4, Ljava/io/File;

    .line 87
    .line 88
    const v5, 0x7f0a0325

    .line 89
    .line 90
    .line 91
    invoke-static {p2, v5}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    check-cast v5, Landroid/widget/CheckBox;

    .line 96
    .line 97
    iget-object v6, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 98
    .line 99
    invoke-virtual {v6, p1}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 100
    .line 101
    .line 102
    move-result v6

    .line 103
    invoke-virtual {v5, v6}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 107
    .line 108
    .line 109
    iget-boolean v6, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 110
    .line 111
    const/4 v7, 0x4

    .line 112
    if-eqz v6, :cond_1

    .line 113
    .line 114
    invoke-virtual {v5, v3}, Landroid/view/View;->setVisibility(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_1
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    :goto_0
    invoke-virtual {v4}, Ljava/io/File;->isDirectory()Z

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    const/4 v5, 0x1

    .line 132
    if-eqz v3, :cond_3

    .line 133
    .line 134
    sget-boolean v3, Lcom/auraudio/music/ui/fragment/N0;->C1:Z

    .line 135
    .line 136
    if-ne v3, v5, :cond_2

    .line 137
    .line 138
    iget-boolean v3, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isEsMode:Z

    .line 139
    .line 140
    if-eqz v3, :cond_2

    .line 141
    .line 142
    const v3, 0x7f0800ab

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_2
    const v3, 0x7f0801d4

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 153
    .line 154
    .line 155
    :goto_1
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$SonginfoOnclickListener;

    .line 156
    .line 157
    invoke-direct {v1, p0, v4, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter$SonginfoOnclickListener;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 161
    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_3
    const v3, 0x7f080492

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 168
    .line 169
    .line 170
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$SonginfoOnclickListener;

    .line 171
    .line 172
    invoke-direct {v1, p0, v4, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter$SonginfoOnclickListener;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Ljava/io/File;I)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 176
    .line 177
    .line 178
    :goto_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingList()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    if-eqz v0, :cond_5

    .line 187
    .line 188
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    if-eqz v0, :cond_4

    .line 197
    .line 198
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    if-eqz v1, :cond_4

    .line 203
    .line 204
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->CUE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 209
    .line 210
    if-ne v1, v3, :cond_4

    .line 211
    .line 212
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->CUE_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 213
    .line 214
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Ljava/lang/String;)Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    check-cast v0, Ljava/lang/String;

    .line 223
    .line 224
    goto :goto_3

    .line 225
    :cond_4
    if-eqz v0, :cond_5

    .line 226
    .line 227
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    if-eqz v1, :cond_5

    .line 232
    .line 233
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->fromWhere()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 234
    .line 235
    .line 236
    move-result-object v1

    .line 237
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->M3U:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    .line 238
    .line 239
    if-ne v1, v3, :cond_5

    .line 240
    .line 241
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;->M3U_PATH:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;

    .line 242
    .line 243
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getKeyString(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$MetaKey;)Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;->getMeta(Ljava/lang/String;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Ljava/lang/String;

    .line 252
    .line 253
    move-object v8, v0

    .line 254
    move-object v0, p3

    .line 255
    move-object p3, v8

    .line 256
    goto :goto_3

    .line 257
    :cond_5
    move-object v0, p3

    .line 258
    :goto_3
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    if-eqz v1, :cond_f

    .line 263
    .line 264
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    if-eqz v3, :cond_f

    .line 269
    .line 270
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getCurrentPlayingItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    if-eqz v1, :cond_f

    .line 275
    .line 276
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 277
    .line 278
    if-eqz v3, :cond_f

    .line 279
    .line 280
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 289
    .line 290
    .line 291
    move-result v6

    .line 292
    add-int/2addr v6, v5

    .line 293
    if-lt v3, v6, :cond_6

    .line 294
    .line 295
    iget-object v3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 296
    .line 297
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v6

    .line 301
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 302
    .line 303
    .line 304
    move-result v6

    .line 305
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v7

    .line 309
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 310
    .line 311
    .line 312
    move-result v7

    .line 313
    add-int/2addr v7, v5

    .line 314
    invoke-virtual {v3, v6, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 315
    .line 316
    .line 317
    move-result-object v3

    .line 318
    goto :goto_4

    .line 319
    :cond_6
    const-string v3, "a"

    .line 320
    .line 321
    :goto_4
    const/4 v5, -0x1

    .line 322
    const-string v6, "/"

    .line 323
    .line 324
    if-eqz p3, :cond_9

    .line 325
    .line 326
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    if-eqz v0, :cond_7

    .line 331
    .line 332
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    invoke-virtual {p3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 337
    .line 338
    .line 339
    move-result v0

    .line 340
    if-nez v0, :cond_8

    .line 341
    .line 342
    :cond_7
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v0

    .line 346
    invoke-virtual {p3, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 347
    .line 348
    .line 349
    move-result p3

    .line 350
    if-eqz p3, :cond_f

    .line 351
    .line 352
    :cond_8
    iput p1, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->currentSongPos:I

    .line 353
    .line 354
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 355
    .line 356
    invoke-static {p1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 357
    .line 358
    .line 359
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    .line 360
    .line 361
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setMarqueeRepeatLimit(I)V

    .line 365
    .line 366
    .line 367
    goto :goto_5

    .line 368
    :cond_9
    if-eqz v0, :cond_c

    .line 369
    .line 370
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result p3

    .line 374
    if-eqz p3, :cond_a

    .line 375
    .line 376
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object p3

    .line 380
    invoke-virtual {v0, p3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 381
    .line 382
    .line 383
    move-result p3

    .line 384
    if-nez p3, :cond_b

    .line 385
    .line 386
    :cond_a
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object p3

    .line 390
    invoke-virtual {v0, p3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 391
    .line 392
    .line 393
    move-result p3

    .line 394
    if-eqz p3, :cond_f

    .line 395
    .line 396
    :cond_b
    iput p1, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->currentSongPos:I

    .line 397
    .line 398
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 399
    .line 400
    invoke-static {p1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 401
    .line 402
    .line 403
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    .line 404
    .line 405
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 406
    .line 407
    .line 408
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setMarqueeRepeatLimit(I)V

    .line 409
    .line 410
    .line 411
    goto :goto_5

    .line 412
    :cond_c
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result p3

    .line 416
    if-eqz p3, :cond_d

    .line 417
    .line 418
    iget-object p3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 419
    .line 420
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-virtual {p3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 425
    .line 426
    .line 427
    move-result p3

    .line 428
    if-nez p3, :cond_e

    .line 429
    .line 430
    :cond_d
    iget-object p3, v1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 431
    .line 432
    invoke-virtual {v4}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v0

    .line 436
    invoke-virtual {p3, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 437
    .line 438
    .line 439
    move-result p3

    .line 440
    if-eqz p3, :cond_f

    .line 441
    .line 442
    :cond_e
    iput p1, p0, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->currentSongPos:I

    .line 443
    .line 444
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 445
    .line 446
    invoke-static {p1, v2}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 447
    .line 448
    .line 449
    sget-object p1, Landroid/text/TextUtils$TruncateAt;->MARQUEE:Landroid/text/TextUtils$TruncateAt;

    .line 450
    .line 451
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setEllipsize(Landroid/text/TextUtils$TruncateAt;)V

    .line 452
    .line 453
    .line 454
    invoke-virtual {v2, v5}, Landroid/widget/TextView;->setMarqueeRepeatLimit(I)V

    .line 455
    .line 456
    .line 457
    :cond_f
    :goto_5
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 462
    .line 463
    .line 464
    :cond_10
    return-object p2
.end method

.method public myFile_onkeyback()Z
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentpaths:[Ljava/lang/String;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    array-length v3, v1

    .line 14
    const/4 v4, 0x0

    .line 15
    :goto_0
    if-ge v4, v3, :cond_1

    .line 16
    .line 17
    aget-object v5, v1, v4

    .line 18
    .line 19
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentpaths:[Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata([Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return v2

    .line 31
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string v1, "/"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    const/4 v4, 0x1

    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    const-string v3, ""

    .line 44
    .line 45
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    array-length v3, v1

    .line 57
    sub-int/2addr v3, v4

    .line 58
    aget-object v1, v1, v3

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    add-int/2addr v1, v4

    .line 65
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    sub-int/2addr v3, v1

    .line 70
    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const/4 v1, 0x0

    .line 75
    invoke-virtual {p0, v0, v1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    .line 76
    .line 77
    .line 78
    return v2

    .line 79
    :cond_3
    :goto_1
    return v4
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/String;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 8
    .line 9
    const v2, 0x7f1300ec

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 28
    .line 29
    const v2, 0x7f13005c

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->AddintoPlaylist(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 48
    .line 49
    .line 50
    goto/16 :goto_3

    .line 51
    .line 52
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 53
    .line 54
    const v1, 0x7f1305ea

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    const v2, 0x7f1300ed

    .line 66
    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    if-eqz p1, :cond_4

    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 72
    .line 73
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 82
    .line 83
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getAllMetaInformation()V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 90
    .line 91
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->tempPlayList:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {p1, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 94
    .line 95
    .line 96
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 97
    .line 98
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-ge v3, p1, :cond_3

    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 105
    .line 106
    const/4 v0, 0x1

    .line 107
    invoke-virtual {p1, v3, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 108
    .line 109
    .line 110
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 111
    .line 112
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 113
    .line 114
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Ljava/io/File;

    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 128
    .line 129
    new-instance v0, Ljava/lang/StringBuilder;

    .line 130
    .line 131
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string v1, ""

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 147
    .line 148
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 156
    .line 157
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Ljava/io/File;

    .line 162
    .line 163
    invoke-virtual {p1}, Ljava/io/File;->isFile()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    const-string v0, "b"

    .line 168
    .line 169
    if-eqz p1, :cond_2

    .line 170
    .line 171
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 172
    .line 173
    new-instance v1, Ljava/lang/StringBuilder;

    .line 174
    .line 175
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 189
    .line 190
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 195
    .line 196
    new-instance v1, Ljava/lang/StringBuilder;

    .line 197
    .line 198
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 212
    .line 213
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 217
    .line 218
    goto :goto_0

    .line 219
    :cond_3
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 220
    .line 221
    .line 222
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    .line 223
    .line 224
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 225
    .line 226
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v0

    .line 230
    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    .line 234
    .line 235
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 236
    .line 237
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    goto/16 :goto_3

    .line 245
    .line 246
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 247
    .line 248
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result p1

    .line 256
    if-eqz p1, :cond_6

    .line 257
    .line 258
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 259
    .line 260
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 261
    .line 262
    .line 263
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItemPath:Ljava/util/List;

    .line 264
    .line 265
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 266
    .line 267
    .line 268
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 269
    .line 270
    invoke-interface {p1}, Ljava/util/Map;->clear()V

    .line 271
    .line 272
    .line 273
    const/4 p1, 0x0

    .line 274
    :goto_2
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 275
    .line 276
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 277
    .line 278
    .line 279
    move-result v0

    .line 280
    if-ge p1, v0, :cond_5

    .line 281
    .line 282
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    .line 283
    .line 284
    invoke-virtual {v0, p1, v3}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 285
    .line 286
    .line 287
    add-int/lit8 p1, p1, 0x1

    .line 288
    .line 289
    goto :goto_2

    .line 290
    :cond_5
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 291
    .line 292
    .line 293
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    .line 294
    .line 295
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 296
    .line 297
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 302
    .line 303
    .line 304
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    .line 305
    .line 306
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 307
    .line 308
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v0

    .line 312
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 313
    .line 314
    .line 315
    goto :goto_3

    .line 316
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    .line 317
    .line 318
    const v1, 0x7f1303f5

    .line 319
    .line 320
    .line 321
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object p1

    .line 325
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    if-eqz p1, :cond_8

    .line 330
    .line 331
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 332
    .line 333
    const/4 v0, -0x1

    .line 334
    if-nez p1, :cond_7

    .line 335
    .line 336
    new-instance p1, Ljava/io/File;

    .line 337
    .line 338
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 339
    .line 340
    .line 341
    move-result-object v1

    .line 342
    invoke-virtual {v1}, Lcom/auraudio/music/tools/FileExplorer;->getCurrentDirName()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 350
    .line 351
    .line 352
    goto :goto_3

    .line 353
    :cond_7
    new-instance p1, Ljava/io/File;

    .line 354
    .line 355
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 356
    .line 357
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 358
    .line 359
    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0, v0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 363
    .line 364
    .line 365
    :cond_8
    :goto_3
    return-void
.end method

.method public removeAudioFromDB(Lcom/auraudio/music/smartplayer/meta/AudioItem;I)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/tools/FileExplorer;->getInstance()Lcom/auraudio/music/tools/FileExplorer;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/tools/FileExplorer;->getDirList()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentFolder:Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 44
    .line 45
    new-instance v1, Lcom/auraudio/music/ui/adapters/FileAdapter$8;

    .line 46
    .line 47
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/adapters/FileAdapter$8;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

    .line 48
    .line 49
    .line 50
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->curPlaylist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 51
    .line 52
    sub-int/2addr p2, v3

    .line 53
    invoke-static {v0, p1, v1, v2, p2}, Lcom/auraudio/music/tools/AudioOption;->RemoveFromDb(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;Lcom/auraudio/music/tools/AudioOption$OnResultByDeleteDb;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public setFootView(Landroid/view/View;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    const v0, 0x7f0a0133

    .line 2
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCancle:Landroid/widget/TextView;

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    const v0, 0x7f0a006c

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mAddToList:Landroid/widget/TextView;

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    const v0, 0x7f0a009e

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    const v0, 0x7f0a049d

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mLineView:Landroid/view/View;

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    const v0, 0x7f0a057f

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/TextView;

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mMore:Landroid/widget/TextView;

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    const v0, 0x7f0a049e

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mLineView_More:Landroid/view/View;

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCancle:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCancle:Landroid/widget/TextView;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    const v1, 0x7f1300ec

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mAddToList:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mAddToList:Landroid/widget/TextView;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    const v1, 0x7f13005c

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mAddToList:Landroid/widget/TextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mLineView:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectAll:Landroid/widget/TextView;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    const v1, 0x7f1305ea

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mLineView_More:Landroid/view/View;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mMore:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 18
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mMore:Landroid/widget/TextView;

    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 19
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mMore:Landroid/widget/TextView;

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mResources:Landroid/content/res/Resources;

    const v1, 0x7f1303f5

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    return-void
.end method

.method public setFootView(Landroid/view/View;I)V
    .locals 0

    .line 20
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->setFootView(Landroid/view/View;)V

    const/4 p1, 0x3

    if-ne p2, p1, :cond_0

    .line 21
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mAddToList:Landroid/widget/TextView;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mLineView:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mMore:Landroid/widget/TextView;

    const/16 p2, 0x8

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mLineView_More:Landroid/view/View;

    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    :cond_0
    return-void
.end method

.method public setUpdatePlaylistListener(Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mUpdateListener:Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;

    .line 2
    .line 3
    return-void
.end method

.method public setdata(Ljava/lang/String;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/tools/FileStructure;->getFolderForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object p1

    if-nez p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    const-string v0, "/"

    invoke-virtual {p1, v0}, Lcom/auraudio/music/tools/FileStructure;->getFolderForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object p1

    .line 3
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->updata(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 5
    invoke-static {}, Lcom/auraudio/music/sortlistview/a;->O()Lcom/auraudio/music/sortlistview/a;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->dirFiles:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audioFiles:Ljava/util/List;

    new-instance v2, Lcom/auraudio/music/ui/adapters/FileAdapter$1;

    invoke-direct {v2, p0, p2}, Lcom/auraudio/music/ui/adapters/FileAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;Lcom/auraudio/music/ui/adapters/FileAdapter$SortStatusCallback;)V

    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/sortlistview/a;->J(Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V

    .line 6
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->loadCurrentSongPosition()V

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

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 21
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    const/4 p1, 0x0

    const/4 v0, 0x0

    .line 22
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->maps:Landroid/util/SparseBooleanArray;

    invoke-virtual {v1, v0, p1}, Landroid/util/SparseBooleanArray;->put(IZ)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 26
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/tools/Recorder;->getPlaylistName(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    if-eqz v0, :cond_2

    const/16 v1, 0x8

    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 30
    :cond_2
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 31
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->loadCurrentSongPosition()V

    return-void
.end method

.method public setdata([Ljava/lang/String;)V
    .locals 6

    .line 7
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->currentpaths:[Ljava/lang/String;

    .line 8
    new-instance v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;-><init>()V

    .line 9
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    .line 10
    const-string v1, ""

    iput-object v1, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->path:Ljava/lang/String;

    .line 11
    array-length v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_1

    aget-object v4, p1, v3

    .line 12
    iget-object v5, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->fileStructure:Lcom/auraudio/music/tools/FileStructure;

    invoke-virtual {v5, v4}, Lcom/auraudio/music/tools/FileStructure;->getFolderForPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 13
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;->folder:Ljava/util/List;

    invoke-interface {v5, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 14
    :cond_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->updata(Lcom/auraudio/music/smartplayer/plugin/localesource/Folder;)V

    .line 15
    invoke-static {}, Lcom/auraudio/music/sortlistview/a;->O()Lcom/auraudio/music/sortlistview/a;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->dirFiles:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audioFiles:Ljava/util/List;

    new-instance v3, Lcom/auraudio/music/ui/adapters/FileAdapter$2;

    invoke-direct {v3, p0}, Lcom/auraudio/music/ui/adapters/FileAdapter$2;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

    invoke-virtual {p1, v0, v1, v3}, Lcom/auraudio/music/sortlistview/a;->J(Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V

    .line 16
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mFootView:Landroid/view/View;

    if-eqz p1, :cond_2

    const/16 v0, 0x8

    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 18
    :cond_2
    iput-boolean v2, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 19
    invoke-direct {p0}, Lcom/auraudio/music/ui/adapters/FileAdapter;->loadCurrentSongPosition()V

    return-void
.end method

.method public showOptionMenu(ILjava/io/File;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    sget-object v4, Lcom/auraudio/music/smartplayer/utils/NameString;->Filter_file:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 14
    .line 15
    const/4 v6, 0x0

    .line 16
    invoke-virtual {v3, v4, v5, v6}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    iput-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 21
    .line 22
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isDirectory()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isFile()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2a

    .line 34
    .line 35
    :goto_0
    const-string v3, ""

    .line 36
    .line 37
    const/4 v4, -0x1

    .line 38
    if-eq v1, v4, :cond_2

    .line 39
    .line 40
    iget-boolean v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 41
    .line 42
    if-nez v5, :cond_2

    .line 43
    .line 44
    iget-object v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 45
    .line 46
    new-instance v7, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    invoke-interface {v5, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isFile()Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const-string v7, "b"

    .line 69
    .line 70
    if-eqz v5, :cond_1

    .line 71
    .line 72
    iget-object v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 73
    .line 74
    new-instance v8, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-interface {v5, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_1
    iget-object v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedPositionMap:Ljava/util/Map;

    .line 96
    .line 97
    new-instance v8, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-interface {v5, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    :cond_2
    :goto_1
    new-instance v5, LP6/A;

    .line 118
    .line 119
    iget-object v7, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 120
    .line 121
    const v8, 0x7f140154

    .line 122
    .line 123
    .line 124
    const/4 v9, 0x1

    .line 125
    invoke-direct {v5, v7, v8, v9}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 126
    .line 127
    .line 128
    iput-object v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 129
    .line 130
    invoke-virtual {v5, v9}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 131
    .line 132
    .line 133
    iget-object v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 134
    .line 135
    const v7, 0x7f0d00e4

    .line 136
    .line 137
    .line 138
    invoke-virtual {v5, v7}, LP6/A;->o(I)V

    .line 139
    .line 140
    .line 141
    iget-object v5, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 142
    .line 143
    invoke-virtual {v5}, LP6/A;->s()Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    const v7, 0x7f0a0258

    .line 148
    .line 149
    .line 150
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    check-cast v5, Landroid/widget/ListView;

    .line 155
    .line 156
    iget-object v7, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 157
    .line 158
    iget-object v8, v7, LP6/A;->c:Landroid/widget/TextView;

    .line 159
    .line 160
    iget-object v7, v7, LP6/A;->f:Landroid/widget/TextView;

    .line 161
    .line 162
    new-instance v10, Lcom/auraudio/music/ui/adapters/FileAdapter$4;

    .line 163
    .line 164
    invoke-direct {v10, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter$4;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v8, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 168
    .line 169
    .line 170
    const-string v8, ".iso"

    .line 171
    .line 172
    if-eq v1, v4, :cond_4

    .line 173
    .line 174
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v10

    .line 178
    invoke-static {v10}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    if-eqz v10, :cond_4

    .line 183
    .line 184
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    invoke-static {v10}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v10

    .line 192
    const-string v11, "m3u"

    .line 193
    .line 194
    invoke-virtual {v10, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 195
    .line 196
    .line 197
    move-result v10

    .line 198
    const/4 v11, 0x0

    .line 199
    if-nez v10, :cond_8

    .line 200
    .line 201
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v10

    .line 205
    invoke-static {v10}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v10

    .line 209
    const-string v12, "m3u8"

    .line 210
    .line 211
    invoke-virtual {v10, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 212
    .line 213
    .line 214
    move-result v10

    .line 215
    if-eqz v10, :cond_3

    .line 216
    .line 217
    goto/16 :goto_4

    .line 218
    .line 219
    :cond_3
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v10

    .line 223
    invoke-static {v10}, Lcom/auraudio/music/tools/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    const-string v12, "cue"

    .line 228
    .line 229
    invoke-virtual {v10, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 230
    .line 231
    .line 232
    move-result v10

    .line 233
    if-eqz v10, :cond_5

    .line 234
    .line 235
    iput-object v11, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 236
    .line 237
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object v10

    .line 241
    invoke-virtual {v7, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 242
    .line 243
    .line 244
    const/4 v6, 0x1

    .line 245
    :cond_4
    :goto_2
    const/4 v10, 0x0

    .line 246
    goto :goto_5

    .line 247
    :cond_5
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v10

    .line 251
    invoke-virtual {v10}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v10

    .line 255
    invoke-virtual {v10}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    invoke-virtual {v10, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 260
    .line 261
    .line 262
    move-result v10

    .line 263
    if-eqz v10, :cond_6

    .line 264
    .line 265
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v10

    .line 269
    invoke-direct {v0, v10}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getIsoInfo(Ljava/lang/String;)Ljava/util/List;

    .line 270
    .line 271
    .line 272
    move-result-object v10

    .line 273
    if-eqz v10, :cond_7

    .line 274
    .line 275
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 276
    .line 277
    .line 278
    move-result v10

    .line 279
    if-lez v10, :cond_7

    .line 280
    .line 281
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v10

    .line 285
    invoke-direct {v0, v10}, Lcom/auraudio/music/ui/adapters/FileAdapter;->getIsoInfo(Ljava/lang/String;)Ljava/util/List;

    .line 286
    .line 287
    .line 288
    move-result-object v10

    .line 289
    invoke-interface {v10, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v10

    .line 293
    move-object v11, v10

    .line 294
    check-cast v11, Lcom/hiby/music/sdk/MediaInfo;

    .line 295
    .line 296
    goto :goto_3

    .line 297
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 298
    .line 299
    .line 300
    move-result-object v10

    .line 301
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    invoke-interface {v10, v11}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;->getMetaInfo(Ljava/lang/String;)Lcom/hiby/music/sdk/MediaInfo;

    .line 306
    .line 307
    .line 308
    move-result-object v11

    .line 309
    :cond_7
    :goto_3
    invoke-static {v11}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Lcom/hiby/music/sdk/MediaInfo;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 310
    .line 311
    .line 312
    move-result-object v10

    .line 313
    iput-object v10, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 314
    .line 315
    if-nez v10, :cond_4

    .line 316
    .line 317
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v10

    .line 321
    invoke-virtual {v7, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 322
    .line 323
    .line 324
    iget-object v10, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->TAG:Ljava/lang/String;

    .line 325
    .line 326
    new-instance v11, Ljava/lang/StringBuilder;

    .line 327
    .line 328
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 329
    .line 330
    .line 331
    const-string v12, "mFile  "

    .line 332
    .line 333
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 334
    .line 335
    .line 336
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v12

    .line 340
    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    .line 342
    .line 343
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v11

    .line 347
    invoke-static {v10, v11}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 348
    .line 349
    .line 350
    goto :goto_2

    .line 351
    :cond_8
    :goto_4
    iput-object v11, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 352
    .line 353
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v10

    .line 357
    invoke-virtual {v7, v10}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 358
    .line 359
    .line 360
    const/4 v10, 0x1

    .line 361
    :goto_5
    iget-object v11, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 362
    .line 363
    invoke-interface {v11}, Ljava/util/List;->clear()V

    .line 364
    .line 365
    .line 366
    iget-object v11, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 367
    .line 368
    if-nez v11, :cond_9

    .line 369
    .line 370
    invoke-static/range {p2 .. p2}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->from(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 371
    .line 372
    .line 373
    move-result-object v11

    .line 374
    iput-object v11, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 375
    .line 376
    :cond_9
    const v14, 0x7f1304c4

    .line 377
    .line 378
    .line 379
    const v15, 0x7f1301b1

    .line 380
    .line 381
    .line 382
    const v9, 0x7f1301cd

    .line 383
    .line 384
    .line 385
    const v11, 0x7f1300b5

    .line 386
    .line 387
    .line 388
    const v12, 0x7f1300b6

    .line 389
    .line 390
    .line 391
    const v13, 0x7f13005c

    .line 392
    .line 393
    .line 394
    if-eqz v6, :cond_13

    .line 395
    .line 396
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isDirectory()Z

    .line 397
    .line 398
    .line 399
    move-result v16

    .line 400
    if-nez v16, :cond_13

    .line 401
    .line 402
    if-ne v1, v4, :cond_a

    .line 403
    .line 404
    goto/16 :goto_7

    .line 405
    .line 406
    :cond_a
    if-nez v6, :cond_b

    .line 407
    .line 408
    if-eqz v10, :cond_28

    .line 409
    .line 410
    :cond_b
    if-nez v10, :cond_c

    .line 411
    .line 412
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 413
    .line 414
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 415
    .line 416
    invoke-static {v6, v13}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 417
    .line 418
    .line 419
    move-result-object v6

    .line 420
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    :cond_c
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 424
    .line 425
    if-eqz v3, :cond_d

    .line 426
    .line 427
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 428
    .line 429
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 430
    .line 431
    invoke-static {v6, v12}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    move-result-object v6

    .line 435
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    goto :goto_6

    .line 439
    :cond_d
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 440
    .line 441
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 442
    .line 443
    invoke-static {v6, v11}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object v6

    .line 447
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 448
    .line 449
    .line 450
    :goto_6
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 451
    .line 452
    if-nez v3, :cond_e

    .line 453
    .line 454
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 455
    .line 456
    if-nez v3, :cond_e

    .line 457
    .line 458
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 459
    .line 460
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 461
    .line 462
    invoke-static {v6, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 463
    .line 464
    .line 465
    move-result-object v6

    .line 466
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    :cond_e
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 470
    .line 471
    if-nez v3, :cond_f

    .line 472
    .line 473
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 474
    .line 475
    if-nez v3, :cond_f

    .line 476
    .line 477
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 478
    .line 479
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 480
    .line 481
    invoke-static {v6, v15}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v6

    .line 485
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    :cond_f
    iget v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCurrentState:I

    .line 489
    .line 490
    iget v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_COPY:I

    .line 491
    .line 492
    if-eq v3, v6, :cond_10

    .line 493
    .line 494
    iget v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_CUT:I

    .line 495
    .line 496
    if-ne v3, v6, :cond_11

    .line 497
    .line 498
    :cond_10
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 499
    .line 500
    if-nez v3, :cond_11

    .line 501
    .line 502
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 503
    .line 504
    if-nez v3, :cond_11

    .line 505
    .line 506
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 507
    .line 508
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 509
    .line 510
    invoke-static {v6, v14}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 511
    .line 512
    .line 513
    move-result-object v6

    .line 514
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 515
    .line 516
    .line 517
    :cond_11
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 518
    .line 519
    if-nez v3, :cond_12

    .line 520
    .line 521
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 522
    .line 523
    if-nez v3, :cond_12

    .line 524
    .line 525
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 526
    .line 527
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 528
    .line 529
    const v8, 0x7f1301c5

    .line 530
    .line 531
    .line 532
    invoke-static {v6, v8}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 533
    .line 534
    .line 535
    move-result-object v6

    .line 536
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    :cond_12
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 540
    .line 541
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 542
    .line 543
    const v8, 0x7f1301de

    .line 544
    .line 545
    .line 546
    invoke-static {v6, v8}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v6

    .line 550
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 554
    .line 555
    if-nez v3, :cond_28

    .line 556
    .line 557
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 558
    .line 559
    if-nez v3, :cond_28

    .line 560
    .line 561
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 562
    .line 563
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 564
    .line 565
    const v8, 0x7f13058c

    .line 566
    .line 567
    .line 568
    invoke-static {v6, v8}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 569
    .line 570
    .line 571
    move-result-object v6

    .line 572
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    goto/16 :goto_a

    .line 576
    .line 577
    :cond_13
    :goto_7
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->TAG:Ljava/lang/String;

    .line 578
    .line 579
    new-instance v10, Ljava/lang/StringBuilder;

    .line 580
    .line 581
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 582
    .line 583
    .line 584
    iget v14, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCurrentState:I

    .line 585
    .line 586
    invoke-virtual {v10, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 587
    .line 588
    .line 589
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 590
    .line 591
    .line 592
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 593
    .line 594
    .line 595
    move-result-object v3

    .line 596
    invoke-static {v6, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 597
    .line 598
    .line 599
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 600
    .line 601
    if-eqz v3, :cond_14

    .line 602
    .line 603
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mSelectedItem:Ljava/util/List;

    .line 604
    .line 605
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 606
    .line 607
    .line 608
    move-result v3

    .line 609
    if-gtz v3, :cond_15

    .line 610
    .line 611
    :cond_14
    if-eq v1, v4, :cond_16

    .line 612
    .line 613
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isDirectory()Z

    .line 614
    .line 615
    .line 616
    move-result v3

    .line 617
    if-nez v3, :cond_16

    .line 618
    .line 619
    :cond_15
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 620
    .line 621
    if-eqz v3, :cond_16

    .line 622
    .line 623
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 624
    .line 625
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 626
    .line 627
    invoke-static {v6, v13}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 628
    .line 629
    .line 630
    move-result-object v6

    .line 631
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 632
    .line 633
    .line 634
    :cond_16
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 635
    .line 636
    if-nez v3, :cond_18

    .line 637
    .line 638
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 639
    .line 640
    if-eqz v3, :cond_17

    .line 641
    .line 642
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 643
    .line 644
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 645
    .line 646
    invoke-static {v6, v12}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 647
    .line 648
    .line 649
    move-result-object v6

    .line 650
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    goto :goto_8

    .line 654
    :cond_17
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 655
    .line 656
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 657
    .line 658
    invoke-static {v6, v11}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v6

    .line 662
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    :cond_18
    :goto_8
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 666
    .line 667
    if-nez v3, :cond_19

    .line 668
    .line 669
    if-eq v1, v4, :cond_1a

    .line 670
    .line 671
    :cond_19
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 672
    .line 673
    if-nez v3, :cond_1a

    .line 674
    .line 675
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 676
    .line 677
    if-nez v3, :cond_1a

    .line 678
    .line 679
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 680
    .line 681
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 682
    .line 683
    invoke-static {v6, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 684
    .line 685
    .line 686
    move-result-object v6

    .line 687
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 688
    .line 689
    .line 690
    :cond_1a
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 691
    .line 692
    if-nez v3, :cond_1b

    .line 693
    .line 694
    if-eq v1, v4, :cond_1c

    .line 695
    .line 696
    :cond_1b
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 697
    .line 698
    if-nez v3, :cond_1c

    .line 699
    .line 700
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 701
    .line 702
    if-nez v3, :cond_1c

    .line 703
    .line 704
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 705
    .line 706
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 707
    .line 708
    invoke-static {v6, v15}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v6

    .line 712
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 713
    .line 714
    .line 715
    :cond_1c
    iget v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mCurrentState:I

    .line 716
    .line 717
    iget v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_COPY:I

    .line 718
    .line 719
    if-eq v3, v6, :cond_1d

    .line 720
    .line 721
    iget v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_CUT:I

    .line 722
    .line 723
    if-ne v3, v6, :cond_1e

    .line 724
    .line 725
    :cond_1d
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 726
    .line 727
    if-nez v3, :cond_1e

    .line 728
    .line 729
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 730
    .line 731
    if-nez v3, :cond_1e

    .line 732
    .line 733
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 734
    .line 735
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 736
    .line 737
    const v9, 0x7f1304c4

    .line 738
    .line 739
    .line 740
    invoke-static {v6, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 741
    .line 742
    .line 743
    move-result-object v6

    .line 744
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 745
    .line 746
    .line 747
    :cond_1e
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 748
    .line 749
    if-nez v3, :cond_1f

    .line 750
    .line 751
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 752
    .line 753
    if-nez v3, :cond_1f

    .line 754
    .line 755
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 756
    .line 757
    if-nez v3, :cond_1f

    .line 758
    .line 759
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 760
    .line 761
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 762
    .line 763
    const v9, 0x7f1301c5

    .line 764
    .line 765
    .line 766
    invoke-static {v6, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v6

    .line 770
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 771
    .line 772
    .line 773
    :cond_1f
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 774
    .line 775
    if-nez v3, :cond_20

    .line 776
    .line 777
    if-eq v1, v4, :cond_21

    .line 778
    .line 779
    :cond_20
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 780
    .line 781
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 782
    .line 783
    const v9, 0x7f1301de

    .line 784
    .line 785
    .line 786
    invoke-static {v6, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 787
    .line 788
    .line 789
    move-result-object v6

    .line 790
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 791
    .line 792
    .line 793
    :cond_21
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 794
    .line 795
    if-nez v3, :cond_22

    .line 796
    .line 797
    if-eq v1, v4, :cond_22

    .line 798
    .line 799
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 800
    .line 801
    if-nez v3, :cond_22

    .line 802
    .line 803
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->filter_file:Z

    .line 804
    .line 805
    if-nez v3, :cond_22

    .line 806
    .line 807
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 808
    .line 809
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 810
    .line 811
    const v9, 0x7f13058c

    .line 812
    .line 813
    .line 814
    invoke-static {v6, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 815
    .line 816
    .line 817
    move-result-object v6

    .line 818
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 819
    .line 820
    .line 821
    :cond_22
    iget-boolean v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->checkbox_isvisible:Z

    .line 822
    .line 823
    if-eqz v3, :cond_23

    .line 824
    .line 825
    if-eq v1, v4, :cond_24

    .line 826
    .line 827
    :cond_23
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isDirectory()Z

    .line 828
    .line 829
    .line 830
    move-result v3

    .line 831
    if-nez v3, :cond_24

    .line 832
    .line 833
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 834
    .line 835
    if-eqz v3, :cond_24

    .line 836
    .line 837
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 838
    .line 839
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 840
    .line 841
    const v9, 0x7f130631

    .line 842
    .line 843
    .line 844
    invoke-static {v6, v9}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 845
    .line 846
    .line 847
    move-result-object v6

    .line 848
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 849
    .line 850
    .line 851
    :cond_24
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 852
    .line 853
    if-eqz v3, :cond_28

    .line 854
    .line 855
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isDirectory()Z

    .line 856
    .line 857
    .line 858
    move-result v3

    .line 859
    if-eqz v3, :cond_25

    .line 860
    .line 861
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 862
    .line 863
    .line 864
    move-result-object v3

    .line 865
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 866
    .line 867
    .line 868
    goto :goto_9

    .line 869
    :cond_25
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isFile()Z

    .line 870
    .line 871
    .line 872
    move-result v3

    .line 873
    if-eqz v3, :cond_26

    .line 874
    .line 875
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 876
    .line 877
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 878
    .line 879
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 880
    .line 881
    .line 882
    :cond_26
    :goto_9
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->isDirectory()Z

    .line 883
    .line 884
    .line 885
    move-result v3

    .line 886
    if-eqz v3, :cond_27

    .line 887
    .line 888
    goto :goto_a

    .line 889
    :cond_27
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 890
    .line 891
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 892
    .line 893
    invoke-virtual {v3}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 894
    .line 895
    .line 896
    move-result-object v3

    .line 897
    invoke-virtual {v3}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v3

    .line 901
    invoke-virtual {v3, v8}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 902
    .line 903
    .line 904
    move-result v3

    .line 905
    if-eqz v3, :cond_28

    .line 906
    .line 907
    iget-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 908
    .line 909
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 910
    .line 911
    const-string v6, "/"

    .line 912
    .line 913
    invoke-virtual {v3, v6}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 914
    .line 915
    .line 916
    move-result v6

    .line 917
    const/4 v8, 0x1

    .line 918
    add-int/2addr v6, v8

    .line 919
    iget-object v8, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->audio:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 920
    .line 921
    iget-object v8, v8, Lcom/auraudio/music/smartplayer/meta/AudioItem;->path:Ljava/lang/String;

    .line 922
    .line 923
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 924
    .line 925
    .line 926
    move-result v8

    .line 927
    add-int/lit8 v8, v8, -0x4

    .line 928
    .line 929
    invoke-virtual {v3, v6, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 930
    .line 931
    .line 932
    move-result-object v3

    .line 933
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 934
    .line 935
    .line 936
    :cond_28
    :goto_a
    if-ne v1, v4, :cond_29

    .line 937
    .line 938
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v3

    .line 942
    invoke-virtual {v7, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 943
    .line 944
    .line 945
    :cond_29
    new-instance v3, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 946
    .line 947
    iget-object v4, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mContext:Landroid/content/Context;

    .line 948
    .line 949
    iget-object v6, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->itemsList:Ljava/util/List;

    .line 950
    .line 951
    invoke-direct {v3, v4, v6}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 952
    .line 953
    .line 954
    iput-object v3, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->dialogAdapter:Lcom/auraudio/music/ui/adapters/DialogAdapter;

    .line 955
    .line 956
    invoke-virtual {v5, v3}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 957
    .line 958
    .line 959
    new-instance v3, Lcom/auraudio/music/ui/adapters/FileAdapter$5;

    .line 960
    .line 961
    invoke-direct {v3, v0, v1, v2}, Lcom/auraudio/music/ui/adapters/FileAdapter$5;-><init>(Lcom/auraudio/music/ui/adapters/FileAdapter;ILjava/io/File;)V

    .line 962
    .line 963
    .line 964
    invoke-virtual {v5, v3}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 965
    .line 966
    .line 967
    iget-object v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 968
    .line 969
    const/4 v2, 0x1

    .line 970
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 971
    .line 972
    .line 973
    iget-object v1, v0, Lcom/auraudio/music/ui/adapters/FileAdapter;->mDialog:LP6/A;

    .line 974
    .line 975
    invoke-virtual {v1}, LP6/A;->show()V

    .line 976
    .line 977
    .line 978
    :cond_2a
    return-void
.end method
