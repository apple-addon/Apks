.class public Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;
.super Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private isRoot:Z

.field protected mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;",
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


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->isRoot:Z

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->playWhileReady(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private initPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaPath;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaPath;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private playWhileReady(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxAudioQueryResult;

    .line 6
    .line 7
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxAudioQueryResult;->filePositionToAudioPosition(I)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ltz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxAudioQueryResult;->filePositionToAudioPosition(I)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->logger:Lorg/apache/log4j/Logger;

    .line 18
    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v3, "tag-n play position="

    .line 25
    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p2, ", index="

    .line 33
    .line 34
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {v1, p2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-eqz p1, :cond_0

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 54
    .line 55
    .line 56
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
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;->query(Ljava/lang/Class;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->where()Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "path"

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Where;->equalTo(Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 34
    .line 35
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 39
    .line 40
    invoke-virtual {v1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->registerOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 41
    .line 42
    .line 43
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
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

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
    const-class v2, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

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
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxAudioQueryResult;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxAudioQueryResult;->filePositionToAudioPosition(I)I

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxAudioQueryResult;->audioListAtPosition(I)Ljava/util/List;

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
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$1;

    .line 42
    .line 43
    invoke-direct {v2, p0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;ILcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;)V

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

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
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ltz v2, :cond_2

    .line 18
    .line 19
    const-string v2, ""

    .line 20
    .line 21
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const-string v2, "/"

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_2

    .line 35
    .line 36
    invoke-virtual {v0, v2}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->initPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    return v0

    .line 53
    :cond_2
    :goto_0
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->audioList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->mCurrentFileList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->delete(Ljava/util/List;)V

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

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$4;

    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;)V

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

    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$3;

    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;Ljava/util/List;)V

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
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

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

.method public go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    return-void

    .line 11
    :cond_1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 12
    .line 13
    const-string p1, ""

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->isRoot:Z

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    const/4 p1, 0x0

    .line 26
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->isRoot:Z

    .line 27
    .line 28
    :goto_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->update()V

    .line 29
    .line 30
    .line 31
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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->mCurrentAudioList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 13
    .line 14
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public play(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->currentAudioList()Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$2;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;I)V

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
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->play()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public readHistoryPath()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->mCurrentPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, ""

    .line 6
    .line 7
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->initPath(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->go(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public refresh()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxMediaExplorer;->update()V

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
