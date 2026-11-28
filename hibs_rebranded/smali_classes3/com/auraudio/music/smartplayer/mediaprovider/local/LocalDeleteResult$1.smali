.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;->doAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Long;)V
    .locals 1
    .param p1    # Ljava/lang/Long;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;Z)Z

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 5
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult;)V

    return-void

    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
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
    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalDeleteResult$1;->accept(Ljava/lang/Long;)V

    return-void
.end method
