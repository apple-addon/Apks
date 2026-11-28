.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$25;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->delete(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$25;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;
    .locals 4
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->deleteFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->access$000()Lorg/apache/log4j/Logger;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Delete "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " success, start fresh."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$25;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZI)V

    return-object v1

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    const-string v0, "Delete failed."

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$25;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;

    move-result-object p1

    return-object p1
.end method
