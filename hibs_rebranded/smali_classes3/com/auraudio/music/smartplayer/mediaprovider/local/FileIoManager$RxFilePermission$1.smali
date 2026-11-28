.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

.field final synthetic val$request:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;->val$request:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)V
    .locals 2
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;->val$request:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    iput-object p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->resp:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 3
    iget-object p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->lock:Ljava/lang/Object;

    monitor-enter p1

    .line 4
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;->val$request:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;

    const/4 v1, 0x1

    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->done:Z

    .line 5
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->lock:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 6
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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;->accept(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)V

    return-void
.end method
