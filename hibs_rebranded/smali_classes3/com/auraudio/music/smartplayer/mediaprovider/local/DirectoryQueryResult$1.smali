.class Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->loadFileAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/util/Map<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "Ljava/io/File;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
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
    check-cast p1, Ljava/util/Map;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->accept(Ljava/util/Map;)V

    return-void
.end method

.method public accept(Ljava/util/Map;)V
    .locals 2
    .param p1    # Ljava/util/Map;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    const-string v1, "dir_list"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    const-string v1, "file_list"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    const-string v1, "everything"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$402(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 5
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)Landroid/util/SparseArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$702(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;Z)Z

    .line 8
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 9
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)V

    return-void

    :catchall_0
    move-exception v0

    .line 11
    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
