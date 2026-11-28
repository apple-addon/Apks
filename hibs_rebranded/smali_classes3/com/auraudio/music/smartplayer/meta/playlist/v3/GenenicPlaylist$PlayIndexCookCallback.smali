.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;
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
    name = "PlayIndexCookCallback"
.end annotation


# instance fields
.field mArg:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;->mArg:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexCookCallback;->mArg:Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;

    .line 4
    .line 5
    iget v2, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;->index:I

    .line 6
    .line 7
    iget v3, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;->startLocation:I

    .line 8
    .line 9
    iget-object v1, v1, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist$PlayIndexArg;->playExtra:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/GenenicPlaylist;->playInternal(IILjava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onError(I)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->getInstance()Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lcom/hiby/music/sdk/net/smb/SmbSessionFileManager;->release()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
