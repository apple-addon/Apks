.class public Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;
    }
.end annotation


# static fields
.field public static final rootFolderId:Ljava/lang/String; = "-11"

.field public static final rootPath:Ljava/lang/String; = ""


# instance fields
.field protected mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field protected mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field private mFolderPathList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->playWhileReady(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getFullPath(Ljava/util/List;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;

    .line 21
    .line 22
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, "/"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
.end method

.method private playWhileReady(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189AudioQueryResult;

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189AudioQueryResult;->filePositionToAudioPosition(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ltz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189AudioQueryResult;->filePositionToAudioPosition(I)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method private update()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadStart()V

    .line 12
    .line 13
    .line 14
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const-string v1, "path"

    .line 25
    .line 26
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 37
    .line 38
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 42
    .line 43
    invoke-virtual {v1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "path"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public audioListInPosition(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "+",
            "Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, v0, v2, v2}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-eqz v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189AudioQueryResult;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189AudioQueryResult;->filePositionToAudioPosition(I)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189AudioQueryResult;->audioListAtPosition(I)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :cond_0
    invoke-virtual {v1, v3, v2}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->setData(II)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$1;

    .line 42
    .line 43
    invoke-direct {v2, p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;ILcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-object v1
.end method

.method public back()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-gt v0, v1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    sub-int/2addr v2, v1

    .line 19
    invoke-interface {v0, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    sub-int/2addr v2, v1

    .line 29
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;

    .line 34
    .line 35
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaPath;

    .line 36
    .line 37
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-direct {v2, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 49
    .line 50
    .line 51
    return v1
.end method

.method public currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 14
    .line 15
    return-object v0
.end method

.method public currentFileList()Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-object v0
.end method

.method public currentFileList(I)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return-object p1
.end method

.method public delete(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->delete(Ljava/util/List;)V

    return-void
.end method

.method public delete(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 7
    :cond_0
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$4;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;)V

    .line 8
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    move-result-object v0

    .line 9
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object v0

    .line 10
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v1

    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$3;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;Ljava/util/List;)V

    .line 11
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    return-void
.end method

.method public fileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    const-class v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 14
    .line 15
    invoke-interface {v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-string v2, "path"

    .line 24
    .line 25
    invoke-virtual {v0, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 34
    .line 35
    .line 36
    return-object v1
.end method

.method public getCurrentFolderPathList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 3

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    move-object v0, p1

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaPath;

    .line 6
    .line 7
    const-string v1, "meta_fs_id"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 16
    .line 17
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;

    .line 18
    .line 19
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {v1, p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p1, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 35
    .line 36
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 40
    .line 41
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 42
    .line 43
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->getFullPath(Ljava/util/List;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v1, "meta_path"

    .line 48
    .line 49
    invoke-virtual {p1, v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    const/4 v0, 0x2

    .line 59
    if-lt p1, v0, :cond_2

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 62
    .line 63
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    add-int/lit8 v0, v0, -0x1

    .line 68
    .line 69
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 76
    .line 77
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaPath;

    .line 78
    .line 79
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mFolderPathList:Ljava/util/List;

    .line 80
    .line 81
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->getFullPath(Ljava/util/List;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$FolderPath;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-direct {v1, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    const-string p1, "meta_parent"

    .line 93
    .line 94
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->setMeta(Ljava/lang/String;Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->update()V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public onChangeStart(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    return-void
.end method

.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyListener()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->clearOnChangedListeners()V

    .line 9
    .line 10
    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->notifyLoadCompleted()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public play(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$2;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public playTrack(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-le v0, p2, :cond_0

    .line 8
    .line 9
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public readHistoryPath()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaPath;

    .line 6
    .line 7
    const-string v1, ""

    .line 8
    .line 9
    const-string v2, "-11"

    .line 10
    .line 11
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public refresh()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189MediaExplorer;->update()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public resolvePathInfo(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method
