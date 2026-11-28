.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->request(Ljava/lang/String;)Lja/B;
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->val$path:Ljava/lang/String;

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
    .locals 4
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
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->val$path:Ljava/lang/String;

    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 4
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    sget v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    new-instance v2, Ljava/io/File;

    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->val$path:Ljava/lang/String;

    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->val$path:Ljava/lang/String;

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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;->apply(Ljava/lang/String;)Lja/G;

    move-result-object p1

    return-object p1
.end method
