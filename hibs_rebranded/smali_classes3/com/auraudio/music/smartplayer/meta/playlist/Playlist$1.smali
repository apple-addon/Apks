.class Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$1;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistSaveEventWrapper;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->saveAsync(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistSaveEventWrapper;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistSaveEventWrapper;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
