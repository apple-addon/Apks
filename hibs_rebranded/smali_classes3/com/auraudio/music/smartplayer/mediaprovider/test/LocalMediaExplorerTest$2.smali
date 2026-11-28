.class Lcom/auraudio/music/smartplayer/mediaprovider/test/LocalMediaExplorerTest$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/test/LocalMediaExplorerTest;->testCopy()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 0

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onItem(Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;)V
    .locals 0

    .line 1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$Result;->target:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 2
    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaPath;

    .line 4
    .line 5
    return-void
.end method

.method public onStart(I)V
    .locals 0

    return-void
.end method
