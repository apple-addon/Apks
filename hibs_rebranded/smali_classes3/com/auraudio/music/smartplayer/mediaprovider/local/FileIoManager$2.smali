.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFielsRx(Ljava/util/List;)Lja/B;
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


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;
    .locals 3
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
    iget v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->resultCode:I

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 3
    :try_start_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    iget-object v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    invoke-static {v0, v2}, Landroid/provider/DocumentsContract;->deleteDocument(Landroid/content/ContentResolver;Landroid/net/Uri;)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_0

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "tag-f delete "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    iget-object v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " success."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v2, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;-><init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)V

    return-object v0

    :catch_0
    move-exception v0

    .line 6
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 7
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "tag-f delete  "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    iget-object v2, v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/net/Uri;->decode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "  failed."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 8
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v2, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;-><init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)V

    return-object v0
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

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$2;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;

    move-result-object p1

    return-object p1
.end method
