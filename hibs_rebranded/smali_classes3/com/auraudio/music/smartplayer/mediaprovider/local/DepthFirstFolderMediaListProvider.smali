.class public Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;
.super Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;,
        Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$MyId;
    }
.end annotation


# static fields
.field public static final MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

.field private static dirFilter:Ljava/io/FileFilter;

.field private static final filterStartwords:[Ljava/lang/String;

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private transient mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

.field private mPath:Ljava/lang/String;

.field private transient mRoot:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$MyId;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$MyId;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 15
    .line 16
    const-string v18, "Record"

    .line 17
    .line 18
    const-string v19, "Call"

    .line 19
    .line 20
    const-string v1, "Android"

    .line 21
    .line 22
    const-string v2, "Tencent"

    .line 23
    .line 24
    const-string v3, "Pictures"

    .line 25
    .line 26
    const-string v4, "DCIM"

    .line 27
    .line 28
    const-string v5, "."

    .line 29
    .line 30
    const-string v6, "LOST.DIR"

    .line 31
    .line 32
    const-string v7, "system"

    .line 33
    .line 34
    const-string v8, "data"

    .line 35
    .line 36
    const-string v9, "Sdk"

    .line 37
    .line 38
    const-string v10, "360"

    .line 39
    .line 40
    const-string v11, "youku"

    .line 41
    .line 42
    const-string v12, "360Log"

    .line 43
    .line 44
    const-string v13, "tudou"

    .line 45
    .line 46
    const-string v14, "QQLive"

    .line 47
    .line 48
    const-string v15, "91PandaReader"

    .line 49
    .line 50
    const-string v16, "Amap"

    .line 51
    .line 52
    const-string v17, "Movies"

    .line 53
    .line 54
    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->filterStartwords:[Ljava/lang/String;

    .line 59
    .line 60
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$1;

    .line 61
    .line 62
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$1;-><init>()V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->dirFilter:Ljava/io/FileFilter;

    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/MediaListProvider;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$000()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->filterStartwords:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Ljava/io/FileFilter;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->dirFilter:Ljava/io/FileFilter;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200()Lorg/apache/log4j/Logger;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->logger:Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method private createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/io/File;->getParent()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v1, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mRoot:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 41
    .line 42
    return-object v1
.end method

.method private findLastChild(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->isInit()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init()V

    .line 12
    .line 13
    .line 14
    :cond_1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_2

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    add-int/lit8 v0, v0, -0x1

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 35
    .line 36
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findLastChild(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_2
    return-object p1
.end method

.method private findValidFolderBackward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->getParent()Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_1
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->isInit()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    iput v0, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 30
    .line 31
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->reset()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->findChildFolderBackward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_4

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->reset()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findValidFolderBackward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    return-object p1

    .line 57
    :cond_3
    return-object v1

    .line 58
    :cond_4
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findLastChild(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->resetAndInit()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-nez v0, :cond_5

    .line 70
    .line 71
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findValidFolderBackward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :cond_5
    return-object p1
.end method

.method private findValidFolderForward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;Z)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->isInit()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->getNextChild()Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    if-eqz p2, :cond_3

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->getParent()Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    if-nez p2, :cond_1

    .line 24
    .line 25
    return-object v1

    .line 26
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->isInit()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v1, 0x1

    .line 31
    if-nez v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    add-int/2addr p1, v1

    .line 43
    iput p1, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 44
    .line 45
    :cond_2
    invoke-direct {p0, p2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findValidFolderForward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;Z)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_3
    if-nez v0, :cond_4

    .line 51
    .line 52
    return-object v1

    .line 53
    :cond_4
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init()V

    .line 54
    .line 55
    .line 56
    iget-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_5

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_5
    const/4 v1, 0x0

    .line 68
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findValidFolderForward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;Z)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->isPlayedDone()Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    if-nez v1, :cond_6

    .line 79
    .line 80
    return-object v0

    .line 81
    :cond_6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->getNextChild()Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    goto :goto_0
.end method

.method private getAccessibleStoragePath(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    return-object p1

    .line 31
    :cond_0
    const-string v1, "/storage"

    .line 32
    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_5

    .line 50
    .line 51
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 52
    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    const/4 v1, 0x0

    .line 56
    const v2, 0x7fffffff

    .line 57
    .line 58
    .line 59
    :goto_0
    if-eqz v0, :cond_3

    .line 60
    .line 61
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v3, :cond_3

    .line 64
    .line 65
    new-instance v3, Ljava/io/File;

    .line 66
    .line 67
    iget-object v4, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-eqz v4, :cond_2

    .line 77
    .line 78
    invoke-virtual {v3}, Ljava/io/File;->canRead()Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-eqz v4, :cond_2

    .line 83
    .line 84
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    if-eqz v4, :cond_2

    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    if-eqz v3, :cond_2

    .line 95
    .line 96
    array-length v3, v3

    .line 97
    const/4 v4, 0x2

    .line 98
    if-lt v3, v4, :cond_2

    .line 99
    .line 100
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-ge v3, v2, :cond_2

    .line 107
    .line 108
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 109
    .line 110
    move v2, v3

    .line 111
    :cond_2
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->parent:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    if-eqz v1, :cond_4

    .line 115
    .line 116
    new-instance p1, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 119
    .line 120
    .line 121
    const-string v0, "getAccessibleStoragePath found: "

    .line 122
    .line 123
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    return-object v1

    .line 137
    :cond_4
    new-instance v0, Ljava/io/File;

    .line 138
    .line 139
    const-string v1, "/sdcard"

    .line 140
    .line 141
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-eqz v2, :cond_5

    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    if-eqz v0, :cond_5

    .line 155
    .line 156
    return-object v1

    .line 157
    :cond_5
    return-object p1
.end method

.method private init(Ljava/lang/String;)Z
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->canRead()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mPath:Ljava/lang/String;

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 28
    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->reset()V

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init()V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method private isFolderSkip()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/NameString;->file_skip:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    return v0
.end method

.method private jumpBackward()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findValidFolderBackward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->getParent()Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->childs:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2, v0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 22
    .line 23
    iput v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->position:I

    .line 24
    .line 25
    :cond_0
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mPath:Ljava/lang/String;

    .line 30
    .line 31
    :cond_1
    return-void
.end method


# virtual methods
.method public varargs configure([Ljava/lang/Object;)Z
    .locals 3

    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    return v2

    .line 7
    :cond_0
    aget-object p1, p1, v2

    .line 8
    .line 9
    check-cast p1, Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->init(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public myId()Lcom/auraudio/music/smartplayer/xmodule/Xid;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 2
    .line 3
    return-object v0
.end method

.method public next()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayer()Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->currentPlayMode()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/meta/PlayModeImpl;->GetPlayModeImpl(Lcom/auraudio/music/smartplayer/meta/PlayMode;)Lcom/auraudio/music/smartplayer/meta/IPlayMode;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->isFolderSkip()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_6

    .line 28
    .line 29
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 30
    .line 31
    const/4 v4, 0x1

    .line 32
    iput-boolean v4, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPlayDone:Z

    .line 33
    .line 34
    invoke-direct {p0, v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findValidFolderForward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;Z)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    iput-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 41
    .line 42
    iget-object v0, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mPath:Ljava/lang/String;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 52
    .line 53
    if-ne v3, v5, :cond_2

    .line 54
    .line 55
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/player/IPlayer;->stop()V

    .line 56
    .line 57
    .line 58
    return-object v1

    .line 59
    :cond_2
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 64
    .line 65
    if-eq v0, v3, :cond_3

    .line 66
    .line 67
    invoke-interface {v2}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 72
    .line 73
    if-ne v0, v2, :cond_4

    .line 74
    .line 75
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mRoot:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 76
    .line 77
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 78
    .line 79
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->getAccessibleStoragePath(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    new-instance v2, Ljava/io/File;

    .line 84
    .line 85
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    invoke-virtual {v2}, Ljava/io/File;->isDirectory()Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 105
    .line 106
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->init()V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    if-nez v0, :cond_4

    .line 116
    .line 117
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 118
    .line 119
    invoke-direct {p0, v0, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->findValidFolderForward(Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;Z)Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-eqz v0, :cond_4

    .line 124
    .line 125
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 126
    .line 127
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->selfPath:Ljava/lang/String;

    .line 128
    .line 129
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mPath:Ljava/lang/String;

    .line 130
    .line 131
    :cond_4
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 132
    .line 133
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    return-object v0

    .line 146
    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 147
    .line 148
    const-string v1, "dirPath not exists or not a directory."

    .line 149
    .line 150
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    throw v0

    .line 154
    :cond_6
    return-object v1
.end method

.method public previous()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->isFolderSkip()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->jumpBackward()V

    .line 14
    .line 15
    .line 16
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->audioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0

    .line 31
    :cond_2
    return-object v1
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider;->mCurrentFolder:Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DepthFirstFolderMediaListProvider$Folder;->reset()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
