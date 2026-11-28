.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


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
        "Lra/o<",
        "Ljava/lang/String;",
        "Lja/G<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

.field final synthetic val$path:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;->val$path:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/String;)Lja/G;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lja/G<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;->val$path:Ljava/lang/String;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->access$900(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)Lja/B;

    move-result-object p1

    return-object p1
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
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;->apply(Ljava/lang/String;)Lja/G;

    move-result-object p1

    return-object p1
.end method
