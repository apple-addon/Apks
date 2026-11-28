.class public Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistSaveEventWrapper;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "PlaylistSaveEventWrapper"
.end annotation


# instance fields
.field wrappedListener:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistSaveEventWrapper;->wrappedListener:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistSaveEventWrapper;->wrappedListener:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$OnPlaylistSaveListener;->onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
