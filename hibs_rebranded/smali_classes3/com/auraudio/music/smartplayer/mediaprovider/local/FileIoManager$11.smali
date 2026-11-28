.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileRx(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
        "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

.field final synthetic val$mediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field final synthetic val$notify:Z


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;ZLcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->val$notify:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->val$mediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;
    .locals 4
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
    const-string v0, "tag-f delete "

    iget v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    const/4 v2, 0x0

    if-nez v1, :cond_2

    .line 3
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    iget-object v3, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    iget-object v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    invoke-static {v1, v3}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v1, :cond_1

    .line 4
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " success."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 5
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->val$notify:Z

    if-eqz v0, :cond_0

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/os/Handler;

    move-result-object v0

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->getParent()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 7
    :cond_0
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    sget v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->val$mediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-direct {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;-><init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)V

    return-object p1

    :catch_0
    move-exception v1

    .line 8
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 9
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " failed."

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 10
    :cond_2
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    sget v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->val$mediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-direct {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;-><init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)V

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$11;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    move-result-object p1

    return-object p1
.end method
