.class public Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;
.super Lcom/auraudio/music/smartplayer/medialist/MediaList;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E::",
        "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
        ">",
        "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
        "TE;>;"
    }
.end annotation


# static fields
.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field private offset:I

.field private parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TE;>;"
        }
    .end annotation
.end field

.field private size:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TE;>;II)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iput p2, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->offset:I

    .line 11
    .line 12
    iput p3, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->size:I

    .line 13
    .line 14
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->startSubSync()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private outOfBoundsMsg(I)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Index: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, ", Size: "

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget p1, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->size:I

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method private rangeCheck(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->size:I

    .line 4
    .line 5
    if-ge p1, v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 9
    .line 10
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->outOfBoundsMsg(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method private startSubSync()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->startSync()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public contains(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->contains(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->rangeCheck(I)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v1, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->offset:I

    add-int/2addr v1, p1

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->delete(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public delete(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->delete(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z

    move-result p1

    return p1
.end method

.method public deleteAll(Ljava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TE;>;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->deleteAll(Ljava/util/List;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->rangeCheck(I)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 5
    .line 6
    iget v1, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->offset:I

    .line 7
    .line 8
    add-int/2addr v1, p1

    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public getIsActive()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->getIsActive()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public offset()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->offset:I

    .line 2
    .line 3
    return v0
.end method

.method public ready()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->ready()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->release()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->rangeCheck(I)V

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v1, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->offset:I

    add-int/2addr v1, p1

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object p1

    return-object p1
.end method

.method public remove(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;)Z

    move-result p1

    return p1
.end method

.method public removeAll(Ljava/util/List;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "TE;>;)I"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeAll(Ljava/util/List;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public setData(II)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->offset:I

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->size:I

    .line 4
    .line 5
    return-void
.end method

.method public setIsActive(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->setIsActive(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public size()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->size:I

    .line 2
    .line 3
    return v0
.end method

.method public startSync()V
    .locals 0

    return-void
.end method

.method public stopSync()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/SubListOfMediaList;->parent:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->stopSync()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
