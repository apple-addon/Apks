.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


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
        "Lra/g<",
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
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$22;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;)V
    .locals 1
    .param p1    # Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-boolean p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;->success:Z

    if-eqz p1, :cond_0

    .line 3
    sget-object p1, Lcom/auraudio/music/smartplayer/event/ComeFrom;->Downloaded:Lcom/auraudio/music/smartplayer/event/ComeFrom;

    const/4 v0, 0x1

    invoke-static {p1, v0, v0}, Lcom/auraudio/music/smartplayer/event/DeleteEvent;->setDeleteEnd(Lcom/auraudio/music/smartplayer/event/ComeFrom;IZ)V

    :cond_0
    return-void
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
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$22;->accept(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;)V

    return-void
.end method
