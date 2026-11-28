.class Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;
.super Lcom/auraudio/music/smartplayer/meta/playlist/Command;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "BaseCommand"
.end annotation


# instance fields
.field arg:[Ljava/lang/Object;

.field event:I

.field listener:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;

.field playlist:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

.field state:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;


# direct methods
.method public varargs constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;

    .line 9
    invoke-direct {p0, p6}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;-><init>(Ljava/lang/String;)V

    .line 10
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->playlist:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 11
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->event:I

    .line 12
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->listener:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;

    .line 13
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->state:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 14
    iput-object p7, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->arg:[Ljava/lang/Object;

    return-void
.end method

.method public varargs constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;

    .line 2
    invoke-direct {p0, p5}, Lcom/auraudio/music/smartplayer/meta/playlist/Command;-><init>(Ljava/lang/String;)V

    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->playlist:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist;

    .line 4
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->event:I

    .line 5
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->listener:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;

    .line 6
    sget-object p1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_BUSY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->state:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 7
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->arg:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->state:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;

    .line 12
    .line 13
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->event:I

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->listener:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->arg:[Ljava/lang/Object;

    .line 18
    .line 19
    invoke-virtual {v0, v1, v2, v3}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->onCommand(ILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlaylistAbstractListener;[Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist$BaseCommand;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;

    .line 23
    .line 24
    sget-object v1, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;->STATE_READY:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->enterState(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist$PlaylistState;)Z

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
