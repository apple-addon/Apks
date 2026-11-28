.class Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;->loadFileAsync()V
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
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "Lcom/dropbox/core/v2/files/Metadata;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/dropbox/core/v2/files/Metadata;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;->access$000()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "loading audio in thread..."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;)Ljava/util/Map;

    move-result-object p1

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;->access$802(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;Z)Z

    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQueryResult;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 7
    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
