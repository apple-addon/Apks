.class Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->initSizeAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Integer;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-lez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;I)I

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->access$100()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "SlidingWindowLocalQueryResult size updated async: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 5
    invoke-static {}, LG6/e;->w()V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;Z)Z

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;->notifyChanged()V

    :cond_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult$1;->accept(Ljava/lang/Integer;)V

    return-void
.end method
