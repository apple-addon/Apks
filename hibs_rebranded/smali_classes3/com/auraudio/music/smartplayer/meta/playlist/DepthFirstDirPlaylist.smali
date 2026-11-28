.class public Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;
.super Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
    }
.end annotation


# static fields
.field private static audioFilter:Ljava/io/FileFilter; = null

.field private static dirFilter:Ljava/io/FileFilter; = null

.field private static final filterStartwords:[Ljava/lang/String;

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final serialVersionUID:J = 0x6576410c0a860a3aL


# instance fields
.field private transient mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

.field private mIsSkipFolder:Z

.field private mName:Ljava/lang/String;

.field private mPath:Ljava/lang/String;

.field private transient mRoot:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    const-string v18, "Record"

    .line 10
    .line 11
    const-string v19, "Call"

    .line 12
    .line 13
    const-string v1, "Android"

    .line 14
    .line 15
    const-string v2, "Tencent"

    .line 16
    .line 17
    const-string v3, "Pictures"

    .line 18
    .line 19
    const-string v4, "DCIM"

    .line 20
    .line 21
    const-string v5, "."

    .line 22
    .line 23
    const-string v6, "LOST.DIR"

    .line 24
    .line 25
    const-string v7, "system"

    .line 26
    .line 27
    const-string v8, "data"

    .line 28
    .line 29
    const-string v9, "Sdk"

    .line 30
    .line 31
    const-string v10, "360"

    .line 32
    .line 33
    const-string v11, "youku"

    .line 34
    .line 35
    const-string v12, "360Log"

    .line 36
    .line 37
    const-string v13, "tudou"

    .line 38
    .line 39
    const-string v14, "QQLive"

    .line 40
    .line 41
    const-string v15, "91PandaReader"

    .line 42
    .line 43
    const-string v16, "Amap"

    .line 44
    .line 45
    const-string v17, "Movies"

    .line 46
    .line 47
    filled-new-array/range {v1 .. v19}, [Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->filterStartwords:[Ljava/lang/String;

    .line 52
    .line 53
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$1;

    .line 54
    .line 55
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$1;-><init>()V

    .line 56
    .line 57
    .line 58
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->dirFilter:Ljava/io/FileFilter;

    .line 59
    .line 60
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$2;

    .line 61
    .line 62
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$2;-><init>()V

    .line 63
    .line 64
    .line 65
    sput-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->audioFilter:Ljava/io/FileFilter;

    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mIsSkipFolder:Z

    .line 6
    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mPath:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mName:Ljava/lang/String;

    .line 20
    .line 21
    iput-boolean p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mIsSkipFolder:Z

    .line 22
    .line 23
    new-instance p1, Ljava/io/File;

    .line 24
    .line 25
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_0

    .line 39
    .line 40
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 51
    .line 52
    const-string p2, "dirPath not exists or not a directory."

    .line 53
    .line 54
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    .line 59
    .line 60
    const-string p2, "folder is null"

    .line 61
    .line 62
    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    throw p1
.end method

.method public static synthetic access$000()[Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->filterStartwords:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100()Ljava/io/FileFilter;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->dirFilter:Ljava/io/FileFilter;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$200()Ljava/io/FileFilter;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->audioFilter:Ljava/io/FileFilter;

    .line 2
    .line 3
    return-object v0
.end method

.method private createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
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
    new-instance v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 28
    .line 29
    .line 30
    return-object v0

    .line 31
    :cond_1
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v1, p1, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mRoot:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 41
    .line 42
    return-object v1
.end method

.method private findLastChild(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->isInit()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init()V

    .line 12
    .line 13
    .line 14
    :cond_1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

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
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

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
    check-cast p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 35
    .line 36
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findLastChild(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    :cond_2
    return-object p1
.end method

.method private findValidFolderBackward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getParent()Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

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
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->isInit()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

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
    iput v0, v1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 30
    .line 31
    :cond_2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->reset()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->findChildFolderBackward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-nez v0, :cond_4

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->reset()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    invoke-direct {p0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderBackward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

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
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findLastChild(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->resetAndInit()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    if-nez v0, :cond_5

    .line 70
    .line 71
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderBackward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    :cond_5
    return-object p1
.end method

.method private findValidFolderForward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;Z)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->isInit()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getNextChild()Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getParent()Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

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
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->isInit()Z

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
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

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
    iput p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 44
    .line 45
    :cond_2
    invoke-direct {p0, p2, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderForward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;Z)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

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
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init()V

    .line 54
    .line 55
    .line 56
    iget-boolean v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPlayDone:Z

    .line 57
    .line 58
    if-nez v1, :cond_5

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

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
    invoke-direct {p0, v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderForward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;Z)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_6

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->isPlayedDone()Z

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
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getNextChild()Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    goto :goto_0
.end method

.method private jumpBackward(Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;Z)Z
    .locals 1

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderBackward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getParent()Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-eqz p2, :cond_0

    .line 16
    .line 17
    iget-object v0, p2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->childs:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    add-int/lit8 v0, v0, 0x1

    .line 24
    .line 25
    iput v0, p2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->position:I

    .line 26
    .line 27
    :cond_0
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mPath:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cleanPlayedAudioCount()V

    .line 35
    .line 36
    .line 37
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 38
    return p1
.end method


# virtual methods
.method public add(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public add(Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 2
    const/4 p1, 0x0

    return p1
.end method

.method public clear()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    return-void
.end method

.method public clearPlayedState()V
    .locals 0

    return-void
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->get(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public getAudioListByOriginalIndex(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getAudioListByOriginalIndex(I)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public getCurrentPositionOrigIndex()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getCurrentPositionOrigIndex()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getItemInfo(I)Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return-object p1
.end method

.method public getPosition()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getPosition()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method

.method public getPositionOrigIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getPositionOrigIndex(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->index(Lcom/auraudio/music/smartplayer/meta/AudioItem;)I

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public initIfNeeded()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->initIfNeeded()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/io/File;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mPath:Ljava/lang/String;

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    new-instance v1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 24
    .line 25
    const-string v2, "/"

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;-><init>(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mRoot:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 32
    .line 33
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 44
    .line 45
    const-string v1, "dirPath not exists or not a directory."

    .line 46
    .line 47
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw v0
.end method

.method public insertOrUpdateCount(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;I)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public isAllAudioBeenPlayed()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public items()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    const/4 v0, 0x0

    return-object v0
.end method

.method public name()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public originalIndex2RealIndex(I)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->originalIndex2RealIndex(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public playIndex(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(I)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public playIndex(IILjava/lang/String;)Z
    .locals 1

    .line 3
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    move-result-object p3

    if-eqz p3, :cond_0

    const/4 v0, 0x0

    .line 4
    invoke-virtual {p3, p1, p2, v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(IILjava/lang/String;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_b

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    sget-object v4, Lcom/auraudio/music/smartplayer/utils/NameString;->file_skip:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-virtual {v3, v4, v5, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_a

    .line 29
    .line 30
    iget-boolean v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mIsSkipFolder:Z

    .line 31
    .line 32
    if-eqz v3, :cond_a

    .line 33
    .line 34
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    sget-object v4, Lcom/auraudio/music/smartplayer/meta/PlayMode;->SINGLE:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 39
    .line 40
    if-eq v3, v4, :cond_a

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size()I

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getPosition()I

    .line 46
    .line 47
    .line 48
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 49
    .line 50
    new-instance v4, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v5, "pl.isAllAudioBeenPlayed() : "

    .line 56
    .line 57
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->isAllAudioBeenPlayed()Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->isAllAudioBeenPlayed()Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_9

    .line 79
    .line 80
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 81
    .line 82
    iput-boolean v2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPlayDone:Z

    .line 83
    .line 84
    invoke-direct {p0, p2, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderForward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;Z)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    if-eqz p2, :cond_1

    .line 89
    .line 90
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 91
    .line 92
    iget-object p1, p2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    .line 93
    .line 94
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mPath:Ljava/lang/String;

    .line 95
    .line 96
    goto :goto_0

    .line 97
    :cond_1
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 98
    .line 99
    .line 100
    move-result-object p2

    .line 101
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/PlayMode;->ORDER:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 102
    .line 103
    if-ne p2, v3, :cond_2

    .line 104
    .line 105
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cleanPlayedAudioCount()V

    .line 106
    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->stop()V

    .line 113
    .line 114
    .line 115
    return v1

    .line 116
    :cond_2
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    sget-object v3, Lcom/auraudio/music/smartplayer/meta/PlayMode;->RANDOM:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 121
    .line 122
    if-eq p2, v3, :cond_5

    .line 123
    .line 124
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    sget-object p2, Lcom/auraudio/music/smartplayer/meta/PlayMode;->LIST_LOOP:Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 129
    .line 130
    if-ne p1, p2, :cond_3

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->cleanPlayedAudioCount()V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 137
    .line 138
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    if-eqz p1, :cond_4

    .line 143
    .line 144
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 145
    .line 146
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(I)Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    return p1

    .line 155
    :cond_4
    return v1

    .line 156
    :cond_5
    :goto_1
    new-instance p1, Ljava/io/File;

    .line 157
    .line 158
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mRoot:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 159
    .line 160
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    .line 161
    .line 162
    invoke-direct {p1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 166
    .line 167
    .line 168
    move-result p2

    .line 169
    if-eqz p2, :cond_8

    .line 170
    .line 171
    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    .line 172
    .line 173
    .line 174
    move-result p2

    .line 175
    if-eqz p2, :cond_8

    .line 176
    .line 177
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->createFolderTree(Ljava/io/File;)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 182
    .line 183
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->init()V

    .line 184
    .line 185
    .line 186
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 187
    .line 188
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    if-eqz p1, :cond_6

    .line 193
    .line 194
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 195
    .line 196
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(I)Z

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    return p1

    .line 205
    :cond_6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 206
    .line 207
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderForward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;Z)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    if-eqz p1, :cond_7

    .line 212
    .line 213
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 214
    .line 215
    iget-object p2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    .line 216
    .line 217
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mPath:Ljava/lang/String;

    .line 218
    .line 219
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    if-eqz p1, :cond_7

    .line 224
    .line 225
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 226
    .line 227
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 228
    .line 229
    .line 230
    move-result-object p1

    .line 231
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(I)Z

    .line 232
    .line 233
    .line 234
    move-result p1

    .line 235
    return p1

    .line 236
    :cond_7
    return v1

    .line 237
    :cond_8
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 238
    .line 239
    const-string p2, "dirPath not exists or not a directory."

    .line 240
    .line 241
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    throw p1

    .line 245
    :cond_9
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    return p1

    .line 250
    :cond_a
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playNext(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 251
    .line 252
    .line 253
    move-result p1

    .line 254
    return p1

    .line 255
    :cond_b
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 256
    .line 257
    .line 258
    move-result-object p1

    .line 259
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->file_skip:Ljava/lang/String;

    .line 260
    .line 261
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {p1, p2, v0, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    if-eqz p1, :cond_c

    .line 270
    .line 271
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mIsSkipFolder:Z

    .line 272
    .line 273
    if-eqz p1, :cond_c

    .line 274
    .line 275
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 276
    .line 277
    iput-boolean v2, p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPlayDone:Z

    .line 278
    .line 279
    invoke-direct {p0, p1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->findValidFolderForward(Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;Z)Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    if-eqz p1, :cond_c

    .line 284
    .line 285
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 286
    .line 287
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->selfPath:Ljava/lang/String;

    .line 288
    .line 289
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mPath:Ljava/lang/String;

    .line 290
    .line 291
    :cond_c
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 292
    .line 293
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    if-eqz p1, :cond_d

    .line 298
    .line 299
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 300
    .line 301
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 302
    .line 303
    .line 304
    move-result-object p1

    .line 305
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(I)Z

    .line 306
    .line 307
    .line 308
    move-result p1

    .line 309
    return p1

    .line 310
    :cond_d
    return v1
.end method

.method public playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_8

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getPlayedAudioCount()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x1

    .line 18
    if-ne v2, v3, :cond_5

    .line 19
    .line 20
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$3;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 21
    .line 22
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    aget v2, v2, v4

    .line 31
    .line 32
    if-eq v2, v3, :cond_2

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getPosition()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    return p1

    .line 46
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->file_skip:Ljava/lang/String;

    .line 51
    .line 52
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {p1, p2, v2, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_3

    .line 61
    .line 62
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mIsSkipFolder:Z

    .line 63
    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    const/4 v3, 0x0

    .line 68
    :goto_1
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->jumpBackward(Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;Z)Z

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 72
    .line 73
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(I)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    return p1

    .line 84
    :cond_4
    return v1

    .line 85
    :cond_5
    sget-object v2, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$3;->$SwitchMap$com$hiby$music$smartplayer$meta$PlayMode:[I

    .line 86
    .line 87
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/meta/IPlayMode;->type()Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    aget v2, v2, v4

    .line 96
    .line 97
    if-eq v2, v3, :cond_7

    .line 98
    .line 99
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->getPosition()I

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-nez v2, :cond_7

    .line 104
    .line 105
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    sget-object v4, Lcom/auraudio/music/smartplayer/utils/NameString;->file_skip:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-virtual {v2, v4, v5, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    if-eqz v2, :cond_6

    .line 120
    .line 121
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mIsSkipFolder:Z

    .line 122
    .line 123
    if-eqz v2, :cond_6

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    const/4 v3, 0x0

    .line 127
    :goto_2
    invoke-direct {p0, v0, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->jumpBackward(Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;Z)Z

    .line 128
    .line 129
    .line 130
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 131
    .line 132
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-eqz v2, :cond_7

    .line 137
    .line 138
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playIndex(I)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    return p1

    .line 149
    :cond_7
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playPrevious(Lcom/auraudio/music/smartplayer/meta/IPlayMode;Z)Z

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    return p1

    .line 154
    :cond_8
    return v1
.end method

.method public playRealIndex(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndex(I)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public playRealIndex(II)Z
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0, p1, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->playRealIndex(II)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public remove([I)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    return p1
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;
    .locals 1

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->remove(I)Lcom/auraudio/music/smartplayer/meta/AudioItem;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->remove(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public remove(Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/UnsupportedOperationException;,
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 2
    const/4 p1, 0x0

    return p1
.end method

.method public rename(Ljava/lang/String;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->setPosition(I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public size()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalStateException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist;->mCurrentFolder:Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/DepthFirstDirPlaylist$Folder;->getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/LocalPathPlaylist;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->size()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
.end method
