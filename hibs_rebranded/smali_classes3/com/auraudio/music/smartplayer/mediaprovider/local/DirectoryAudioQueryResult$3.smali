.class Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->loadAudioAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 2
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    if-eqz v0, :cond_0

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->access$602(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->access$700(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;)Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1

    .line 5
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->access$802(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;Z)Z

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 7
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryAudioQueryResult$3;->accept(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    return-void
.end method
