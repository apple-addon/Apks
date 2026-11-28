.class Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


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
        "Lra/g<",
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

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
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/util/Map;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;->accept(Ljava/util/Map;)V

    return-void
.end method

.method public accept(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/baidu/pcs/BaiduPCSActionInfo$PCSCommonFileInfo;",
            ">;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "load audio complete. Accept in thread..."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    if-eqz p1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    const-string v1, "dir_list"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    const-string v1, "file_list"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    const-string v1, "everything"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;Ljava/util/List;)Ljava/util/List;

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)Landroid/util/SparseArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/util/SparseArray;->clear()V

    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQueryResult;)V

    return-void
.end method
