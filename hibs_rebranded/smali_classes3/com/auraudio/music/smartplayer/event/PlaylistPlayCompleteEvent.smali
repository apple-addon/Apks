.class public Lcom/auraudio/music/smartplayer/event/PlaylistPlayCompleteEvent;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/PlaylistPlayCompleteEvent;->playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/event/PlaylistPlayCompleteEvent;->playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-object v0
.end method

.method public setPlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/event/PlaylistPlayCompleteEvent;->playlist:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 2
    .line 3
    return-void
.end method
