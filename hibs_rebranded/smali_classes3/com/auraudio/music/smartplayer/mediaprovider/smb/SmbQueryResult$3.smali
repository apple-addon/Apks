.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->updateData()V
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
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)Ljava/lang/Object;

    move-result-object p1

    monitor-enter p1

    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$702(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;Z)Z

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;->access$800(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 5
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    return-object p1

    :catchall_0
    move-exception v0

    .line 7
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbQueryResult$3;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
