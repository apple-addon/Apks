.class Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;->loadAudioAsync()V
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
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;

    move-result-object v0

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;

    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Manager;->loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2Query;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    .line 3
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mIndex2Audio:Landroid/util/SparseArray;

    if-eqz v0, :cond_0

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->mFile2Audio:Landroid/util/SparseArray;

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;

    const/4 v2, 0x1

    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;->access$302(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;Z)Z

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 8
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/onedrive2/OneDrive2AudioQueryResult$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    move-result-object p1

    return-object p1
.end method
