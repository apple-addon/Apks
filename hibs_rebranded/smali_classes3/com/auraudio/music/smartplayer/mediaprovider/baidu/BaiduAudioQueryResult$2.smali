.class Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;->loadAudioAsync()V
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
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
    .locals 3
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "tag-n loading audio in thread..."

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;

    move-result-object v0

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQuery;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduManager;->loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    .line 4
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    if-eqz v0, :cond_0

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;->access$202(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;->access$402(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;Z)Z

    .line 8
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 9
    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/baidu/BaiduAudioQueryResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method
