.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;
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

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->lastRet:I

    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->expectedModCount:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$1;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    return-void
.end method


# virtual methods
.method public final checkForComodification()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->expectedModCount:I

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public hasNext()Z
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->cursor:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 4
    .line 5
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public next()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->checkForComodification()V

    .line 3
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->cursor:I

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mMediaInfos:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    add-int/lit8 v1, v0, 0x1

    .line 6
    iput v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->cursor:I

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->lastRet:I

    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v0

    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    throw v0

    .line 9
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->next()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    move-result-object v0

    return-object v0
.end method

.method public remove()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->lastRet:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->checkForComodification()V

    .line 6
    .line 7
    .line 8
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 9
    .line 10
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->lastRet:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->remove(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->lastRet:I

    .line 16
    .line 17
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->cursor:I

    .line 18
    .line 19
    const/4 v0, -0x1

    .line 20
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->lastRet:I

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$Itr;->expectedModCount:I
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    return-void

    .line 31
    :catch_0
    new-instance v0, Ljava/util/ConcurrentModificationException;

    .line 32
    .line 33
    invoke-direct {v0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 34
    .line 35
    .line 36
    throw v0

    .line 37
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 40
    .line 41
    .line 42
    throw v0
.end method
