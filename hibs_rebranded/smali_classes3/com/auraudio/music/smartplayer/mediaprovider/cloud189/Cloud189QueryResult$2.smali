.class Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->loadFileAsync()V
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
        "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/cloudpan189/entity/action/ActionInfo$CommonFileInfo;",
            ">;>;"
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Query;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Manager;->loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189Query;)Ljava/util/Map;

    move-result-object p1

    if-nez p1, :cond_0

    .line 3
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$602(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;Ljava/util/List;)Ljava/util/List;

    .line 5
    const-string v0, "everything"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 7
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)Ljava/util/List;

    move-result-object v2

    const/4 v3, 0x0

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$802(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;Z)Z

    .line 10
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/cloud189/Cloud189QueryResult;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 11
    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
