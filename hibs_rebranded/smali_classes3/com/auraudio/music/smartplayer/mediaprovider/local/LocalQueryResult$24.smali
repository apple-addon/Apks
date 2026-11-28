.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadStyle(II)V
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
        "Lcom/auraudio/music/smartplayer/meta/Style;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

.field final synthetic val$page:I

.field final synthetic val$pageSize:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->val$pageSize:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->val$page:I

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/List;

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
            "Lcom/auraudio/music/smartplayer/meta/Style;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$400()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "loading style in thread..."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;

    .line 4
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->val$pageSize:I

    if-lez v0, :cond_0

    .line 5
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setLimit(I)V

    .line 6
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->val$page:I

    add-int/lit8 v0, v0, -0x1

    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->val$pageSize:I

    mul-int v0, v0, v1

    .line 7
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;->setOffset(I)V

    .line 8
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$24;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mSelf:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->findStyle(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQuery;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
