.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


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
        "Lra/g<",
        "Loa/c;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

.field final synthetic val$src:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;->val$src:Ljava/util/List;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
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
    check-cast p1, Loa/c;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;->accept(Loa/c;)V

    return-void
.end method

.method public accept(Loa/c;)V
    .locals 1
    .param p1    # Loa/c;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "tag-f onStart thread : "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$14;->val$src:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;->onStart(I)V

    return-void
.end method
