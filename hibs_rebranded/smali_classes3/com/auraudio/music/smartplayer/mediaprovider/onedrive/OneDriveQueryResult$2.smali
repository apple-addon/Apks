.class Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;->notifyLoadCompleted()V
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
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;->access$000()Lorg/apache/log4j/Logger;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "loading file in thread..."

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;)Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;Z)Z

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 6
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    return-object p1

    :catchall_0
    move-exception v0

    .line 8
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive/OneDriveQueryResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
