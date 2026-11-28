.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$CookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "FillAudioInfoCallback"
.end annotation


# instance fields
.field mArg:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;->mArg:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioInfoCallback;->mArg:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;

    .line 4
    .line 5
    iget v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$FillAudioArg;->index:I

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->access$000(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;I)Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->getCookedAudioInfo()Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->toAudioItem()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onError(I)V
    .locals 1

    .line 1
    const-string p1, "GenenicPlaylist"

    .line 2
    .line 3
    const-string v0, "FillAudioInfoCallback error"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
