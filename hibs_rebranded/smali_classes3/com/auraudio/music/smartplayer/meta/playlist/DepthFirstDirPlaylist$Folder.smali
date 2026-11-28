.class Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Folder"
.end annotation


# instance fields
.field audioFileUris:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field childs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;",
            ">;"
        }
    .end annotation
.end field

.field inited:Z

.field transient myPlayList:Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

.field parent:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

.field position:I

.field selfPath:Ljava/lang/String;

.field selfPlayDone:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V
    .locals 1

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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->audioFileUris:Ljava/util/List;

    .line 17
    .line 18
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->parent:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 21
    .line 22
    return-void
.end method

.method private filter(Ljava/lang/String;)Z
    .locals 2

    .line 1
    const-string v0, "MicroMsg"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const-string v0, "BaiduMap"

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    return p1
.end method

.method private initPlaylist()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->audioFileUris:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/Base64;->encode([B)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->audioFileUris:Ljava/util/List;

    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->myPlayList:Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x1

    .line 32
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPlayDone:Z

    .line 33
    .line 34
    :goto_0
    return-void
.end method


# virtual methods
.method public findChildFolderBackward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-lez p1, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 10
    .line 11
    add-int/lit8 p1, p1, -0x1

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 18
    .line 19
    return-object p1

    .line 20
    :cond_0
    const/4 p1, 0x0

    .line 21
    return-object p1
.end method

.method public getNextChild()Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 14
    .line 15
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 16
    .line 17
    add-int/lit8 v2, v1, 0x1

    .line 18
    .line 19
    iput v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 26
    .line 27
    return-object v0
.end method

.method public getParent()Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->parent:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->inited:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->myPlayList:Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->initPlaylist()V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->myPlayList:Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 16
    .line 17
    return-object v0
.end method

.method public init()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    return-void
.end method

.method public init(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V
    .locals 7

    .line 2
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->inited:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->inited:Z

    .line 4
    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 5
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->access$100()Ljava/io/FileFilter;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-eqz v1, :cond_6

    .line 6
    array-length v4, v1

    if-lez v4, :cond_6

    .line 7
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v4

    invoke-virtual {v4, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getDeviceType(I)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 9
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    move-result-object v4

    invoke-virtual {v4, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getFileToSort(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    if-nez v4, :cond_2

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v4

    invoke-virtual {v4, v1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    goto :goto_0

    .line 11
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v4

    invoke-virtual {v4, v1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFilesort(Ljava/util/List;)Ljava/util/List;

    move-result-object v4

    .line 12
    :cond_2
    :goto_0
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/io/File;

    .line 13
    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-direct {p0, v5}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->filter(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_3

    goto :goto_1

    :cond_3
    if-eqz p1, :cond_4

    .line 14
    new-instance v5, Ljava/io/File;

    iget-object v6, p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    invoke-direct {v5, v6}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/io/File;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    move-object v5, p1

    goto :goto_2

    :cond_4
    move-object v5, v3

    :goto_2
    if-nez v5, :cond_5

    .line 15
    new-instance v5, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    invoke-virtual {v4}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v5, v4, p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 16
    :cond_5
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 17
    :cond_6
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->access$200()Ljava/io/FileFilter;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/File;->listFiles(Ljava/io/FileFilter;)[Ljava/io/File;

    move-result-object p1

    if-eqz p1, :cond_a

    .line 18
    array-length v0, p1

    if-nez v0, :cond_7

    goto :goto_4

    .line 19
    :cond_7
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object v0

    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getDeviceType(I)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 21
    invoke-static {v3}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getInstance(Lcom/auraudio/music/smartplayer/meta/playlist/SortFile$FileSort;)Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/SortFile;->getFileUrisToSort(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->audioFileUris:Ljava/util/List;

    if-nez v0, :cond_9

    .line 22
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFileUrissort(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->audioFileUris:Ljava/util/List;

    goto :goto_3

    .line 23
    :cond_8
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getInstance()Lcom/auraudio/music/smartplayer/utils/SortUtils;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/utils/SortUtils;->getFileUrissort(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->audioFileUris:Ljava/util/List;

    .line 24
    :cond_9
    :goto_3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->initPlaylist()V

    return-void

    .line 25
    :cond_a
    :goto_4
    iput-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->myPlayList:Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    return-void
.end method

.method public isDone()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPlayDone:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    return v2

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    sub-int/2addr v0, v2

    .line 23
    iget v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 24
    .line 25
    if-ne v0, v3, :cond_1

    .line 26
    .line 27
    return v2

    .line 28
    :cond_1
    return v1
.end method

.method public isInit()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->inited:Z

    .line 2
    .line 3
    return v0
.end method

.method public isPlayedDone()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPlayDone:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    sub-int/2addr v1, v2

    .line 15
    if-lt v0, v1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v2, 0x0

    .line 19
    :goto_0
    return v2
.end method

.method public reset()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPlayDone:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 5
    .line 6
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x0

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 22
    .line 23
    iput-object v3, v2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->parent:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 29
    .line 30
    .line 31
    iput-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->myPlayList:Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 32
    .line 33
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->inited:Z

    .line 34
    .line 35
    iput v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->audioFileUris:Ljava/util/List;

    .line 38
    .line 39
    invoke-interface {v0, v0}, Ljava/util/List;->removeAll(Ljava/util/Collection;)Z

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public resetAndInit()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->reset()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
