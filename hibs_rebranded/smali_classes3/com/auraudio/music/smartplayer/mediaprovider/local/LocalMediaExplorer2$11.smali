.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;->moveTo(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

.field final synthetic val$updatePath:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;->val$updatePath:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;->val$updatePath:Ljava/util/List;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->updatePathList(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$11;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 11
    .line 12
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onComplete()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
