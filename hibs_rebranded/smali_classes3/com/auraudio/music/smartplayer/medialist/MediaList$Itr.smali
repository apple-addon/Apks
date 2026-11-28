.class Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/medialist/MediaList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "Itr"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TE;>;"
    }
.end annotation


# instance fields
.field cursor:I

.field expectedModCount:I

.field lastRet:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->lastRet:I

    .line 3
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->modifyCount()I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput p1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->expectedModCount:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/medialist/MediaList$1;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;-><init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method


# virtual methods
.method public final checkForComodification()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->modifyCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->expectedModCount:I

    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method public hasNext()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    iget v2, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->cursor:I

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eq v2, v0, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :cond_1
    return v1
.end method

.method public next()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 3
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->checkForComodification()V

    .line 4
    iget v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->cursor:I

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    add-int/lit8 v1, v0, 0x1

    .line 7
    iput v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->cursor:I

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->lastRet:I

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v0

    return-object v0

    .line 9
    :cond_1
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0

    .line 10
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->next()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v0

    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->lastRet:I

    .line 9
    .line 10
    if-ltz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->checkForComodification()V

    .line 13
    .line 14
    .line 15
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 16
    .line 17
    iget v1, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->lastRet:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 20
    .line 21
    .line 22
    iget v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->lastRet:I

    .line 23
    .line 24
    iput v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->cursor:I

    .line 25
    .line 26
    const/4 v0, -0x1

    .line 27
    iput v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->lastRet:I

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->this$0:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 30
    .line 31
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;->mResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;->modifyCount()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p0, Lcom/auraudio/music/smartplayer/medialist/MediaList$Itr;->expectedModCount:I
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 43
    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 49
    .line 50
    .line 51
    throw v0
.end method
