.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->moveTo(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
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
        "Lja/G<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

.field final synthetic val$toPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field final synthetic val$updatePath:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->val$toPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->val$updatePath:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lja/G;
    .locals 5
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ")",
            "Lja/G<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "tag-f moveTo src="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " to "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->val$toPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->val$toPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->moveFileSync(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->val$updatePath:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->val$updatePath:Ljava/util/List;

    new-instance v3, Ljava/io/File;

    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->val$toPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-virtual {v4}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    :cond_0
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;

    invoke-direct {v1, p1, v0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;ZI)V

    .line 7
    invoke-static {v1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$12;->apply(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lja/G;

    move-result-object p1

    return-object p1
.end method
