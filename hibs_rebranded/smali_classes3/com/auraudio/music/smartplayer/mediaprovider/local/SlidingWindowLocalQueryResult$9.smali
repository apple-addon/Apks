.class Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->executeRxLoad(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
        "Ljava/util/List<",
        "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

.field final synthetic val$page:I

.field final synthetic val$pageSize:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->val$page:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->val$pageSize:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/List;
    .locals 3
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)Ljava/util/concurrent/atomic/AtomicInteger;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    .line 3
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->val$page:I

    sub-int/2addr v1, v0

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    const/16 v2, 0xa

    if-gt v1, v2, :cond_2

    .line 4
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 5
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->clone()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->access$100()Lorg/apache/log4j/Logger;

    move-result-object v0

    const-string v2, "Clone failed"

    invoke-virtual {v0, v2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;Ljava/lang/Throwable;)V

    :cond_0
    move-object p1, v1

    :goto_0
    if-nez p1, :cond_1

    return-object v1

    .line 7
    :cond_1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->val$pageSize:I

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setLimit(I)V

    .line 8
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->val$page:I

    add-int/lit8 v0, v0, -0x1

    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->val$pageSize:I

    mul-int v0, v0, v1

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setOffset(I)V

    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->findAudioItem(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;)Ljava/util/List;

    move-result-object p1

    return-object p1

    .line 10
    :cond_2
    new-instance p1, Ljava/util/concurrent/CancellationException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Page "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$9;->val$page:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " cancelled. Target is "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
