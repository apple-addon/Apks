.class Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$ILoadAudioInfosFromAll;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->acquirePlaylistToPlay(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;ILcom/auraudio/music/smartplayer/meta/playlist/v2/IAudioCooker$PrepareAudioPlayCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public loadAudioInfos(Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->playableMedia:Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Task;->listQueryResult:Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 4
    .line 5
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/PlayableMedia;Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/core/PlaylistAsyncCreator$Cancellable;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
