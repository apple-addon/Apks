.class Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->loadAudioInfosThenAddToPlaylist(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

.field final synthetic val$task:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$1;->val$task:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public isCanceled()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$1;->val$task:Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
