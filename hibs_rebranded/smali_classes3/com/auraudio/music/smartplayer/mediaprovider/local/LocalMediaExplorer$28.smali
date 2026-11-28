.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$28;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->rename(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$28;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$28;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$28;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
