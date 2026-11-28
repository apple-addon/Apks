.class Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->loadFileAsync()V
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
        "Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;",
        ">;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/util/Map;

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
            "Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;",
            ">;>;"
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$000()Lorg/apache/log4j/Logger;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQuery;

    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQuery;)Ljava/util/Map;

    move-result-object p1

    if-nez p1, :cond_0

    .line 4
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$702(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 6
    const-string v0, "everything"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    .line 8
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Ljava/util/List;

    move-result-object v2

    const/4 v3, 0x0

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 10
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$902(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Z)Z

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 12
    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
